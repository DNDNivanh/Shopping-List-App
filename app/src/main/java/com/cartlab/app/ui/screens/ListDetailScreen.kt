package com.cartlab.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.outlined.CleaningServices
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cartlab.app.data.model.ShoppingItem
import com.cartlab.app.ui.components.AddItemSheet
import com.cartlab.app.ui.components.ItemRow
import com.cartlab.app.ui.theme.IOSBlue
import com.cartlab.app.ui.theme.IOSGreen
import com.cartlab.app.ui.theme.IOSRed
import com.cartlab.app.ui.theme.IOSSecondaryLabel
import com.cartlab.app.ui.theme.ProgressTrack
import com.cartlab.app.viewmodel.ListDetailViewModel

@Composable
fun ListDetailScreen(
    listId: Long,
    viewModel: ListDetailViewModel,
    onBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    var showAddItemSheet by remember { mutableStateOf(false) }
    var showCompleted by remember { mutableStateOf(true) }

    LaunchedEffect(listId) {
        viewModel.loadList(listId)
    }

    val list = uiState.list

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showAddItemSheet = true },
                shape = RoundedCornerShape(16.dp),
                containerColor = IOSBlue,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Item")
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    "Add Item",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )
            }
        },
        containerColor = Color(0xFFF2F2F7)
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Header
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(horizontal = 16.dp)
                ) {
                    Spacer(modifier = Modifier.height(8.dp))

                    // Top bar
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = onBack) {
                            Icon(
                                Icons.Default.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.Black
                            )
                        }

                        IconButton(onClick = { /* Sort/filter */ }) {
                            Icon(
                                Icons.Outlined.CleaningServices,
                                contentDescription = "Options",
                                tint = IOSBlue
                            )
                        }
                    }

                    // List info
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(vertical = 4.dp)
                    ) {
                        if (list != null) {
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .background(
                                        Color(list.colorHex).copy(alpha = 0.12f),
                                        RoundedCornerShape(14.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = list.icon,
                                    fontSize = 28.sp
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column {
                                Text(
                                    text = list.name,
                                    style = MaterialTheme.typography.headlineLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${uiState.totalItems} items \u00B7 ${uiState.completedCount} completed",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = IOSSecondaryLabel
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Progress
                    val progressColor = if (list != null) Color(list.colorHex) else IOSBlue
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${uiState.progressPercent}%",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = progressColor
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "complete",
                            style = MaterialTheme.typography.bodyMedium,
                            color = IOSSecondaryLabel
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    LinearProgressIndicator(
                        progress = { uiState.progressPercent / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = progressColor,
                        trackColor = ProgressTrack
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            // "To Buy" section
            if (uiState.toBuyItems.isNotEmpty()) {
                item {
                    Text(
                        text = "To Buy",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = IOSSecondaryLabel,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }

                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column {
                            uiState.toBuyItems.forEachIndexed { index, item ->
                                SwipeToDeleteItem(
                                    item = item,
                                    onToggle = { viewModel.toggleItemCompleted(item) },
                                    onIncrement = { viewModel.incrementQuantity(item) },
                                    onDecrement = { viewModel.decrementQuantity(item) },
                                    onDelete = { viewModel.deleteItem(item) }
                                )
                                if (index < uiState.toBuyItems.lastIndex) {
                                    HorizontalDivider(
                                        modifier = Modifier.padding(start = 84.dp),
                                        color = Color(0xFFF2F2F7)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // "Completed" section
            if (uiState.completedItems.isNotEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                            .clickable { showCompleted = !showCompleted },
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Completed",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = IOSSecondaryLabel
                        )

                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .background(IOSGreen.copy(alpha = 0.15f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${uiState.completedCount}",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = IOSGreen
                            )
                        }
                    }
                }

                if (showCompleted) {
                    item {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp)
                                .animateContentSize(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                        ) {
                            Column {
                                uiState.completedItems.forEachIndexed { index, item ->
                                    SwipeToDeleteItem(
                                        item = item,
                                        onToggle = { viewModel.toggleItemCompleted(item) },
                                        onIncrement = { viewModel.incrementQuantity(item) },
                                        onDecrement = { viewModel.decrementQuantity(item) },
                                        onDelete = { viewModel.deleteItem(item) }
                                    )
                                    if (index < uiState.completedItems.lastIndex) {
                                        HorizontalDivider(
                                            modifier = Modifier.padding(start = 84.dp),
                                            color = Color(0xFFF2F2F7)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Bottom spacing for FAB
            item {
                Spacer(modifier = Modifier.height(96.dp))
            }
        }
    }

    if (showAddItemSheet) {
        AddItemSheet(
            onDismiss = { showAddItemSheet = false },
            onAddItem = { name, category, imagePath ->
                viewModel.addItem(name, category, imagePath = imagePath)
            }
        )
    }
}

@Composable
private fun SwipeToDeleteItem(
    item: ShoppingItem,
    onToggle: () -> Unit,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    onDelete: () -> Unit
) {
    val dismissState = rememberSwipeToDismissBoxState(
        confirmValueChange = { value ->
            if (value == SwipeToDismissBoxValue.EndToStart) {
                onDelete()
                true
            } else {
                false
            }
        }
    )

    SwipeToDismissBox(
        state = dismissState,
        backgroundContent = {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(IOSRed)
                    .padding(horizontal = 20.dp),
                contentAlignment = Alignment.CenterEnd
            ) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Delete",
                    tint = Color.White
                )
            }
        },
        enableDismissFromStartToEnd = false
    ) {
        Box(modifier = Modifier.background(Color.White)) {
            ItemRow(
                item = item,
                onToggleCompleted = onToggle,
                onIncrement = onIncrement,
                onDecrement = onDecrement
            )
        }
    }
}
