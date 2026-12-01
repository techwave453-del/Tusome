package com.example.tusome.data.curriculum

import com.example.tusome.data.model.GradeCategory
import com.example.tusome.data.model.GradeLevel

/** Resolves the KICD learning areas and strands that belong to a grade. */
internal object CurriculumCatalog {

    fun areasFor(grade: GradeLevel): List<LearningAreaSpec> = when (grade.category) {
        GradeCategory.LOWER_PRIMARY -> LowerPrimaryCurriculum.areas
        GradeCategory.UPPER_PRIMARY -> UpperPrimaryCurriculum.areas
        GradeCategory.JUNIOR_SECONDARY -> JuniorSecondaryCurriculum.areas
    }

    fun area(grade: GradeLevel, learningAreaId: String): LearningAreaSpec? =
        areasFor(grade).firstOrNull { it.id == learningAreaId }
}
