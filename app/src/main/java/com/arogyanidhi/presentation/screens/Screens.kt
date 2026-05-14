package com.arogyanidhi.presentation.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.arogyanidhi.domain.BplStatus
import com.arogyanidhi.domain.EligibilityResult
import com.arogyanidhi.domain.Hospital
import com.arogyanidhi.domain.Importance
import com.arogyanidhi.presentation.theme.ArogyaCoral
import com.arogyanidhi.presentation.theme.ArogyaGreen
import com.arogyanidhi.presentation.viewmodel.HospitalViewModel
import com.arogyanidhi.presentation.viewmodel.QuizViewModel
import com.arogyanidhi.presentation.viewmodel.ResultsViewModel
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onDone: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(1300)
        onDone()
    }
    Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.primary), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(18.dp)) {
            Surface(shape = CircleShape, color = Color.White.copy(alpha = 0.16f), modifier = Modifier.size(112.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.HealthAndSafety, null, tint = Color.White, modifier = Modifier.size(72.dp))
                }
            }
            Text("Arogya-Nidhi", color = Color.White, style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
            Text("Healthcare scheme support", color = Color.White.copy(alpha = 0.9f), style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
fun OnboardingScreen(onStart: () -> Unit) {
    AppScaffold(title = "Arogya-Nidhi", showBack = false) {
        LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(20.dp)) {
            item {
                HeroCard(
                    icon = Icons.Default.HealthAndSafety,
                    title = "Find healthcare schemes you can use",
                    body = "Answer five simple questions. The app works offline and shows documents and hospitals near you."
                )
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    TrustPill("Offline")
                    TrustPill("English")
                    TrustPill("Simple")
                }
            }
            item {
                Button(onClick = onStart, modifier = Modifier.fillMaxWidth().height(56.dp), shape = RoundedCornerShape(8.dp)) {
                    Icon(Icons.Default.Quiz, null)
                    Spacer(Modifier.width(10.dp))
                    Text("Get Started")
                }
            }
        }
    }
}

@Composable
fun HomeScreen(
    onQuiz: () -> Unit,
    onResults: () -> Unit,
    onDocuments: () -> Unit,
    onHospitals: () -> Unit,
    onProfile: () -> Unit
) {
    AppScaffold(title = "Welcome, Sharvani", showBack = false, actions = {
        IconButton(onClick = onProfile) { Icon(Icons.Default.Person, contentDescription = "Profile") }
    }) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxSize()) {
            item { Text("What would you like to do today?", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold) }
            item { ActionCard(Icons.Default.Quiz, "Start Eligibility Quiz", "5 questions to check matching schemes", onQuiz, primary = true) }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    MiniAction(Icons.Default.Assignment, "Previous Results", onResults, Modifier.weight(1f))
                    MiniAction(Icons.Default.Description, "Documents", onDocuments, Modifier.weight(1f))
                }
            }
            item { ActionCard(Icons.Default.LocalHospital, "Hospital Near Me", "Search empaneled hospitals by name or district", onHospitals) }
            item { InfoPanel("Recent activity", "No saved quiz yet. Start the eligibility quiz and your results will appear here.") }
        }
    }
}

@Composable
fun QuizScreen(viewModel: QuizViewModel, onBack: () -> Unit, onResults: () -> Unit) {
    val state by viewModel.state.collectAsState()
    AppScaffold(title = "Eligibility Quiz", onBack = onBack) {
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(18.dp)) {
            LinearProgressIndicator(progress = { (state.step + 1) / 5f }, modifier = Modifier.fillMaxWidth().height(8.dp))
            Text("Step ${state.step + 1} of 5", color = MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.SemiBold)
            Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    when (state.step) {
                        0 -> {
                            QuestionTitle("Household income")
                            OutlinedTextField(state.income, viewModel::updateIncome, label = { Text("Annual income in rupees") }, supportingText = { Text("Example: 250000") }, modifier = Modifier.fillMaxWidth())
                        }
                        1 -> {
                            QuestionTitle("Occupation")
                            listOf("Farmer", "Daily wage laborer", "Self-employed", "Unorganized worker", "Homemaker").forEach {
                                ChoiceChip(it, state.occupation == it) { viewModel.updateOccupation(it) }
                            }
                        }
                        2 -> {
                            QuestionTitle("BPL status")
                            BplStatus.entries.forEach { ChoiceChip(it.name, state.bplStatus == it) { viewModel.updateBplStatus(it) } }
                        }
                        3 -> {
                            QuestionTitle("Family size")
                            Text("${state.familySize} members", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
                            Slider(state.familySize.toFloat(), { viewModel.updateFamilySize(it.toInt()) }, valueRange = 1f..12f, steps = 10)
                        }
                        else -> {
                            QuestionTitle("Family head details")
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                listOf("Female", "Male", "Other").forEach {
                                    FilterChip(selected = state.gender == it, onClick = { viewModel.updateGender(it) }, label = { Text(it) })
                                }
                            }
                            OutlinedTextField(state.age, viewModel::updateAge, label = { Text("Age") }, modifier = Modifier.fillMaxWidth())
                            OutlinedTextField(state.district, viewModel::updateDistrict, label = { Text("District") }, modifier = Modifier.fillMaxWidth())
                        }
                    }
                }
            }
            Spacer(Modifier.weight(1f))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(viewModel::previous, enabled = state.step > 0, modifier = Modifier.weight(1f).height(56.dp)) { Text("Previous") }
                Button(
                    onClick = {
                        if (state.step < 4) viewModel.next() else {
                            viewModel.submit()
                            onResults()
                        }
                    },
                    modifier = Modifier.weight(1f).height(56.dp)
                ) { Text(if (state.step < 4) "Next" else "Submit") }
            }
        }
    }
}

@Composable
fun ResultsScreen(viewModel: ResultsViewModel, onBack: () -> Unit, onDocuments: () -> Unit, onHospitals: () -> Unit) {
    val results by viewModel.results.collectAsState()
    val eligible = results.filter { it.isEligible }
    AppScaffold(title = "Your Results", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxSize()) {
            item { ResultHeader(eligible.size) }
            if (results.isEmpty()) item { InfoPanel("No results yet", "Complete the eligibility quiz to generate your recommended healthcare schemes.") }
            items(results) { SchemeResultCard(it, onDocuments, onHospitals) }
        }
    }
}

@Composable
fun DocumentChecklistScreen(viewModel: ResultsViewModel, onBack: () -> Unit) {
    val documents = viewModel.documents()
    val checked = remember { mutableStateMapOf<String, Boolean>() }
    AppScaffold(title = "Documents", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxSize()) {
            if (documents.isEmpty()) item { InfoPanel("No checklist yet", "Generate quiz results first. Your scheme-wise documents will appear here.") }
            documents.forEach { (scheme, docs) ->
                item {
                    Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(scheme.nameEn, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                            docs.forEach { doc ->
                                val key = "${scheme.id}-${doc.nameEn}"
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Checkbox(checked[key] == true, onCheckedChange = { checked[key] = it })
                                    Column(Modifier.weight(1f)) {
                                        Text(doc.nameEn, fontWeight = FontWeight.SemiBold)
                                    }
                                    ImportanceChip(doc.importance)
                                }
                            }
                        }
                    }
                }
            }
            item {
                Button(onClick = { }, modifier = Modifier.fillMaxWidth().height(56.dp)) {
                    Icon(Icons.Default.Share, null)
                    Spacer(Modifier.width(8.dp))
                    Text("Share checklist")
                }
            }
        }
    }
}

@Composable
fun HospitalFinderScreen(viewModel: HospitalViewModel, onBack: () -> Unit) {
    val query by viewModel.query.collectAsState()
    AppScaffold(title = "Hospitals", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp), modifier = Modifier.fillMaxSize()) {
            item {
                OutlinedTextField(query, viewModel::updateQuery, label = { Text("Search hospital or district") }, leadingIcon = { Icon(Icons.Default.LocationOn, null) }, modifier = Modifier.fillMaxWidth())
            }
            item { MapPlaceholder() }
            items(viewModel.hospitals()) { HospitalCard(it) }
        }
    }
}

@Composable
fun ProfileScreen(onBack: () -> Unit) {
    AppScaffold(title = "Profile", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxSize()) {
            item { InfoPanel("Saved user", "Sharvani\nPreferred language: English\nProfile completion: Ready for quiz") }
            item { ActionCard(Icons.Default.Description, "Privacy", "Clear local quiz data whenever needed", onClick = {}) }
            item { InfoPanel("About", "Arogya-Nidhi helps families understand healthcare scheme eligibility. It is guidance only; final approval is handled by official scheme authorities.") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppScaffold(
    title: String,
    showBack: Boolean = true,
    onBack: (() -> Unit)? = null,
    actions: @Composable () -> Unit = {},
    content: @Composable () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title, maxLines = 1, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    if (showBack && onBack != null) IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
                },
                actions = { actions() },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding -> Box(Modifier.padding(padding).padding(20.dp)) { content() } }
}

@Composable
private fun HeroCard(icon: ImageVector, title: String, body: String) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary), shape = RoundedCornerShape(20.dp)) {
        Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Icon(icon, null, tint = Color.White, modifier = Modifier.size(56.dp))
            Text(title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = Color.White)
            Text(body, style = MaterialTheme.typography.bodyLarge, color = Color.White.copy(alpha = 0.9f))
        }
    }
}

@Composable
private fun TrustPill(en: String) {
    Surface(shape = RoundedCornerShape(8.dp), color = Color.White, modifier = Modifier.border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f), RoundedCornerShape(8.dp))) {
        Column(Modifier.padding(horizontal = 12.dp, vertical = 10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(en, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun ActionCard(icon: ImageVector, title: String, body: String, onClick: () -> Unit, primary: Boolean = false) {
    Card(onClick = onClick, shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = if (primary) MaterialTheme.colorScheme.primary else Color.White)) {
        Row(Modifier.fillMaxWidth().padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = if (primary) Color.White else MaterialTheme.colorScheme.primary, modifier = Modifier.size(42.dp))
            Spacer(Modifier.width(16.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, color = if (primary) Color.White else MaterialTheme.colorScheme.onSurface, style = MaterialTheme.typography.titleLarge)
                Text(body, color = if (primary) Color.White.copy(alpha = 0.88f) else MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun MiniAction(icon: ImageVector, title: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(onClick = onClick, modifier = modifier.height(136.dp), shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(36.dp))
            Text(title, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun InfoPanel(title: String, body: String) {
    Surface(shape = RoundedCornerShape(16.dp), color = Color.White, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
            Text(body, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun QuestionTitle(en: String) {
    Column {
        Text(en, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ChoiceChip(text: String, selected: Boolean, onClick: () -> Unit) {
    FilterChip(selected = selected, onClick = onClick, label = { Text(text, modifier = Modifier.padding(vertical = 6.dp)) }, modifier = Modifier.fillMaxWidth())
}

@Composable
private fun ResultHeader(count: Int) {
    Surface(color = ArogyaGreen, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF005316), modifier = Modifier.size(38.dp))
            Spacer(Modifier.width(12.dp))
            Column {
                Text("You are eligible for $count schemes", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge, color = Color(0xFF005316))
                Text("Generated locally from your quiz answers", color = Color(0xFF005316))
            }
        }
    }
}

@Composable
private fun SchemeResultCard(result: EligibilityResult, onDocuments: () -> Unit, onHospitals: () -> Unit) {
    Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Icon(Icons.Default.HealthAndSafety, null, tint = if (result.isEligible) MaterialTheme.colorScheme.primary else ArogyaCoral, modifier = Modifier.size(42.dp))
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(result.scheme.nameEn, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                }
                AssistChip(onClick = {}, label = { Text("${result.score.toInt()}%") })
            }
            Text(result.reason)
            result.matchedCriteria.take(3).forEach { Text("Matched: $it", color = Color(0xFF005316)) }
            AnimatedVisibility(result.isEligible) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(onClick = onHospitals, modifier = Modifier.weight(1f)) { Text("Hospitals") }
                    Button(onClick = onDocuments, modifier = Modifier.weight(1f)) { Text("Docs") }
                }
            }
        }
    }
}

@Composable
private fun ImportanceChip(importance: Importance) {
    val color = when (importance) {
        Importance.Mandatory -> ArogyaCoral
        Importance.Recommended -> MaterialTheme.colorScheme.primaryContainer
        Importance.Optional -> MaterialTheme.colorScheme.surfaceVariant
    }
    Surface(shape = RoundedCornerShape(8.dp), color = color.copy(alpha = 0.28f)) {
        Text(importance.name, modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp), style = MaterialTheme.typography.labelSmall)
    }
}

@Composable
private fun MapPlaceholder() {
    Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.primaryContainer, modifier = Modifier.fillMaxWidth().height(180.dp)) {
        Box(contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.LocationOn, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(48.dp))
                Text("Map view ready for Google Maps key", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text("List below works offline", color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
private fun HospitalCard(hospital: Hospital) {
    Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(hospital.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("${hospital.address}, ${hospital.district}", color = MaterialTheme.colorScheme.onSurfaceVariant)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Phone, null, tint = MaterialTheme.colorScheme.primary)
                Text(hospital.phoneNumber)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AssistChip(onClick = {}, label = { Text("Schemes: ${hospital.acceptedSchemeIds.joinToString()}") })
                hospital.rating?.let { AssistChip(onClick = {}, label = { Text("Rating $it") }) }
            }
        }
    }
}
