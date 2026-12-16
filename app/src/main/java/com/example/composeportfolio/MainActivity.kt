package com.example.composeportfolio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.GitHub
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF111827)
private val Muted = Color(0xFF64748B)
private val Accent = Color(0xFF6D5DFB)
private val SurfaceSoft = Color(0xFFF4F5FB)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PortfolioApp() }
    }
}

data class Project(
    val title: String,
    val description: String,
    val tags: List<String>,
    val symbol: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PortfolioApp() {
    var selectedTab by remember { mutableStateOf("Home") }
    val projects = listOf(
        Project("TaskFlow", "A simple task manager concept focused on productivity and clean design.",
            listOf("Kotlin", "Jetpack Compose", "UI/UX"), "✓"),
        Project("Weatherly", "A weather app interface with clear forecasts and useful daily summaries.",
            listOf("Android", "API", "Compose"), "☀"),
        Project("StudyBuddy", "A student-focused learning planner for organizing subjects and goals.",
            listOf("Kotlin", "Material 3"), "✎")
    )

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Accent,
            onPrimary = Color.White,
            background = Color(0xFFFAFAFE),
            surface = Color.White,
            onSurface = Ink
        )
    ) {
        Scaffold(
            containerColor = Color(0xFFFAFAFE),
            topBar = {
                TopAppBar(
                    title = {
                        Text("PORTFOLIO", fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 2.sp, fontSize = 16.sp, color = Ink)
                    },
                    actions = {
                        IconButton(onClick = { selectedTab = "Projects" }) {
                            Icon(Icons.Default.Menu, contentDescription = "Projects", tint = Ink)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFFAFAFE))
                )
            },
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    listOf("Home", "Projects", "About").forEach { tab ->
                        NavigationBarItem(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            icon = {
                                Icon(
                                    imageVector = when (tab) {
                                        "Projects" -> Icons.Default.Work
                                        "About" -> Icons.Default.Person
                                        else -> Icons.Default.Language
                                    },
                                    contentDescription = tab
                                )
                            },
                            label = { Text(tab) }
                        )
                    }
                }
            }
        ) { padding ->
            when (selectedTab) {
                "Projects" -> ProjectsScreen(projects, Modifier.padding(padding))
                "About" -> AboutScreen(Modifier.padding(padding))
                else -> HomeScreen(
                    projects = projects,
                    onProjectsClick = { selectedTab = "Projects" },
                    modifier = Modifier.padding(padding)
                )
            }
        }
    }
}

@Composable
fun HomeScreen(projects: List<Project>, onProjectsClick: () -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            HeroCard()
        }
        item {
            SectionHeading("What I do", "A little bit about my skills")
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SkillCard("Android", "App development", Modifier.weight(1f))
                SkillCard("UI Design", "Simple interfaces", Modifier.weight(1f))
            }
        }
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Featured projects", fontSize = 21.sp, fontWeight = FontWeight.Bold, color = Ink)
                    Text("Some things I have been working on", color = Muted, fontSize = 13.sp)
                }
                TextButton(onClick = onProjectsClick) { Text("See all") }
            }
        }
        items(projects.take(2)) { ProjectCard(it) }
        item { ContactCard() }
        item {
            Text("© 2026 Your Name • Made with Jetpack Compose",
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                color = Muted, textAlign = TextAlign.Center, fontSize = 11.sp)
        }
    }
}

@Composable
fun HeroCard() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(Brush.linearGradient(listOf(Color(0xFF191B35), Color(0xFF5144A8), Color(0xFF7669E8))))
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(
            modifier = Modifier.size(68.dp).clip(CircleShape)
                .background(Color.White.copy(alpha = 0.16f)),
            contentAlignment = Alignment.Center
        ) {
            Text("YN", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        }
        Text("HELLO, I'M", color = Color(0xFFC9C4FF), fontSize = 12.sp,
            fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        Text("Your Name", color = Color.White, fontSize = 34.sp,
            fontWeight = FontWeight.ExtraBold, lineHeight = 39.sp)
        Text(
            "Android Developer & Creative Thinker",
            color = Color.White.copy(alpha = 0.85f), fontSize = 16.sp
        )
        Text(
            "I enjoy building useful mobile experiences with Kotlin and Jetpack Compose.",
            color = Color.White.copy(alpha = 0.78f), fontSize = 14.sp, lineHeight = 21.sp
        )
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            AssistChip(
                onClick = {},
                label = { Text("Available for projects", color = Color.White) },
                colors = AssistChipDefaults.assistChipColors(containerColor = Color.White.copy(alpha = 0.15f)),
                border = null
            )
        }
    }
}

@Composable
fun SectionHeading(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(title, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = Ink)
        Text(subtitle, fontSize = 13.sp, color = Muted)
    }
}

@Composable
fun SkillCard(title: String, subtitle: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.clip(RoundedCornerShape(20.dp))
            .background(Color.White).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(Icons.Default.Work, contentDescription = null, tint = Accent)
        Text(title, fontWeight = FontWeight.Bold, color = Ink)
        Text(subtitle, color = Muted, fontSize = 12.sp)
    }
}

@Composable
fun ProjectsScreen(projects: List<Project>, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            SectionHeading("My projects", "A selection of recent work")
        }
        items(projects) { ProjectCard(it) }
    }
}

@Composable
fun ProjectCard(project: Project) {
    Column(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp))
            .background(Color.White).padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(48.dp).clip(RoundedCornerShape(15.dp))
                    .background(Color(0xFFEDEBFF)),
                contentAlignment = Alignment.Center
            ) {
                Text(project.symbol, color = Accent, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Text(project.title, fontWeight = FontWeight.Bold, fontSize = 17.sp, color = Ink)
                Text("Mobile application", color = Muted, fontSize = 12.sp)
            }
        }
        Text(project.description, color = Muted, fontSize = 14.sp, lineHeight = 20.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
            project.tags.forEach { tag ->
                Surface(color = SurfaceSoft, shape = RoundedCornerShape(50)) {
                    Text(tag, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        color = Accent, fontSize = 11.sp, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
fun AboutScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        SectionHeading("About me", "A quick introduction")
        Surface(shape = RoundedCornerShape(22.dp), color = Color.White) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Curious mind. Practical builder.", fontSize = 20.sp,
                    fontWeight = FontWeight.Bold, color = Ink)
                Text(
                    "I'm an aspiring Android developer who likes learning new technologies " +
                        "and turning ideas into useful applications. I focus on readable code, " +
                        "thoughtful layouts and continuous improvement.",
                    color = Muted, fontSize = 14.sp, lineHeight = 22.sp
                )
                Divider(color = SurfaceSoft)
                InfoRow("Main stack", "Kotlin · Jetpack Compose")
                InfoRow("Learning", "Android development")
                InfoRow("Location", "Your City, Uzbekistan")
            }
        }
        SectionHeading("Tools I use", "Technologies and workflow")
        listOf("Kotlin", "Jetpack Compose", "Android Studio", "Git & GitHub").forEach {
            Surface(color = Color.White, shape = RoundedCornerShape(14.dp)) {
                Row(Modifier.fillMaxWidth().padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Link, contentDescription = null, tint = Accent)
                    Spacer(Modifier.width(12.dp))
                    Text(it, color = Ink, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = Muted, fontSize = 13.sp)
        Text(value, color = Ink, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun ContactCard() {
    Column(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp))
            .background(Color.White).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Let's connect", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Ink)
        Text("Have an idea or want to work together? Feel free to reach out.",
            color = Muted, fontSize = 13.sp, lineHeight = 19.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            FilledTonalButton(onClick = {}) {
                Icon(Icons.Default.Email, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text("Email")
            }
            OutlinedButton(onClick = {}) {
                Icon(Icons.Default.GitHub, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text("GitHub")
            }
        }
    }
}
