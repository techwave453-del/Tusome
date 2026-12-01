package com.example.tusome

import com.example.tusome.data.model.GradeLevel
import com.example.tusome.data.model.PerformanceLevel
import com.example.tusome.data.repository.CbcRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CurriculumDataTest {

    @Test
    fun everyGradeHasItsOwnRealLearningAreasAndStrands() {
        GradeLevel.values().forEach { grade ->
            val areas = CbcRepository.getLearningAreas(grade)
            assertFalse("$grade has no learning areas", areas.isEmpty())
            val allSubStrandIds = mutableSetOf<String>()

            areas.forEach { area ->
                val strands = CbcRepository.getStrandsForArea(grade, area.id)
                assertFalse("${area.title} has no strands", strands.isEmpty())
                assertEquals("${area.title} strand count", strands.size, area.strandsCount)
                assertEquals(
                    "${area.title} sub-strand count",
                    strands.sumOf { it.subStrands.size },
                    area.subStrandsCount
                )
                assertTrue("${area.title} code should end with grade", area.code.endsWith("${grade.ordinal + 1}"))
                strands.forEach { strand ->
                    assertFalse("${strand.title} has no sub-strands", strand.subStrands.isEmpty())
                    strand.subStrands.forEach { sub ->
                        assertTrue("duplicate id ${sub.id}", allSubStrandIds.add(sub.id))
                        assertTrue("${sub.title} has no outcomes", sub.specificLearningOutcomes.isNotEmpty())
                        assertTrue("${sub.title} has no inquiry question", sub.keyInquiryQuestions.isNotEmpty())
                        assertTrue("${sub.title} has no experience", sub.suggestedExperiences.isNotEmpty())
                        assertTrue("${sub.title} has no digital task", sub.digitalTaskPrompt.isNotBlank())
                    }
                }
            }

        }

        // Grade 1-3 must be lower primary learning areas, not the old Grade 4 list.
        val grade1 = CbcRepository.getLearningAreas(GradeLevel.GRADE_1).map { it.title }
        assertEquals(
            listOf(
                "English Language Activities",
                "Kiswahili Language Activities",
                "Indigenous Language Activities",
                "Mathematical Activities",
                "Environmental Activities",
                "Religious Education Activities",
                "Creative Activities"
            ),
            grade1
        )

        // Grade 4-6 upper primary learning areas.
        val grade5 = CbcRepository.getLearningAreas(GradeLevel.GRADE_5).map { it.title }
        assertEquals(
            listOf(
                "English Language",
                "Kiswahili Language",
                "Mathematics",
                "Science and Technology",
                "Agriculture",
                "Social Studies",
                "Religious Education",
                "Creative Arts"
            ),
            grade5
        )

        // Grade 7-9 junior secondary learning areas.
        val grade8 = CbcRepository.getLearningAreas(GradeLevel.GRADE_8).map { it.title }
        assertEquals(
            listOf(
                "English",
                "Kiswahili",
                "Mathematics",
                "Integrated Science",
                "Agriculture",
                "Social Studies",
                "Pre-Technical Studies",
                "Business Studies",
                "Health Education",
                "Life Skills Education",
                "Creative Arts and Sports",
                "Religious Education"
            ),
            grade8
        )

        // Grade-appropriate progression: Grade 1 counts to 50, Grade 3 to 1,000, Grade 7 algebra.
        val grade1Numbers = CbcRepository.getStrandsForArea(GradeLevel.GRADE_1, "mathematics")
            .flatMap { it.subStrands }.map { it.title }
        assertTrue(grade1Numbers.any { it.contains("up to 50") })
        val grade3Numbers = CbcRepository.getStrandsForArea(GradeLevel.GRADE_3, "mathematics")
            .flatMap { it.subStrands }.map { it.title }
        assertTrue(grade3Numbers.any { it.contains("up to 1,000") })
        val grade7Math = CbcRepository.getStrandsForArea(GradeLevel.GRADE_7, "mathematics").map { it.title }
        assertTrue(grade7Math.contains("Algebra"))

        // Assessed work still flows through to the assessments screen.
        val rubrics = CbcRepository.getAllRubrics()
        assertEquals(6, rubrics.size)
        val agricultureStrand1 = CbcRepository.getStrandsForArea(GradeLevel.GRADE_4, "agriculture").first()
        assertEquals(2, agricultureStrand1.subStrands.size)
        assertEquals(PerformanceLevel.EXCEEDS, agricultureStrand1.subStrands.first().rubric.learnerLevel)
    }
}
