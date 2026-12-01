package com.example.tusome.data.curriculum

import com.example.tusome.data.model.AssessmentRubric
import com.example.tusome.data.model.GradeLevel
import com.example.tusome.data.model.LearningArea
import com.example.tusome.data.model.Strand
import com.example.tusome.data.model.SubStrand

/**
 * Compact description of the KICD curriculum designs.
 *
 * Every learning area is declared once per grade band and its strands are resolved per grade, so
 * each grade shows the learning areas, strands and sub-strands that are actually prescribed for it
 * instead of one fixed list of Grade 4 subjects.
 */
internal data class SubStrandSpec(
    val title: String,
    val outcomes: List<String>,
    val questions: List<String>,
    val experiences: List<String>,
    val digitalTask: String
)

internal data class StrandSpec(
    val title: String,
    val description: String,
    val competencies: List<String>,
    val subStrands: List<SubStrandSpec>
)

internal data class LearningAreaSpec(
    val id: String,
    val title: String,
    val kiswahiliTitle: String,
    val codePrefix: String,
    val iconResId: Int,
    val bgColorHex: String,
    val iconColorHex: String,
    val strandsFor: (GradeLevel) -> List<StrandSpec>
)

internal object Competencies {
    const val COMMUNICATION = "Communication"
    const val CRITICAL = "Critical Thinking"
    const val CREATIVITY = "Creativity"
    const val CITIZENSHIP = "Citizenship"
    const val DIGITAL = "Digital Literacy"
    const val LEARNING = "Learning to Learn"
    const val SELF_EFFICACY = "Self-Efficacy"
}

internal fun sub(
    title: String,
    outcomes: List<String>,
    questions: List<String>,
    experiences: List<String>,
    digitalTask: String
) = SubStrandSpec(title, outcomes, questions, experiences, digitalTask)

internal fun sub(
    title: String,
    outcome: String,
    question: String,
    experience: String,
    digitalTask: String
) = SubStrandSpec(title, listOf(outcome), listOf(question), listOf(experience), digitalTask)

internal fun strand(
    title: String,
    description: String,
    competencies: List<String>,
    vararg subStrands: SubStrandSpec
) = StrandSpec(title, description, competencies, subStrands.toList())

internal fun LearningAreaSpec.buildStrands(grade: GradeLevel): List<Strand> {
    val gradeNumber = grade.ordinal + 1
    return strandsFor(grade).mapIndexed { strandIndex, spec ->
        val strandId = "g${gradeNumber}_${id}_s${strandIndex + 1}"
        Strand(
            id = strandId,
            learningAreaId = id,
            strandNumber = strandIndex + 1,
            title = spec.title,
            description = spec.description,
            coreCompetencies = spec.competencies,
            subStrands = spec.subStrands.mapIndexed { subIndex, subSpec ->
                val subStrandId = "${strandId}_${subIndex + 1}"
                SubStrand(
                    id = subStrandId,
                    strandId = strandId,
                    subStrandNumber = "${strandIndex + 1}.${subIndex + 1}",
                    title = subSpec.title,
                    specificLearningOutcomes = subSpec.outcomes,
                    keyInquiryQuestions = subSpec.questions,
                    suggestedExperiences = subSpec.experiences,
                    digitalTaskPrompt = subSpec.digitalTask,
                    rubric = buildRubric(subStrandId, subSpec)
                )
            }
        )
    }
}

internal fun LearningAreaSpec.toLearningArea(
    grade: GradeLevel,
    strands: List<Strand>,
    progressPercent: Int
) = LearningArea(
    id = id,
    title = title,
    kiswahiliTitle = kiswahiliTitle,
    code = "$codePrefix${grade.ordinal + 1}",
    gradeLevel = grade,
    strandsCount = strands.size,
    subStrandsCount = strands.sumOf { it.subStrands.size },
    progressPercent = progressPercent,
    iconResId = iconResId,
    bgColorHex = bgColorHex,
    iconColorHex = iconColorHex
)

private fun buildRubric(subStrandId: String, spec: SubStrandSpec) = AssessmentRubric(
    id = "rub_$subStrandId",
    subStrandId = subStrandId,
    criteria = spec.outcomes.first(),
    exceedsDescription = "Independently and consistently demonstrates all the outcomes for ${spec.title} and supports peers.",
    meetsDescription = "Demonstrates the expected outcomes for ${spec.title} with minimal guidance.",
    approachesDescription = "Demonstrates some outcomes for ${spec.title} and needs more practice.",
    belowDescription = "Needs step-by-step support to demonstrate the outcomes for ${spec.title}.",
    learnerLevel = null,
    teacherComment = "Not yet assessed this term."
)
