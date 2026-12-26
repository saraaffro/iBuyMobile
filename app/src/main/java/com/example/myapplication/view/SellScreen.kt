package com.example.myapplication

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.data.remote.Category
import com.example.myapplication.ui.theme.IBuyColors

@Composable
fun SellScreen(
    sellViewModel: SellViewModel,
    onPublishSuccess: () -> Unit,
    onAddImageClick: () -> Unit = {},
    onModifyProfileClick: () -> Unit,
    canSell: Boolean = false,
    categories: List<Category> = emptyList()
) {
    val form = sellViewModel.form
    val isPublishing = sellViewModel.isPublishing
    val error = sellViewModel.error

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IBuyColors.Background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Nuova inserzione",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = IBuyColors.TextPrimary
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Compila i campi obbligatori per mettere in vendita un prodotto.",
            fontSize = 13.sp,
            color = IBuyColors.TextSecondary
        )

        Spacer(modifier = Modifier.height(16.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .clip(RoundedCornerShape(20.dp))
                .clickable(onClick = onAddImageClick),
            shape = RoundedCornerShape(20.dp),
            color = IBuyColors.SageLight,
            border = BorderStroke(1.dp, IBuyColors.SageDark.copy(alpha = 0.35f))
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(IBuyColors.SageDark),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AddAPhoto,
                        contentDescription = "Aggiungi foto",
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Aggiungi una foto",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = IBuyColors.TextPrimary
                )
                Text(
                    text = "Tocca per scegliere dalla galleria",
                    fontSize = 12.sp,
                    color = IBuyColors.TextSecondary
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // DETTAGLI PRODOTTO
        SellSectionHeader(title = "Dettagli prodotto", icon = Icons.Rounded.Sell)
        Spacer(modifier = Modifier.height(6.dp))
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = IBuyColors.Surface,
            border = BorderStroke(1.dp, IBuyColors.Border)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // Titolo
                FormLabel(label = "Titolo", hint = "${form.title.length}/30")
                SellTextField(
                    value = form.title,
                    onValueChange = {
                        if (it.length <= 30) sellViewModel.updateForm(form.copy(title = it))
                    },
                    placeholder = "Es. Bici da città vintage"
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Categorie
                FormLabel(label = "Categoria")
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(categories) { category ->
                        val isSelected = category.id == form.categoryId
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (isSelected) IBuyColors.SageDark else IBuyColors.Background,
                            border = BorderStroke(
                                1.dp,
                                if (isSelected) IBuyColors.SageDark else IBuyColors.Border
                            ),
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .clickable { sellViewModel.updateForm(form.copy(categoryId = category.id)) }
                        ) {
                            Text(
                                text = category.name,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (isSelected) Color.White else IBuyColors.TextPrimary,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Prezzo
                FormLabel(label = "Prezzo")
                OutlinedTextField(
                    value = form.price,
                    onValueChange = { newValue ->
                        if (newValue.all { it.isDigit() || it == '.' || it == ',' }) {
                            sellViewModel.updateForm(form.copy(price = newValue))
                        }
                    },
                    singleLine = true,
                    placeholder = { Text("0,00", color = IBuyColors.TextSecondary.copy(alpha = 0.6f)) },
                    prefix = {
                        Text(
                            text = "€ ",
                            fontWeight = FontWeight.Bold,
                            color = IBuyColors.SageDark
                        )
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    shape = RoundedCornerShape(12.dp),
                    colors = sellTextFieldColors(),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Descrizione
                FormLabel(label = "Descrizione (opzionale)", hint = "${form.description.length}/1000")
                OutlinedTextField(
                    value = form.description,
                    onValueChange = {
                        if (it.length <= 1000) sellViewModel.updateForm(form.copy(description = it))
                    },
                    placeholder = {
                        Text(
                            "Descrivi condizioni, dimensioni o dettagli utili...",
                            color = IBuyColors.TextSecondary.copy(alpha = 0.6f)
                        )
                    },
                    minLines = 4,
                    maxLines = 6,
                    shape = RoundedCornerShape(12.dp),
                    colors = sellTextFieldColors(),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // CONSEGNA
        SellSectionHeader(title = "Modalità di consegna", icon = Icons.Rounded.LocalShipping)
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            DeliveryOptionCard(
                title = "A mano",
                subtitle = "Ritiro in zona",
                icon = Icons.Rounded.LocationOn,
                selected = form.deliveryMethod == "pickup",
                onClick = { sellViewModel.updateForm(form.copy(deliveryMethod = "pickup")) },
                modifier = Modifier.weight(1f)
            )
            DeliveryOptionCard(
                title = "Per posta",
                subtitle = "Spedizione",
                icon = Icons.Rounded.LocalShipping,
                selected = form.deliveryMethod != "pickup",
                onClick = { sellViewModel.updateForm(form.copy(deliveryMethod = "mail")) },
                modifier = Modifier.weight(1f)
            )
        }

        // CARD POSIZIONE se consegna a mano
        AnimatedVisibility(
            visible = form.deliveryMethod == "pickup",
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            Column {
                Spacer(modifier = Modifier.height(14.dp))
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = IBuyColors.Surface,
                    border = BorderStroke(1.dp, IBuyColors.Border)
                ) {
                    Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Posizione del ritiro",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp,
                                color = IBuyColors.TextPrimary
                            )
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = IBuyColors.SageLight
                            ) {
                                Text(
                                    text = "GPS attivo",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = IBuyColors.SageDark,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(110.dp)
                                .background(IBuyColors.SageLight),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.LocationOn,
                                contentDescription = null,
                                tint = IBuyColors.SageDark,
                                modifier = Modifier.size(36.dp)
                            )
                        }
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.MyLocation,
                                contentDescription = null,
                                tint = IBuyColors.SageDark,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "La tua posizione corrente",
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 13.sp,
                                    color = IBuyColors.TextPrimary
                                )
                                Text(
                                    text = "Le coordinate verranno salvate con l'annuncio",
                                    fontSize = 12.sp,
                                    color = IBuyColors.TextSecondary
                                )
                            }
                        }
                    }
                }
            }
        }

        // AVVISO PREREQUISITI VENDITORE
        if (!canSell) {
            Spacer(modifier = Modifier.height(14.dp))
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable(onClick = onModifyProfileClick),
                shape = RoundedCornerShape(16.dp),
                color = IBuyColors.WarningBg
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Warning,
                        contentDescription = null,
                        tint = IBuyColors.WarningText,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Profilo venditore incompleto",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = IBuyColors.WarningText
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Inserisci nome, cognome, foto profilo, cellulare, IBAN e accetta le condizioni del venditore.",
                            fontSize = 12.sp,
                            color = IBuyColors.WarningText
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(
                            onClick = onModifyProfileClick,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = IBuyColors.WarningText,
                                contentColor = Color.White
                            ),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp)
                        ) {
                            Text(
                                text = "Completa profilo",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }

        // EVENTUALE ERRORE DI VALIDAZIONE O DI RETE
        if (error != null) {
            Spacer(modifier = Modifier.height(14.dp))
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = IBuyColors.WarningBg
            ) {
                Text(
                    text = error,
                    color = IBuyColors.WarningText,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { sellViewModel.publishListing(onSuccess = onPublishSuccess) },
            enabled = canSell && !isPublishing,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = IBuyColors.SageDark)
        ) {
            if (isPublishing) {
                CircularProgressIndicator(
                    color = Color.White,
                    modifier = Modifier.size(22.dp),
                    strokeWidth = 2.dp
                )
            } else {
                Icon(
                    imageVector = Icons.Rounded.Publish,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Pubblica inserzione",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}


@Composable
private fun SellSectionHeader(title: String, icon: ImageVector) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = IBuyColors.SageDark,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = title,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = IBuyColors.TextSecondary
        )
    }
}

@Composable
private fun FormLabel(label: String, hint: String? = null) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontWeight = FontWeight.SemiBold,
            fontSize = 12.sp,
            color = IBuyColors.TextSecondary
        )
        if (hint != null) {
            Text(
                text = hint,
                fontSize = 11.sp,
                color = IBuyColors.TextSecondary
            )
        }
    }
}

@Composable
private fun SellTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        placeholder = { Text(placeholder, color = IBuyColors.TextSecondary.copy(alpha = 0.6f)) },
        shape = RoundedCornerShape(12.dp),
        colors = sellTextFieldColors(),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun sellTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = IBuyColors.SageDark,
    unfocusedBorderColor = IBuyColors.Border,
    focusedContainerColor = IBuyColors.Background,
    unfocusedContainerColor = IBuyColors.Background,
    cursorColor = IBuyColors.SageDark,
    focusedTextColor = IBuyColors.TextPrimary,
    unfocusedTextColor = IBuyColors.TextPrimary
)

@Composable
private fun DeliveryOptionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = if (selected) IBuyColors.SageLight else IBuyColors.Surface,
        border = BorderStroke(
            width = if (selected) 1.5.dp else 1.dp,
            color = if (selected) IBuyColors.SageDark else IBuyColors.Border
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) IBuyColors.SageDark else IBuyColors.TextSecondary,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = if (selected) IBuyColors.SageDark else IBuyColors.TextPrimary
            )
            Text(
                text = subtitle,
                fontSize = 11.sp,
                color = IBuyColors.TextSecondary
            )
        }
    }
}