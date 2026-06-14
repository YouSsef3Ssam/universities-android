package com.dge.universities.task.feature.main.presentation.ui.main

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.dge.universities.task.core.ui.foundation.theme.UniversityTheme
import com.dge.universities.task.feature.main.presentation.ui.main.composables.MainNavGraph

@Composable
fun MainScreen(navController: NavHostController = rememberNavController()) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = UniversityTheme.colors.base.background,
        topBar = { },
        bottomBar = { },
    ) { paddingValues ->
        MainNavGraph(
            modifier = Modifier.padding(bottom = paddingValues.calculateBottomPadding()),
            navController = navController,
        )
    }
}
