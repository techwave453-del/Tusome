package com.example.tusome.data.repository

import com.example.tusome.R
import com.example.tusome.data.curriculum.CurriculumCatalog
import com.example.tusome.data.curriculum.buildStrands
import com.example.tusome.data.curriculum.toLearningArea
import com.example.tusome.data.model.AssessmentRubric
import com.example.tusome.data.model.CoreCompetency
import com.example.tusome.data.model.GradeLevel
import com.example.tusome.data.model.LearnerProfile
import com.example.tusome.data.model.LearningArea
import com.example.tusome.data.model.PerformanceLevel
import com.example.tusome.data.model.Strand

object CbcRepository {

    val learnerProfile = LearnerProfile(
        name = "Amani Muthoni",
        admissionNo = "NPS-2024-0482",
        schoolName = "Nairobi Primary School",
        subCounty = "Westlands",
        county = "Nairobi City County",
        currentGrade = GradeLevel.GRADE_4,
        totalStrandsCompleted = 18,
        overallPerformance = PerformanceLevel.EXCEEDS,
        attendanceRatePercent = 98,
        parentGuardianContact = "+254 712 345 678"
    )

    private data class LearnerAssessment(val level: PerformanceLevel, val comment: String)

    /**
     * Formative assessments already recorded for this learner. Sub-strands that are not listed here
     * are still "not yet assessed", so the assessments screen only shows work the teacher has marked.
     */
    private val learnerAssessments = mapOf(
        "g4_agriculture_s1_1" to LearnerAssessment(
            PerformanceLevel.EXCEEDS,
            "Amani demonstrated exemplary leadership during the school garden practical exercise!"
        ),
        "g4_agriculture_s1_2" to LearnerAssessment(
            PerformanceLevel.MEETS,
            "Good understanding of organic decomposition. Keep up the active participation."
        ),
        "g4_agriculture_s2_1" to LearnerAssessment(
            PerformanceLevel.EXCEEDS,
            "Excellent innovation with multi-story sack gardens!"
        ),
        "g4_mathematics_s1_1" to LearnerAssessment(
            PerformanceLevel.MEETS,
            "Solid grasp of number concepts up to 100,000."
        ),
        "g4_english_s2_1" to LearnerAssessment(
            PerformanceLevel.MEETS,
            "Reads the passage fluently and answers inferential questions with little support."
        ),
        "g4_science_technology_s1_1" to LearnerAssessment(
            PerformanceLevel.APPROACHES,
            "Needs more practice labelling the parts of a plant during practical lessons."
        )
    )

    /** Learning areas, strands and sub-strands prescribed for [grade]. */
    fun getLearningAreas(grade: GradeLevel): List<LearningArea> =
        CurriculumCatalog.areasFor(grade).map { spec ->
            val strands = spec.buildStrands(grade)
            val totalSubStrands = strands.sumOf { it.subStrands.size }
            val assessed = strands.sumOf { strand ->
                strand.subStrands.count { learnerAssessments.containsKey(it.id) }
            }
            val progress = if (grade == learnerProfile.currentGrade && totalSubStrands > 0) {
                assessed * 100 / totalSubStrands
            } else {
                0
            }
            spec.toLearningArea(grade, strands, progress)
        }

    /** Strands and sub-strands of one learning area for the given grade. */
    fun getStrandsForArea(grade: GradeLevel, learningAreaId: String): List<Strand> =
        CurriculumCatalog.area(grade, learningAreaId)
            ?.buildStrands(grade)
            ?.map { it.withLearnerAssessment() }
            .orEmpty()

    fun getAllRubrics(): List<AssessmentRubric> =
        getLearningAreas(learnerProfile.currentGrade).flatMap { area ->
            getStrandsForArea(learnerProfile.currentGrade, area.id).flatMap { strand ->
                strand.subStrands.map { it.rubric }
            }
        }.filter { it.learnerLevel != null }

    private fun Strand.withLearnerAssessment(): Strand = copy(
        subStrands = subStrands.map { sub ->
            val assessment = learnerAssessments[sub.id] ?: return@map sub
            sub.copy(
                rubric = sub.rubric.copy(
                    learnerLevel = assessment.level,
                    teacherComment = assessment.comment
                )
            )
        }
    )

    fun getCoreCompetencies(): List<CoreCompetency> {
        return listOf(
            CoreCompetency(
                id = "cc_comm",
                name = "Communication & Collaboration",
                kiswahiliName = "Mawasiliano na Ushirikiano",
                description = "Expressing ideas clearly through oral, written, and artistic mediums while working effectively in teams.",
                progressPercent = 88,
                strandsAppliedCount = 14,
                iconResId = R.drawable.ic_person
            ),
            CoreCompetency(
                id = "cc_crit",
                name = "Critical Thinking & Problem Solving",
                kiswahiliName = "Fikra Tunduizi na Kutatua Matatizo",
                description = "Analyzing real-world challenges, evaluating evidence, and formulating creative solutions.",
                progressPercent = 82,
                strandsAppliedCount = 12,
                iconResId = R.drawable.ic_psychology
            ),
            CoreCompetency(
                id = "cc_crea",
                name = "Creativity & Imagination",
                kiswahiliName = "Ubunifu na Mawazo",
                description = "Generating novel ideas, artistic expression, and resourceful problem solving.",
                progressPercent = 92,
                strandsAppliedCount = 10,
                iconResId = R.drawable.ic_star
            ),
            CoreCompetency(
                id = "cc_citi",
                name = "Citizenship & Kenya Values",
                kiswahiliName = "Uraia na Maadili ya Kenya",
                description = "Understanding civic responsibility, patriotism, respect for diversity, integrity, and social justice.",
                progressPercent = 95,
                strandsAppliedCount = 16,
                iconResId = R.drawable.ic_school
            ),
            CoreCompetency(
                id = "cc_digi",
                name = "Digital Literacy",
                kiswahiliName = "Ujuzi wa Kiteknolojia / Kidijitali",
                description = "Using digital tools safely, navigating educational apps, and engaging in online research responsibly.",
                progressPercent = 78,
                strandsAppliedCount = 8,
                iconResId = R.drawable.ic_book
            ),
            CoreCompetency(
                id = "cc_learn",
                name = "Learning to Learn",
                kiswahiliName = "Kujifunza Kutokana na Kujifunza",
                description = "Developing curiosity, self-directed learning habits, and reflecting on personal cognitive growth.",
                progressPercent = 85,
                strandsAppliedCount = 11,
                iconResId = R.drawable.ic_check_circle
            ),
            CoreCompetency(
                id = "cc_self",
                name = "Self-Efficacy",
                kiswahiliName = "Kujiamini na Kujitawala",
                description = "Building confidence, emotional regulation, resilience, and personal goal setting.",
                progressPercent = 90,
                strandsAppliedCount = 13,
                iconResId = R.drawable.ic_award
            )
        )
    }
}
