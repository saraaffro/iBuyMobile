package com.example.myapplication.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.IBuyColors

@Composable
fun ModifyProfileScreen(
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit = onBackClick,
    onChangePhotoClick: () -> Unit = {},
    onViewSellerTermsClick: () -> Unit = {},
    onViewBuyerTermsClick: () -> Unit = {}
) {
    // Stati locali temporanei (poi verranno spostati nel ProfileViewModel)
    var firstName by remember { mutableStateOf("Giulia") }
    var lastName by remember { mutableStateOf("Bianchi") }
    var phone by remember { mutableStateOf("+39 333 1234567") }

    var cardNumber by remember { mutableStateOf("4821") }
    var cardHolder by remember { mutableStateOf("Giulia Bianchi") }
    var cardExpiry by remember { mutableStateOf("08/28") }
    var cardCvv by remember { mutableStateOf("") }
    var iban by remember { mutableStateOf("IT00A12345") }

    var street by remember { mutableStateOf("Via Roma 12") }
    var zipCode by remember { mutableStateOf("20100") }
    var province by remember { mutableStateOf("MI") }
    var city by remember { mutableStateOf("Milano") }
    var country by remember { mutableStateOf("Italia") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IBuyColors.Background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // TOP BAR con tasto Indietro
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .clickable(onClick = onBackClick)
                .padding(end = 12.dp, top = 4.dp, bottom = 4.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                contentDescription = "Indietro",
                tint = IBuyColors.SageDark,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "Indietro",
                color = IBuyColors.SageDark,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Modifica profilo",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = IBuyColors.TextPrimary
        )

        Spacer(modifier = Modifier.height(16.dp))

        // CARD FOTO PROFILO
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = IBuyColors.Surface,
            border = BorderStroke(1.dp, IBuyColors.Border)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(IBuyColors.SageDark),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${firstName.firstOrNull() ?: ""}${lastName.firstOrNull() ?: ""}".uppercase(),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Immagine profilo",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = IBuyColors.TextPrimary
                    )
                    Text(
                        text = "Visibile agli altri utenti",
                        fontSize = 12.sp,
                        color = IBuyColors.TextSecondary
                    )
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = IBuyColors.SageLight,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable(onClick = onChangePhotoClick)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CameraAlt,
                            contentDescription = null,
                            tint = IBuyColors.SageDark,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Cambia",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = IBuyColors.SageDark
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // DATI PERSONALI
        EditSectionCard(title = "Dati personali", icon = Icons.Rounded.Person) {
            EditTextField(
                label = "Nome (max 15)",
                value = firstName,
                onValueChange = { if (it.length <= 15) firstName = it }
            )
            EditTextField(
                label = "Cognome (max 15)",
                value = lastName,
                onValueChange = { if (it.length <= 15) lastName = it }
            )
            EditTextField(
                label = "Cellulare (obbligatorio per vendere)",
                value = phone,
                onValueChange = { phone = it },
                keyboardType = KeyboardType.Phone
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // PAGAMENTO E ACCREDITO
        EditSectionCard(title = "Pagamento e accredito", icon = Icons.Rounded.CreditCard) {
            EditTextField(
                label = "Numero carta (4 cifre)",
                value = cardNumber,
                onValueChange = { if (it.length <= 4) cardNumber = it },
                keyboardType = KeyboardType.Number
            )
            EditTextField(
                label = "Intestatario carta",
                value = cardHolder,
                onValueChange = { cardHolder = it }
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(modifier = Modifier.weight(1f)) {
                    EditTextField(
                        label = "Scadenza (MM/AA)",
                        value = cardExpiry,
                        onValueChange = { if (it.length <= 5) cardExpiry = it },
                        keyboardType = KeyboardType.Number
                    )
                }
                Box(modifier = Modifier.weight(1f)) {
                    EditTextField(
                        label = "CVV (3 cifre)",
                        value = cardCvv,
                        onValueChange = { if (it.length <= 3) cardCvv = it },
                        keyboardType = KeyboardType.Number,
                        placeholder = "•••"
                    )
                }
            }
            HorizontalDivider(
                color = IBuyColors.Border,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            EditTextField(
                label = "IBAN (10 caratteri)",
                value = iban,
                onValueChange = { if (it.length <= 10) iban = it.uppercase() }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // INDIRIZZO DI SPEDIZIONE
        EditSectionCard(title = "Indirizzo di spedizione", icon = Icons.Rounded.LocationOn) {
            EditTextField(
                label = "Via e numero civico",
                value = street,
                onValueChange = { street = it }
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(modifier = Modifier.weight(1f)) {
                    EditTextField(
                        label = "CAP",
                        value = zipCode,
                        onValueChange = { if (it.length <= 5) zipCode = it },
                        keyboardType = KeyboardType.Number
                    )
                }
                Box(modifier = Modifier.weight(1f)) {
                    EditTextField(
                        label = "Provincia",
                        value = province,
                        onValueChange = { if (it.length <= 2) province = it.uppercase() }
                    )
                }
            }
            EditTextField(
                label = "Città",
                value = city,
                onValueChange = { city = it }
            )
            EditTextField(
                label = "Stato",
                value = country,
                onValueChange = { country = it }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // CONDIZIONI D'USO
        EditSectionCard(title = "Condizioni d'uso", icon = Icons.Rounded.Description) {
            EditTermsRow(
                title = "Condizioni del venditore",
                accepted = true,
                onViewClick = onViewSellerTermsClick
            )
            HorizontalDivider(
                color = IBuyColors.Border,
                modifier = Modifier.padding(vertical = 10.dp)
            )
            EditTermsRow(
                title = "Condizioni del compratore",
                accepted = false,
                onViewClick = onViewBuyerTermsClick
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onSaveClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = IBuyColors.SageDark)
        ) {
            Icon(
                imageVector = Icons.Rounded.Check,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Salva modifiche",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun EditSectionCard(
    title: String,
    icon: ImageVector,
    content: @Composable ColumnScope.() -> Unit
) {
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
    Spacer(modifier = Modifier.height(6.dp))
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = IBuyColors.Surface,
        border = BorderStroke(1.dp, IBuyColors.Border)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            content()
        }
    }
}

@Composable
private fun EditTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text,
    placeholder: String = ""
) {
    Column(modifier = Modifier.padding(bottom = 12.dp)) {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = IBuyColors.TextSecondary
        )
        Spacer(modifier = Modifier.height(4.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            placeholder = if (placeholder.isNotEmpty()) {
                { Text(placeholder, color = IBuyColors.TextSecondary.copy(alpha = 0.6f)) }
            } else null,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = IBuyColors.SageDark,
                unfocusedBorderColor = IBuyColors.Border,
                focusedContainerColor = IBuyColors.Background,
                unfocusedContainerColor = IBuyColors.Background,
                cursorColor = IBuyColors.SageDark,
                focusedTextColor = IBuyColors.TextPrimary,
                unfocusedTextColor = IBuyColors.TextPrimary
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun EditTermsRow(
    title: String,
    accepted: Boolean,
    onViewClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = title,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                color = IBuyColors.TextPrimary
            )
            Surface(
                shape = RoundedCornerShape(50),
                color = if (accepted) IBuyColors.SageLight else IBuyColors.WarningBg
            ) {
                Text(
                    text = if (accepted) "Accettate" else "Da accettare",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (accepted) IBuyColors.SageDark else IBuyColors.WarningText,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }
        }
        Text(
            text = "Visualizza",
            color = IBuyColors.SageDark,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .clickable(onClick = onViewClick)
                .padding(horizontal = 8.dp, vertical = 6.dp)
        )
    }
}