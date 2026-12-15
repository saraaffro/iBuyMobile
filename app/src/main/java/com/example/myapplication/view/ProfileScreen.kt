package com.example.myapplication

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.IBuyColors

@Composable
fun ProfileScreen(
    onEditClick: () -> Unit,
    onMyProductsClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IBuyColors.Background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // TOP BAR
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Profilo",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = IBuyColors.TextPrimary
            )
            Surface(
                shape = RoundedCornerShape(50),
                color = IBuyColors.SageLight,
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .clickable(onClick = onEditClick)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Edit,
                        contentDescription = null,
                        tint = IBuyColors.SageDark,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Modifica",
                        color = IBuyColors.SageDark,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // CARD UTENTE (avatar + stato utente)
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = IBuyColors.Surface,
            border = BorderStroke(1.dp, IBuyColors.Border)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Avatar circolare (qui poi andrà la foto profilo se presente)
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(IBuyColors.SageDark),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "GB",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = "Giulia Bianchi",
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = IBuyColors.TextPrimary
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "+39 333 1234567",
                            fontSize = 13.sp,
                            color = IBuyColors.TextSecondary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatusBadge(text = "Vendite attive", isPositive = true)
                    StatusBadge(text = "Acquisti: da completare", isPositive = false)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // I MIEI PRODOTTI
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .clickable(onClick = onMyProductsClick),
            shape = RoundedCornerShape(16.dp),
            color = IBuyColors.SageLight,
            border = BorderStroke(1.dp, IBuyColors.SageDark.copy(alpha = 0.2f))
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(IBuyColors.SageDark),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ShoppingBag,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "I miei prodotti",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = IBuyColors.TextPrimary
                    )
                    Text(
                        text = "Gestisci annunci in vendita e venduti",
                        fontSize = 12.sp,
                        color = IBuyColors.TextSecondary
                    )
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                    contentDescription = "Apri",
                    tint = IBuyColors.SageDark
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // DATI
        ProfileSectionCard(
            title = "Dati personali",
            icon = Icons.Rounded.Person,
            rows = listOf(
                "Nome" to "Giulia",
                "Cognome" to "Bianchi",
                "Cellulare" to "+39 333 1234567"
            )
        )

        Spacer(modifier = Modifier.height(14.dp))

        ProfileSectionCard(
            title = "Pagamento e accredito",
            icon = Icons.Rounded.CreditCard,
            rows = listOf(
                "Carta di credito" to "•••• 4821",
                "IBAN" to "IT00A12345"
            )
        )

        Spacer(modifier = Modifier.height(14.dp))

        ProfileSectionCard(
            title = "Indirizzo di spedizione",
            icon = Icons.Rounded.LocationOn,
            rows = listOf(
                "Indirizzo" to "Via Roma 12, 20100 Milano (MI), Italia"
            )
        )

        Spacer(modifier = Modifier.height(14.dp))

        // CONDIZIONI D'USO
        SectionHeader(title = "Condizioni d'uso", icon = Icons.Rounded.Description)
        Spacer(modifier = Modifier.height(6.dp))
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = IBuyColors.Surface,
            border = BorderStroke(1.dp, IBuyColors.Border)
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                TermsRow(label = "Condizioni del venditore", accepted = true)
                HorizontalDivider(color = IBuyColors.Border)
                TermsRow(label = "Condizioni del compratore", accepted = false)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun SectionHeader(title: String, icon: ImageVector) {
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
private fun StatusBadge(text: String, isPositive: Boolean) {
    Surface(
        shape = RoundedCornerShape(50),
        color = if (isPositive) IBuyColors.SageLight else IBuyColors.WarningBg
    ) {
        Text(
            text = text,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (isPositive) IBuyColors.SageDark else IBuyColors.WarningText,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun TermsRow(label: String, accepted: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, color = IBuyColors.TextSecondary, fontSize = 14.sp)
        StatusBadge(
            text = if (accepted) "Accettate" else "Da accettare",
            isPositive = accepted
        )
    }
}

@Composable
private fun ProfileSectionCard(
    title: String,
    icon: ImageVector,
    rows: List<Pair<String, String>>
) {
    SectionHeader(title = title, icon = icon)
    Spacer(modifier = Modifier.height(6.dp))
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = IBuyColors.Surface,
        border = BorderStroke(1.dp, IBuyColors.Border)
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            rows.forEachIndexed { index, (label, value) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = label,
                        color = IBuyColors.TextSecondary,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = value,
                        color = IBuyColors.TextPrimary,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        textAlign = TextAlign.End,
                        modifier = Modifier.weight(1f)
                    )
                }
                if (index < rows.lastIndex) {
                    HorizontalDivider(color = IBuyColors.Border)
                }
            }
        }
    }
}