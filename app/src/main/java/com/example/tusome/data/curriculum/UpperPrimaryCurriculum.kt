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
import com.example.tusome.data.model.GradeLevel.GRADE_4
import com.example.tusome.data.model.GradeLevel.GRADE_5

/**
 * Grades 4-6 learning areas of the rationalised 2024 upper primary design:
 * English, Kiswahili, Mathematics, Science and Technology, Agriculture (formerly Agriculture and
 * Nutrition), Social Studies, Religious Education and Creative Arts.
 */
internal object UpperPrimaryCurriculum {

    val areas: List<LearningAreaSpec> = listOf(
        LearningAreaSpec(
            id = "english",
            title = "English Language",
            kiswahiliTitle = "Lugha ya Kiingereza",
            codePrefix = "ENG",
            iconResId = R.drawable.ic_book,
            bgColorHex = "#E1F5FE",
            iconColorHex = "#0288D1",
            strandsFor = { grade -> englishStrands(grade) }
        ),
        LearningAreaSpec(
            id = "kiswahili",
            title = "Kiswahili Language",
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
            id = "science_technology",
            title = "Science and Technology",
            kiswahiliTitle = "Sayansi na Teknolojia",
            codePrefix = "SCT",
            iconResId = R.drawable.ic_psychology,
            bgColorHex = "#FFF3E0",
            iconColorHex = "#EF6C00",
            strandsFor = { grade -> scienceStrands(grade) }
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
            id = "religious_education",
            title = "Religious Education",
            kiswahiliTitle = "Elimu ya Dini",
            codePrefix = "CRE",
            iconResId = R.drawable.ic_check_circle,
            bgColorHex = "#EDE7F6",
            iconColorHex = "#4527A0",
            strandsFor = { grade -> religiousEducationStrands(grade) }
        ),
        LearningAreaSpec(
            id = "creative_arts",
            title = "Creative Arts",
            kiswahiliTitle = "Sanaa za Ubunifu",
            codePrefix = "CRA",
            iconResId = R.drawable.ic_star,
            bgColorHex = "#F3E5F5",
            iconColorHex = "#7B1FA2",
            strandsFor = { grade -> creativeArtsStrands(grade) }
        )
    )

    private fun englishStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Listening and Speaking",
            "Pronunciation, vocabulary and oral interaction for the contexts of the grade.",
            listOf(COMMUNICATION, DIGITAL),
            when (grade) {
                GRADE_4 -> sub(
                    "Pronunciation and Vocabulary: School and Home Contexts",
                    listOf(
                        "Pronounce words with the target sounds accurately in speech.",
                        "Use new vocabulary about school and home in conversation."
                    ),
                    listOf("How does correct pronunciation help us communicate?"),
                    listOf("Learners hold a class discussion on life at home and at school."),
                    "Record a short oral presentation in the class portfolio app."
                )
                GRADE_5 -> sub(
                    "Pronunciation and Vocabulary: County and Environment",
                    listOf(
                        "Use vocabulary about the county and the environment accurately.",
                        "Speak confidently during group discussions and presentations."
                    ),
                    listOf("How does our environment shape the words we use?"),
                    listOf("Learners interview a resource person about environmental conservation."),
                    "Record the interview and add it to the class listening bank."
                )
                else -> sub(
                    "Pronunciation and Vocabulary: National and Global Issues",
                    listOf(
                        "Use vocabulary about national and global issues accurately.",
                        "Present a short argument and respond to questions politely."
                    ),
                    listOf("How can we express our opinions respectfully?"),
                    listOf("Learners hold a class debate on caring for the environment."),
                    "Record the debate and review it with the class."
                )
            }
        ),
        strand(
            "Reading",
            "Intensive and extensive reading of print and digital texts for comprehension and enjoyment.",
            listOf(CRITICAL, LEARNING),
            when (grade) {
                GRADE_4 -> sub(
                    "Intensive Reading",
                    listOf(
                        "Read a passage and answer literal and inferential questions.",
                        "Identify the main idea and supporting details in a text."
                    ),
                    listOf("How do we find the main idea of a passage?"),
                    listOf("Learners read a passage in pairs and identify the main idea."),
                    "Complete the comprehension quiz on the tablet."
                )
                GRADE_5 -> sub(
                    "Extensive Reading",
                    listOf(
                        "Read a story book of choice and summarise the plot.",
                        "Keep a reading log of the books read."
                    ),
                    listOf("Why should we read widely?"),
                    listOf("Learners choose library books and keep a weekly reading log."),
                    "Update the reading log in the class reading app."
                )
                else -> sub(
                    "Reading Fluency and Comprehension",
                    listOf(
                        "Read grade-level texts fluently with appropriate expression.",
                        "Compare information from two texts on the same topic."
                    ),
                    listOf("How do we compare information from different texts?"),
                    listOf("Learners compare a print article with a digital article on the same topic."),
                    "Compare two online articles and record the differences."
                )
            }
        ),
        strand(
            "Grammar in Use",
            "Parts of speech, tenses and sentence construction used correctly in speech and writing.",
            listOf(CRITICAL, COMMUNICATION),
            when (grade) {
                GRADE_4 -> sub(
                    "Nouns, Pronouns and Determiners",
                    listOf(
                        "Identify and use different types of nouns correctly.",
                        "Use pronouns and determiners to make sentences clear."
                    ),
                    listOf("How do pronouns make our writing clearer?"),
                    listOf("Learners replace repeated nouns with pronouns in a short paragraph."),
                    "Complete the pronoun repair exercise on the tablet."
                )
                GRADE_5 -> sub(
                    "Verbs and Tenses",
                    listOf(
                        "Use the simple present, past and future tenses correctly.",
                        "Form sentences using regular and irregular verbs."
                    ),
                    listOf("How do tenses tell us when an action happened?"),
                    listOf("Learners write sentences about their weekend using the past tense."),
                    "Complete the tense matching game in the grammar app."
                )
                else -> sub(
                    "Adjectives, Adverbs and Prepositions",
                    listOf(
                        "Use adjectives and adverbs to make writing more precise.",
                        "Use prepositions correctly to show relationships."
                    ),
                    listOf("How do adverbs change the meaning of a sentence?"),
                    listOf("Learners describe a picture using adjectives, adverbs and prepositions."),
                    "Complete the parts of speech challenge in the grammar app."
                )
            }
        ),
        strand(
            "Writing",
            "Guided, creative and functional writing for a range of purposes and audiences.",
            listOf(CREATIVITY, COMMUNICATION),
            when (grade) {
                GRADE_4 -> sub(
                    "Guided Writing",
                    listOf(
                        "Write a short guided paragraph using a plan.",
                        "Use correct punctuation and spelling in writing."
                    ),
                    listOf("How do we plan before writing?"),
                    listOf("Learners plan and write a paragraph about their school."),
                    "Type the paragraph in the class writing app and run the spell check."
                )
                GRADE_5 -> sub(
                    "Creative Writing",
                    listOf(
                        "Write a creative story with a clear beginning, middle and end.",
                        "Use descriptive language in own writing."
                    ),
                    listOf("What makes a story interesting to read?"),
                    listOf("Learners write and share a short story with the class."),
                    "Publish the story in the class digital library."
                )
                else -> sub(
                    "Functional Writing",
                    listOf(
                        "Write a formal letter, notice and invitation correctly.",
                        "Use appropriate layout and language for the audience."
                    ),
                    listOf("How is a formal letter different from a friendly letter?"),
                    listOf("Learners write a letter inviting parents to a school event."),
                    "Draft the invitation in the class writing app and share it."
                )
            }
        )
    )

    private fun kiswahiliStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Kusikiliza na Kuzungumza",
            "Matamshi, msamiati na mazungumzo kuhusu mada za gredi hii.",
            listOf(COMMUNICATION, DIGITAL),
            when (grade) {
                GRADE_4 -> sub(
                    "Matamshi na Msamiati: Shule na Nyumbani",
                    listOf(
                        "Tumia matamshi sahihi na msamiati wa shule na nyumbani.",
                        "Shiriki kwa ufasaha katika mazungumzo ya kikundi."
                    ),
                    listOf("Tunatumia maneno gani kueleza maisha ya shule?"),
                    listOf("Wanafunzi wanajadili umuhimu wa elimu katika kikundi."),
                    "Rekodi mazungumzo ya kikundi kwenye pakiti ya kidijitali."
                )
                GRADE_5 -> sub(
                    "Matamshi na Msamiati: Mazingira na Jamii",
                    listOf(
                        "Tumia msamiati kuhusu mazingira na jamii kwa usahihi.",
                        "Sikiliza hotuba fupi na ueleze hoja kuu."
                    ),
                    listOf("Tunatunza mazingira yetu vipi?"),
                    listOf("Wanafunzi wanahoji mwanajamii kuhusu utunzaji wa mazingira."),
                    "Rekodi mahojiano na uyaongeze kwenye maktaba ya sauti ya darasa."
                )
                else -> sub(
                    "Matamshi na Msamiati: Masuala ya Kitaifa",
                    listOf(
                        "Jadili masuala ya kitaifa kwa kutumia msamiati unaofaa.",
                        "Toa maoni na uheshimu maoni ya wengine katika mjadala."
                    ),
                    listOf("Tunawezaje kujadili kwa heshima?"),
                    listOf("Wanafunzi wanafanya mjadala kuhusu umoja wa kitaifa."),
                    "Rekodi mjadala na uchambue hoja zilizotolewa."
                )
            }
        ),
        strand(
            "Kusoma",
            "Ufahamu, kusoma kwa mapana na uchambuzi wa maandishi mbalimbali.",
            listOf(CRITICAL, LEARNING),
            when (grade) {
                GRADE_4 -> sub(
                    "Ufahamu wa Kifungu",
                    listOf(
                        "Soma kifungu na ujibu maswali ya ufahamu.",
                        "Tambua wazo kuu na maelezo yanayoiunga mkono."
                    ),
                    listOf("Tunapataje wazo kuu la kifungu?"),
                    listOf("Wanafunzi wanasoma kifungu kwa jozi na kutambua wazo kuu."),
                    "Jibu maswali ya ufahamu kwenye kompyuta kibao."
                )
                GRADE_5 -> sub(
                    "Kusoma kwa Mapana",
                    listOf(
                        "Soma vitabu vya hadithi na ufupishe kisa.",
                        "Weka kumbukumbu ya vitabu ulivyosoma."
                    ),
                    listOf("Kwa nini tusome vitabu vingi?"),
                    listOf("Wanafunzi wanachagua vitabu maktabani na kuandika muhtasari."),
                    "Sasisha kumbukumbu ya usomaji kwenye programu ya darasa."
                )
                else -> sub(
                    "Ufahamu na Ufupisho",
                    listOf(
                        "Soma maandishi marefu na ufupishe kwa ufasaha.",
                        "Linganisha maandishi mawili kuhusu mada moja."
                    ),
                    listOf("Tunafupishaje maandishi bila kupoteza maana?"),
                    listOf("Wanafunzi wanafupisha habari ya gazeti kwa sentensi tano."),
                    "Linganisha makala mbili za mtandaoni na uandike tofauti zake."
                )
            }
        ),
        strand(
            "Sarufi",
            "Aina za maneno, ngeli na utumizi sahihi wa sarufi katika mazungumzo na maandishi.",
            listOf(CRITICAL, COMMUNICATION),
            when (grade) {
                GRADE_4 -> sub(
                    "Nomino na Vitenzi",
                    listOf(
                        "Tambua nomino na vitenzi katika sentensi.",
                        "Tumia nomino na vitenzi kwa usahihi katika sentensi."
                    ),
                    listOf("Maneno gani yanataja na yapi yanaonyesha tendo?"),
                    listOf("Wanafunzi wanapanga maneno katika makundi ya nomino na vitenzi."),
                    "Panga maneno kwenye mchezo wa sarufi."
                )
                GRADE_5 -> sub(
                    "Vivumishi na Vielezi",
                    listOf(
                        "Tumia vivumishi na vielezi kufafanua sentensi.",
                        "Tambua ngeli za nomino katika sentensi."
                    ),
                    listOf("Vivumishi hubadilishaje maana ya sentensi?"),
                    listOf("Wanafunzi wanaeleza picha kwa kutumia vivumishi na vielezi."),
                    "Jibu maswali ya vivumishi kwenye programu ya sarufi."
                )
                else -> sub(
                    "Vitenzi na Nyakati",
                    listOf(
                        "Tumia nyakati za wakati uliopita, uliopo na ujao kwa usahihi.",
                        "Andika sentensi sahihi kwa kuzingatia upatanisho wa kisarufi."
                    ),
                    listOf("Nyakati zinatusaidiaje kueleza matukio?"),
                    listOf("Wanafunzi wanaandika kuhusu likizo yao kwa wakati uliopita."),
                    "Kamilisha mchezo wa nyakati kwenye kompyuta kibao."
                )
            }
        ),
        strand(
            "Kuandika",
            "Insha za masimulizi, maelezo na barua kwa madhumuni mbalimbali.",
            listOf(CREATIVITY, COMMUNICATION),
            when (grade) {
                GRADE_4 -> sub(
                    "Insha ya Masimulizi",
                    listOf(
                        "Andika insha fupi ya masimulizi yenye mpangilio mzuri.",
                        "Tumia uakifishaji sahihi katika insha."
                    ),
                    listOf("Tunaandikaje hadithi yenye mwanzo, kati na mwisho?"),
                    listOf("Wanafunzi wanaandika kuhusu tukio la shuleni."),
                    "Andika insha kwenye programu ya uandishi na ukague kazi yako."
                )
                GRADE_5 -> sub(
                    "Insha ya Maelezo",
                    listOf(
                        "Andika insha ya maelezo kuhusu mtu au mahali.",
                        "Tumia mifano na maelezo yanayounga mkono hoja."
                    ),
                    listOf("Tunaelezaje mahali kwa uwazi?"),
                    listOf("Wanafunzi wanaandika kuhusu soko la karibu na shule."),
                    "Chapisha insha kwenye maktaba ya kidijitali ya darasa."
                )
                else -> sub(
                    "Insha ya Barua",
                    listOf(
                        "Andika barua rasmi kwa mpangilio unaofaa.",
                        "Tumia lugha inayofaa kwa msomaji lengwa."
                    ),
                    listOf("Barua rasmi inatofautianaje na barua ya kirafiki?"),
                    listOf("Wanafunzi wanaandika barua ya kumwalika mzazi kwenye siku ya wazazi."),
                    "Andika barua kwenye programu na uishiriki na mwalimu."
                )
            }
        )
    )

    private fun mathematicsStrands(grade: GradeLevel): List<StrandSpec> = buildList {
        add(
            strand(
                "Numbers",
                "Whole numbers, fractions, decimals, percentages and integers for the grade.",
                listOf(CRITICAL, DIGITAL),
                when (grade) {
                    GRADE_4 -> sub(
                        "Whole Numbers up to 100,000",
                        listOf(
                            "Read, write and order whole numbers up to 100,000.",
                            "Identify the place value of digits up to hundred thousands."
                        ),
                        listOf("How does place value help us read and write large numbers?"),
                        listOf("Learners use place value charts to read and write numbers up to 100,000."),
                        "Build numbers up to 100,000 in the place value app."
                    )
                    GRADE_5 -> sub(
                        "Whole Numbers up to 1,000,000",
                        listOf(
                            "Read, write and order whole numbers up to 1,000,000.",
                            "Round off whole numbers to the nearest ten, hundred and thousand."
                        ),
                        listOf("When do we round off numbers in daily life?"),
                        listOf("Learners round off prices and distances recorded in the school."),
                        "Complete the rounding challenge on the tablet."
                    )
                    else -> sub(
                        "Fractions, Decimals and Percentages",
                        listOf(
                            "Convert fractions to decimals and percentages.",
                            "Solve problems involving percentages in real life."
                        ),
                        listOf("How are percentages used in shopping?"),
                        listOf("Learners calculate discounts during a class shopping activity."),
                        "Complete the percentage discount activity in the maths app."
                    )
                },
                when (grade) {
                    GRADE_4 -> sub(
                        "Fractions",
                        listOf(
                            "Identify equivalent fractions.",
                            "Add and subtract fractions with the same denominator."
                        ),
                        listOf("How do we share a whole equally?"),
                        listOf("Learners fold paper strips to show equivalent fractions."),
                        "Match equivalent fractions in the fractions app."
                    )
                    GRADE_5 -> sub(
                        "Decimals and Percentages",
                        listOf(
                            "Read and write decimals up to two decimal places.",
                            "Convert fractions to decimals."
                        ),
                        listOf("Where do we meet decimals in daily life?"),
                        listOf("Learners measure and record masses using decimals."),
                        "Complete the decimal matching game on the tablet."
                    )
                    else -> sub(
                        "Integers",
                        listOf(
                            "Represent integers on a number line.",
                            "Add and subtract integers in real-life contexts."
                        ),
                        listOf("How do we show temperatures below zero?"),
                        listOf("Learners use a number line to add and subtract integers."),
                        "Complete the integer number-line activity on the tablet."
                    )
                }
            )
        )
        add(
            strand(
                "Measurement",
                "Length, mass, capacity, time, money, perimeter, area and volume.",
                listOf(CRITICAL, SELF_EFFICACY),
                when (grade) {
                    GRADE_4 -> sub(
                        "Length, Perimeter and Area",
                        listOf(
                            "Measure length in metres and centimetres accurately.",
                            "Find the perimeter and area of rectangles."
                        ),
                        listOf("How do we find the area of our classroom floor?"),
                        listOf("Learners measure the classroom and calculate its area."),
                        "Record measurements in the class maths journal app."
                    )
                    GRADE_5 -> sub(
                        "Mass, Capacity and Volume",
                        listOf(
                            "Measure mass in kilograms and grams.",
                            "Measure capacity in litres and millilitres."
                        ),
                        listOf("How do traders measure goods accurately?"),
                        listOf("Learners weigh and measure items in a class shop activity."),
                        "Record the measurements in the class data app."
                    )
                    else -> sub(
                        "Area and Volume",
                        listOf(
                            "Find the area of squares, rectangles and triangles.",
                            "Find the volume of cubes and cuboids."
                        ),
                        listOf("How do we find the space occupied by a box?"),
                        listOf("Learners build cuboids from unit cubes and count the volume."),
                        "Solve the volume challenge in the maths app."
                    )
                }
            )
        )
        add(
            strand(
                "Geometry",
                "Angles, shapes, circles and position and direction.",
                listOf(CRITICAL, CREATIVITY),
                when (grade) {
                    GRADE_4 -> sub(
                        "Angles and Shapes",
                        listOf(
                            "Identify right angles in the environment.",
                            "Name and draw common two-dimensional shapes."
                        ),
                        listOf("Where do we see right angles at school?"),
                        listOf("Learners hunt for right angles in the classroom and school compound."),
                        "Sort shapes by their angles in the geometry app."
                    )
                    GRADE_5 -> sub(
                        "Circles and Position",
                        listOf(
                            "Identify the centre, radius and diameter of a circle.",
                            "Describe position using the four compass directions."
                        ),
                        listOf("How do we describe the direction of a place?"),
                        listOf("Learners draw circles with a pair of compasses and mark the parts."),
                        "Trace circles and label the parts in the geometry app."
                    )
                    else -> sub(
                        "Angles and Polygons",
                        listOf(
                            "Measure and draw angles using a protractor.",
                            "Classify polygons by the number of sides."
                        ),
                        listOf("How do we measure an angle accurately?"),
                        listOf("Learners measure classroom angles with a protractor."),
                        "Complete the angle measurement quiz on the tablet."
                    )
                }
            )
        )
        add(
            strand(
                "Data Handling",
                "Collecting, presenting and interpreting data using tables and graphs.",
                listOf(CRITICAL, DIGITAL),
                when (grade) {
                    GRADE_4 -> sub(
                        "Collecting and Presenting Data",
                        listOf(
                            "Collect data using simple tables and tally marks.",
                            "Draw a pictograph to represent data."
                        ),
                        listOf("How do we show information clearly?"),
                        listOf("Learners collect data on favourite foods and draw a pictograph."),
                        "Create a pictograph in the class data app."
                    )
                    GRADE_5 -> sub(
                        "Bar and Line Graphs",
                        listOf(
                            "Draw and read bar graphs.",
                            "Interpret information from a line graph."
                        ),
                        listOf("Which graph best shows changes over time?"),
                        listOf("Learners record daily temperature and draw a line graph."),
                        "Plot the temperature data in the graphing app."
                    )
                    else -> sub(
                        "Interpreting Data",
                        listOf(
                            "Read and interpret bar and line graphs.",
                            "Use data to answer questions and make simple predictions."
                        ),
                        listOf("What can we learn from a graph?"),
                        listOf("Learners interpret graphs from newspapers and discuss findings."),
                        "Answer the data interpretation quiz on the tablet."
                    )
                }
            )
        )
        if (grade == GradeLevel.GRADE_6) {
            add(
                strand(
                    "Algebra",
                    "Simple equations and algebraic expressions introduced in Grade 6.",
                    listOf(CRITICAL, LEARNING),
                    sub(
                        "Simple Equations",
                        listOf(
                            "Form simple equations from word statements.",
                            "Solve simple equations using the balance method."
                        ),
                        listOf("How do we find the missing number in an equation?"),
                        listOf("Learners use a balance to model and solve simple equations."),
                        "Solve the equation balance activity in the maths app."
                    )
                )
            )
        }
    }

    private fun scienceStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Living Things and their Environment",
            "Plants, animals and human body systems studied through observation and investigation.",
            listOf(CRITICAL, LEARNING),
            when (grade) {
                GRADE_4 -> sub(
                    "Plants",
                    listOf(
                        "Identify the characteristics of plants as living things.",
                        "Describe the functions of the external parts of a plant."
                    ),
                    listOf("Why are plants grouped as living things?"),
                    listOf("Learners observe and draw the external parts of a plant in the school garden."),
                    "Label the parts of a plant in the science app."
                )
                GRADE_5 -> sub(
                    "Human Circulatory System",
                    listOf(
                        "Identify the main parts of the circulatory system.",
                        "Explain how blood circulates in the body."
                    ),
                    listOf("How does blood move around the body?"),
                    listOf("Learners measure their pulse before and after exercise."),
                    "Record the pulse data in the class science journal."
                )
                else -> sub(
                    "Human Excretory System",
                    listOf(
                        "Identify the organs of the excretory system.",
                        "Explain the importance of excretion to the body."
                    ),
                    listOf("Why must the body remove waste products?"),
                    listOf("Learners trace the excretory organs on a body chart."),
                    "Label the excretory organs in the science app."
                )
            }
        ),
        strand(
            "Matter",
            "Properties and changes of matter, mixtures and waste management.",
            listOf(CRITICAL, CREATIVITY),
            when (grade) {
                GRADE_4 -> sub(
                    "Properties of Matter",
                    listOf(
                        "Categorise substances into the three states of matter.",
                        "Describe the properties of solids, liquids and gases."
                    ),
                    listOf("What are the properties of matter?"),
                    listOf("Learners group substances from the environment into the three states."),
                    "Complete the states of matter sorting activity on the tablet."
                )
                GRADE_5 -> sub(
                    "Mixtures and Their Separation",
                    listOf(
                        "Identify mixtures in the environment.",
                        "Separate mixtures using filtering, sieving and evaporation."
                    ),
                    listOf("How can we separate a mixture of sand and water?"),
                    listOf("Learners separate sand and water using a filter."),
                    "Watch the separation demonstration and record the steps."
                )
                else -> sub(
                    "Changes of State",
                    listOf(
                        "Describe melting, freezing and evaporation.",
                        "Relate changes of state to everyday life."
                    ),
                    listOf("What happens to water when it is heated?"),
                    listOf("Learners investigate melting of ice and evaporation of water."),
                    "Record the investigation results in the science journal."
                )
            }
        ),
        strand(
            "Force and Energy",
            "Force, light, heat, sound and electricity investigated through simple activities.",
            listOf(CRITICAL, SELF_EFFICACY),
            when (grade) {
                GRADE_4 -> sub(
                    "Force and its Effects",
                    listOf(
                        "Describe the force of gravity and friction.",
                        "Demonstrate the effects of force on objects."
                    ),
                    listOf("How does force affect objects?"),
                    listOf("Learners push and pull objects to observe the effects of force."),
                    "Record the force investigation in the science journal."
                )
                GRADE_5 -> sub(
                    "Sound and Heat",
                    listOf(
                        "Explain how sound is produced and travels.",
                        "Describe uses and sources of heat."
                    ),
                    listOf("How is sound produced?"),
                    listOf("Learners make sounds with local instruments and observe vibrations."),
                    "Record the sound investigation and play it back."
                )
                else -> sub(
                    "Electricity and Magnetism",
                    listOf(
                        "Construct a simple electric circuit.",
                        "Investigate the properties of magnets."
                    ),
                    listOf("What makes a bulb light in a circuit?"),
                    listOf("Learners build a simple circuit with a cell, bulb and wire."),
                    "Watch the circuit safety video and answer the questions."
                )
            }
        )
    )

    private fun agricultureStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Conserving Our Environment",
            "Soil, water and tree conservation practices carried out at school and at home.",
            listOf(CITIZENSHIP, CRITICAL),
            when (grade) {
                GRADE_4 -> sub(
                    "Soil Conservation",
                    listOf(
                        "Identify types of soil erosion in the school environment.",
                        "Construct simple soil erosion control structures."
                    ),
                    listOf("How does running water wash away fertile topsoil?"),
                    listOf("Learners build mulch beds and check dams in the school garden."),
                    "Record a one-minute video explaining how grass strips prevent erosion."
                )
                GRADE_5 -> sub(
                    "Water Conservation and Harvesting",
                    listOf(
                        "Explain ways of conserving water at school.",
                        "Set up a simple water harvesting structure."
                    ),
                    listOf("How can we trap rainwater for the school garden?"),
                    listOf("Learners set up a gutter and container to harvest rainwater."),
                    "Track the rainwater collected in the class project app."
                )
                else -> sub(
                    "Tree Planting and Conservation",
                    listOf(
                        "Explain the importance of trees in conserving the environment.",
                        "Plant and care for a tree seedling."
                    ),
                    listOf("How do trees conserve the environment?"),
                    listOf("Learners plant seedlings and take care of them until they establish."),
                    "Record seedling growth in the class project app."
                )
            },
            when (grade) {
                GRADE_4 -> sub(
                    "Compost Manure Preparation",
                    listOf(
                        "Distinguish organic from inorganic waste.",
                        "Prepare a simple compost pit using kitchen waste and dry leaves."
                    ),
                    listOf("Why do kitchen wastes turn into fertile soil over time?"),
                    listOf("Learners layer green leaves, dry grass and ash in a compost pit."),
                    "Upload photographs of the compost layers to the class portfolio."
                )
                GRADE_5 -> sub(
                    "Conserving Soil Fertility",
                    listOf(
                        "Explain how compost and manure improve soil fertility.",
                        "Apply manure correctly to a kitchen garden."
                    ),
                    listOf("How does manure improve the soil?"),
                    listOf("Learners apply compost manure to the school kitchen garden."),
                    "Record the garden observations in the class project app."
                )
                else -> sub(
                    "Waste Management and Recycling",
                    listOf(
                        "Sort school waste for reuse and recycling.",
                        "Make a useful item from recycled materials."
                    ),
                    listOf("How can waste become useful?"),
                    listOf("Learners make planters from used plastic containers."),
                    "Photograph the recycled planters for the class gallery."
                )
            }
        ),
        strand(
            "Food Production Processes",
            "Growing vegetables and keeping small livestock using locally available resources.",
            listOf(CREATIVITY, SELF_EFFICACY),
            when (grade) {
                GRADE_4 -> sub(
                    "Kitchen Garden and Container Gardening",
                    listOf(
                        "Select suitable containers for growing vegetables.",
                        "Plant and care for vegetable seedlings in a container garden."
                    ),
                    listOf("How can urban families grow fresh vegetables?"),
                    listOf("Learners transplant kale seedlings into sacks and plastic containers."),
                    "Keep a weekly seedling growth chart in the class project app."
                )
                GRADE_5 -> sub(
                    "Crop Management Practices",
                    listOf(
                        "Carry out weeding, thinning and gapping in the school garden.",
                        "Explain the importance of crop management practices."
                    ),
                    listOf("How do we keep crops healthy as they grow?"),
                    listOf("Learners carry out weeding and thinning in the school kitchen garden."),
                    "Record the management practices in the class garden log."
                )
                else -> sub(
                    "Crop Production and Small Livestock",
                    listOf(
                        "Prepare a seed bed and plant vegetable seeds.",
                        "Describe how to care for a small livestock project."
                    ),
                    listOf("What does a crop need to grow well?"),
                    listOf("Learners prepare a seed bed and start a poultry or rabbit project."),
                    "Record feeding and growth data in the class project app."
                )
            }
        ),
        strand(
            "Food and Nutrition",
            "Food groups, food preservation and safe food handling for healthy living.",
            listOf(SELF_EFFICACY, CRITICAL),
            when (grade) {
                GRADE_4 -> sub(
                    "Food Groups and a Balanced Diet",
                    listOf(
                        "Group foods into energy, body-building and protective foods.",
                        "Plan a balanced meal using locally available foods."
                    ),
                    listOf("Why should we eat food from all the groups?"),
                    listOf("Learners plan and prepare a balanced school lunch."),
                    "Build a balanced plate in the class nutrition app."
                )
                GRADE_5 -> sub(
                    "Food Preservation",
                    listOf(
                        "Explain methods of preserving food at home.",
                        "Preserve a local food item using drying or salting."
                    ),
                    listOf("Why do we preserve food?"),
                    listOf("Learners dry vegetables and record the changes observed."),
                    "Record the preservation steps in the class portfolio."
                )
                else -> sub(
                    "Meal Planning and Kitchen Hygiene",
                    listOf(
                        "Plan meals for a family for one day.",
                        "Practise hygiene when handling and preparing food."
                    ),
                    listOf("How do we keep food safe in the kitchen?"),
                    listOf("Learners prepare a simple meal while observing kitchen hygiene."),
                    "Create a kitchen hygiene checklist in the class app."
                )
            }
        )
    )

    private fun socialStudiesStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Natural and Built Environments",
            "Position, physical features, climate and human-made features of the learner's county and country.",
            listOf(CRITICAL, CITIZENSHIP),
            when (grade) {
                GRADE_4 -> sub(
                    "Our County: Position and Physical Features",
                    listOf(
                        "Locate the county on a map of Kenya.",
                        "Identify the main physical features in the county."
                    ),
                    listOf("Where is our county located in Kenya?"),
                    listOf("Learners locate their county and physical features on a map."),
                    "Mark the county on a digital map of Kenya."
                )
                GRADE_5 -> sub(
                    "Kenya's Physical Features and Climate",
                    listOf(
                        "Identify the main physical features of Kenya.",
                        "Describe the climate of different regions of Kenya."
                    ),
                    listOf("How does climate affect the way people live?"),
                    listOf("Learners compare climate in two regions of Kenya."),
                    "Compare climate data for two counties in the class data app."
                )
                else -> sub(
                    "Kenya and Her Neighbours",
                    listOf(
                        "Name Kenya's neighbouring countries.",
                        "Describe the natural and built environments shared by the region."
                    ),
                    listOf("How does Kenya relate with her neighbours?"),
                    listOf("Learners draw a map showing Kenya and her neighbours."),
                    "Label the neighbouring countries on a digital map."
                )
            }
        ),
        strand(
            "People and Population",
            "Culture, population, settlement and migration of people in Kenya and the region.",
            listOf(CITIZENSHIP, COMMUNICATION),
            when (grade) {
                GRADE_4 -> sub(
                    "Culture of Our People",
                    listOf(
                        "Identify the communities living in the county.",
                        "Describe the cultural practices and values of these communities."
                    ),
                    listOf("What cultural practices are valued in our county?"),
                    listOf("Learners collect and share stories about cultural practices."),
                    "Create a digital display of cultural items and practices."
                )
                GRADE_5 -> sub(
                    "Population and Settlement in Kenya",
                    listOf(
                        "Describe the distribution of population in Kenya.",
                        "Explain factors that influence where people settle."
                    ),
                    listOf("Why do people settle in some places more than others?"),
                    listOf("Learners discuss factors that attract people to towns."),
                    "Read a population map and answer questions on the tablet."
                )
                else -> sub(
                    "People and Migration in Eastern Africa",
                    listOf(
                        "Explain causes of migration in the region.",
                        "Describe the effects of migration on people and places."
                    ),
                    listOf("Why do people move from one place to another?"),
                    listOf("Learners discuss the effects of rural-urban migration."),
                    "Record the group discussion findings in the class app."
                )
            }
        ),
        strand(
            "Social and Economic Development",
            "Economic activities, industries, trade and development in the learner's county and country.",
            listOf(CRITICAL, SELF_EFFICACY),
            when (grade) {
                GRADE_4 -> sub(
                    "Economic Activities in Our County",
                    listOf(
                        "Identify the main economic activities in the county.",
                        "Explain how these activities improve people's lives."
                    ),
                    listOf("How do people earn a living in our county?"),
                    listOf("Learners interview a trader about their business."),
                    "Add the interview findings to the class economy map."
                )
                GRADE_5 -> sub(
                    "Industries and Transport in Kenya",
                    listOf(
                        "Name industries found in Kenya and their products.",
                        "Describe the modes of transport used in Kenya."
                    ),
                    listOf("How do goods reach the market?"),
                    listOf("Learners trace the journey of a product from the farm to the market."),
                    "Create a digital flow chart of the journey of a product."
                )
                else -> sub(
                    "Trade and Regional Cooperation",
                    listOf(
                        "Explain the importance of trade between Kenya and her neighbours.",
                        "Identify regional bodies Kenya belongs to."
                    ),
                    listOf("Why do countries trade with each other?"),
                    listOf("Learners discuss the benefits of regional cooperation."),
                    "Find out which goods Kenya imports and exports using the tablet."
                )
            }
        )
    )

    private fun religiousEducationStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Creation",
            "Creation, stewardship and the responsibility of human beings towards the environment.",
            listOf(CITIZENSHIP, SELF_EFFICACY),
            when (grade) {
                GRADE_4 -> sub(
                    "Creation and the Environment",
                    listOf(
                        "Describe the order of creation.",
                        "Explain the responsibility of human beings to care for creation."
                    ),
                    listOf("Why should we care for the environment?"),
                    listOf("Learners discuss ways of caring for creation at school."),
                    "Create a poster on caring for creation in the class app."
                )
                GRADE_5 -> sub(
                    "Stewardship of Resources",
                    listOf(
                        "Explain the meaning of stewardship.",
                        "Identify ways of using resources responsibly."
                    ),
                    listOf("How do we use resources responsibly?"),
                    listOf("Learners plan a class project that uses resources wisely."),
                    "Record the project plan in the class service learning log."
                )
                else -> sub(
                    "Creation and Human Responsibility",
                    listOf(
                        "Explain the relationship between human beings and creation.",
                        "Describe the effects of careless use of the environment."
                    ),
                    listOf("What happens when we misuse creation?"),
                    listOf("Learners investigate an environmental problem in the school."),
                    "Present the findings in a class digital display."
                )
            }
        ),
        strand(
            "The Bible",
            "Structure of the Bible, the life of Jesus and teachings used in daily living.",
            listOf(LEARNING, COMMUNICATION),
            when (grade) {
                GRADE_4 -> sub(
                    "The Bible: Structure and Use",
                    listOf(
                        "Identify the two main divisions of the Bible.",
                        "Locate books, chapters and verses accurately."
                    ),
                    listOf("How is the Bible organised?"),
                    listOf("Learners practise finding passages in the Bible in pairs."),
                    "Complete the Bible reference hunt on the tablet."
                )
                GRADE_5 -> sub(
                    "Bible Teachings on Family and Community",
                    listOf(
                        "Read Bible passages on family and community.",
                        "Explain the teachings on living well with others."
                    ),
                    listOf("What does the Bible teach about family life?"),
                    listOf("Learners read a passage in groups and explain its teaching."),
                    "Record the group explanation in the class portfolio."
                )
                else -> sub(
                    "The Life of Jesus in the Gospels",
                    listOf(
                        "Describe key events in the life of Jesus.",
                        "Explain the values Jesus taught through his actions."
                    ),
                    listOf("Which values did Jesus teach?"),
                    listOf("Learners act out a Gospel story and discuss its lesson."),
                    "Watch the Gospel story video and answer the questions."
                )
            }
        ),
        strand(
            "Religious Values",
            "Values of integrity, service, justice and peace lived at school and in the community.",
            listOf(CITIZENSHIP, SELF_EFFICACY),
            when (grade) {
                GRADE_4 -> sub(
                    "Christian Values: Love and Integrity",
                    listOf(
                        "Explain what love and integrity mean.",
                        "Demonstrate love and integrity in daily life."
                    ),
                    listOf("How do we show integrity at school?"),
                    listOf("Learners role-play situations that require honesty."),
                    "Record a commitment to integrity in the class values board."
                )
                GRADE_5 -> sub(
                    "Christian Values: Honesty and Service",
                    listOf(
                        "Explain the importance of honesty and service.",
                        "Plan and carry out a service activity in school."
                    ),
                    listOf("How does serving others build community?"),
                    listOf("Learners organise a class clean-up service activity."),
                    "Add the service activity to the class service learning log."
                )
                else -> sub(
                    "Christian Values: Justice and Peace",
                    listOf(
                        "Explain the meaning of justice and peace.",
                        "Describe how to resolve conflict peacefully."
                    ),
                    listOf("How can we live peacefully with others?"),
                    listOf("Learners discuss a conflict and suggest peaceful solutions."),
                    "Record the peace resolution plan in the class app."
                )
            }
        )
    )

    private fun creativeArtsStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Creating and Performing",
            "Music, dance, drama and art created and performed using local resources.",
            listOf(CREATIVITY, COMMUNICATION),
            when (grade) {
                GRADE_4 -> sub(
                    "Music: Singing and Rhythm",
                    listOf(
                        "Sing a Kenyan folk song in tune.",
                        "Keep a steady beat using local instruments."
                    ),
                    listOf("How do we keep a steady beat?"),
                    listOf("Learners sing a folk song and accompany it with shakers."),
                    "Record the class performance in the portfolio app."
                )
                GRADE_5 -> sub(
                    "Dance and Drama",
                    listOf(
                        "Perform a Kenyan dance with correct rhythm.",
                        "Act out a short drama with clear characters."
                    ),
                    listOf("How does drama tell a story?"),
                    listOf("Learners rehearse and perform a short play on conservation."),
                    "Record the drama and review it as a class."
                )
                else -> sub(
                    "Art and Craft: Design and Making",
                    listOf(
                        "Design and make an art item from local materials.",
                        "Apply colour and pattern in own artwork."
                    ),
                    listOf("How do we make art from local materials?"),
                    listOf("Learners make baskets and mats using local fibres."),
                    "Photograph the artwork for the class digital gallery."
                )
            }
        ),
        strand(
            "Performing and Displaying",
            "Presenting creative work to an audience and organising displays.",
            listOf(CREATIVITY, SELF_EFFICACY),
            when (grade) {
                GRADE_4 -> sub(
                    "Class Performance",
                    listOf(
                        "Perform before classmates with confidence.",
                        "Follow performance instructions from the teacher."
                    ),
                    listOf("How do we prepare for a performance?"),
                    listOf("Learners rehearse and present an item during assembly."),
                    "Record the assembly performance for the class portfolio."
                )
                GRADE_5 -> sub(
                    "School Exhibition Display",
                    listOf(
                        "Arrange artwork for an exhibition.",
                        "Explain own artwork to visitors."
                    ),
                    listOf("How do we arrange an exhibition that attracts visitors?"),
                    listOf("Learners organise a class art exhibition for parents."),
                    "Create a digital catalogue of the exhibition."
                )
                else -> sub(
                    "Drama and Music Festival",
                    listOf(
                        "Perform in a school drama or music festival.",
                        "Work as a team during a public performance."
                    ),
                    listOf("What makes a good team performance?"),
                    listOf("Learners prepare an item for the school festival."),
                    "Record and share the festival performance."
                )
            }
        ),
        strand(
            "Appreciating and Appraising",
            "Responding to own and others' creative work using the language of art and music.",
            listOf(CITIZENSHIP, CRITICAL),
            when (grade) {
                GRADE_4 -> sub(
                    "Appreciating Our Own and Others' Work",
                    listOf(
                        "Describe what they see and hear in a creative work.",
                        "Give positive and useful feedback to peers."
                    ),
                    listOf("What makes a performance enjoyable?"),
                    listOf("Learners hold a gallery walk and give feedback."),
                    "Add written feedback to the class gallery app."
                )
                GRADE_5 -> sub(
                    "Appreciating Kenyan Art and Craft",
                    listOf(
                        "Identify art and craft from different Kenyan communities.",
                        "Explain the value of Kenyan creative arts."
                    ),
                    listOf("Which crafts come from our community?"),
                    listOf("Learners study a local craft and explain its importance."),
                    "Collect examples of Kenyan crafts in the digital museum."
                )
                else -> sub(
                    "Appreciating African Creative Arts",
                    listOf(
                        "Compare creative works from different African communities.",
                        "Explain how creative arts preserve culture."
                    ),
                    listOf("How do creative arts keep our culture alive?"),
                    listOf("Learners watch performances from two African communities and compare them."),
                    "Present the comparison in a class digital display."
                )
            }
        )
    )
}
