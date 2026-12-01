package com.example.tusome.ui

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.tusome.R
import com.example.tusome.data.model.GradeLevel
import com.example.tusome.data.repository.CbcRepository
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.card.MaterialCardView

class StrandDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_strand_detail)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbarDetail)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        val grade = intent.getStringExtra(EXTRA_GRADE)
            ?.let { runCatching { GradeLevel.valueOf(it) }.getOrNull() }
            ?: CbcRepository.learnerProfile.currentGrade
        val learningAreaId = intent.getStringExtra(EXTRA_LEARNING_AREA) ?: DEFAULT_LEARNING_AREA
        val strandId = intent.getStringExtra(EXTRA_STRAND)

        val learningArea = CbcRepository.getLearningAreas(grade).firstOrNull { it.id == learningAreaId }
        if (learningArea != null) {
            supportActionBar?.title = "${learningArea.title} • ${grade.title}"
        }

        val strands = CbcRepository.getStrandsForArea(grade, learningAreaId)
        val strand = strands.firstOrNull { it.id == strandId } ?: strands.firstOrNull() ?: return

        findViewById<TextView>(R.id.tvDetailStrandNumber).text = "Strand ${strand.strandNumber}"
        findViewById<TextView>(R.id.tvDetailTitle).text = strand.title
        findViewById<TextView>(R.id.tvDetailDesc).text = strand.description

        val containerSubstrands = findViewById<LinearLayout>(R.id.containerSubstrands)
        containerSubstrands.removeAllViews()

        val inflater = LayoutInflater.from(this)
        strand.subStrands.forEach { sub ->
            val subCard = inflater.inflate(R.layout.item_rubric, containerSubstrands, false) as MaterialCardView

            subCard.findViewById<TextView>(R.id.tvRubricSubstrand).text = "Sub-strand ${sub.subStrandNumber}: ${sub.title}"
            subCard.findViewById<TextView>(R.id.tvRubricCriteria).text =
                "Specific Outcomes: ${sub.specificLearningOutcomes.joinToString("\n• ", prefix = "• ")}"
            subCard.findViewById<TextView>(R.id.tvTeacherRemark).text = "Digital Literacy Task: ${sub.digitalTaskPrompt}"

            val badge = subCard.findViewById<TextView>(R.id.tvPerformanceLevelBadge)
            val level = sub.rubric.learnerLevel
            if (level == null) {
                badge.text = "Not yet assessed"
                badge.setBackgroundResource(R.drawable.bg_chip_unselected)
                badge.setTextColor(Color.parseColor("#2E7D32"))
            } else {
                badge.text = level.name
                badge.setBackgroundResource(R.drawable.bg_badge_ee)
                badge.setTextColor(Color.parseColor("#2E7D32"))
            }

            containerSubstrands.addView(subCard)
        }
    }

    companion object {
        private const val EXTRA_GRADE = "GRADE"
        private const val EXTRA_LEARNING_AREA = "LEARNING_AREA_ID"
        private const val EXTRA_STRAND = "STRAND_ID"
        private const val DEFAULT_LEARNING_AREA = "agriculture"

        fun intent(
            context: Context,
            grade: GradeLevel,
            learningAreaId: String,
            strandId: String? = null
        ): Intent = Intent(context, StrandDetailActivity::class.java).apply {
            putExtra(EXTRA_GRADE, grade.name)
            putExtra(EXTRA_LEARNING_AREA, learningAreaId)
            strandId?.let { putExtra(EXTRA_STRAND, it) }
        }
    }
}
