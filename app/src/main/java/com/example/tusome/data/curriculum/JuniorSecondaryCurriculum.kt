package com.example.tusome.data.curriculum

import com.example.tusome.R
import com.example.tusome.data.curriculum.Competencies.CITIZENSHIP
import com.example.tusome.data.curriculum.Competencies.COMMUNICATION
import com.example.tusome.data.curriculum.Competencies.CREATIVITY
import com.example.tusome.data.curriculum.Competencies.CRITICAL
import com.example.tusome.data.curriculum.Competencies.DIGITAL
import com.example.tusome.data.curriculum.Competencies.LEARNING
import com.example.tusome.data.curriculum.Competencies.SELF_EFFICACY
import com.example.tusome.data.model.GradeLevel
import com.example.tusome.data.model.GradeLevel.GRADE_7
import com.example.tusome.data.model.GradeLevel.GRADE_8

/**
 * Grades 7-9 learning areas of the rationalised 2024 junior school design: English, Kiswahili,
 * Mathematics, Integrated Science, Agriculture, Social Studies, Pre-Technical Studies, Business
 * Studies, Health Education, Life Skills Education, Creative Arts and Sports, and Religious
 * Education.
 */
internal object JuniorSecondaryCurriculum {

    val areas: List<LearningAreaSpec> = listOf(
        LearningAreaSpec(
            id = "english",
            title = "English",
            kiswahiliTitle = "Lugha ya Kiingereza",
            codePrefix = "ENG",
            iconResId = R.drawable.ic_book,
            bgColorHex = "#E1F5FE",
            iconColorHex = "#0288D1",
            strandsFor = { grade -> englishStrands(grade) }
        ),
        LearningAreaSpec(
            id = "kiswahili",
            title = "Kiswahili",
            kiswahiliTitle = "Lugha ya Kiswahili",
            codePrefix = "KIS",
            iconResId = R.drawable.ic_school,
            bgColorHex = "#E0F2F1",
            iconColorHex = "#00695C",
            strandsFor = { grade -> kiswahiliStrands(grade) }
        ),
        LearningAreaSpec(
            id = "mathematics",
            title = "Mathematics",
            kiswahiliTitle = "Hisabati",
            codePrefix = "MTH",
            iconResId = R.drawable.ic_award,
            bgColorHex = "#E8F5E9",
            iconColorHex = "#2E7D32",
            strandsFor = { grade -> mathematicsStrands(grade) }
        ),
        LearningAreaSpec(
            id = "integrated_science",
            title = "Integrated Science",
            kiswahiliTitle = "Sayansi Jumuishi",
            codePrefix = "SCI",
            iconResId = R.drawable.ic_psychology,
            bgColorHex = "#FFF3E0",
            iconColorHex = "#EF6C00",
            strandsFor = { grade -> integratedScienceStrands(grade) }
        ),
        LearningAreaSpec(
            id = "agriculture",
            title = "Agriculture",
            kiswahiliTitle = "Kilimo",
            codePrefix = "AGR",
            iconResId = R.drawable.ic_leaf,
            bgColorHex = "#F1F8E9",
            iconColorHex = "#558B2F",
            strandsFor = { grade -> agricultureStrands(grade) }
        ),
        LearningAreaSpec(
            id = "social_studies",
            title = "Social Studies",
            kiswahiliTitle = "Elimu ya Jamii",
            codePrefix = "SST",
            iconResId = R.drawable.ic_home,
            bgColorHex = "#FFF8E1",
            iconColorHex = "#F9A825",
            strandsFor = { grade -> socialStudiesStrands(grade) }
        ),
        LearningAreaSpec(
            id = "pre_technical",
            title = "Pre-Technical Studies",
            kiswahiliTitle = "Masomo ya Awali ya Ufundi",
            codePrefix = "PTS",
            iconResId = R.drawable.ic_assessment,
            bgColorHex = "#ECEFF1",
            iconColorHex = "#455A64",
            strandsFor = { grade -> preTechnicalStrands(grade) }
        ),
        LearningAreaSpec(
            id = "business_studies",
            title = "Business Studies",
            kiswahiliTitle = "Masomo ya Biashara",
            codePrefix = "BST",
            iconResId = R.drawable.ic_award,
            bgColorHex = "#E0F7FA",
            iconColorHex = "#00838F",
            strandsFor = { _ -> businessStudiesStrands() }
        ),
        LearningAreaSpec(
            id = "health_education",
            title = "Health Education",
            kiswahiliTitle = "Elimu ya Afya",
            codePrefix = "HED",
            iconResId = R.drawable.ic_person,
            bgColorHex = "#FFEBEE",
            iconColorHex = "#C62828",
            strandsFor = { grade -> healthEducationStrands(grade) }
        ),
        LearningAreaSpec(
            id = "life_skills",
            title = "Life Skills Education",
            kiswahiliTitle = "Elimu ya Stadi za Maisha",
            codePrefix = "LSE",
            iconResId = R.drawable.ic_person,
            bgColorHex = "#E8EAF6",
            iconColorHex = "#3949AB",
            strandsFor = { grade -> lifeSkillsStrands(grade) }
        ),
        LearningAreaSpec(
            id = "creative_arts_sports",
            title = "Creative Arts and Sports",
            kiswahiliTitle = "Sanaa za Ubunifu na Michezo",
            codePrefix = "CAS",
            iconResId = R.drawable.ic_star,
            bgColorHex = "#F3E5F5",
            iconColorHex = "#7B1FA2",
            strandsFor = { _ -> creativeArtsSportsStrands() }
        ),
        LearningAreaSpec(
            id = "religious_education",
            title = "Religious Education",
            kiswahiliTitle = "Elimu ya Dini",
            codePrefix = "CRE",
            iconResId = R.drawable.ic_check_circle,
            bgColorHex = "#EDE7F6",
            iconColorHex = "#4527A0",
            strandsFor = { _ -> religiousEducationStrands() }
        )
    )

    private fun englishStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Listening and Speaking",
            "Pronunciation, vocabulary and oral interaction for the contexts of the grade.",
            listOf(COMMUNICATION, DIGITAL),
            when (grade) {
                GRADE_7 -> sub(
                    "Pronunciation and Vocabulary: Personal and Community Contexts",
                    listOf(
                        "Pronounce words with the target sounds accurately.",
                        "Use vocabulary about personal and community life in discussion."
                    ),
                    listOf("How does vocabulary shape the way we express ourselves?"),
                    listOf("Learners hold a discussion on community life and record new words."),
                    "Record a two-minute oral presentation in the class portfolio."
                )
                GRADE_8 -> sub(
                    "Pronunciation and Vocabulary: National and Global Issues",
                    listOf(
                        "Use vocabulary about national and global issues accurately.",
                        "Speak with confidence in a formal discussion."
                    ),
                    listOf("How can we discuss national issues respectfully?"),
                    listOf("Learners hold a class debate on a current issue."),
                    "Record the debate and review the arguments made."
                )
                else -> sub(
                    "Pronunciation and Vocabulary: Academic and Career Contexts",
                    listOf(
                        "Use academic and career vocabulary accurately.",
                        "Deliver a short speech and respond to questions."
                    ),
                    listOf("How do we speak in formal situations?"),
                    listOf("Learners prepare and deliver a short speech on a career of choice."),
                    "Record the speech and self-assess the delivery."
                )
            }
        ),
        strand(
            "Reading",
            "Intensive, extensive and critical reading of print and digital texts.",
            listOf(CRITICAL, LEARNING),
            when (grade) {
                GRADE_7 -> sub(
                    "Intensive Reading",
                    listOf(
                        "Read a text closely and identify the writer's main ideas.",
                        "Answer literal, inferential and evaluative questions."
                    ),
                    listOf("How do we read closely for meaning?"),
                    listOf("Learners read a passage and answer questions at different levels."),
                    "Complete the comprehension task on the tablet."
                )
                GRADE_8 -> sub(
                    "Extensive Reading",
                    listOf(
                        "Read a novel or set book and analyse its themes.",
                        "Keep a reading journal of texts read."
                    ),
                    listOf("What themes do we find in the texts we read?"),
                    listOf("Learners discuss a class novel in reading circles."),
                    "Update the reading journal in the class reading app."
                )
                else -> sub(
                    "Reading Fluency and Critical Reading",
                    listOf(
                        "Read a range of texts fluently and critically.",
                        "Evaluate the writer's use of language and evidence."
                    ),
                    listOf("How do we judge whether a source is reliable?"),
                    listOf("Learners compare two sources on the same topic and judge reliability."),
                    "Evaluate an online article using the class source checklist."
                )
            }
        ),
        strand(
            "Grammar in Use",
            "Parts of speech, tense, voice and sentence structure used accurately.",
            listOf(CRITICAL, COMMUNICATION),
            when (grade) {
                GRADE_7 -> sub(
                    "Nouns, Pronouns and Determiners",
                    listOf(
                        "Use different types of nouns, pronouns and determiners correctly.",
                        "Ensure agreement between nouns and pronouns in sentences."
                    ),
                    listOf("How do pronouns make writing precise?"),
                    listOf("Learners edit a paragraph to correct pronoun and noun agreement."),
                    "Complete the pronoun agreement exercise on the tablet."
                )
                GRADE_8 -> sub(
                    "Verbs, Tenses and Voice",
                    listOf(
                        "Use tenses consistently in writing.",
                        "Change sentences from active to passive voice."
                    ),
                    listOf("When do we use the passive voice?"),
                    listOf("Learners rewrite sentences in the passive voice."),
                    "Complete the voice transformation quiz in the grammar app."
                )
                else -> sub(
                    "Sentence Structure and Punctuation",
                    listOf(
                        "Use simple, compound and complex sentences correctly.",
                        "Punctuate direct speech and lists correctly."
                    ),
                    listOf("How does punctuation change meaning?"),
                    listOf("Learners punctuate a passage that has lost its punctuation."),
                    "Complete the punctuation repair task on the tablet."
                )
            }
        ),
        strand(
            "Writing",
            "Guided, creative and functional writing for different purposes and audiences.",
            listOf(CREATIVITY, COMMUNICATION),
            when (grade) {
                GRADE_7 -> sub(
                    "Guided Writing",
                    listOf(
                        "Write a well-organised paragraph from a plan.",
                        "Use appropriate linking words in writing."
                    ),
                    listOf("How do we make our writing flow?"),
                    listOf("Learners plan and write a paragraph on a familiar topic."),
                    "Draft the paragraph in the class writing app."
                )
                GRADE_8 -> sub(
                    "Creative Writing",
                    listOf(
                        "Write a creative composition with a clear structure.",
                        "Use figurative language to enrich writing."
                    ),
                    listOf("How does figurative language improve a story?"),
                    listOf("Learners write and share a short story with the class."),
                    "Publish the story in the class digital library."
                )
                else -> sub(
                    "Functional Writing",
                    listOf(
                        "Write formal letters, minutes and reports correctly.",
                        "Use register appropriate to the audience."
                    ),
                    listOf("What makes a formal report effective?"),
                    listOf("Learners write minutes of a class meeting."),
                    "Type the minutes in the class writing app and share them."
                )
            }
        )
    )

    private fun kiswahiliStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Kusikiliza na Kuzungumza",
            "Matamshi, msamiati na mazungumzo ya mada mbalimbali.",
            listOf(COMMUNICATION, DIGITAL),
            when (grade) {
                GRADE_7 -> sub(
                    "Matamshi na Msamiati: Shule na Jamii",
                    listOf(
                        "Tumia matamshi sahihi na msamiati wa shule na jamii.",
                        "Shiriki kwa ufasaha katika majadiliano."
                    ),
                    listOf("Tunatumia lugha vipi kujenga jamii?"),
                    listOf("Wanafunzi wanajadili umuhimu wa elimu katika kikundi."),
                    "Rekodi majadiliano kwenye pakiti ya kidijitali."
                )
                GRADE_8 -> sub(
                    "Matamshi na Msamiati: Masuala ya Kitaifa",
                    listOf(
                        "Jadili masuala ya kitaifa kwa lugha fasaha.",
                        "Heshimu maoni ya wengine katika mjadala."
                    ),
                    listOf("Tunawezaje kujadili masuala nyeti kwa heshima?"),
                    listOf("Wanafunzi wanafanya mjadala kuhusu maendeleo ya jamii."),
                    "Rekodi mjadala na uchambue hoja kuu."
                )
                else -> sub(
                    "Matamshi na Msamiati: Kazi na Teknolojia",
                    listOf(
                        "Tumia msamiati wa kazi na teknolojia kwa usahihi.",
                        "Toa hotuba fupi kuhusu taaluma unayoipendelea."
                    ),
                    listOf("Teknolojia inabadilishaje kazi zetu?"),
                    listOf("Wanafunzi wanahoji mtaalamu kuhusu taaluma yake."),
                    "Rekodi mahojiano na uyaweke kwenye maktaba ya sauti."
                )
            }
        ),
        strand(
            "Kusoma",
            "Ufahamu, uchambuzi wa maandishi na usomaji wa mapana.",
            listOf(CRITICAL, LEARNING),
            when (grade) {
                GRADE_7 -> sub(
                    "Ufahamu wa Kifungu",
                    listOf(
                        "Soma kifungu na ujibu maswali ya ufahamu.",
                        "Tambua maana ya maneno mapya kwa muktadha."
                    ),
                    listOf("Tunapataje maana ya maneno kwa muktadha?"),
                    listOf("Wanafunzi wanasoma kifungu na kujibu maswali ya ufahamu."),
                    "Jibu maswali ya ufahamu kwenye kompyuta kibao."
                )
                GRADE_8 -> sub(
                    "Kusoma kwa Mapana",
                    listOf(
                        "Soma riwaya au tamthilia na uchambue maudhui.",
                        "Andika muhtasari wa maandishi uliyosoma."
                    ),
                    listOf("Maudhui gani yanajitokeza katika maandishi haya?"),
                    listOf("Wanafunzi wanajadili riwaya ya darasa katika vikundi."),
                    "Andika muhtasari kwenye programu ya uandishi."
                )
                else -> sub(
                    "Uchambuzi wa Maandishi",
                    listOf(
                        "Chambua maandishi kwa kuzingatia maudhui na mtindo.",
                        "Tathmini uaminifu wa vyanzo mbalimbali."
                    ),
                    listOf("Tunawezaje kutambua chanzo cha kuaminika?"),
                    listOf("Wanafunzi wanalinganisha vyanzo viwili kuhusu mada moja."),
                    "Tathmini makala ya mtandaoni kwa kutumia orodha ya ukaguzi."
                )
            }
        ),
        strand(
            "Sarufi",
            "Aina za maneno, ngeli, nyakati na uakifishaji.",
            listOf(CRITICAL, COMMUNICATION),
            when (grade) {
                GRADE_7 -> sub(
                    "Nomino, Vitenzi na Vivumishi",
                    listOf(
                        "Tambua na tumia nomino, vitenzi na vivumishi kwa usahihi.",
                        "Panga maneno kwa makundi ya kisarufi."
                    ),
                    listOf("Maneno gani hufanya kazi gani katika sentensi?"),
                    listOf("Wanafunzi wanapanga maneno katika makundi ya kisarufi."),
                    "Panga maneno kwenye mchezo wa sarufi."
                )
                GRADE_8 -> sub(
                    "Ngeli za Nomino na Viarifu",
                    listOf(
                        "Tambua ngeli za nomino katika sentensi.",
                        "Tumia viarifu kwa upatanisho sahihi."
                    ),
                    listOf("Ngeli husaidiaje katika upatanisho wa kisarufi?"),
                    listOf("Wanafunzi wanachambua sentensi kwa kuzingatia ngeli."),
                    "Jibu maswali ya ngeli kwenye programu ya sarufi."
                )
                else -> sub(
                    "Sentensi na Uakifishaji",
                    listOf(
                        "Andika sentensi sahihi kwa kuzingatia uakifishaji.",
                        "Tumia alama za uakifishaji katika maandishi."
                    ),
                    listOf("Uakifishaji hubadilishaje maana ya sentensi?"),
                    listOf("Wanafunzi wanarekebisha kifungu kisicho na uakifishaji."),
                    "Rekebisha kifungu kwenye programu ya sarufi."
                )
            }
        ),
        strand(
            "Kuandika",
            "Insha za masimulizi, maelezo na barua kwa madhumuni mbalimbali.",
            listOf(CREATIVITY, COMMUNICATION),
            when (grade) {
                GRADE_7 -> sub(
                    "Insha ya Masimulizi",
                    listOf(
                        "Andika insha ya masimulizi yenye mtiririko mzuri.",
                        "Tumia mbinu za lugha kuvutia msomaji."
                    ),
                    listOf("Tunaandikaje hadithi inayovutia?"),
                    listOf("Wanafunzi wanaandika kuhusu tukio la kukumbukwa."),
                    "Andika insha kwenye programu ya uandishi."
                )
                GRADE_8 -> sub(
                    "Insha ya Maelezo",
                    listOf(
                        "Andika insha ya maelezo yenye hoja zinazounga mkono.",
                        "Tumia mifano kufafanua hoja."
                    ),
                    listOf("Tunatumia mifano vipi kufafanua hoja?"),
                    listOf("Wanafunzi wanaandika kuhusu umuhimu wa kilimo."),
                    "Chapisha insha kwenye maktaba ya kidijitali."
                )
                else -> sub(
                    "Insha ya Barua Rasmi",
                    listOf(
                        "Andika barua rasmi kwa mpangilio unaofaa.",
                        "Tumia lugha inayofaa kwa msomaji lengwa."
                    ),
                    listOf("Barua rasmi inatofautianaje na barua ya kirafiki?"),
                    listOf("Wanafunzi wanaandika barua ya maombi ya kazi."),
                    "Andika barua kwenye programu na uishiriki."
                )
            }
        )
    )

    private fun mathematicsStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Numbers",
            "Whole numbers, fractions, decimals, percentages, rates and proportion.",
            listOf(CRITICAL, DIGITAL),
            when (grade) {
                GRADE_7 -> sub(
                    "Whole Numbers, Factors and Multiples",
                    listOf(
                        "Find factors, multiples and prime numbers.",
                        "Use the greatest common divisor and least common multiple."
                    ),
                    listOf("How do we use factors and multiples in daily life?"),
                    listOf("Learners find the GCD and LCM of given numbers using prime factorisation."),
                    "Solve the factors and multiples challenge on the tablet."
                )
                GRADE_8 -> sub(
                    "Fractions, Decimals and Percentages",
                    listOf(
                        "Perform operations on fractions and decimals.",
                        "Solve problems involving percentages."
                    ),
                    listOf("How are percentages used in business?"),
                    listOf("Learners calculate profit and loss percentages in a class shop."),
                    "Complete the percentage activity in the maths app."
                )
                else -> sub(
                    "Rates, Ratio and Proportion",
                    listOf(
                        "Express ratios in simplest form.",
                        "Solve problems involving rates and direct proportion."
                    ),
                    listOf("How do we compare two quantities fairly?"),
                    listOf("Learners share items using a given ratio."),
                    "Complete the ratio sharing activity on the tablet."
                )
            }
        ),
        strand(
            "Algebra",
            "Algebraic expressions, equations, inequalities and simultaneous equations.",
            listOf(CRITICAL, LEARNING),
            when (grade) {
                GRADE_7 -> sub(
                    "Algebraic Expressions",
                    listOf(
                        "Simplify algebraic expressions by collecting like terms.",
                        "Substitute values into algebraic expressions."
                    ),
                    listOf("How do we simplify an algebraic expression?"),
                    listOf("Learners use counters to model and simplify expressions."),
                    "Complete the expression simplification quiz on the tablet."
                )
                GRADE_8 -> sub(
                    "Linear Equations and Inequalities",
                    listOf(
                        "Solve linear equations in one unknown.",
                        "Solve and represent simple inequalities on a number line."
                    ),
                    listOf("How do we keep an equation balanced?"),
                    listOf("Learners solve equations using the balance method."),
                    "Solve the equation balance activity in the maths app."
                )
                else -> sub(
                    "Simultaneous Equations",
                    listOf(
                        "Solve simultaneous linear equations by elimination and substitution.",
                        "Apply simultaneous equations to real-life problems."
                    ),
                    listOf("How do we find two unknowns at once?"),
                    listOf("Learners solve real-life problems using simultaneous equations."),
                    "Solve the simultaneous equations challenge on the tablet."
                )
            }
        ),
        strand(
            "Measurement",
            "Length, area, perimeter, volume and capacity.",
            listOf(CRITICAL, SELF_EFFICACY),
            when (grade) {
                GRADE_7 -> sub(
                    "Length, Area and Volume",
                    listOf(
                        "Find the area of rectangles, triangles and circles.",
                        "Find the volume of cubes and cuboids."
                    ),
                    listOf("How do we find the area of a circular field?"),
                    listOf("Learners measure and calculate the area of school plots."),
                    "Record the measurements in the class maths journal."
                )
                GRADE_8 -> sub(
                    "Perimeter and Area of Plane Figures",
                    listOf(
                        "Find the perimeter and area of combined shapes.",
                        "Convert between units of area."
                    ),
                    listOf("How do we find the area of an irregular shape?"),
                    listOf("Learners divide an irregular plot into rectangles to find its area."),
                    "Complete the area of combined shapes activity."
                )
                else -> sub(
                    "Volume and Capacity",
                    listOf(
                        "Find the volume of cylinders and prisms.",
                        "Convert between units of volume and capacity."
                    ),
                    listOf("How much water can a cylindrical tank hold?"),
                    listOf("Learners calculate the capacity of the school water tank."),
                    "Complete the volume and capacity quiz on the tablet."
                )
            }
        ),
        strand(
            "Geometry",
            "Angles, polygons, circles, constructions, similarity and congruence.",
            listOf(CRITICAL, CREATIVITY),
            when (grade) {
                GRADE_7 -> sub(
                    "Angles and Polygons",
                    listOf(
                        "Measure, draw and classify angles.",
                        "Find the sum of interior angles of polygons."
                    ),
                    listOf("How do we find the angles inside a polygon?"),
                    listOf("Learners measure and sum the angles of different polygons."),
                    "Complete the angles of polygons activity on the tablet."
                )
                GRADE_8 -> sub(
                    "Circles and Constructions",
                    listOf(
                        "Identify parts of a circle and find the circumference.",
                        "Construct perpendicular and angle bisectors."
                    ),
                    listOf("How do we construct an accurate angle?"),
                    listOf("Learners construct bisectors using a pair of compasses."),
                    "Watch the construction video and practise the steps."
                )
                else -> sub(
                    "Similarity and Congruence",
                    listOf(
                        "Identify similar and congruent figures.",
                        "Use the properties of similar figures to find missing lengths."
                    ),
                    listOf("When are two shapes similar?"),
                    listOf("Learners identify similar shapes in the school compound."),
                    "Complete the similarity matching activity on the tablet."
                )
            }
        ),
        strand(
            "Data Handling",
            "Collecting, presenting, interpreting data and simple probability.",
            listOf(CRITICAL, DIGITAL),
            when (grade) {
                GRADE_7 -> sub(
                    "Collecting and Presenting Data",
                    listOf(
                        "Collect data and present it in tables and graphs.",
                        "Choose the most suitable graph for a set of data."
                    ),
                    listOf("Which graph best presents our data?"),
                    listOf("Learners collect class data and present it in a bar graph."),
                    "Create the graph in the class data app."
                )
                GRADE_8 -> sub(
                    "Measures of Central Tendency",
                    listOf(
                        "Find the mean, median and mode of a set of data.",
                        "Interpret measures of central tendency."
                    ),
                    listOf("What does the average tell us about data?"),
                    listOf("Learners calculate the mean score of a class test."),
                    "Complete the averages activity in the data app."
                )
                else -> sub(
                    "Probability",
                    listOf(
                        "Describe the probability of simple events.",
                        "Express probability as a fraction."
                    ),
                    listOf("What is the chance of getting a head when tossing a coin?"),
                    listOf("Learners carry out simple experiments with coins and dice."),
                    "Record the experiment results in the probability app."
                )
            }
        )
    )

    private fun integratedScienceStrands(grade: GradeLevel): List<StrandSpec> = buildList {
        add(
            strand(
                "Scientific Investigation",
                "Scientific skills, laboratory safety and measurement in the science laboratory.",
                listOf(CRITICAL, DIGITAL),
                when (grade) {
                    GRADE_7 -> sub(
                        "Laboratory Safety and Apparatus",
                        listOf(
                            "Identify common laboratory apparatus and their uses.",
                            "Observe safety rules in the science laboratory."
                        ),
                        listOf("Why must we follow safety rules in the laboratory?"),
                        listOf("Learners identify apparatus and demonstrate safe handling."),
                        "Label the laboratory apparatus in the science app."
                    )
                    GRADE_8 -> sub(
                        "Scientific Skills and Measurement",
                        listOf(
                            "Use scientific skills such as observing and measuring.",
                            "Measure length, mass and volume accurately."
                        ),
                        listOf("How do scientists make accurate measurements?"),
                        listOf("Learners measure mass and volume using laboratory apparatus."),
                        "Record the measurements in the class science journal."
                    )
                    else -> sub(
                        "Scientific Investigation and Data",
                        listOf(
                            "Plan and carry out a simple scientific investigation.",
                            "Record and interpret experimental data."
                        ),
                        listOf("How do we make a fair test?"),
                        listOf("Learners plan and carry out a simple investigation in groups."),
                        "Plot the investigation data in the class data app."
                    )
                }
            )
        )
        add(
            strand(
                "Mixtures, Elements and Compounds",
                "Properties of matter, mixtures, separation techniques and simple chemistry.",
                listOf(CRITICAL, LEARNING),
                when (grade) {
                    GRADE_7 -> sub(
                        "Mixtures and Separation Techniques",
                        listOf(
                            "Distinguish mixtures from pure substances.",
                            "Separate mixtures using filtering, evaporation and distillation."
                        ),
                        listOf("How can we separate a mixture of salt and water?"),
                        listOf("Learners separate salt from water by evaporation."),
                        "Record the separation steps in the science journal."
                    )
                    GRADE_8 -> sub(
                        "Elements, Compounds and Mixtures",
                        listOf(
                            "Distinguish elements, compounds and mixtures.",
                            "Identify common elements and their symbols."
                        ),
                        listOf("How are elements different from compounds?"),
                        listOf("Learners classify common substances as elements or compounds."),
                        "Complete the elements and compounds sort on the tablet."
                    )
                    else -> sub(
                        "Acids, Bases and Salts",
                        listOf(
                            "Identify acids and bases using simple indicators.",
                            "Describe everyday uses of acids and bases."
                        ),
                        listOf("How can we tell whether a substance is an acid or a base?"),
                        listOf("Learners test household liquids using red cabbage indicator."),
                        "Record the indicator results in the class data app."
                    )
                }
            )
        )
        add(
            strand(
                "Living Things and Their Environment",
                "Human body systems, health, reproduction and the interdependence of living things.",
                listOf(CRITICAL, CITIZENSHIP),
                when (grade) {
                    GRADE_7 -> sub(
                        "Human Body Systems: Digestive and Circulatory",
                        listOf(
                            "Describe the role of the digestive system.",
                            "Explain how the circulatory system works."
                        ),
                        listOf("How do food and oxygen reach the body cells?"),
                        listOf("Learners measure pulse rate and discuss the circulatory system."),
                        "Label the body systems in the science app."
                    )
                    GRADE_8 -> sub(
                        "Reproduction and Health",
                        listOf(
                            "Describe the main parts of the human reproductive system.",
                            "Explain ways of maintaining reproductive health."
                        ),
                        listOf("Why is reproductive health important for young people?"),
                        listOf("Learners discuss reproductive health with a health worker."),
                        "Record the key health messages in the class journal."
                    )
                    else -> sub(
                        "Ecology and the Environment",
                        listOf(
                            "Describe the interdependence of living things in an ecosystem.",
                            "Explain how human activities affect the environment."
                        ),
                        listOf("How do living things depend on each other?"),
                        listOf("Learners study a school ecosystem and record the organisms found."),
                        "Record the ecosystem observations in the science journal."
                    )
                }
            )
        )
        if (grade != GradeLevel.GRADE_7) {
            add(
                strand(
                    "Force and Energy",
                    "Forces, pressure, electricity and magnetism investigated through practical work.",
                    listOf(CRITICAL, SELF_EFFICACY),
                    if (grade == GRADE_8) sub(
                        "Force, Friction and Pressure",
                        listOf(
                            "Investigate the effects of friction.",
                            "Explain pressure in solids, liquids and gases."
                        ),
                        listOf("How does friction affect motion?"),
                        listOf("Learners investigate friction on different surfaces."),
                        "Record the friction investigation results on the tablet."
                    )
                    else sub(
                        "Electricity and Magnetism",
                        listOf(
                            "Construct series and parallel circuits.",
                            "Investigate the magnetic effect of an electric current."
                        ),
                        listOf("How are series and parallel circuits different?"),
                        listOf("Learners build series and parallel circuits and compare brightness."),
                        "Record the circuit observations in the science journal."
                    )
                )
            )
        }
    }

    private fun agricultureStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Conservation of Resources",
            "Soil, water, trees and other natural resources conserved at school and in the community.",
            listOf(CITIZENSHIP, CRITICAL),
            when (grade) {
                GRADE_7 -> sub(
                    "Conserving Soil and Water",
                    listOf(
                        "Explain methods of conserving soil and water.",
                        "Carry out a soil and water conservation activity."
                    ),
                    listOf("How can we stop soil erosion on a school farm?"),
                    listOf("Learners build check dams and mulch beds on the school farm."),
                    "Record the conservation activity in the class project app."
                )
                GRADE_8 -> sub(
                    "Growing Trees and Agroforestry",
                    listOf(
                        "Explain the importance of trees in conserving the environment.",
                        "Plant and care for trees in the school compound."
                    ),
                    listOf("How do trees conserve the environment?"),
                    listOf("Learners plant tree seedlings and care for them."),
                    "Track the growth of the trees in the class project app."
                )
                else -> sub(
                    "Conserving Resources in the Community",
                    listOf(
                        "Identify natural resources in the community that need conservation.",
                        "Plan and carry out a community conservation project."
                    ),
                    listOf("How can the school lead conservation in the community?"),
                    listOf("Learners plan and carry out a community tree planting project."),
                    "Document the project in the class service learning log."
                )
            }
        ),
        strand(
            "Food Production Processes",
            "Crop and animal production practices carried out on the school farm.",
            listOf(CREATIVITY, SELF_EFFICACY),
            when (grade) {
                GRADE_7 -> sub(
                    "Crop Establishment",
                    listOf(
                        "Prepare a planting site for a selected crop.",
                        "Establish a crop using correct spacing and depth."
                    ),
                    listOf("How do we prepare a good planting site?"),
                    listOf("Learners prepare a seed bed and plant a selected crop."),
                    "Record the planting details in the class farm log."
                )
                GRADE_8 -> sub(
                    "Selected Crop Management Practices",
                    listOf(
                        "Carry out gapping, thinning and weeding.",
                        "Explain the importance of crop management practices."
                    ),
                    listOf("How do management practices improve yields?"),
                    listOf("Learners carry out management practices on the school crop."),
                    "Record the practices in the class farm log."
                )
                else -> sub(
                    "Animal Production",
                    listOf(
                        "Describe how to keep a selected farm animal.",
                        "Prepare animal products for use."
                    ),
                    listOf("What does a farm animal need to stay healthy?"),
                    listOf("Learners care for the school poultry or rabbit project."),
                    "Record feeding and growth data in the class project app."
                )
            }
        ),
        strand(
            "Hygiene Practices",
            "Personal and food hygiene in agricultural production and handling.",
            listOf(SELF_EFFICACY, CITIZENSHIP),
            when (grade) {
                GRADE_7 -> sub(
                    "Food Handling and Hygiene",
                    listOf(
                        "Explain hygiene rules when handling food.",
                        "Wash hands and utensils correctly before handling food."
                    ),
                    listOf("Why must food handlers be clean?"),
                    listOf("Learners demonstrate correct handwashing before handling food."),
                    "Create a food hygiene poster in the class app."
                )
                GRADE_8 -> sub(
                    "Hygiene in Food Production",
                    listOf(
                        "Describe hygiene practices in crop and animal production.",
                        "Identify common food safety risks on the farm."
                    ),
                    listOf("How do we keep produce safe on the farm?"),
                    listOf("Learners inspect the school farm for hygiene risks."),
                    "Record the inspection findings in the class journal."
                )
                else -> sub(
                    "Food Safety and Storage",
                    listOf(
                        "Describe safe food storage practices.",
                        "Explain how to prevent food contamination."
                    ),
                    listOf("How should food be stored at home?"),
                    listOf("Learners sort foods according to the best storage method."),
                    "Create a food storage guide in the class app."
                )
            }
        ),
        strand(
            "Production Techniques",
            "Simple production, value addition and entrepreneurship skills.",
            listOf(CREATIVITY, SELF_EFFICACY),
            when (grade) {
                GRADE_7 -> sub(
                    "Simple Production Techniques",
                    listOf(
                        "Use simple tools to make a farm product.",
                        "Observe safety when using farm tools."
                    ),
                    listOf("How do we use farm tools safely?"),
                    listOf("Learners make compost and simple farm structures."),
                    "Record the production steps in the class portfolio."
                )
                GRADE_8 -> sub(
                    "Value Addition",
                    listOf(
                        "Explain how value is added to farm produce.",
                        "Make a simple value-added product."
                    ),
                    listOf("How can we earn more from farm produce?"),
                    listOf("Learners make juice or dried fruit from school produce."),
                    "Record the product and its cost in the class business log."
                )
                else -> sub(
                    "Production and Entrepreneurship",
                    listOf(
                        "Plan a small school production project.",
                        "Calculate the cost and income of the project."
                    ),
                    listOf("How do we know whether a project makes a profit?"),
                    listOf("Learners plan and cost a small production project."),
                    "Record the project budget in the class business app."
                )
            }
        )
    )

    private fun socialStudiesStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Natural and Built Environments",
            "Earth and space, weather, climate and human-made features of the environment.",
            listOf(CRITICAL, CITIZENSHIP),
            when (grade) {
                GRADE_7 -> sub(
                    "Earth and the Solar System",
                    listOf(
                        "Describe the position of the earth in the solar system.",
                        "Explain how rotation and revolution cause day, night and seasons."
                    ),
                    listOf("Why do we have day and night?"),
                    listOf("Learners model the earth's rotation using a globe and torch."),
                    "Explore the solar system in the digital atlas."
                )
                GRADE_8 -> sub(
                    "Weather, Climate and Vegetation",
                    listOf(
                        "Distinguish weather from climate.",
                        "Describe the vegetation types of Eastern Africa."
                    ),
                    listOf("How does climate affect vegetation?"),
                    listOf("Learners interpret a climate map of the region."),
                    "Compare climate data for two towns in the class data app."
                )
                else -> sub(
                    "Natural Resources and Their Use",
                    listOf(
                        "Identify the natural resources of the region.",
                        "Explain how resources should be used sustainably."
                    ),
                    listOf("How can we use our resources without exhausting them?"),
                    listOf("Learners map the natural resources of the region."),
                    "Mark resources on the class digital map."
                )
            }
        ),
        strand(
            "People and Population",
            "Population, settlement, culture and migration in the region.",
            listOf(CITIZENSHIP, COMMUNICATION),
            when (grade) {
                GRADE_7 -> sub(
                    "Population and Settlement in Eastern Africa",
                    listOf(
                        "Describe the distribution of population in Eastern Africa.",
                        "Explain factors influencing settlement."
                    ),
                    listOf("Why are some areas more densely populated?"),
                    listOf("Learners interpret a population distribution map."),
                    "Answer the population map questions on the tablet."
                )
                GRADE_8 -> sub(
                    "Culture and Socialisation",
                    listOf(
                        "Describe cultural practices of communities in the region.",
                        "Explain how socialisation shapes behaviour."
                    ),
                    listOf("How does our culture shape who we are?"),
                    listOf("Learners interview an elder about cultural practices."),
                    "Record the interview in the class cultural archive."
                )
                else -> sub(
                    "Population Dynamics and Migration",
                    listOf(
                        "Explain causes and effects of migration.",
                        "Describe the effects of population growth on resources."
                    ),
                    listOf("What happens when a town grows very fast?"),
                    listOf("Learners discuss the effects of rural-urban migration."),
                    "Record the discussion findings in the class app."
                )
            }
        ),
        strand(
            "Social and Economic Development",
            "Economic activities, industry, trade and regional cooperation.",
            listOf(CRITICAL, SELF_EFFICACY),
            when (grade) {
                GRADE_7 -> sub(
                    "Economic Activities and Development",
                    listOf(
                        "Identify the main economic activities in Eastern Africa.",
                        "Explain how economic activities support development."
                    ),
                    listOf("How do economic activities improve people's lives?"),
                    listOf("Learners classify economic activities in the region."),
                    "Complete the economic activities map on the tablet."
                )
                GRADE_8 -> sub(
                    "Industry, Trade and Transport",
                    listOf(
                        "Describe the main industries and transport systems in the region.",
                        "Explain the role of trade in development."
                    ),
                    listOf("How do goods move from producers to consumers?"),
                    listOf("Learners trace the journey of a product from producer to market."),
                    "Create a digital flow chart of the journey."
                )
                else -> sub(
                    "Regional and International Cooperation",
                    listOf(
                        "Identify regional and international organisations Kenya belongs to.",
                        "Explain the benefits of cooperation between countries."
                    ),
                    listOf("Why do countries work together?"),
                    listOf("Learners debate the benefits of regional cooperation."),
                    "Research Kenya's membership in regional bodies on the tablet."
                )
            }
        )
    )

    private fun preTechnicalStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Foundations of Pre-Technical Studies",
            "Introduction to pre-technical studies, safety and computer concepts.",
            listOf(CRITICAL, DIGITAL),
            when (grade) {
                GRADE_7 -> sub(
                    "Introduction to Pre-Technical Studies",
                    listOf(
                        "Explain the importance of pre-technical studies.",
                        "Identify the careers that build on pre-technical studies."
                    ),
                    listOf("How do pre-technical skills prepare us for work?"),
                    listOf("Learners discuss the careers linked to pre-technical studies."),
                    "Create a digital career map in the class app."
                )
                GRADE_8 -> sub(
                    "Safety in the Immediate Environment",
                    listOf(
                        "Identify hazards in the workshop and immediate environment.",
                        "Apply safety measures when working with tools."
                    ),
                    listOf("How do we keep safe in the workshop?"),
                    listOf("Learners carry out a safety inspection of the workshop."),
                    "Record the safety checklist in the class app."
                )
                else -> sub(
                    "Computer Concepts",
                    listOf(
                        "Explain the main parts of a computer and their functions.",
                        "Practise safe and responsible use of computers."
                    ),
                    listOf("How does a computer process information?"),
                    listOf("Learners identify computer parts and start up a computer safely."),
                    "Complete the computer parts quiz on the tablet."
                )
            }
        ),
        strand(
            "Communication in Pre-Technical Studies",
            "Technical drawing, free-hand sketching and ICT tools used to communicate ideas.",
            listOf(COMMUNICATION, CREATIVITY),
            when (grade) {
                GRADE_7 -> sub(
                    "Introduction to Drawing",
                    listOf(
                        "Explain the importance of drawing as a means of communication.",
                        "Draw the types of lines and symbols used in technical drawing."
                    ),
                    listOf("How are drawings used in technical communication?"),
                    listOf("Learners draw thick, thin, dashed and chain lines."),
                    "Complete the line types exercise in the drawing app."
                )
                GRADE_8 -> sub(
                    "Free-hand Sketching",
                    listOf(
                        "Sketch simple objects free-hand to communicate ideas.",
                        "Apply proportion and neatness in sketches."
                    ),
                    listOf("How do we sketch an object in proportion?"),
                    listOf("Learners sketch common workshop items free-hand."),
                    "Photograph the sketches for the class portfolio."
                )
                else -> sub(
                    "ICT Tools in Communication",
                    listOf(
                        "Use ICT tools to present technical ideas.",
                        "Apply design software to make a simple drawing."
                    ),
                    listOf("How can ICT tools improve technical communication?"),
                    listOf("Learners use design software to draw a simple object."),
                    "Export the drawing and add it to the class portfolio."
                )
            }
        ),
        strand(
            "Materials for Production",
            "Metallic and non-metallic materials, their properties and uses.",
            listOf(CRITICAL, SELF_EFFICACY),
            when (grade) {
                GRADE_7 -> sub(
                    "Introduction to Materials",
                    listOf(
                        "Classify materials used in production.",
                        "Describe the properties of common materials."
                    ),
                    listOf("Which materials are best for making a stool?"),
                    listOf("Learners collect and classify materials used in the locality."),
                    "Sort materials by properties in the materials app."
                )
                GRADE_8 -> sub(
                    "Metallic Materials",
                    listOf(
                        "Identify common metallic materials and their uses.",
                        "Describe the properties of metals."
                    ),
                    listOf("Why is metal used for cooking pots?"),
                    listOf("Learners investigate the properties of different metals."),
                    "Record the investigation findings in the class journal."
                )
                else -> sub(
                    "Non-Metallic Materials",
                    listOf(
                        "Identify common non-metallic materials and their uses.",
                        "Describe how non-metallic materials are used in production."
                    ),
                    listOf("Which non-metallic materials are used in our homes?"),
                    listOf("Learners make an item using locally available non-metallic materials."),
                    "Photograph the item for the class portfolio."
                )
            }
        ),
        strand(
            "Tools and Production",
            "Measuring, marking out and computer hardware used in production.",
            listOf(CRITICAL, DIGITAL),
            when (grade) {
                GRADE_7 -> sub(
                    "Measuring and Marking Out Tools",
                    listOf(
                        "Identify measuring and marking out tools.",
                        "Use measuring and marking out tools accurately."
                    ),
                    listOf("How do we mark out a piece of wood accurately?"),
                    listOf("Learners measure and mark out a piece of wood."),
                    "Record the measurements in the class project log."
                )
                GRADE_8 -> sub(
                    "Computer Hardware",
                    listOf(
                        "Identify computer hardware components.",
                        "Care for and maintain computer hardware."
                    ),
                    listOf("How do we take care of computer hardware?"),
                    listOf("Learners identify and clean computer components safely."),
                    "Complete the computer hardware quiz on the tablet."
                )
                else -> sub(
                    "Tools, Machines and Maintenance",
                    listOf(
                        "Identify common machines and their uses.",
                        "Carry out simple maintenance on tools and machines."
                    ),
                    listOf("How do we keep tools in good condition?"),
                    listOf("Learners carry out simple tool maintenance."),
                    "Create a maintenance schedule in the class app."
                )
            }
        ),
        strand(
            "Entrepreneurship",
            "Entrepreneurial skills, production units and financial goals.",
            listOf(CREATIVITY, SELF_EFFICACY),
            when (grade) {
                GRADE_7 -> sub(
                    "Introduction to Entrepreneurship",
                    listOf(
                        "Explain who an entrepreneur is.",
                        "Identify entrepreneurial opportunities in the school."
                    ),
                    listOf("What makes a good entrepreneur?"),
                    listOf("Learners identify products they can make and sell at school."),
                    "Create a simple business idea in the class app."
                )
                GRADE_8 -> sub(
                    "Production Unit",
                    listOf(
                        "Set up a small production unit.",
                        "Keep simple records of production and sales."
                    ),
                    listOf("How do we keep records of what we produce and sell?"),
                    listOf("Learners run a small school production unit."),
                    "Record production and sales in the class business log."
                )
                else -> sub(
                    "Financial Goals",
                    listOf(
                        "Set simple financial goals for a project.",
                        "Prepare a simple budget for a production project."
                    ),
                    listOf("Why should we plan how to spend money?"),
                    listOf("Learners prepare a budget for a school project."),
                    "Create the budget in the class business app."
                )
            }
        )
    )

    private fun businessStudiesStrands(): List<StrandSpec> = listOf(
        strand(
            "Introduction to Business Studies",
            "The meaning, scope and importance of business studies in daily life.",
            listOf(CRITICAL, CITIZENSHIP),
            sub(
                "Business Studies and Daily Life",
                listOf(
                    "Explain the meaning and importance of business studies.",
                    "Identify business activities in the local community."
                ),
                listOf("How does business affect our daily lives?"),
                listOf("Learners list business activities carried out in their community."),
                "Map the businesses in the community in the class app."
            )
        ),
        strand(
            "Money Management",
            "Saving, budgeting and responsible use of money.",
            listOf(SELF_EFFICACY, CRITICAL),
            sub(
                "Saving and Budgeting",
                listOf(
                    "Explain the importance of saving money.",
                    "Prepare a simple personal budget."
                ),
                listOf("Why should young people learn to save?"),
                listOf("Learners prepare a weekly budget for their pocket money."),
                "Create the budget in the class money app."
            )
        ),
        strand(
            "Entrepreneurship and Business Opportunities",
            "Entrepreneurial skills and opportunities in the local environment.",
            listOf(CREATIVITY, SELF_EFFICACY),
            sub(
                "Business Opportunities in the Community",
                listOf(
                    "Identify business opportunities in the community.",
                    "Describe the qualities of a successful entrepreneur."
                ),
                listOf("What business could a young person start in our community?"),
                listOf("Learners carry out a simple market survey in the school."),
                "Present the survey findings in the class app."
            )
        )
    )

    private fun healthEducationStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Health Promotion",
            "Personal hygiene, disease prevention and community health.",
            listOf(SELF_EFFICACY, CITIZENSHIP),
            when (grade) {
                GRADE_7 -> sub(
                    "Personal and Environmental Hygiene",
                    listOf(
                        "Practise personal hygiene for good health.",
                        "Keep the school environment clean and safe."
                    ),
                    listOf("How does hygiene prevent disease?"),
                    listOf("Learners carry out a school hygiene inspection."),
                    "Record the inspection in the class health log."
                )
                GRADE_8 -> sub(
                    "Communicable and Non-Communicable Diseases",
                    listOf(
                        "Explain how communicable diseases spread.",
                        "Describe ways of preventing non-communicable diseases."
                    ),
                    listOf("How can we prevent the spread of diseases at school?"),
                    listOf("Learners discuss prevention measures with a health worker."),
                    "Create a disease prevention poster in the class app."
                )
                else -> sub(
                    "Mental Health and Wellbeing",
                    listOf(
                        "Describe ways of maintaining good mental health.",
                        "Identify where to seek help for mental health concerns."
                    ),
                    listOf("How do we take care of our mental health?"),
                    listOf("Learners discuss coping strategies in small groups."),
                    "Add wellbeing tips to the class health board."
                )
            }
        ),
        strand(
            "Human Body Systems",
            "Body systems, growth, reproduction and adolescent health.",
            listOf(CRITICAL, SELF_EFFICACY),
            when (grade) {
                GRADE_7 -> sub(
                    "Human Body Systems",
                    listOf(
                        "Describe the main body systems and their functions.",
                        "Explain how to keep body systems healthy."
                    ),
                    listOf("How do body systems work together?"),
                    listOf("Learners label the main body systems on a chart."),
                    "Label body systems in the health app."
                )
                GRADE_8 -> sub(
                    "Reproductive Health",
                    listOf(
                        "Describe changes that occur during adolescence.",
                        "Explain ways of maintaining reproductive health."
                    ),
                    listOf("How do we maintain good reproductive health?"),
                    listOf("Learners discuss adolescent changes with a health worker."),
                    "Record the key health messages in the class journal."
                )
                else -> sub(
                    "First Aid and Safety",
                    listOf(
                        "Administer simple first aid for cuts and burns.",
                        "Describe how to respond to an emergency."
                    ),
                    listOf("What should we do when someone is injured?"),
                    listOf("Learners practise simple first aid on a mannequin."),
                    "Create a first aid guide in the class app."
                )
            }
        ),
        strand(
            "Nutrition and Physical Activity",
            "Balanced diet, food safety and physical fitness.",
            listOf(SELF_EFFICACY, CRITICAL),
            when (grade) {
                GRADE_7 -> sub(
                    "Nutrition and Physical Activity",
                    listOf(
                        "Plan a balanced diet for an adolescent.",
                        "Explain the benefits of regular physical activity."
                    ),
                    listOf("Why should adolescents eat a balanced diet?"),
                    listOf("Learners plan a balanced weekly menu for the school."),
                    "Build a balanced menu in the nutrition app."
                )
                GRADE_8 -> sub(
                    "Food Safety and Lifestyle",
                    listOf(
                        "Identify food safety risks at home and school.",
                        "Describe lifestyle choices that promote health."
                    ),
                    listOf("How do lifestyle choices affect our health?"),
                    listOf("Learners analyse common lifestyle habits and their effects."),
                    "Record the analysis in the class health journal."
                )
                else -> sub(
                    "Community Health Services",
                    listOf(
                        "Identify health services available in the community.",
                        "Explain the role of health workers in the community."
                    ),
                    listOf("Which health services are available in our area?"),
                    listOf("Learners visit or interview staff at a local health facility."),
                    "Map the health services in the class app."
                )
            }
        )
    )

    private fun lifeSkillsStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Personal Management",
            "Self-awareness, emotional management and personal goal setting.",
            listOf(SELF_EFFICACY, LEARNING),
            when (grade) {
                GRADE_7 -> sub(
                    "Self-awareness and Self-esteem",
                    listOf(
                        "Describe own strengths and weaknesses.",
                        "Explain how self-esteem affects behaviour."
                    ),
                    listOf("How does knowing myself help me grow?"),
                    listOf("Learners create a personal profile of strengths and interests."),
                    "Create a digital personal profile in the class app."
                )
                GRADE_8 -> sub(
                    "Emotional Regulation and Stress Management",
                    listOf(
                        "Identify emotions and their effects on behaviour.",
                        "Apply strategies for managing stress."
                    ),
                    listOf("How can we manage stress at school?"),
                    listOf("Learners practise relaxation and time management strategies."),
                    "Keep a weekly stress management log in the class app."
                )
                else -> sub(
                    "Career Exploration and Planning",
                    listOf(
                        "Identify careers that match own interests and abilities.",
                        "Prepare a simple personal career plan."
                    ),
                    listOf("Which careers match my interests?"),
                    listOf("Learners research a career of interest and present it."),
                    "Create a career plan in the class app."
                )
            }
        ),
        strand(
            "Interpersonal Relationships",
            "Communication, friendship and conflict resolution.",
            listOf(COMMUNICATION, CITIZENSHIP),
            when (grade) {
                GRADE_7 -> sub(
                    "Communication and Friendship",
                    listOf(
                        "Use effective communication skills in relationships.",
                        "Describe qualities of healthy friendships."
                    ),
                    listOf("What makes a healthy friendship?"),
                    listOf("Learners role-play effective communication in friendship."),
                    "Record the role-play and review it as a class."
                )
                GRADE_8 -> sub(
                    "Conflict Resolution and Negotiation",
                    listOf(
                        "Identify causes of conflict among young people.",
                        "Apply negotiation skills to resolve conflict."
                    ),
                    listOf("How can we resolve disagreements peacefully?"),
                    listOf("Learners practise negotiation in a simulated conflict."),
                    "Record the resolution steps in the class journal."
                )
                else -> sub(
                    "Empathy and Responsible Relationships",
                    listOf(
                        "Demonstrate empathy in relationships.",
                        "Explain responsible behaviour in relationships."
                    ),
                    listOf("How do we show empathy to others?"),
                    listOf("Learners discuss a case study on responsible relationships."),
                    "Write a reflection in the class journal."
                )
            }
        ),
        strand(
            "Decision Making and Citizenship",
            "Assertiveness, peer pressure, ethical decisions and active citizenship.",
            listOf(CITIZENSHIP, CRITICAL),
            when (grade) {
                GRADE_7 -> sub(
                    "Decision Making and Goal Setting",
                    listOf(
                        "Use a decision-making model to make choices.",
                        "Set realistic personal goals."
                    ),
                    listOf("How do we make good decisions?"),
                    listOf("Learners apply a decision-making model to real situations."),
                    "Record personal goals in the class planner app."
                )
                GRADE_8 -> sub(
                    "Assertiveness and Peer Pressure",
                    listOf(
                        "Explain how peer pressure influences behaviour.",
                        "Demonstrate assertive responses to negative peer pressure."
                    ),
                    listOf("How can we say no to negative peer pressure?"),
                    listOf("Learners role-play assertive responses to peer pressure."),
                    "Record the role-play and discuss it as a class."
                )
                else -> sub(
                    "Ethical Decision Making and Citizenship",
                    listOf(
                        "Explain the importance of integrity in decision making.",
                        "Describe ways of participating in community life."
                    ),
                    listOf("How can young people serve their community?"),
                    listOf("Learners plan a community service activity."),
                    "Add the service activity to the class service learning log."
                )
            }
        )
    )

    private fun creativeArtsSportsStrands(): List<StrandSpec> = listOf(
        strand(
            "Creating and Performing",
            "Music, dance, drama and art created and performed using local resources.",
            listOf(CREATIVITY, COMMUNICATION),
            sub(
                "Music, Dance and Drama",
                listOf(
                    "Perform a Kenyan song, dance or drama piece.",
                    "Apply the elements of music and drama in performance."
                ),
                listOf("What makes a performance memorable?"),
                listOf("Learners rehearse and perform a Kenyan dance in groups."),
                "Record the performance for the class portfolio."
            )
        ),
        strand(
            "Sports and Games",
            "Athletics, ball games, gymnastics and physical fitness.",
            listOf(SELF_EFFICACY, CITIZENSHIP),
            sub(
                "Athletics and Team Games",
                listOf(
                    "Demonstrate skills in a selected athletic event.",
                    "Apply the rules of a team game fairly."
                ),
                listOf("How do rules make a game fair?"),
                listOf("Learners take part in a class athletics and ball games session."),
                "Record the results of the games in the sports app."
            )
        ),
        strand(
            "Appreciating and Displaying",
            "Appreciating, displaying and critiquing creative and sports performances.",
            listOf(CRITICAL, CITIZENSHIP),
            sub(
                "Appreciating Creative and Sports Performance",
                listOf(
                    "Give constructive feedback on a performance.",
                    "Explain the value of creative arts and sports in society."
                ),
                listOf("How do we give useful feedback?"),
                listOf("Learners hold a gallery walk and give feedback on performances."),
                "Add written feedback to the class gallery app."
            )
        )
    )

    private fun religiousEducationStrands(): List<StrandSpec> = listOf(
        strand(
            "Creation",
            "Creation, human dignity and stewardship of the environment.",
            listOf(CITIZENSHIP, SELF_EFFICACY),
            sub(
                "Creation and Stewardship",
                listOf(
                    "Explain the religious teaching on creation.",
                    "Describe the responsibility of human beings towards creation."
                ),
                listOf("What does our faith teach about caring for creation?"),
                listOf("Learners discuss ways of caring for creation in the community."),
                "Create a poster on stewardship in the class app."
            )
        ),
        strand(
            "The Bible",
            "Scripture, the life of Jesus and the teachings of the early church.",
            listOf(LEARNING, COMMUNICATION),
            sub(
                "Scripture and Its Teachings",
                listOf(
                    "Locate and read selected passages from the Bible.",
                    "Explain the teachings of the passages read."
                ),
                listOf("What do the passages teach about living with others?"),
                listOf("Learners read a passage in groups and explain its teaching."),
                "Record the group explanation in the class portfolio."
            )
        ),
        strand(
            "Religious Values",
            "Integrity, service, justice and peace in personal and community life.",
            listOf(CITIZENSHIP, SELF_EFFICACY),
            sub(
                "Values for Living",
                listOf(
                    "Explain the values taught by the faith.",
                    "Demonstrate these values at school and in the community."
                ),
                listOf("How do values shape our behaviour?"),
                listOf("Learners plan and carry out a service activity."),
                "Add the service activity to the class service learning log."
            )
        )
    )
}
