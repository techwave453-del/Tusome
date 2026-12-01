package com.example.tusome.data.curriculum

import com.example.tusome.R
import com.example.tusome.data.curriculum.Competencies.COMMUNICATION
import com.example.tusome.data.curriculum.Competencies.CREATIVITY
import com.example.tusome.data.curriculum.Competencies.CRITICAL
import com.example.tusome.data.curriculum.Competencies.CITIZENSHIP
import com.example.tusome.data.curriculum.Competencies.DIGITAL
import com.example.tusome.data.curriculum.Competencies.LEARNING
import com.example.tusome.data.curriculum.Competencies.SELF_EFFICACY
import com.example.tusome.data.model.GradeLevel
import com.example.tusome.data.model.GradeLevel.GRADE_1
import com.example.tusome.data.model.GradeLevel.GRADE_2

/**
 * Grades 1-3 learning areas of the rationalised 2024 lower primary design:
 * English Language Activities, Kiswahili Language Activities, Indigenous Language Activities,
 * Mathematical Activities, Environmental Activities (which now integrates hygiene and nutrition),
 * Religious Education Activities and Creative Activities.
 */
internal object LowerPrimaryCurriculum {

    val areas: List<LearningAreaSpec> = listOf(
        LearningAreaSpec(
            id = "english",
            title = "English Language Activities",
            kiswahiliTitle = "Shughuli za Lugha ya Kiingereza",
            codePrefix = "ENG",
            iconResId = R.drawable.ic_book,
            bgColorHex = "#E1F5FE",
            iconColorHex = "#0288D1",
            strandsFor = { grade -> englishStrands(grade) }
        ),
        LearningAreaSpec(
            id = "kiswahili",
            title = "Kiswahili Language Activities",
            kiswahiliTitle = "Shughuli za Lugha ya Kiswahili",
            codePrefix = "KIS",
            iconResId = R.drawable.ic_school,
            bgColorHex = "#E0F2F1",
            iconColorHex = "#00695C",
            strandsFor = { grade -> kiswahiliStrands(grade) }
        ),
        LearningAreaSpec(
            id = "indigenous_language",
            title = "Indigenous Language Activities",
            kiswahiliTitle = "Shughuli za Lugha ya Asili",
            codePrefix = "IND",
            iconResId = R.drawable.ic_book,
            bgColorHex = "#EFEBE9",
            iconColorHex = "#5D4037",
            strandsFor = { grade -> indigenousLanguageStrands(grade) }
        ),
        LearningAreaSpec(
            id = "mathematics",
            title = "Mathematical Activities",
            kiswahiliTitle = "Shughuli za Hisabati",
            codePrefix = "MTH",
            iconResId = R.drawable.ic_award,
            bgColorHex = "#E8F5E9",
            iconColorHex = "#2E7D32",
            strandsFor = { grade -> mathematicsStrands(grade) }
        ),
        LearningAreaSpec(
            id = "environmental",
            title = "Environmental Activities",
            kiswahiliTitle = "Shughuli za Mazingira",
            codePrefix = "ENV",
            iconResId = R.drawable.ic_leaf,
            bgColorHex = "#F1F8E9",
            iconColorHex = "#558B2F",
            strandsFor = { grade -> environmentalStrands(grade) }
        ),
        LearningAreaSpec(
            id = "religious_education",
            title = "Religious Education Activities",
            kiswahiliTitle = "Shughuli za Elimu ya Dini",
            codePrefix = "CRE",
            iconResId = R.drawable.ic_check_circle,
            bgColorHex = "#EDE7F6",
            iconColorHex = "#4527A0",
            strandsFor = { grade -> religiousEducationStrands(grade) }
        ),
        LearningAreaSpec(
            id = "creative_activities",
            title = "Creative Activities",
            kiswahiliTitle = "Shughuli za Ubunifu",
            codePrefix = "CRA",
            iconResId = R.drawable.ic_star,
            bgColorHex = "#F3E5F5",
            iconColorHex = "#7B1FA2",
            strandsFor = { grade -> creativeActivitiesStrands(grade) }
        )
    )

    private fun englishStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Listening and Speaking",
            "Listening for meaning, clear pronunciation and the vocabulary themes of the grade.",
            listOf(COMMUNICATION, DIGITAL),
            when (grade) {
                GRADE_1 -> sub(
                    "Pronunciation and Vocabulary: Greetings and School",
                    listOf(
                        "Pronounce the target sounds in greetings and classroom words correctly.",
                        "Use new words about school and family when speaking with others."
                    ),
                    listOf("How do we greet our friends and teachers politely?"),
                    listOf("Learners role-play greetings in pairs using the correct intonation and gestures."),
                    "Record a 30-second greeting conversation in the class portfolio app."
                )
                GRADE_2 -> sub(
                    "Pronunciation and Vocabulary: Home, Time and Weather",
                    listOf(
                        "Pronounce words with the target sounds correctly in sentences about home and weather.",
                        "Use new vocabulary to talk about time and weather."
                    ),
                    listOf("How does the weather change during the day?"),
                    listOf("Learners describe the day's weather during the morning assembly talk."),
                    "Record a short weather report for the class podcast."
                )
                else -> sub(
                    "Pronunciation and Vocabulary: Community, Technology and Conserving Resources",
                    listOf(
                        "Use new vocabulary about community leaders, technology and conserving resources.",
                        "Speak clearly in a group discussion and take turns."
                    ),
                    listOf("How does technology help our community?"),
                    listOf("Learners interview a community leader and share their findings with the class."),
                    "Record the group interview in the class portfolio app."
                )
            }
        ),
        strand(
            "Reading",
            "Pre-reading, word reading and comprehension skills developed through stories and picture texts.",
            listOf(CRITICAL, LEARNING),
            when (grade) {
                GRADE_1 -> sub(
                    "Pre-reading Skills",
                    listOf(
                        "Identify the letters of the alphabet by name and sound.",
                        "Recognise common sight words used in the classroom."
                    ),
                    listOf("Why do we need to know the sounds of letters?"),
                    listOf("Learners match letter cards to pictures that begin with the same sound."),
                    "Play the letter and sound matching game on the tablet."
                )
                GRADE_2 -> sub(
                    "Word Reading and Reading Aloud",
                    listOf(
                        "Read aloud short sentences with correct pacing and expression.",
                        "Answer simple questions about a short story read aloud."
                    ),
                    listOf("How do we read so that others can follow?"),
                    listOf("Learners take turns reading a short story aloud to their group."),
                    "Listen to the story on the tablet and answer the questions."
                )
                else -> sub(
                    "Intensive and Extensive Reading",
                    listOf(
                        "Read a short passage and answer comprehension questions.",
                        "Read a story of choice for enjoyment and summarise it."
                    ),
                    listOf("Why do we read different kinds of texts?"),
                    listOf("Learners read a passage in pairs and answer the comprehension questions."),
                    "Read an e-book in the class library app and rate it."
                )
            }
        ),
        strand(
            "Language Use",
            "Naming words, action words and describing words used in everyday speech and writing.",
            listOf(COMMUNICATION, CRITICAL),
            when (grade) {
                GRADE_1 -> sub(
                    "Nouns: Naming People, Animals and Things",
                    listOf("Name the people, animals and things found at home and in school."),
                    listOf("Which words name the things around us?"),
                    listOf("Learners label classroom items with word cards in small groups."),
                    "Sort pictures into the people, animals and things baskets."
                )
                GRADE_2 -> sub(
                    "Verbs: Action Words and Simple Sentences",
                    listOf(
                        "Identify action words in sentences about home and school.",
                        "Form simple sentences using action words."
                    ),
                    listOf("What words tell us what someone is doing?"),
                    listOf("Learners mime actions and their partners name the verb."),
                    "Complete the drag-and-drop verb sentence builder."
                )
                else -> sub(
                    "Adjectives and Punctuation",
                    listOf(
                        "Use describing words to talk about people and things.",
                        "Use full stops, question marks and capital letters correctly."
                    ),
                    listOf("How do describing words make our writing clearer?"),
                    listOf("Learners describe objects in a feely bag and write sentences about them."),
                    "Complete the punctuation repair activity on the tablet."
                )
            }
        ),
        strand(
            "Writing",
            "Pre-writing patterns, letter formation and short guided writing for the grade.",
            listOf(COMMUNICATION, CREATIVITY),
            when (grade) {
                GRADE_1 -> sub(
                    "Pre-writing Patterns and Letter Formation",
                    listOf("Form the letters of the alphabet correctly using pre-writing patterns."),
                    listOf("Why do we write letters from left to right?"),
                    listOf("Learners trace and copy letter shapes in a sand tray and on slates."),
                    "Trace the letters in the handwriting practice app."
                )
                GRADE_2 -> sub(
                    "Handwriting and Word Writing",
                    listOf(
                        "Write words with correct letter formation and spacing.",
                        "Copy short sentences legibly."
                    ),
                    listOf("Why should our writing be neat?"),
                    listOf("Learners copy a short list of classroom items into their books."),
                    "Type the words into the spelling app and check the spelling."
                )
                else -> sub(
                    "Guided Composition",
                    listOf(
                        "Write three connected sentences about a familiar event.",
                        "Edit own work for capital letters and full stops."
                    ),
                    listOf("How do we put our ideas in order when we write?"),
                    listOf("Learners write about a school event using a picture sequence."),
                    "Type the composition in the class writing app and correct the highlighted errors."
                )
            }
        )
    )

    private fun kiswahiliStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Kusikiliza na Kuzungumza",
            "Matamshi sahihi, msamiati wa mada za darasa na mazungumzo ya heshima.",
            listOf(COMMUNICATION, DIGITAL),
            when (grade) {
                GRADE_1 -> sub(
                    "Matamshi na Msamiati: Salamu na Shule",
                    listOf(
                        "Tumia matamshi sahihi katika salamu za kila siku.",
                        "Tumia msamiati mpya kuhusu shule na familia."
                    ),
                    listOf("Tunasalimiana vipi kwa heshima?"),
                    listOf("Wanafunzi wanaigiza salamu kwa jozi wakiwa darasani."),
                    "Rekodi mazungumzo mafupi ya salamu kwenye pakiti ya kidijitali."
                )
                GRADE_2 -> sub(
                    "Matamshi na Msamiati: Nyumbani na Wakati",
                    listOf(
                        "Tumia msamiati kuhusu nyumbani na vipimo vya wakati.",
                        "Sikiliza maelekezo mafupi na uyatekeleze kwa usahihi."
                    ),
                    listOf("Tunatumia maneno gani kueleza wakati?"),
                    listOf("Wanafunzi wanaeleza ratiba ya siku kwa kutumia saa ya ukutani."),
                    "Panga picha za shughuli za siku kwa mpangilio sahihi kwenye kompyuta kibao."
                )
                else -> sub(
                    "Mazungumzo: Jamii na Teknolojia",
                    listOf(
                        "Zungumza kwa ufasaha kuhusu jamii yetu na matumizi ya teknolojia.",
                        "Tumia msamiati wa kitaalamu katika mazungumzo ya kikundi."
                    ),
                    listOf("Teknolojia inasaidia vipi jamii yetu?"),
                    listOf("Wanafunzi wanajadili faida na hasara za simu janja kwa kikundi."),
                    "Rekodi mahojiano mafupi na mwanajamii kwenye pakiti ya kidijitali."
                )
            }
        ),
        strand(
            "Kusoma",
            "Kutambua herufi, kusoma maneno na sentensi, na ufahamu wa kifungu kifupi.",
            listOf(CRITICAL, LEARNING),
            when (grade) {
                GRADE_1 -> sub(
                    "Kutambua Herufi na Silabi",
                    listOf("Tambua herufi na silabi katika maneno rahisi."),
                    listOf("Kwa nini tunajifunza silabi?"),
                    listOf("Wanafunzi wanaoanisha kadi za silabi na picha za vitu."),
                    "Cheza mchezo wa kuoanisha silabi kwenye kompyuta kibao."
                )
                GRADE_2 -> sub(
                    "Kusoma Maneno na Sentensi kwa Sauti",
                    listOf(
                        "Soma maneno na sentensi kwa sauti kwa mwendo unaofaa.",
                        "Jibu maswali rahisi kuhusu hadithi iliyosomwa."
                    ),
                    listOf("Tunasomaje ili wengine watusikie vizuri?"),
                    listOf("Wanafunzi wanasoma hadithi fupi kwa zamu katika vikundi."),
                    "Sikiliza hadithi kwenye kompyuta kibao na ujibu maswali."
                )
                else -> sub(
                    "Ufahamu wa Kifungu Kifupi",
                    listOf(
                        "Soma kifungu kifupi na ujibu maswali ya ufahamu.",
                        "Eleza maana ya maneno mapya kwa kutumia kamusi."
                    ),
                    listOf("Tunapataje maana ya maneno tusiyoyajua?"),
                    listOf("Wanafunzi wanasoma kifungu kwa jozi na kujibu maswali ya ufahamu."),
                    "Tafuta maana ya maneno mapya kwenye kamusi ya kidijitali."
                )
            }
        ),
        strand(
            "Kuandika",
            "Kuandika herufi, maneno na insha ndogo kwa mtindo unaokubalika.",
            listOf(COMMUNICATION, CREATIVITY),
            when (grade) {
                GRADE_1 -> sub(
                    "Kuandika Herufi",
                    listOf("Andika herufi za Kiswahili kwa mtindo sahihi."),
                    listOf("Tunaandikaje herufi kwa usahihi?"),
                    listOf("Wanafunzi wanaandika herufi kwenye bakuli la mchanga na kwenye vitabu."),
                    "Fuatilia herufi kwenye programu ya kuandika."
                )
                GRADE_2 -> sub(
                    "Kuandika Maneno",
                    listOf(
                        "Andika maneno kwa tahajia sahihi.",
                        "Tumia nukta na herufi kubwa ipasavyo."
                    ),
                    listOf("Kwa nini tahajia ni muhimu?"),
                    listOf("Wanafunzi wanaandika orodha ya vitu vya darasani kwa tahajia sahihi."),
                    "Andika maneno kwenye programu ya tahajia na ukague makosa."
                )
                else -> sub(
                    "Insha Ndogo",
                    listOf(
                        "Andika sentensi tatu zilizounganishwa kuhusu tukio unalolifahamu.",
                        "Sahihisha kazi yako kwa herufi kubwa na nukta."
                    ),
                    listOf("Tunapangaje mawazo yetu tunapoandika?"),
                    listOf("Wanafunzi wanaandika kuhusu sikukuu ya shule kwa kutumia picha."),
                    "Andika insha kwenye programu ya uandishi na usahihishe makosa yaliyoangaziwa."
                )
            }
        )
    )

    private fun indigenousLanguageStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Listening and Speaking",
            "Oral skills in the learner's indigenous language through greetings, songs, riddles and narratives.",
            listOf(COMMUNICATION, CITIZENSHIP),
            when (grade) {
                GRADE_1 -> sub(
                    "Greetings, Songs and Rhymes in the Indigenous Language",
                    listOf(
                        "Use appropriate greetings in the indigenous language.",
                        "Sing simple songs and rhymes in the indigenous language."
                    ),
                    listOf("How do elders greet each other in our language?"),
                    listOf("Learners sing a welcome song with a community elder who visits the class."),
                    "Record the class singing the welcome song in the portfolio app."
                )
                GRADE_2 -> sub(
                    "Riddles, Proverbs and Storytelling",
                    listOf(
                        "Answer riddles and explain simple proverbs in the indigenous language.",
                        "Tell a short story using appropriate expressions."
                    ),
                    listOf("What lessons do our proverbs teach?"),
                    listOf("Learners hold a riddle session and record the proverbs they learn."),
                    "Record a riddle session for the class language bank."
                )
                else -> sub(
                    "Folk Tales and Oral Narratives",
                    listOf(
                        "Retell a folk tale in the indigenous language with a clear beginning and ending.",
                        "Explain the values taught in the folk tale."
                    ),
                    listOf("Which values do our folk tales teach?"),
                    listOf("Learners listen to a folk tale from a grandparent and retell it in class."),
                    "Record the retold folk tale and share it in the class language bank."
                )
            }
        ),
        strand(
            "Reading and Writing",
            "Letter sounds, word reading and short writing in the indigenous language.",
            listOf(LEARNING, CREATIVITY),
            when (grade) {
                GRADE_1 -> sub(
                    "Letter Sounds of the Indigenous Language",
                    listOf("Recognise the sounds and letters used in the indigenous language."),
                    listOf("Which sounds are special in our language?"),
                    listOf("Learners sort picture cards by the first sound of each word."),
                    "Match sounds to pictures in the language app."
                )
                GRADE_2 -> sub(
                    "Reading Short Words and Sentences",
                    listOf(
                        "Read short words and sentences in the indigenous language.",
                        "Show understanding by acting out what is read."
                    ),
                    listOf("How do we show we understand what we read?"),
                    listOf("Learners read a short sentence aloud and act it out."),
                    "Read an e-book in the indigenous language on the tablet."
                )
                else -> sub(
                    "Writing Short Sentences and Simple Stories",
                    listOf(
                        "Write short sentences in the indigenous language using correct spelling.",
                        "Write a simple three-sentence story about home."
                    ),
                    listOf("How do we write our language correctly?"),
                    listOf("Learners write labels for a class display of local items."),
                    "Type the story in the class writing app and read it to a partner."
                )
            }
        )
    )

    private fun mathematicsStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Numbers",
            "Counting, place value, addition, subtraction, multiplication and division of whole numbers.",
            listOf(CRITICAL, DIGITAL),
            when (grade) {
                GRADE_1 -> sub(
                    "Whole Numbers up to 50",
                    listOf(
                        "Count, read and write whole numbers up to 50.",
                        "Identify the place value of ones and tens in numbers up to 50."
                    ),
                    listOf("How do we group objects in tens and ones?"),
                    listOf("Learners bundle sticks and bottle tops in tens and ones to count classroom items."),
                    "Build numbers up to 50 in the tablet place value app."
                )
                GRADE_2 -> sub(
                    "Whole Numbers up to 100",
                    listOf(
                        "Count, read and write whole numbers up to 100.",
                        "Identify the place value of digits in numbers up to 100."
                    ),
                    listOf("How are numbers up to 100 used in the market?"),
                    listOf("Learners count maize seeds in groups of ten to make numbers up to 100."),
                    "Complete the place value quiz on the tablet."
                )
                else -> sub(
                    "Whole Numbers up to 1,000",
                    listOf(
                        "Count, read and write whole numbers up to 1,000.",
                        "Identify the place value of digits in numbers up to 1,000."
                    ),
                    listOf("How does place value help us when adding large numbers?"),
                    listOf("Learners use a place value chart to make and break numbers up to 1,000."),
                    "Solve the place value challenge in the maths app."
                )
            },
            when (grade) {
                GRADE_1 -> sub(
                    "Addition and Subtraction within 50",
                    listOf(
                        "Add and subtract whole numbers within 50.",
                        "Solve simple word problems about addition and subtraction."
                    ),
                    listOf("How do we share items fairly in class?"),
                    listOf("Learners add and subtract using counters while playing a class shop game."),
                    "Complete the addition and subtraction game on the tablet."
                )
                GRADE_2 -> sub(
                    "Multiplication as Repeated Addition",
                    listOf(
                        "Write multiplication as repeated addition.",
                        "Multiply numbers up to 5 by 2, 3, 4 and 5."
                    ),
                    listOf("How is multiplication like repeated addition?"),
                    listOf("Learners arrange counters in equal groups to show multiplication."),
                    "Practice multiplication facts with the number-groups app."
                )
                else -> sub(
                    "Multiplication and Division",
                    listOf(
                        "Multiply numbers up to 10 by numbers up to 10.",
                        "Divide whole numbers with and without a remainder."
                    ),
                    listOf("How do we share items equally without a remainder?"),
                    listOf("Learners share counters equally in groups and record division sentences."),
                    "Play the multiplication and division challenge on the tablet."
                )
            }
        ),
        strand(
            "Measurement",
            "Length, mass, capacity, money and time measured with standard and non-standard units.",
            listOf(CRITICAL, SELF_EFFICACY),
            when (grade) {
                GRADE_1 -> sub(
                    "Measuring Length and Telling Time",
                    listOf(
                        "Measure length using non-standard units such as hand spans.",
                        "Tell time to the hour using a clock face."
                    ),
                    listOf("Why do we need to measure things?"),
                    listOf("Learners measure the length of the classroom table using hand spans and sticks."),
                    "Match analogue and digital times in the time app."
                )
                GRADE_2 -> sub(
                    "Mass, Capacity and Money",
                    listOf(
                        "Compare mass and capacity using non-standard and standard units.",
                        "Add and subtract amounts of money up to Ksh 100."
                    ),
                    listOf("How do we buy and sell using money?"),
                    listOf("Learners set up a shop corner and make change for small purchases."),
                    "Complete the class shop money game on the tablet."
                )
                else -> sub(
                    "Length, Mass, Capacity and Time",
                    listOf(
                        "Measure length in metres and centimetres.",
                        "Read time to the half hour and use it to plan daily activities."
                    ),
                    listOf("How do we plan our day using time?"),
                    listOf("Learners measure the school field with a metre rule and record results."),
                    "Create a daily timetable in the class planner app."
                )
            }
        ),
        strand(
            "Geometry",
            "Position, direction, shapes and simple patterns in the learner's environment.",
            listOf(CREATIVITY, CRITICAL),
            when (grade) {
                GRADE_1 -> sub(
                    "Position and Direction",
                    listOf("Describe the position of objects using words such as inside, outside and above."),
                    listOf("Where is the object placed?"),
                    listOf("Learners play a treasure hunt game using position words."),
                    "Complete the position words game on the tablet."
                )
                GRADE_2 -> sub(
                    "Shapes in the Environment",
                    listOf(
                        "Identify circles, triangles, rectangles and squares in the environment.",
                        "Name the number of sides of each shape."
                    ),
                    listOf("Which shapes can we see in our classroom?"),
                    listOf("Learners go on a shape hunt and draw the shapes they find."),
                    "Sort shapes into groups in the shape app."
                )
                else -> sub(
                    "Shapes and Patterns",
                    listOf(
                        "Identify and draw shapes and lines in the environment.",
                        "Create and continue simple shape patterns."
                    ),
                    listOf("How can we continue a pattern?"),
                    listOf("Learners make repeating patterns using bottle tops and coloured papers."),
                    "Complete the shape pattern challenge on the tablet."
                )
            }
        )
    )

    private fun environmentalStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Social Environment",
            "Family, school and community relationships, roles and responsibilities.",
            listOf(CITIZENSHIP, COMMUNICATION),
            when (grade) {
                GRADE_1 -> sub(
                    "My Family and My School",
                    listOf(
                        "Name members of the immediate family and their roles.",
                        "Identify the people who work in the school."
                    ),
                    listOf("Who helps us at home and at school?"),
                    listOf("Learners draw their family and share who does what at home."),
                    "Create a digital family tree in the class app."
                )
                GRADE_2 -> sub(
                    "My Community and Its Leaders",
                    listOf(
                        "Identify leaders in the community and their duties.",
                        "Describe ways of living peacefully with neighbours."
                    ),
                    listOf("How do community leaders help us?"),
                    listOf("Learners interview a community leader and present findings."),
                    "Record the interview in the class portfolio app."
                )
                else -> sub(
                    "Our County and Its People",
                    listOf(
                        "Name the county and some communities living in it.",
                        "Describe how people in the county help one another."
                    ),
                    listOf("Which communities live in our county?"),
                    listOf("Learners collect pictures of their county and make a class display."),
                    "Find pictures of the county on the tablet and add them to the class map."
                )
            }
        ),
        strand(
            "Natural Environment",
            "Weather, water, soil, plants and animals in the learner's surroundings.",
            listOf(CRITICAL, LEARNING),
            when (grade) {
                GRADE_1 -> sub(
                    "Weather and Seasons in Our Area",
                    listOf(
                        "Identify different weather conditions in the local area.",
                        "Name clothes worn in different weather conditions."
                    ),
                    listOf("How does weather affect what we wear?"),
                    listOf("Learners keep a simple weather chart for a week."),
                    "Record daily weather in the class weather app."
                )
                GRADE_2 -> sub(
                    "Water and Its Uses",
                    listOf(
                        "State the sources and uses of water at home and in school.",
                        "Explain how water is kept safe for drinking."
                    ),
                    listOf("Why must we keep drinking water safe?"),
                    listOf("Learners demonstrate the steps of boiling and covering drinking water."),
                    "Watch the water safety video and answer the questions."
                )
                else -> sub(
                    "Soil, Plants and Animals",
                    listOf(
                        "Identify types of soil in the local area and the plants that grow in them.",
                        "Group animals found in the local environment."
                    ),
                    listOf("How do plants and animals depend on each other?"),
                    listOf("Learners observe plants and animals around the school and record findings."),
                    "Add the observations to the class nature journal app."
                )
            }
        ),
        strand(
            "Care for the Environment",
            "Personal hygiene, sanitation and keeping the school and home environment clean and safe.",
            listOf(CITIZENSHIP, SELF_EFFICACY),
            when (grade) {
                GRADE_1 -> sub(
                    "Personal Hygiene and Keeping Our School Clean",
                    listOf(
                        "Practise handwashing with soap and clean water.",
                        "Sort litter into the correct bins at school."
                    ),
                    listOf("Why must we wash our hands before eating?"),
                    listOf("Learners practise the six handwashing steps at the school tap."),
                    "Take photographs of the school compound before and after cleaning."
                )
                GRADE_2 -> sub(
                    "Keeping Our Home and School Safe",
                    listOf(
                        "Identify safe and unsafe places at home and in school.",
                        "Describe ways of avoiding common accidents at home."
                    ),
                    listOf("What makes a place safe to play in?"),
                    listOf("Learners map safe and unsafe places in the school compound."),
                    "Mark the safe routes in the class map app."
                )
                else -> sub(
                    "Conserving Our Environment",
                    listOf(
                        "Explain ways of conserving soil, water and trees in the school.",
                        "Participate in a school conservation activity."
                    ),
                    listOf("Why should we conserve our environment?"),
                    listOf("Learners plant seedlings and take care of them as a class project."),
                    "Track seedling growth in the class project app."
                )
            }
        ),
        strand(
            "Health and Nutrition",
            "Food groups, a balanced diet and safe food handling integrated into environmental activities.",
            listOf(SELF_EFFICACY, CRITICAL),
            when (grade) {
                GRADE_1 -> sub(
                    "Food We Eat at Home",
                    listOf(
                        "Name food commonly eaten at home.",
                        "Explain why we need food."
                    ),
                    listOf("Where does our food come from?"),
                    listOf("Learners sort pictures of food into groups during a class talk."),
                    "Sort foods into groups in the nutrition app."
                )
                GRADE_2 -> sub(
                    "Food Groups and a Balanced Diet",
                    listOf(
                        "Group food into energy, body-building and protective foods.",
                        "Name foods that make a balanced meal."
                    ),
                    listOf("Why should we eat food from all the groups?"),
                    listOf("Learners plan a balanced school lunch with the school cook."),
                    "Build a balanced plate in the class nutrition app."
                )
                else -> sub(
                    "Hygiene, Sanitation and Food Safety",
                    listOf(
                        "Describe how food is kept clean and safe at home.",
                        "Explain the importance of latrines and safe drinking water."
                    ),
                    listOf("How do we keep our food safe?"),
                    listOf("Learners demonstrate washing fruits before eating them."),
                    "Create a food safety poster in the class digital display."
                )
            }
        )
    )

    private fun religiousEducationStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Creation",
            "God the creator and the responsibility of caring for creation (CRE, IRE and HRE shared outcomes).",
            listOf(CITIZENSHIP, SELF_EFFICACY),
            when (grade) {
                GRADE_1 -> sub(
                    "God the Creator",
                    listOf(
                        "State that God created all things.",
                        "Name some things God created."
                    ),
                    listOf("Who created the things we see?"),
                    listOf("Learners take a nature walk and thank God for creation."),
                    "Collect pictures of creation into the class album."
                )
                GRADE_2 -> sub(
                    "Caring for God's Creation",
                    listOf(
                        "Explain why we should care for creation.",
                        "Name ways of caring for plants and animals."
                    ),
                    listOf("How can we take care of what God created?"),
                    listOf("Learners plant and water a class seedling."),
                    "Track the class seedling in the class photo journal."
                )
                else -> sub(
                    "The Story of Creation",
                    listOf(
                        "Retell the story of creation in order.",
                        "Explain the duty of human beings towards creation."
                    ),
                    listOf("What does the story of creation teach us?"),
                    listOf("Learners order pictures of the days of creation."),
                    "Arrange the days of creation in the digital picture sort."
                )
            }
        ),
        strand(
            "The Bible",
            "The Bible as God's word, Bible stories and how to use the Bible.",
            listOf(LEARNING, COMMUNICATION),
            when (grade) {
                GRADE_1 -> sub(
                    "The Bible as God's Word",
                    listOf("Recognise the Bible as a holy book."),
                    listOf("Why is the Bible special?"),
                    listOf("Learners handle the Bible with care and learn the first books."),
                    "Match Bible book names in the matching game."
                )
                GRADE_2 -> sub(
                    "Bible Stories about Jesus",
                    listOf(
                        "Retell a story about Jesus from the Bible.",
                        "Explain the lesson learnt from the story."
                    ),
                    listOf("What can we learn from Jesus' life?"),
                    listOf("Learners act out a Bible story in groups."),
                    "Watch the Bible story video and answer the questions."
                )
                else -> sub(
                    "Using the Bible",
                    listOf(
                        "Find books, chapters and verses in the Bible.",
                        "Read a short Bible passage and explain its meaning."
                    ),
                    listOf("How do we find a verse in the Bible?"),
                    listOf("Learners practise locating books, chapters and verses in pairs."),
                    "Complete the Bible reference hunt on the tablet."
                )
            }
        ),
        strand(
            "Religious Values",
            "Values such as love, honesty, obedience and service lived at home, school and in the community.",
            listOf(CITIZENSHIP, SELF_EFFICACY),
            when (grade) {
                GRADE_1 -> sub(
                    "Love and Obedience",
                    listOf(
                        "Explain why we should love and obey our parents and teachers.",
                        "Show love to classmates through sharing."
                    ),
                    listOf("How do we show love at school?"),
                    listOf("Learners share their snacks and toys during a class activity."),
                    "Record a kindness message in the class gratitude board."
                )
                GRADE_2 -> sub(
                    "Honesty and Sharing",
                    listOf(
                        "Explain the importance of telling the truth.",
                        "Share what they have with others willingly."
                    ),
                    listOf("Why should we always tell the truth?"),
                    listOf("Learners role-play situations that need honesty."),
                    "Complete the honesty scenarios quiz on the tablet."
                )
                else -> sub(
                    "Forgiveness and Serving Others",
                    listOf(
                        "Explain why we should forgive others.",
                        "Identify ways of serving others at home and in school."
                    ),
                    listOf("How does forgiveness build peace?"),
                    listOf("Learners discuss and dramatise a conflict that ends in forgiveness."),
                    "Add a service activity to the class service learning log."
                )
            }
        )
    )

    private fun creativeActivitiesStrands(grade: GradeLevel): List<StrandSpec> = listOf(
        strand(
            "Creating and Performing",
            "Songs, dances, drawing, modelling and drama created with locally available materials.",
            listOf(CREATIVITY, COMMUNICATION),
            when (grade) {
                GRADE_1 -> sub(
                    "Songs, Rhymes and Dances",
                    listOf(
                        "Sing a simple song with correct pitch.",
                        "Perform a simple dance to a steady beat."
                    ),
                    listOf("How does music make us feel?"),
                    listOf("Learners sing and dance to a local song during the class performance."),
                    "Record the class performance and play it back for feedback."
                )
                GRADE_2 -> sub(
                    "Drawing, Colouring and Modelling",
                    listOf(
                        "Draw and colour pictures of familiar objects.",
                        "Model simple objects using clay or plasticine."
                    ),
                    listOf("Which materials can we use to make art?"),
                    listOf("Learners model animals from clay collected in the school compound."),
                    "Take photographs of the models for the class gallery."
                )
                else -> sub(
                    "Craft, Music and Drama",
                    listOf(
                        "Make a simple craft item from recycled materials.",
                        "Perform a short drama with clear roles."
                    ),
                    listOf("How can we make art from recycled materials?"),
                    listOf("Learners make musical shakers from plastic bottles and seeds."),
                    "Record the drama performance for the class portfolio."
                )
            }
        ),
        strand(
            "Movement and Physical Play",
            "Locomotor, non-locomotor and manipulative skills developed through play and games.",
            listOf(SELF_EFFICACY, CRITICAL),
            when (grade) {
                GRADE_1 -> sub(
                    "Locomotor Skills",
                    listOf(
                        "Walk, run, jump and hop with control.",
                        "Follow simple rules during play."
                    ),
                    listOf("How do we move safely during play?"),
                    listOf("Learners play a hopping and running relay on the school field."),
                    "Watch the movement skills video and practise the actions."
                )
                GRADE_2 -> sub(
                    "Non-locomotor and Manipulative Skills",
                    listOf(
                        "Bend, twist and stretch with control.",
                        "Throw, catch and bounce a ball with a partner."
                    ),
                    listOf("How do we keep the ball under control?"),
                    listOf("Learners practise throwing and catching in pairs."),
                    "Count and record successful catches in the class activity log."
                )
                else -> sub(
                    "Games and Simple Athletics",
                    listOf(
                        "Take part in simple athletics events safely.",
                        "Work in a team during a simple game."
                    ),
                    listOf("How do we work as a team to win a game?"),
                    listOf("Learners take part in a class mini-athletics competition."),
                    "Record the results of the class competition in the sports app."
                )
            }
        ),
        strand(
            "Appreciating and Displaying",
            "Appreciating own and others' creative work and displaying it for the school community.",
            listOf(CITIZENSHIP, CREATIVITY),
            when (grade) {
                GRADE_1 -> sub(
                    "Appreciating Our Own and Others' Work",
                    listOf(
                        "Say what they like about a piece of art.",
                        "Care for their own work and that of others."
                    ),
                    listOf("What do you like about this picture?"),
                    listOf("Learners hold a class gallery walk and comment on each other's work."),
                    "Take photographs of the class gallery for the portfolio."
                )
                GRADE_2 -> sub(
                    "Displaying Our Art Work",
                    listOf(
                        "Arrange work neatly for a class display.",
                        "Explain own artwork to visitors."
                    ),
                    listOf("How do we arrange a display that everyone can enjoy?"),
                    listOf("Learners prepare a class display for parents' day."),
                    "Create a digital gallery of the class display."
                )
                else -> sub(
                    "Appreciating Kenyan Creative Arts",
                    listOf(
                        "Identify Kenyan songs, dances and crafts from different communities.",
                        "Explain why Kenyan creative arts are important."
                    ),
                    listOf("Which creative arts come from our community?"),
                    listOf("Learners watch a performance from another Kenyan community and discuss it."),
                    "Collect examples of Kenyan art in the class digital museum."
                )
            }
        )
    )
}
