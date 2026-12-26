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
import com.example.myapplication.ui.theme.IBuyColors
import com.example.myapplication.viewmodel.ProfileViewModel

@Composable
fun ModifyProfileScreen(
    profileViewModel: ProfileViewModel,
    onBackClick: () -> Unit,
    onChangePhotoClick: () -> Unit = {}
) {
    val form = profileViewModel.form
    val user = profileViewModel.profile
    val isSaving = profileViewModel.isSaving
    val error = profileViewModel.error
    val sellerAccepted = user?.sellerTermsAccepted == true
    val buyerAccepted = user?.buyerTermsAccepted == true


    val initials = "${form.firstName.firstOrNull() ?: ""}${form.lastName.firstOrNull() ?: ""}"
        .uppercase()
        .ifBlank { "?" }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IBuyColors.Background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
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
                        text = initials,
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

        EditSectionCard(title = "Dati personali", icon = Icons.Rounded.Person) {
            EditTextField(
                label = "Nome (max 15 caratteri)",
                value = form.firstName,
                onValueChange = {
                    if (it.length <= 15) {
                        profileViewModel.updateForm(form.copy(firstName = it))
                    }
                },
                placeholder = "Es. Mario"
            )
            EditTextField(
                label = "Cognome (max 15 caratteri)",
                value = form.lastName,
                onValueChange = {
                    if (it.length <= 15) {
                        profileViewModel.updateForm(form.copy(lastName = it))
                    }
                },
                placeholder = "Es. Rossi"
            )
            EditTextField(
                label = "Cellulare (obbligatorio per vendere)",
                value = form.phoneNumber,
                onValueChange = { profileViewModel.updateForm(form.copy(phoneNumber = it)) },
                keyboardType = KeyboardType.Phone
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // PAGAMENTO E ACCREDITO
        EditSectionCard(title = "Pagamento e accredito", icon = Icons.Rounded.CreditCard) {
            EditTextField(
                label = "Numero carta (4 cifre)",
                value = form.cardNumber,
                onValueChange = {
                    if (it.length <= 4 && it.all { c -> c.isDigit() }) {
                        profileViewModel.updateForm(form.copy(cardNumber = it))
                    }
                },
                keyboardType = KeyboardType.Number,
                placeholder = "4821"
            )
            EditTextField(
                label = "Intestatario carta",
                value = form.cardholderName,
                onValueChange = { profileViewModel.updateForm(form.copy(cardholderName = it)) },
                placeholder = "Mario Rossi"
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(modifier = Modifier.weight(1f)) {
                    EditTextField(
                        label = "Mese (1-12)",
                        value = form.expirationMonth,
                        onValueChange = {
                            if (it.length <= 2 && it.all { c -> c.isDigit() }) {
                                profileViewModel.updateForm(form.copy(expirationMonth = it))
                            }
                        },
                        keyboardType = KeyboardType.Number,
                        placeholder = "08"
                    )
                }
                Box(modifier = Modifier.weight(1f)) {
                    EditTextField(
                        label = "Anno",
                        value = form.expirationYear,
                        onValueChange = {
                            if (it.length <= 4 && it.all { c -> c.isDigit() }) {
                                profileViewModel.updateForm(form.copy(expirationYear = it))
                            }
                        },
                        keyboardType = KeyboardType.Number,
                        placeholder = "2028"
                    )
                }
                Box(modifier = Modifier.weight(1f)) {
                    EditTextField(
                        label = "CVV (3 cifre)",
                        value = form.securityCode,
                        onValueChange = {
                            if (it.length <= 3 && it.all { c -> c.isDigit() }) {
                                profileViewModel.updateForm(form.copy(securityCode = it))
                            }
                        },
                        keyboardType = KeyboardType.Number,
                        placeholder = "123"
                    )
                }
            }
            HorizontalDivider(
                color = IBuyColors.Border,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            EditTextField(
                label = "IBAN (10 caratteri)",
                value = form.payoutIban,
                onValueChange = {
                    if (it.length <= 10 && it.all { c -> c.isLetterOrDigit() }) {
                        profileViewModel.updateForm(form.copy(payoutIban = it.uppercase()))
                    }
                },
                placeholder = "IT00A12345"
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        EditSectionCard(title = "Indirizzo di spedizione", icon = Icons.Rounded.LocationOn) {
            EditTextField(
                label = "Via e numero civico",
                value = form.street,
                onValueChange = { profileViewModel.updateForm(form.copy(street = it)) }
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(modifier = Modifier.weight(1f)) {
                    EditTextField(
                        label = "CAP",
                        value = form.postalCode,
                        onValueChange = { if (it.length <= 5) profileViewModel.updateForm(form.copy(postalCode = it)) },
                        keyboardType = KeyboardType.Number
                    )
                }
                Box(modifier = Modifier.weight(1f)) {
                    EditTextField(
                        label = "Provincia",
                        value = form.province,
                        onValueChange = { if (it.length <= 2) profileViewModel.updateForm(form.copy(province = it.uppercase())) }
                    )
                }
            }
            EditTextField(
                label = "Città",
                value = form.city,
                onValueChange = { profileViewModel.updateForm(form.copy(city = it)) }
            )
            EditTextField(
                label = "Stato",
                value = form.country,
                onValueChange = { profileViewModel.updateForm(form.copy(country = it)) }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        EditSectionCard(title = "Condizioni d'uso", icon = Icons.Rounded.Description) {
            EditTermsRow(
                title = "Condizioni del venditore",
                accepted = sellerAccepted,
                onViewClick = { profileViewModel.openTerms("seller") }
            )
            HorizontalDivider(
                color = IBuyColors.Border,
                modifier = Modifier.padding(vertical = 10.dp)
            )
            EditTermsRow(
                title = "Condizioni del compratore",
                accepted = buyerAccepted,
                onViewClick = { profileViewModel.openTerms("buyer") }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (error != null) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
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

        Button(
            onClick = { profileViewModel.saveProfile(onSuccess = onBackClick) },
            enabled = !isSaving,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = IBuyColors.SageDark)
        ) {
            if (isSaving) {
                CircularProgressIndicator(
                    color = Color.White,
                    modifier = Modifier.size(22.dp),
                    strokeWidth = 2.dp
                )
            } else {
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
        }

        Spacer(modifier = Modifier.height(24.dp))
    }

    // POPUP PER LEGGERE E ACCETTARE LE CONDIZIONI D'USO
    val openedType = profileViewModel.openedTermsType
    if (openedType != null) {
        val isAlreadyAccepted = if (openedType == "seller") sellerAccepted else buyerAccepted
        val dialogTitle = if (openedType == "seller") {
            "Condizioni del venditore"
        } else {
            "Condizioni del compratore"
        }

        AlertDialog(
            onDismissRequest = { profileViewModel.closeTerms() },
            containerColor = IBuyColors.Surface,
            title = {
                Text(
                    text = dialogTitle,
                    fontWeight = FontWeight.Bold,
                    color = IBuyColors.TextPrimary
                )
            },
            text = {
                if (profileViewModel.isLoadingTerms) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = IBuyColors.SageDark)
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .heightIn(max = 320.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Text(
                            text = profileViewModel.termsText.orEmpty(),
                            fontSize = 14.sp,
                            color = IBuyColors.TextSecondary
                        )
                    }
                }
            },
            confirmButton = {
                if (!isAlreadyAccepted && !profileViewModel.isLoadingTerms) {
                    Button(
                        onClick = { profileViewModel.acceptOpenedTerms() },
                        enabled = !isSaving,
                        colors = ButtonDefaults.buttonColors(containerColor = IBuyColors.SageDark)
                    ) {
                        Text(if (isSaving) "Salvataggio..." else "Accetta")
                    }
                }
            },
            dismissButton = {
                TextButton(onClick = { profileViewModel.closeTerms() }) {
                    Text("Chiudi", color = IBuyColors.SageDark)
                }
            }
        )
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