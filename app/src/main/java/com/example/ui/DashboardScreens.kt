package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.Question
import com.example.data.StudentResult
import com.example.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

// ==========================================
// 1. HOME SCREEN: COLLEGE BROCHURE (SEU)
// ==========================================
@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(SEUBentoBackground)
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Bento Style Welcome Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "WELCOME TO",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.5.sp),
                    fontWeight = FontWeight.Bold,
                    color = SEUBentoTextGray
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "GEORGIAN ",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Black,
                        color = SEUBentoDarkBlue
                    )
                    Text(
                        text = "SEU",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Black,
                        color = SEUBentoBlue
                    )
                }
            }
            // Dynamic/Static initials "BG" based on user email bhuvanavijaygurram@gmail.com
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(SEUBentoLightBlue),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "BG",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 15.sp,
                    color = SEUBentoDarkBlue
                )
            }
        }

        // Two-Column Bento Grid Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Card 1: Light Blue highlight
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(135.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = SEUBentoLightBlue)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color.White.copy(alpha = 0.5f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🎓", fontSize = 18.sp)
                    }
                    Text(
                        text = "Admission\nTalent Test",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = SEUBentoDarkBlue,
                        lineHeight = 20.sp
                    )
                }
            }

            // Card 2: Live status details
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(135.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SEUBentoBorder)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(SEUBentoLightBlue)
                                .padding(horizontal = 8.dp, vertical = 2.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "LIVE",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = SEUBentoBlue
                            )
                        }
                        Text("⚡", fontSize = 18.sp)
                    }
                    Column {
                        Text(
                            "Duration",
                            fontSize = 11.sp,
                            color = SEUBentoTextGray.copy(alpha = 0.7f),
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            "40 Mins",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = SEUBentoDarkBlue
                        )
                    }
                }
            }
        }

        // Center Hero Block Card (Navy)
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = SEUBentoDarkBlue)
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "SEU Excellence Paradigm",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Georgia National University SEU is a premier institution dedicated to academic rigor and innovation. Our SAT-standard talent test evaluates Math & English proficiency to identify future leaders.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.85f),
                    lineHeight = 20.sp
                )
                Spacer(modifier = Modifier.height(16.dp))
                Surface(
                    shape = RoundedCornerShape(50),
                    color = SEUBentoLightBlue.copy(alpha = 0.2f),
                    modifier = Modifier.padding(bottom = 12.dp)
                ) {
                    Text(
                        text = "🏅 PARTNERED WITH MIT, USA",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = SEUBentoLightBlue,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
            }
        }

        // Supporting Live Action Section Bar (Next Session)
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = SEUBentoGrayCard),
            border = BorderStroke(1.dp, SEUBentoBorder)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("📝", fontSize = 20.sp)
                    }
                    Column {
                        Text(
                            text = "NEXT SESSION",
                            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
                            fontWeight = FontWeight.Bold,
                            color = SEUBentoTextGray.copy(alpha = 0.7f)
                        )
                        Text(
                            text = "English & Mathematics",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = SEUBentoDarkBlue
                        )
                    }
                }
                Text("➔", fontWeight = FontWeight.Bold, color = SEUBentoBlue, fontSize = 18.sp)
            }
        }

        // Key Accolades (Quick visual specs)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            InfoFeatureCard(
                icon = Icons.Default.Star,
                title = "Ranked #1",
                subtitle = "by QS 2024 with MIT Edge",
                modifier = Modifier.weight(1f)
            )
            InfoFeatureCard(
                icon = Icons.Default.Business,
                title = "Ranked #3",
                subtitle = "Europe's Business in Georgia",
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            InfoFeatureCard(
                icon = Icons.Default.Work,
                title = "84%",
                subtitle = "Graduates Employed in 4 Months",
                modifier = Modifier.weight(1f)
            )
            InfoFeatureCard(
                icon = Icons.Default.FlightTakeoff,
                title = "MIT Tour",
                subtitle = "Fully Funded Annual Travel",
                modifier = Modifier.weight(1f)
            )
        }

        // Section: The MIT Collaboration
        SectionTitle(title = "MIT Collaboration Paradigm")
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SEUBentoBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                BulletPoint(
                    boldPrefix = "Exclusive Alliance: ",
                    text = "This allows SEU students to travel annually to MIT's campus in Massachusetts, USA with full funding for unparalleled exposure to cutting-edge research and networking."
                )
                BulletPoint(
                    boldPrefix = "教授 level training: ",
                    text = "IT and Business School faculties receive rigorous instruction at the MIT Entrepreneurship Center, bringing global best-practices straight to your Tbilisi classroom."
                )
                BulletPoint(
                    boldPrefix = "International Accelerator: ",
                    text = "Launch transformative entrepreneurship ideas inside the unique accelerator created in collaboration with the Martin Trust Center for MIT Entrepreneurship."
                )
            }
        }

        // Section: Programs Offered
        SectionTitle(title = "Academic Degrees Catalog")
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SEUBentoBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Undergraduate Programs",
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                DegreeBadgeList(
                    degrees = listOf(
                        "BS - Data Science & Artificial Intelligence",
                        "BS - Information Technology",
                        "BBA - Global Business Management",
                        "BBA - Business Management & Digital Technology"
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = Color(0xFFE2E8F0))
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Postgraduate Master's Programs",
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                DegreeBadgeList(
                    degrees = listOf(
                        "MS - Data Science",
                        "MS - Artificial Intelligence",
                        "MS - FinTech",
                        "MS - Business Analytics",
                        "MBA (General)",
                        "Executive MBA"
                    )
                )
            }
        }

        // Section: Study in Georgia & Living Cost
        SectionTitle(title = "Why Study in Georgia, Europe?")
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SEUBentoBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                BulletPoint(
                    boldPrefix = "Legal Part-Time Job: ",
                    text = "Students are legally permitted to work part-time for up to 20 hours a week to support themselves."
                )
                BulletPoint(
                    boldPrefix = "Affordable Living Costs: ",
                    text = "Expected expenditures range from only ₹26,000 to ₹35,000 monthly (inclusive of premium accommodation and diverse Indian food options)."
                )
                BulletPoint(
                    boldPrefix = "Secure ATMIA Hostels: ",
                    text = "SEU's global partner ATMIA maintains fully furnished, air-conditioned, high-tech student hostels, supplying delicious Indian meals daily."
                )
            }
        }

        // Section: Admission Partners In India
        SectionTitle(title = "Authorized Support Center (India)")
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SEUBentoBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Invicta Career Consultancy Pvt. Ltd.",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Official South Asia Admission Partner",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Vijayawada (AP) & Madhapur (Telangana)",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Phone,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "+91 91771 23427 | +91 96185 79555",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Scholarships available up to ₹11 Lakhs for high-achieving applicants on the SAT Talent Test!",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun InfoFeatureCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SEUBentoBorder)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(SEUBentoLightBlue.copy(alpha = 0.4f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = SEUBentoBlue,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.bodyMedium,
                color = SEUBentoDarkBlue,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = SEUBentoTextGray,
                textAlign = TextAlign.Center,
                minLines = 2,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title.uppercase(),
        style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 1.2.sp),
        fontWeight = FontWeight.ExtraBold,
        color = SEUBentoTextGray,
        modifier = Modifier.padding(top = 16.dp, bottom = 6.dp)
    )
}

@Composable
fun BulletPoint(boldPrefix: String, text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "•",
            color = MaterialTheme.colorScheme.secondary,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )
        Text(
            text = buildString {
                append(boldPrefix)
                append(text)
            },
            style = MaterialTheme.typography.bodyMedium,
            color = TextDark,
            lineHeight = 20.sp
        )
    }
}

@Composable
fun DegreeBadgeList(degrees: List<String>) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        degrees.forEach { degree ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = degree,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextDark
                )
            }
        }
    }
}


// ==========================================
// 2. EXAM SCREEN: ENROLLMENT FORM + ACTIVE TEST
// ==========================================
@Composable
fun ExamScreen(
    viewModel: ExamViewModel,
    modifier: Modifier = Modifier
) {
    val isRunning by viewModel.isExamRunning.collectAsStateWithLifecycle()
    val showTerms by viewModel.showTermsDialog.collectAsStateWithLifecycle()
    val showThankYou by viewModel.showThankYouDialog.collectAsStateWithLifecycle()

    val regName by viewModel.regName.collectAsStateWithLifecycle()
    val regPhone by viewModel.regPhone.collectAsStateWithLifecycle()

    var validationError by remember { mutableStateOf<String?>(null) }
    var userCheatingAgreed by remember { mutableStateOf(false) }

    Box(modifier = modifier.fillMaxSize()) {
        if (!isRunning) {
            // State A: Show Registration and Instructions Setup
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(SEUBentoBackground)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, SEUBentoBorder)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Assignment,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(28.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "SEU Talent Admission Test",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "This exam evaluates academic proficiency for matching scholarship offers up to ₹11 Lakhs at Georgia National University SEU.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    }
                }

                // Instructions Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, SEUBentoBorder)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "OFFICIAL REGULATION CRITERIA",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )
                        ExamInstructionRow(icon = Icons.Default.Timer, bold = "Duration: ", text = "40 Minutes Countdown.")
                        ExamInstructionRow(icon = Icons.Default.ListAlt, bold = "Structure: ", text = "30 Multiple Choice Questions (MCQ format).")
                        ExamInstructionRow(icon = Icons.Default.Translate, bold = "Subject Split: ", text = "15 English & 15 Math Questions.")
                        ExamInstructionRow(icon = Icons.Default.Check, bold = "Scoring Policy: ", text = "One correct answer will give you one mark and no negative marking.")
                        ExamInstructionRow(icon = Icons.Default.VisibilityOff, bold = "Scoring: ", text = "Your final mark is hidden immediately from you and submitted directly to Georgia National University SEU Admissions Faculty.")
                    }
                }

                // Registration Form Fields Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, SEUBentoBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "ENTER CANDIDATE INFORMATION",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        OutlinedTextField(
                            value = regName,
                            onValueChange = { viewModel.updateRegName(it) },
                            label = { Text("Full Name") },
                            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("candidate_name_input"),
                            shape = RoundedCornerShape(8.dp),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = regPhone,
                            onValueChange = { viewModel.updateRegPhone(it) },
                            label = { Text("Contact Phone Number") },
                            leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("candidate_phone_input"),
                            shape = RoundedCornerShape(8.dp),
                            singleLine = true
                        )

                        validationError?.let {
                            Text(
                                text = it,
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        val isInputValid = regName.trim().isNotEmpty() && regPhone.trim().length >= 10

                        val infiniteTransition = rememberInfiniteTransition(label = "blink")
                        val blinkAlpha by infiniteTransition.animateFloat(
                            initialValue = 0.3f,
                            targetValue = 1.0f,
                            animationSpec = infiniteRepeatable(
                                animation = tween(1000, easing = FastOutSlowInEasing),
                                repeatMode = RepeatMode.Reverse
                            ),
                            label = "blink_alpha"
                        )
                        val pulseSizeScale by infiniteTransition.animateFloat(
                            initialValue = 1.0f,
                            targetValue = 1.30f,
                            animationSpec = infiniteRepeatable(
                                animation = tween(1000, easing = FastOutSlowInEasing),
                                repeatMode = RepeatMode.Reverse
                            ),
                            label = "pulse_scale"
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            if (isInputValid) {
                                // Status Banner
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(Color(0xFFECFDF5))
                                        .border(1.dp, Color(0xFFA7F3D0), RoundedCornerShape(12.dp))
                                        .padding(12.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = "Success",
                                        tint = Color(0xFF059669),
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "Start Exam Icon is Available Now!",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF065F46)
                                    )
                                }
                            }

                            // Dynamic Unified Start Card (Becomes fully active and pulses when inputs are valid)
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(76.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .let { modifier ->
                                        if (isInputValid) {
                                            modifier.clickable {
                                                validationError = null
                                                viewModel.startExam()
                                            }
                                        } else {
                                            modifier
                                        }
                                    }
                                    .testTag("register_and_read_rules_btn"),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isInputValid) SEUBentoBlue else Color(0xFFF1F5F9)
                                ),
                                border = if (isInputValid) null else BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                elevation = CardDefaults.cardElevation(defaultElevation = if (isInputValid) 4.dp else 0.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(horizontal = 16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                                        Text(
                                            text = "START GEORGIA NATIONAL UNIVERSITY SEU EXAM",
                                            style = MaterialTheme.typography.bodyMedium.copy(letterSpacing = 0.5.sp),
                                            fontWeight = FontWeight.ExtraBold,
                                            color = if (isInputValid) Color.White else SEUBentoTextGray,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = if (isInputValid) "Start icon active! Click to begin (40 mins)" else "Enter full name & 10-digit phone to open",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (isInputValid) Color.White.copy(alpha = 0.85f) else SEUBentoTextGray.copy(alpha = 0.7f),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }

                                    // Glowing / pulsing play circle icon
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier.size(56.dp)
                                    ) {
                                        if (isInputValid) {
                                            // Pulsing / Blinking outer glow ring
                                            Box(
                                                modifier = Modifier
                                                    .size(40.dp)
                                                    .scale(pulseSizeScale)
                                                    .alpha(blinkAlpha)
                                                    .background(Color.White.copy(alpha = 0.35f), CircleShape)
                                            )
                                        }

                                        Box(
                                            modifier = Modifier
                                                .size(44.dp)
                                                .clip(CircleShape)
                                                .background(if (isInputValid) Color.White else Color(0xFFE2E8F0)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = if (isInputValid) Icons.Default.PlayArrow else Icons.Default.Lock,
                                                contentDescription = "Start Icon",
                                                tint = if (isInputValid) SEUBentoBlue else SEUBentoTextGray,
                                                modifier = Modifier.size(26.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            // State B: Active Test Panel
            ActiveExamScreen(viewModel = viewModel)
        }

        // --- A. TERMS AND REGULATIONS AGREEMENT DIALOGUE ---
        if (showTerms) {
            Dialog(onDismissRequest = { viewModel.showTermsDialog.value = false }) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFCBD5E1))
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Gavel,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(28.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Academic Integrity Pact",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        HorizontalDivider(color = Color(0xFFF1F5F9))

                        Text(
                            text = "To maintain rigorous SAT certification standards, you must agree to the following terms and regulations rules:",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            color = TextDark
                        )

                        // Listed agreements
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            HonorRuleItem(text = "There is strictly NO copying or peer cheating of any kind.")
                            HonorRuleItem(text = "No use of supplementary books, reference formulas, or notes.")
                            HonorRuleItem(text = "No secondary devices, internet tabs, phones, or pocket calculators.")
                            HonorRuleItem(text = "The timer is continuous. If you exit the app, the time keeps ticking.")
                        }

                        // Checkbox selection to enable launch
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { userCheatingAgreed = !userCheatingAgreed }
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = userCheatingAgreed,
                                onCheckedChange = { userCheatingAgreed = it },
                                modifier = Modifier.testTag("agree_integrity_checkbox")
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "I solemnly pledge to write this test with complete academic integrity.",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = TextDark
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            OutlinedButton(
                                onClick = { viewModel.showTermsDialog.value = false },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text("Cancel", color = TextSecondary)
                            }

                            Button(
                                onClick = { viewModel.startExam() },
                                enabled = userCheatingAgreed,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("confirm_start_exam_btn"),
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    disabledContainerColor = Color(0xFFCBD5E1)
                                )
                            ) {
                                Text("Start Exam", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }

        // --- B. THANK YOU DIALOGUE (Shown after click submit or timer hits 0) ---
        if (showThankYou) {
            Dialog(onDismissRequest = { viewModel.resetThankYouState() }) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .background(
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                                    CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(36.dp)
                            )
                        }

                        Text(
                            text = "Test Completed Successfully!",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )

                        Text(
                            text = "Thank you! Your responses have been processed securely.\nOur admissions office team will review your merit index and contact you regarding possible scholarships and career program options shortly.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextDark,
                            textAlign = TextAlign.Center,
                            lineHeight = 22.sp
                        )

                        Button(
                            onClick = { viewModel.resetThankYouState() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("thank_you_ok_button"),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("Acknowledge", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ExamInstructionRow(icon: ImageVector, bold: String, text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .padding(top = 2.dp)
                .size(18.dp)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = buildString {
                append(bold)
                append(text)
            },
            style = MaterialTheme.typography.bodyMedium,
            color = TextDark
        )
    }
}

@Composable
fun HonorRuleItem(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Block,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.error,
            modifier = Modifier.size(14.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
        )
    }
}


// ==========================================
// 3. ACTIVE EXAM COMPOSABLE PANEL
// ==========================================
@Composable
fun ActiveExamScreen(
    viewModel: ExamViewModel,
    modifier: Modifier = Modifier
) {
    val questions by viewModel.activeQuestions.collectAsStateWithLifecycle()
    val answers by viewModel.selectedAnswers.collectAsStateWithLifecycle()
    val currentIndex by viewModel.currentQuestionIndex.collectAsStateWithLifecycle()
    val timeLeft by viewModel.timeLeftSeconds.collectAsStateWithLifecycle()

    if (questions.isEmpty()) return

    val currentQuestion = questions[currentIndex]

    // Formatted minutes & seconds
    val minutes = timeLeft / 60
    val seconds = timeLeft % 60
    val timeFormatted = String.format("%02d:%02d", minutes, seconds)
    val isTimeAlarm = timeLeft < 300 // Alert when below 5 minutes left

    var showSubmitConfirmation by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(SEUBentoBackground)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Active Header Block: Timer & Quick Progress Indicator
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SEUBentoBorder)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Timer Indicator
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Timer,
                        contentDescription = null,
                        tint = if (isTimeAlarm) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = timeFormatted,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isTimeAlarm) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                        modifier = Modifier.testTag("exam_timer_display")
                    )
                }

                // Section Label
                Surface(
                    shape = RoundedCornerShape(50),
                    color = if (currentQuestion.category == "Math") Color(0xFFE0F2FE) else Color(0xFFFEE2E2),
                    modifier = Modifier.padding(horizontal = 4.dp)
                ) {
                    Text(
                        text = "${currentQuestion.category.uppercase()} • ${currentQuestion.difficulty}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (currentQuestion.category == "Math") Color(0xFF0369A1) else Color(0xFFB91C1C),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }

                // Submit Button
                Button(
                    onClick = { showSubmitConfirmation = true },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text("Finish Test", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
            }
        }

        // Notification Banner when time is about to expire
        AnimatedVisibility(visible = isTimeAlarm) {
            Surface(
                color = Color(0xFFFEE2E2),
                border = BorderStroke(1.dp, Color(0xFFFCA5A5)),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = "Warning",
                        tint = Color(0xFFB91C1C),
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Time is running out! You have less than 5 minutes remaining. Your test will automatically submit when the timer hits zero.",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF991B1B)
                    )
                }
            }
        }

        // Question tracker item grid (Row)
        Text(
            text = "QUESTION NAVIGATOR",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = TextSecondary
        )

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 4.dp)
        ) {
            items(questions.size) { i ->
                val qId = questions[i].id
                val hasHypotheticalAnswer = answers.containsKey(qId)
                val isActiveIndex = i == currentIndex

                val indicatorColor = when {
                    isActiveIndex -> MaterialTheme.colorScheme.primary
                    hasHypotheticalAnswer -> MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
                    else -> Color.White
                }

                val indicatorBorder = when {
                    isActiveIndex -> BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
                    hasHypotheticalAnswer -> BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f))
                    else -> BorderStroke(1.dp, Color(0xFFCBD5E1))
                }

                val textCol = when {
                    isActiveIndex -> Color.White
                    hasHypotheticalAnswer -> MaterialTheme.colorScheme.primary
                    else -> TextDark
                }

                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(indicatorColor)
                        .clickable { viewModel.jumpToQuestion(i) }
                        .padding(indicatorBorder.width) // simple drawing trick
                        .clip(CircleShape)
                        .then(
                            if (isActiveIndex) Modifier else Modifier.background(Color.White)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    // Re-draw inner background to represent selections correctly
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(indicatorColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = (i + 1).toString(),
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = textCol
                        )
                    }
                }
            }
        }

        // Active Question Plate Card (Scrollable for longer questions)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SEUBentoBorder)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Question numbering & block
                Text(
                    text = "Question ${currentIndex + 1} of ${questions.size}",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = currentQuestion.text,
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextDark,
                    lineHeight = 24.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.fillMaxWidth()
                )

                HorizontalDivider(color = Color(0xFFF1F5F9))

                // Options selectors
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    currentQuestion.options.forEachIndexed { optIndex, optionText ->
                        val letterIdx = when (optIndex) {
                            0 -> "A"
                            1 -> "B"
                            2 -> "C"
                            else -> "D"
                        }

                        val isSelected = answers[currentQuestion.id] == optIndex

                        val animatedBgColor by animateColorAsState(
                            targetValue = if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.08f) else Color.White,
                            label = "opt_bg"
                        )

                        val animatedBorderColor by animateColorAsState(
                            targetValue = if (isSelected) MaterialTheme.colorScheme.primary else SEUBentoBorder,
                            label = "opt_border"
                        )

                        Surface(
                            onClick = { viewModel.selectAnswer(currentQuestion.id, optIndex) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("option_${letterIdx}_selectable"),
                            shape = RoundedCornerShape(8.dp),
                            color = animatedBgColor,
                            border = BorderStroke(if (isSelected) 2.dp else 1.dp, animatedBorderColor),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 12.dp, horizontal = 16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Rounded choice indicator button
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .background(
                                            if (isSelected) MaterialTheme.colorScheme.primary else Color(0xFFF1F5F9),
                                            CircleShape
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = letterIdx,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp,
                                        color = if (isSelected) Color.White else TextSecondary
                                    )
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Text(
                                    text = optionText,
                                    fontSize = 15.sp,
                                    color = TextDark,
                                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Footer buttons: Prev & Next
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = { viewModel.goToPreviousQuestion() },
                enabled = currentIndex > 0,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("prev_question_btn"),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(Icons.Default.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Previous")
            }

            Spacer(modifier = Modifier.width(16.dp))

            if (currentIndex == questions.size - 1) {
                Button(
                    onClick = { showSubmitConfirmation = true },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("submit_exam_finish_btn"),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                ) {
                    Text("Finish Exam", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(Icons.Default.Upload, contentDescription = null, modifier = Modifier.size(16.dp))
                }
            } else {
                Button(
                    onClick = { viewModel.goToNextQuestion() },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("next_question_btn"),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Next")
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(Icons.Default.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                }
            }
        }
    }

    // Confirmation Prompter
    if (showSubmitConfirmation) {
        val totalAnswered = answers.size
        val totalUnanswered = questions.size - totalAnswered

        AlertDialog(
            onDismissRequest = { showSubmitConfirmation = false },
            title = { Text("Submit Exam Paper?") },
            text = {
                Text("You have answered $totalAnswered out of ${questions.size} questions. " +
                        if (totalUnanswered > 0) "There are $totalUnanswered unanswered questions remaining. " else "" +
                        "Once submitted, answers cannot be edited. Your score is automatically logged silently for SEU faculty."
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSubmitConfirmation = false
                        viewModel.submitExam()
                    },
                    modifier = Modifier.testTag("confirm_submit_exam_dialog_btn")
                ) {
                    Text("Submit & Close")
                }
            },
            dismissButton = {
                TextButton(onClick = { showSubmitConfirmation = false }) {
                    Text("Return", color = TextSecondary)
                }
            }
        )
    }
}


// ==========================================
// 4. FACULTY PORTAL: SECURE VIEWS OR LOGS
// ==========================================
@Composable
fun FacultyScreen(
    viewModel: ExamViewModel,
    modifier: Modifier = Modifier
) {
    val isAuthorized by viewModel.isFacultyAuthorized.collectAsStateWithLifecycle()
    val passwordError by viewModel.facultyPasswordError.collectAsStateWithLifecycle()
    val results by viewModel.studentResults.collectAsStateWithLifecycle()

    var usernameInput by remember { mutableStateOf("") }
    var passwordInput by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    var showClearWarning by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(SEUBentoBackground)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (!isAuthorized) {
            // State A: Simple, gorgeous passcode portal page
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 40.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SEUBentoBorder)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(
                                MaterialTheme.colorScheme.secondary.copy(alpha = 0.1f),
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    Text(
                        text = "Faculty Secure Access",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = "Enrollment grades and metrics are classified for authorized Georgia National University SEU faculty reviews only.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary,
                        textAlign = TextAlign.Center
                    )

                    HorizontalDivider(color = Color(0xFFF1F5F9))

                    OutlinedTextField(
                        value = usernameInput,
                        onValueChange = { usernameInput = it },
                        label = { Text("Username") },
                        placeholder = { Text("Enter faculty username") },
                        leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("faculty_username_input"),
                        shape = RoundedCornerShape(8.dp),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = passwordInput,
                        onValueChange = { passwordInput = it },
                        label = { Text("Password") },
                        placeholder = { Text("Enter faculty password") },
                        leadingIcon = { Icon(Icons.Default.VpnKey, contentDescription = null) },
                        trailingIcon = {
                            val img = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(img, contentDescription = null, modifier = Modifier.size(20.dp))
                            }
                        },
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("faculty_password_input"),
                        shape = RoundedCornerShape(8.dp),
                        singleLine = true
                    )

                    passwordError?.let {
                        Text(
                            text = it,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Button(
                        onClick = {
                            val success = viewModel.authenticateFaculty(usernameInput, passwordInput)
                            if (success) {
                                usernameInput = ""
                                passwordInput = "" // Clear fields for safety
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("faculty_login_submit_btn"),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Verify & Unlock Records", fontWeight = FontWeight.Bold)
                    }

                    Text(
                        text = "Credential Hint: Username: 'admin' | Password: 'seu2026'",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        } else {
            // State B: Authorized Faculty Student Grades Dashboard page
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Academic Registry",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "SEU Talent Pool Candidates Tracker",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }

                IconButton(
                    onClick = { viewModel.logoutFaculty() },
                    modifier = Modifier
                        .size(44.dp)
                        .background(Color(0xFFFFECEB), CircleShape)
                        .testTag("faculty_logout_btn")
                ) {
                    Icon(
                        imageVector = Icons.Default.Logout,
                        contentDescription = "Logout",
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // High Level metrics summaries
            MetricsSummaryBar(results = results)

            // Database actions header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "SUBMITTED CANDIDATE EXAMS (${results.size})",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = TextSecondary
                )

                if (results.isNotEmpty()) {
                    TextButton(
                        onClick = { showClearWarning = true },
                        colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error),
                        modifier = Modifier.testTag("faculty_clear_all_btn")
                    ) {
                        Icon(Icons.Default.DeleteSweep, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Clear Database", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            if (results.isEmpty()) {
                // Empty Slate placeholder
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Inbox,
                            contentDescription = null,
                            tint = Color(0xFFCBD5E1),
                            modifier = Modifier.size(56.dp)
                        )
                        Text(
                            text = "No Submissions Registered",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = TextSecondary
                        )
                        Text(
                            text = "Grades will append here instantly once active students conclude tests.",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 24.dp)
                        )
                    }
                }
            } else {
                // Scrollable candidates list
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(results) { item ->
                        CandidateResultItem(
                            result = item,
                            onDelete = { viewModel.deleteResult(item.id) }
                        )
                    }
                }
            }
        }
    }

    if (showClearWarning) {
        AlertDialog(
            onDismissRequest = { showClearWarning = false },
            title = { Text("Wipe Student Records?") },
            text = { Text("Are you absolutely sure you want to flush all student exam result details from internal DB? This is permanent.") },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.clearAllResults()
                        showClearWarning = false
                    },
                    modifier = Modifier.testTag("confirm_wipe_db_btn")
                ) {
                    Text("Wipe All")
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearWarning = false }) {
                    Text("Keep", color = TextSecondary)
                }
            }
        )
    }
}

@Composable
fun MetricsSummaryBar(results: List<StudentResult>) {
    val total = results.size
    val averageStr = if (total > 0) String.format("%.1f", results.map { it.score }.average()) else "--"
    val highestStr = if (total > 0) "${results.maxOf { it.score }} / 30" else "--"

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        SummaryCardMetric(label = "Total Leads", value = total.toString(), modifier = Modifier.weight(1f))
        SummaryCardMetric(label = "Avg Score", value = averageStr, modifier = Modifier.weight(1f))
        SummaryCardMetric(label = "Top Score", value = highestStr, modifier = Modifier.weight(1f))
    }
}

@Composable
fun SummaryCardMetric(label: String, value: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        border = BorderStroke(1.dp, SEUBentoBorder)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = value, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun CandidateResultItem(
    result: StudentResult,
    onDelete: () -> Unit
) {
    val sdf = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())
    val dateString = sdf.format(Date(result.timestamp))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SEUBentoBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = result.studentName,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.bodyLarge,
                        color = TextDark
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(Icons.Default.Phone, contentDescription = null, modifier = Modifier.size(14.dp), tint = TextSecondary)
                    Text(text = result.studentPhone, fontSize = 13.sp, color = TextSecondary)
                }
                Spacer(modifier = Modifier.height(2.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(Icons.Default.DateRange, contentDescription = null, modifier = Modifier.size(14.dp), tint = TextSecondary)
                    Text(text = dateString, fontSize = 12.sp, color = TextSecondary)
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Section specific grades details
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = Color(0xFFF1F5F9),
                        modifier = Modifier.padding(vertical = 2.dp)
                    ) {
                        Text(
                            text = "English Verbal: ${result.englishScore} / 15",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextSecondary,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = Color(0xFFF1F5F9),
                        modifier = Modifier.padding(vertical = 2.dp)
                    ) {
                        Text(
                            text = "Math Quant: ${result.mathScore} / 15",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextSecondary,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Score indicator element
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // Total mark circular badge
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .background(MaterialTheme.colorScheme.primary, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = result.score.toString(),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                }

                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete record",
                        tint = MaterialTheme.colorScheme.error.copy(alpha = 0.7f),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}


