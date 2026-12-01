package com.example.tusome.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tusome.R
import com.example.tusome.data.model.GradeLevel
import com.example.tusome.data.repository.CbcRepository
import com.example.tusome.ui.StrandDetailActivity
import com.example.tusome.ui.adapters.GradeChipAdapter
import com.example.tusome.ui.adapters.LearningAreaAdapter

class HomeFragment : Fragment() {

    private var selectedGrade: GradeLevel = CbcRepository.learnerProfile.currentGrade

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvGradeChips: RecyclerView = view.findViewById(R.id.rvGradeChips)
        val rvLearningAreas: RecyclerView = view.findViewById(R.id.rvLearningAreas)
        val btnStartHeroActivity: Button = view.findViewById(R.id.btnStartHeroActivity)
        val tvLearningAreasHeader: TextView = view.findViewById(R.id.tvLearningAreasHeader)
        val tvViewAllLearningAreas: TextView = view.findViewById(R.id.tvViewAllLearningAreas)
        val tvHeroTitle: TextView = view.findViewById(R.id.tvHeroTitle)
        val tvHeroDesc: TextView = view.findViewById(R.id.tvHeroDesc)

        // Setup Grade Selector Chips
        val gradeAdapter = GradeChipAdapter(GradeLevel.values().toList(), selectedGrade) { grade ->
            selectedGrade = grade
            loadLearningAreas(rvLearningAreas, tvLearningAreasHeader, tvViewAllLearningAreas, tvHeroTitle, tvHeroDesc)
        }
        rvGradeChips.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        rvGradeChips.adapter = gradeAdapter

        // Setup Learning Areas Grid
        loadLearningAreas(rvLearningAreas, tvLearningAreasHeader, tvViewAllLearningAreas, tvHeroTitle, tvHeroDesc)

        // Hero Activity Button
        btnStartHeroActivity.setOnClickListener {
            startActivity(StrandDetailActivity.intent(requireContext(), selectedGrade, FEATURED_LEARNING_AREA))
        }
    }

    private fun loadLearningAreas(
        recyclerView: RecyclerView,
        header: TextView,
        viewAll: TextView,
        heroTitle: TextView,
        heroDesc: TextView
    ) {
        val learningAreas = CbcRepository.getLearningAreas(selectedGrade)
        header.text = getString(R.string.grade_learning_areas, selectedGrade.title)
        viewAll.text = getString(R.string.view_all_count, learningAreas.size)

        val featuredStrand = CbcRepository.getStrandsForArea(selectedGrade, FEATURED_LEARNING_AREA).firstOrNull()
        if (featuredStrand != null) {
            heroTitle.text = "${selectedGrade.title} Agriculture: ${featuredStrand.title}"
            heroDesc.text = featuredStrand.description
        }

        val adapter = LearningAreaAdapter(learningAreas) { area ->
            startActivity(StrandDetailActivity.intent(requireContext(), selectedGrade, area.id))
        }
        recyclerView.layoutManager = GridLayoutManager(requireContext(), 1)
        recyclerView.adapter = adapter
    }

    private companion object {
        const val FEATURED_LEARNING_AREA = "agriculture"
    }
}
