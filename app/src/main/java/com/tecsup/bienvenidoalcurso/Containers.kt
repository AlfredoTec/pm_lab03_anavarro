package com.tecsup.bienvenidoalcurso

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.layoutId
import androidx.compose.ui.tooling.preview.Preview
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.ConstraintSet

// ========== CONTENEDORES ==========

@Preview(showBackground = true)
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun MyTests() {
    var text by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Demo de Componentes Compose") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* Acción */ }
            ) {
                Icon(Icons.Default.Favorite, contentDescription = "Favorito")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // LazyColumn
            Text("LazyColumn Example", style = MaterialTheme.typography.headlineMedium)
            MyLazyColumn()

            // LazyRow
            Text("LazyRow Example", style = MaterialTheme.typography.headlineMedium)
            MyLazyRow()

            // Grid
            Text("Grid Example", style = MaterialTheme.typography.headlineMedium)
            MyGrid()

            // ConstraintLayout
            Text("ConstraintLayout Example", style = MaterialTheme.typography.headlineMedium)
            MyConstraintLayoutWithConstraintSet()

            // Surface
            Text("Surface Example", style = MaterialTheme.typography.headlineMedium)
            MySurface()

            // Chip
            Text("Chip Example", style = MaterialTheme.typography.headlineMedium)
            MyChip()

            // BackdropScaffold (simulado)
            Text("BackdropScaffold Example", style = MaterialTheme.typography.headlineMedium)
            MyBackdropScaffold()

            // FlowRow
            Text("FlowRow Example", style = MaterialTheme.typography.headlineMedium)
            MyFlowRow()

            // FlowColumn
            Text("FlowColumn Example", style = MaterialTheme.typography.headlineMedium)
            MyFlowColumn()

            // Scaffold Content (simulado)
            Text("Scaffold Content Example", style = MaterialTheme.typography.headlineMedium)
            ScaffoldContentExample(text, onTextChange = { text = it })
        }
    }
}

@Composable
fun MyLazyColumn() {
    val listOfItems = listOf("Item 1", "Item 2", "Item 3", "Item 4")

    LazyColumn(
        modifier = Modifier.height(200.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(listOfItems) { item ->
            Text(
                text = item,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )
        }
    }
}

@Composable
fun MyLazyRow() {
    val items = listOf("A", "B", "C", "D", "E")

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items) { item ->
            Card(
                modifier = Modifier
                    .width(100.dp)
                    .height(50.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text(
                    text = item,
                    modifier = Modifier
                        .fillMaxSize()
                        .wrapContentSize(Alignment.Center)
                )
            }
        }
    }
}

@Composable
fun MyGrid() {
    val items = List(12) { "Item ${it + 1}" }

    LazyVerticalGrid(
        modifier = Modifier.height(300.dp),
        columns = GridCells.Fixed(3),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items.size) { index ->
            Card(
                modifier = Modifier.height(100.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Text(
                    text = items[index],
                    modifier = Modifier
                        .fillMaxSize()
                        .wrapContentSize(Alignment.Center)
                )
            }
        }
    }
}

@Composable
fun MyConstraintLayoutWithConstraintSet() {
    val constraintSet = ConstraintSet {
        val text1 = createRefFor("text1")
        val text2 = createRefFor("text2")
        val button = createRefFor("button")

        constrain(text1) {
            top.linkTo(parent.top, 16.dp)
            start.linkTo(parent.start)
            end.linkTo(parent.end)
        }
        constrain(text2) {
            bottom.linkTo(parent.bottom, 16.dp)
            start.linkTo(parent.start)
            end.linkTo(parent.end)
        }
        constrain(button) {
            centerHorizontallyTo(parent)
            centerVerticallyTo(parent)
        }
    }

    ConstraintLayout(
        constraintSet = constraintSet,
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
    ) {
        Text(
            text = "Texto Superior",
            modifier = Modifier.layoutId("text1")
        )

        Text(
            text = "Texto Inferior",
            modifier = Modifier.layoutId("text2")
        )

        Button(
            onClick = { /* Acción */ },
            modifier = Modifier.layoutId("button")
        ) {
            Text("Botón Central")
        }
    }
}

@Composable
fun MySurface() {
    Surface(
        modifier = Modifier
            .size(200.dp)
            .padding(16.dp),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.primaryContainer,
        tonalElevation = 8.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Surface Example", style = MaterialTheme.typography.headlineSmall)
            Text("Contenido dentro de Surface")
        }
    }
}

@Composable
fun MyChip() {
    var selected by remember { mutableStateOf(false) }

    FilterChip(
        selected = selected,
        onClick = { selected = !selected },
        label = { Text("Filtro Chip") },
        leadingIcon = if (selected) {
            { Icon(Icons.Default.Favorite, contentDescription = null) }
        } else {
            null
        }
    )
}

@Composable
fun MyBackdropScaffold() {
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
    ) {
        // Back layer (content behind)
        if (expanded) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.4f),
                color = MaterialTheme.colorScheme.secondaryContainer
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Back Layer Content", style = MaterialTheme.typography.headlineMedium)
                    Button(onClick = { expanded = false }) {
                        Text("Cerrar")
                    }
                }
            }
        }

        // Front layer
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .weight(if (expanded) 0.6f else 1f),
            color = MaterialTheme.colorScheme.primaryContainer
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Front Layer Content", style = MaterialTheme.typography.headlineSmall)
                Button(onClick = { expanded = true }) {
                    Text("Abrir Back Layer")
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MyFlowRow() {
    val tags = listOf("Kotlin", "Compose", "Android", "Jetpack", "Material3", "UI")

    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        tags.forEach { tag ->
            SuggestionChip(
                onClick = { /* Acción */ },
                label = { Text(tag) }
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MyFlowColumn() {
    FlowColumn(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        repeat(10) { index ->
            Card(
                modifier = Modifier
                    .width(100.dp)
                    .height(50.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
            ) {
                Text(
                    text = "Item $index",
                    modifier = Modifier
                        .fillMaxSize()
                        .wrapContentSize(Alignment.Center)
                )
            }
        }
    }
}

@Composable
fun ScaffoldContentExample(text: String, onTextChange: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = text,
            onValueChange = onTextChange,
            label = { Text("Escribe algo") },
            modifier = Modifier.fillMaxWidth()
        )
    }
}