package com.okuloj.baseandroid.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.okuloj.baseandroid.domain.model.GrammarAnalysis
import com.okuloj.baseandroid.domain.model.Lesson
import com.okuloj.baseandroid.domain.model.SentenceComponent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonDetailScreen(
    uiState: LessonListUiState,
    lessonId: Int,
    onBackClick: () -> Unit,
    onRetryClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Lesson detail") },
                navigationIcon = {
                    TextButton(onClick = onBackClick) {
                        Text(text = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        when (uiState) {
            LessonListUiState.Loading -> LoadingContent(modifier = Modifier.padding(innerPadding))
            is LessonListUiState.Error ->
                ErrorContent(
                    message = uiState.message,
                    onRetryClick = onRetryClick,
                    modifier = Modifier.padding(innerPadding)
                )

            is LessonListUiState.Success -> {
                val lesson = uiState.lessons.firstOrNull { it.id == lessonId }
                if (lesson == null) {
                    ErrorContent(
                        message = "Lesson not found",
                        onRetryClick = onRetryClick,
                        modifier = Modifier.padding(innerPadding)
                    )
                } else {
                    LessonDetailContent(
                        lesson = lesson,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
private fun LessonDetailContent(
    lesson: Lesson,
    modifier: Modifier = Modifier
) {
    Column(
        modifier =
        modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = lesson.title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = lesson.level,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }

        AudioPlaceholder()

        SectionCard(title = "Transcript") {
            Text(
                text = lesson.fullText,
                style = MaterialTheme.typography.bodyLarge
            )
        }

        lesson.grammarAnalysis.forEach { analysis ->
            GrammarAnalysisCard(analysis = analysis)
        }
    }
}

@Composable
private fun AudioPlaceholder() {
    Card(
        colors =
        CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Row(
            modifier =
            Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Audio controls",
                style = MaterialTheme.typography.titleMedium
            )
            Button(enabled = false, onClick = {}) {
                Text(text = "Play")
            }
        }
    }
}

@Composable
private fun SectionCard(
    title: String,
    content: @Composable () -> Unit
) {
    Card {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            content()
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun GrammarAnalysisCard(analysis: GrammarAnalysis) {
    SectionCard(title = analysis.sentence) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            analysis.components.forEach { component ->
                SentenceComponentChip(component = component)
            }
        }
    }
}

@Composable
private fun SentenceComponentChip(component: SentenceComponent) {
    AssistChip(
        onClick = {},
        label = {
            Column {
                Text(
                    text = component.word,
                    fontWeight = FontWeight.SemiBold
                )
                Text(text = "${component.type} - ${component.role}")
            }
        }
    )
}

