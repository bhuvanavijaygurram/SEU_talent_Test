package com.example.data

data class Question(
    val id: String,
    val text: String,
    val options: List<String>,
    val correctIndex: Int,
    val category: String, // "English" or "Math"
    val difficulty: String // "Easy", "Medium", "Hard"
)

object QuestionBank {
    val questions: List<Question> = listOf(
        // ================= MATH EASY (10 Questions) =================
        Question(
            id = "m_easy_1",
            text = "If 3x + 12 = 27, what is the value of x?",
            options = listOf("3", "5", "9", "15"),
            correctIndex = 1,
            category = "Math",
            difficulty = "Easy"
        ),
        Question(
            id = "m_easy_2",
            text = "A rental car company charges a flat fee of $40 plus $0.15 per mile driven. Which of the following equations represents the total cost C, in dollars, for driving m miles?",
            options = listOf("C = 40 + 0.15m", "C = 40m + 0.15", "C = 40.15m", "C = 40 - 0.15m"),
            correctIndex = 0,
            category = "Math",
            difficulty = "Easy"
        ),
        Question(
            id = "m_easy_3",
            text = "If 10% of a number x is equal to 35, what is the value of 50% of x?",
            options = listOf("70", "175", "150", "350"),
            correctIndex = 1,
            category = "Math",
            difficulty = "Easy"
        ),
        Question(
            id = "m_easy_4",
            text = "What is the slope of the line represented by the equation y = -3x + 8?",
            options = listOf("8", "3", "-3", "-3/8"),
            correctIndex = 2,
            category = "Math",
            difficulty = "Easy"
        ),
        Question(
            id = "m_easy_5",
            text = "If a triangle has a base of 12 cm and a height of 8 cm, what is its area in square centimeters?",
            options = listOf("96", "48", "24", "20"),
            correctIndex = 1,
            category = "Math",
            difficulty = "Easy"
        ),
        Question(
            id = "m_easy_6",
            text = "Solve for y: 4y - 7 = 2y + 9",
            options = listOf("1", "4", "8", "16"),
            correctIndex = 2,
            category = "Math",
            difficulty = "Easy"
        ),
        Question(
            id = "m_easy_7",
            text = "If 4 pencils cost $2.40, how much do 10 pencils cost at the same rate?",
            options = listOf("$5.00", "$6.00", "$4.80", "$10.00"),
            correctIndex = 1,
            category = "Math",
            difficulty = "Easy"
        ),
        Question(
            id = "m_easy_8",
            text = "In the expression 5(a + 2b) - 3(a - b), which of the following is an equivalent simplified form?",
            options = listOf("2a + 7b", "8a + 7b", "2a + 13b", "2a + b"),
            correctIndex = 2,
            category = "Math",
            difficulty = "Easy"
        ),
        Question(
            id = "m_easy_9",
            text = "An athlete runs 3 miles in 24 minutes. If she continues to run at this exact same pace, how many minutes will it take her to run 5 miles?",
            options = listOf("30 minutes", "40 minutes", "35 minutes", "45 minutes"),
            correctIndex = 1,
            category = "Math",
            difficulty = "Easy"
        ),
        Question(
            id = "m_easy_10",
            text = "If f(x) = x² - 3x + 5, what is the value of f(4)?",
            options = listOf("9", "21", "1", "33"),
            correctIndex = 0,
            category = "Math",
            difficulty = "Easy"
        ),

        // ================= MATH MEDIUM (10 Questions) =================
        Question(
            id = "m_med_1",
            text = "A line in the xy-plane passes through the origin and has a slope of 2/5. Which of the following points lies on this line?",
            options = listOf("(2, 5)", "(5, 2)", "(10, 5)", "(0, 2)"),
            correctIndex = 1,
            category = "Math",
            difficulty = "Medium"
        ),
        Question(
            id = "m_med_2",
            text = "For a system of linear equations: \n3x - y = 10 \nx + 2y = 8 \nWhat is the value of x + y?",
            options = listOf("4", "6", "8", "10"),
            correctIndex = 1, // x=4, y=2 -> 4+2=6
            category = "Math",
            difficulty = "Medium"
        ),
        Question(
            id = "m_med_3",
            text = "A rectangular garden has a length that is 4 feet longer than its width. If the area of the garden is 96 square feet, what is the perimeter of the garden, in feet?",
            options = listOf("20", "28", "40", "44"),
            correctIndex = 2, // w(w+4)=96 -> w^2+4w-96=0 -> (w+12)(w-8)=0 -> w=8, l=12. Perimeter = 2(8+12)=40.
            category = "Math",
            difficulty = "Medium"
        ),
        Question(
            id = "m_med_4",
            text = "If x > 0 and x² - 9 = 0, what is the value of 2x³ + 5?",
            options = listOf("23", "59", "11", "17"),
            correctIndex = 1, // x=3 -> 2(27)+5=59
            category = "Math",
            difficulty = "Medium"
        ),
        Question(
            id = "m_med_5",
            text = "The price of a computer was discounted by 20% during a sale. A week later, the discounted price was increased by 10%. The final price was what percent of the original price?",
            options = listOf("88%", "90%", "80%", "110%"),
            correctIndex = 0, // p * 0.8 * 1.1 = 0.88p -> 88%
            category = "Math",
            difficulty = "Medium"
        ),
        Question(
            id = "m_med_6",
            text = "A container holds a mixture of water and juice in the ratio of 3:2. If there are 18 liters of water, how many liters of juice must be added to make the ratio of water to juice 1:1?",
            options = listOf("4 liters", "6 liters", "12 liters", "18 liters"),
            correctIndex = 1, // W=18, J=12. Need J=18 to be 1:1, so add 6.
            category = "Math",
            difficulty = "Medium"
        ),
        Question(
            id = "m_med_7",
            text = "The mean of five numbers is 18. If a sixth number is added, the new mean becomes 20. What is the value of the sixth number?",
            options = listOf("20", "22", "30", "32"),
            correctIndex = 2, // Sum of 5 = 90. Sum of 6 = 120. 6th is 120-90 = 30.
            category = "Math",
            difficulty = "Medium"
        ),
        Question(
            id = "m_med_8",
            text = "Which of the following values of x satisfies the inequality: -3 < 2x + 5 <= 11?",
            options = listOf("-5", "-4", "1", "4"),
            correctIndex = 2, // -8 < 2x <= 6 -> -4 < x <= 3. x=1 works.
            category = "Math",
            difficulty = "Medium"
        ),
        Question(
            id = "m_med_9",
            text = "In a circle with center P, the measure of central angle QPR is 1.5 radians. If the radius of the circle is 10, what is the length of arc QR?",
            options = listOf("15", "10", "7.5", "5"),
            correctIndex = 0, // s = r * theta = 10 * 1.5 = 15
            category = "Math",
            difficulty = "Medium"
        ),
        Question(
            id = "m_med_10",
            text = "If p(x) = ax² + b, where a and b are constants. If p(2) = 10 and p(4) = 34, what is the value of a + b?",
            options = listOf("2", "4", "6", "10"),
            correctIndex = 1, // 4a+b=10, 16a+b=34 -> 12a=24 -> a=2 -> b=2. a+b = 4.
            category = "Math",
            difficulty = "Medium"
        ),

        // ================= MATH HARD (10 Questions) =================
        Question(
            id = "m_hard_1",
            text = "In a circle with center O, the length of arc AB is 4π and the measure of central angle AOB is 60°. What is the radius of the circle?",
            options = listOf("6", "8", "12", "24"),
            correctIndex = 2, // 60 deg is 1/6 of circle. Total circumference = 4π * 6 = 24π = 2πr -> r = 12.
            category = "Math",
            difficulty = "Hard"
        ),
        Question(
            id = "m_hard_2",
            text = "If log₃(x) + log₃(x - 6) = 3, what is the value of x?",
            options = listOf("9", "3", "27", "-3"),
            correctIndex = 0, // x(x-6) = 3^3 = 27 -> x^2 - 6x - 27 = 0 -> (x-9)(x+3)=0 -> x=9 (since x>6).
            category = "Math",
            difficulty = "Hard"
        ),
        Question(
            id = "m_hard_3",
            text = "A circle in the xy-plane is defined by the equation x² + y² - 4x + 6y = 12. What is the coordinate of the center and the radius of the circle?",
            options = listOf("Center (2, -3); Radius 5", "Center (-2, 3); Radius 5", "Center (2, -3); Radius √12", "Center (-2, 3); Radius 25"),
            correctIndex = 0, // (x-2)^2 + (y+3)^2 = 12 + 4 + 9 = 25 -> C=(2, -3), r=5
            category = "Math",
            difficulty = "Hard"
        ),
        Question(
            id = "m_hard_4",
            text = "In the right triangle ABC, angle B is 90 degrees. If cos(A) = 5/13, what is the value of sin(C) + tan(A)?",
            options = listOf("17/13", "57/60", "181/65", "119/60"),
            correctIndex = 2, // sin(C) = cos(A) = 5/13. tan(A) = sin(A)/cos(A) = 12/5. 5/13 + 12/5 = (25+156)/65 = 181/65.
            category = "Math",
            difficulty = "Hard"
        ),
        Question(
            id = "m_hard_5",
            text = "If a, b, and c are positive numbers such that a^(x) = b and b^(y) = c, which of the following expressions represents log_a(c)?",
            options = listOf("x + y", "xy", "x / y", "y / x"),
            correctIndex = 1, // c = b^y = (a^x)^y = a^(xy) -> log_a(c) = xy
            category = "Math",
            difficulty = "Hard"
        ),
        Question(
            id = "m_hard_6",
            text = "If (x + y)² = 64 and xy = 12, what is the value of x² + y²?",
            options = listOf("52", "40", "28", "16"),
            correctIndex = 1, // x^2+2xy+y^2 = 64 -> x^2+y^2 = 64 - 2(12) = 40.
            category = "Math",
            difficulty = "Hard"
        ),
        Question(
            id = "m_hard_7",
            text = "The population of a city is given by P(t) = P₀ * (1.12)^(t/10), where t is the number of years since 2010. By what percentage does the population grow every single year?",
            options = listOf("12%", "1.2%", "1.13%", "1.14%"),
            correctIndex = 2, // (1.12)^(1/10) ≈ 1.0113 -> 1.13%
            category = "Math",
            difficulty = "Hard"
        ),
        Question(
            id = "m_hard_8",
            text = "Line k is perpendicular to the line with equation 3x - 4y = 12. If line k passes through the point (6, -2), what is its y-intercept?",
            options = listOf("6", "3", "1", "-6"),
            correctIndex = 0, // Slope m1 = 3/4. Perpendicular slope m = -4/3. y - (-2) = -4/3(x - 6) -> y + 2 = -4/3x + 8 -> y = -4/3x + 6. y-intercept is 6.
            category = "Math",
            difficulty = "Hard"
        ),
        Question(
            id = "m_hard_9",
            text = "The sum of the first n terms of an arithmetic progression is given by S_n = 2n² + 5n. What is the 10th term in this progression?",
            options = listOf("43", "45", "47", "51"),
            correctIndex = 0, // a_10 = S_10 - S_9 = (2(100)+50) - (2(81)+45) = 250 - 207 = 43.
            category = "Math",
            difficulty = "Hard"
        ),
        Question(
            id = "m_hard_10",
            text = "For a complex number i such that i² = -1, which of the following is equivalent to (3 - 2i) / (1 + i)?",
            options = listOf("1 / 2 - 5i / 2", "1 / 2 + 5i / 2", "5 - i", "3"),
            correctIndex = 0, // (3-2i)(1-i)/(1-i^2) = (3 - 3i - 2i + 2i^2)/2 = (3 - 5i - 2)/2 = (1 - 5i)/2 = 1/2 - 5i/2.
            category = "Math",
            difficulty = "Hard"
        ),


        // ================= ENGLISH EASY (10 Questions) =================
        Question(
            id = "e_easy_1",
            text = "The novel's plot was so _______ that readers easily guessed the ending halfway through the book.",
            options = listOf("unpredictable", "captivating", "predictable", "elaborate"),
            correctIndex = 2,
            category = "English",
            difficulty = "Easy"
        ),
        Question(
            id = "e_easy_2",
            text = "Neither the principal nor the teachers ________ present at the meeting yesterday.",
            options = listOf("was", "were", "is", "being"),
            correctIndex = 1, // Subject closer to verb is plural ("teachers"), so "were".
            category = "English",
            difficulty = "Easy"
        ),
        Question(
            id = "e_easy_3",
            text = "Select the word that best completes the sentence: \nThe scientific community was skeptical at first, but subsequent experiments ________ the researcher's controversial theory.",
            options = listOf("disproved", "ignored", "validated", "abandoned"),
            correctIndex = 2,
            category = "English",
            difficulty = "Easy"
        ),
        Question(
            id = "e_easy_4",
            text = "Choose the grammatically correct option to complete the sentence: \nShe is one of those diligent students who ________ always submitted assignments on time.",
            options = listOf("has", "have", "is", "having"),
            correctIndex = 1, // "students who have" (plural antecedent "students")
            category = "English",
            difficulty = "Easy"
        ),
        Question(
            id = "e_easy_5",
            text = "Identify the transition word that belongs in the blank: \nThe heavy rainfall caused immediate flooding in low-lying fields. ________, many local farmers lost their newly planted crops.",
            options = listOf("In contrast", "Nevertheless", "As a result", "On the other hand"),
            correctIndex = 2,
            category = "English",
            difficulty = "Easy"
        ),
        Question(
            id = "e_easy_6",
            text = "Identify the word that functions as an adjective in this sentence: \nThe innovative solar panels captured sunlight efficiently throughout the winter.",
            options = listOf("panels", "innovative", "sunlight", "efficiently"),
            correctIndex = 1,
            category = "English",
            difficulty = "Easy"
        ),
        Question(
            id = "e_easy_7",
            text = "Each of the participants in the regional competition ________ given a certificate of attendance.",
            options = listOf("were", "was", "are", "have been"),
            correctIndex = 1, // "Each... was" (singular)
            category = "English",
            difficulty = "Easy"
        ),
        Question(
            id = "e_easy_8",
            text = "We decided to postpone our hiking trip because a severe thunderstorm warning was ________ by the national meteorological service.",
            options = listOf("issued", "withdrawn", "avoided", "challenged"),
            correctIndex = 0,
            category = "English",
            difficulty = "Easy"
        ),
        Question(
            id = "e_easy_9",
            text = "Which of the following punctuation choices corrects the comma splice in: \n'The library is a quiet place to study, many students go there after school.'",
            options = listOf("quiet place to study many students", "quiet place to study; many students", "quiet place to study, but, many students", "quiet place to study; and many students"),
            correctIndex = 1,
            category = "English",
            difficulty = "Easy"
        ),
        Question(
            id = "e_easy_10",
            text = "Despite her busy schedule, Dr. Patel always makes time to ________ the progress of her research assistants.",
            options = listOf("neglect", "oversee", "prohibit", "postpone"),
            correctIndex = 1,
            category = "English",
            difficulty = "Easy"
        ),


        // ================= ENGLISH MEDIUM (10 Questions) =================
        Question(
            id = "e_med_1",
            text = "The archaeologist argued that the ancient civilization's agricultural techniques were surprisingly ________, utilizing sophisticated aqueducts to irrigate arid valleys.",
            options = listOf("rudimentary", "obsolete", "advanced", "hazardous"),
            correctIndex = 2,
            category = "English",
            difficulty = "Medium"
        ),
        Question(
            id = "e_med_2",
            text = "Biologists have discovered that certain fungi can break down synthetic plastics; ________, these organisms could play a crucial role in mitigating global waste issues.",
            options = listOf("specifically", "consequently", "nevertheless", "on the contrary"),
            correctIndex = 1,
            category = "English",
            difficulty = "Medium"
        ),
        Question(
            id = "e_med_3",
            text = "Which choice completes the sentence with the most logical and precise word? \nThe conductor's interpretation of the symphony was praised for its elegance and ________, capturing the subtle emotional nuances of the original composition.",
            options = listOf("severity", "audacity", "sensitivity", "monotony"),
            correctIndex = 2,
            category = "English",
            difficulty = "Medium"
        ),
        Question(
            id = "e_med_4",
            text = "Choose the option that uses correct punctuation to separate the clauses: \nOur team designed a novel solar cellular structure ________ the prototype achieved an energy conversion efficiency of 28 percent.",
            options = listOf("; and", "; eventually,", "; indeed,", ", moreover,"),
            correctIndex = 0,
            category = "English",
            difficulty = "Medium"
        ),
        Question(
            id = "e_med_5",
            text = "While the rest of the committee felt the marketing campaign was excessive, Sarah viewed the design changes as ________ for securing younger clients.",
            options = listOf("redundant", "pivotal", "superflous", "detrimental"),
            correctIndex = 1,
            category = "English",
            difficulty = "Medium"
        ),
        Question(
            id = "e_med_6",
            text = "To reconstruct the history of the ancient trade routes, historians must analyze classical texts as well as archaeological findings; ________, they must synthesize written and physical evidence.",
            options = listOf("however", "in other words", "conversely", "for instance"),
            correctIndex = 1,
            category = "English",
            difficulty = "Medium"
        ),
        Question(
            id = "e_med_7",
            text = "The physical property of elasticity allows a rubber band to stretch under tension ________ its original shape when the force is removed.",
            options = listOf("and resume", "but resuming", "and it resumes", "while resuming"),
            correctIndex = 0,
            category = "English",
            difficulty = "Medium"
        ),
        Question(
            id = "e_med_8",
            text = "Fearing that the public would find the abstract paintings ________, the museum curators provided extensive written placards explaining each artwork's deeper meaning.",
            options = listOf("incomprehensible", "transparent", "monumental", "engaging"),
            correctIndex = 0,
            category = "English",
            difficulty = "Medium"
        ),
        Question(
            id = "e_med_9",
            text = "Select the option that uses correct parallel structure: \nThe summer internship program offers students experience in conducting lab sessions, writing scientific abstracts, and ________.",
            options = listOf("how to present findings", "presenting data on panels", "presentation of reports", "they present reports"),
            correctIndex = 1, // -ing structure matching parallel elements
            category = "English",
            difficulty = "Medium"
        ),
        Question(
            id = "e_med_10",
            text = "Although the initial phase of the clean energy project was quite costly, the long-term environmental and financial benefits will ultimately ________ the expenditures.",
            options = listOf("aggravate", "offset", "jeopardize", "complicate"),
            correctIndex = 1,
            category = "English",
            difficulty = "Medium"
        ),


        // ================= ENGLISH HARD (10 Questions) =================
        Question(
            id = "e_hard_1",
            text = "Though many critics dismissed her poetry collections as merely ________, focusing only on superficial domestic themes, more astute scholars recognized the subtle underground socio-political critiques embedded within her verses.",
            options = listOf("didactic", "anodyne", "provocative", "transcendent"),
            correctIndex = 1, // "anodyne" means inoffensive/unexciting/bland. It matches critics dismissing it as harmless/superficial.
            category = "English",
            difficulty = "Hard"
        ),
        Question(
            id = "e_hard_2",
            text = "The governor's reputation for compromise was tested when the legislature proposed a highly partisan bill; nevertheless, she managed to negotiate an agreement that remained ________ to her core developmental promises.",
            options = listOf("conducive", "loyal", "inimical", "tamarind"),
            correctIndex = 1, // loyal/true to/consistent with core promises
            category = "English",
            difficulty = "Hard"
        ),
        Question(
            id = "e_hard_3",
            text = "The debate surrounding quantum entanglement has historically divided physicists, some of whom believe the phenomenon violates classical relativity; ________, others maintain that it merely exposes the limitations of classical physics without contradicting Einstein's work.",
            options = listOf("correspondingly", "subsequently", "nevertheless", "by contrast"),
            correctIndex = 3, // "by contrast" highlights the divide
            category = "English",
            difficulty = "Hard"
        ),
        Question(
            id = "e_hard_4",
            text = "Which choice completes the sentence with the most logical and grammatically correct option? \nMany deep-sea organisms live in pitch-black environments where ambient sunlight is entirely absent; these creatures ________ specialized chemical illumination to navigate and hunt.",
            options = listOf("have evolved", "having evolved", "evolving", "evolved by"),
            correctIndex = 0,
            category = "English",
            difficulty = "Hard"
        ),
        Question(
            id = "e_hard_5",
            text = "The writer's style is characterized by a dense, almost ________ prose that demands absolute focus from the reader to untangle its intricate layers of syntactic clauses.",
            options = listOf("limpid", "labyrinthine", "laconic", "facile"),
            correctIndex = 1, // labyrinthine (complex/maze-like)
            category = "English",
            difficulty = "Hard"
        ),
        Question(
            id = "e_hard_6",
            text = "According to some historians, the collapse of the Roman trade systems was not a sudden catastrophe but rather a gradual ________ of localized economic declines across several centuries.",
            options = listOf("amalgamation", "repudiation", "alleviation", "bifurcation"),
            correctIndex = 0, // amalgamation (combination/union) of localized declines
            category = "English",
            difficulty = "Hard"
        ),
        Question(
            id = "e_hard_7",
            text = "While researching the migration of Arctic terns, ornithologist Dr. Lee discovered that the birds' navigation routes are ________ by weather anomalies: they adjust their flight paths dynamically based on atmospheric pressure waves.",
            options = listOf("predetermined", "insulated", "conditioned", "invalidated"),
            correctIndex = 2, // conditioned (influenced/determined) by weather anomalies
            category = "English",
            difficulty = "Hard"
        ),
        Question(
            id = "e_hard_8",
            text = "The chief executive officer's speech was surprisingly ________, offering few details regarding the imminent corporate mergers and spending major portions on generic platitudes.",
            options = listOf("lucid", "evasive", "incisive", "candid"),
            correctIndex = 1, // evasive (avoiding directness or details)
            category = "English",
            difficulty = "Hard"
        ),
        Question(
            id = "e_hard_9",
            text = "In the mid-20th century, abstract expressionism challenged the artistic status quo, insisting that art should convey raw emotion rather than representational reality; ________, painters like Jackson Pollock and Mark Rothko redefined the boundaries of canvas painting entirely.",
            options = listOf("nonetheless", "conversely", "in doing so", "previously"),
            correctIndex = 2, // "in doing so" describes how they redefined boundaries
            category = "English",
            difficulty = "Hard"
        ),
        Question(
            id = "e_hard_10",
            text = "During the transition from anaerobic to aerobic respiration, cellular metabolic rate increases ________ the production of adenosine triphosphate (ATP) is optimized through carbon cycle mechanisms.",
            options = listOf("precisely when", "whereas", "although", "conceded that"),
            correctIndex = 0, // precisely when
            category = "English",
            difficulty = "Hard"
        )
    )

    /**
     * Generates a randomized, SAT-compliant 30-question test paper.
     * Contains 15 English questions (5 Easy, 5 Medium, 5 Hard) and
     * 15 Math questions (5 Easy, 5 Medium, 5 Hard).
     */
    fun generateTestPaper(): List<Question> {
        val mathEasy = questions.filter { it.category == "Math" && it.difficulty == "Easy" }.shuffled().take(5)
        val mathMed = questions.filter { it.category == "Math" && it.difficulty == "Medium" }.shuffled().take(5)
        val mathHard = questions.filter { it.category == "Math" && it.difficulty == "Hard" }.shuffled().take(5)

        val engEasy = questions.filter { it.category == "English" && it.difficulty == "Easy" }.shuffled().take(5)
        val engMed = questions.filter { it.category == "English" && it.difficulty == "Medium" }.shuffled().take(5)
        val engHard = questions.filter { it.category == "English" && it.difficulty == "Hard" }.shuffled().take(5)

        // Combine and shuffle the total paper to mix English/Math/difficulties, like are present in SAT section splits, or keep section blocks!
        // To behave like a classic SAT, we can keep English first (15 questions) then Math (15 questions).
        // Let's keep them in English section + Math section so that the student goes through the Verbal first and then Quantitative, which is extremely standardized!
        return (engEasy + engMed + engHard).shuffled() + (mathEasy + mathMed + mathHard).shuffled()
    }
}
