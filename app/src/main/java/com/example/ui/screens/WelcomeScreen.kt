package com.example.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.ProfessionalBackground
import com.example.ui.theme.ProfessionalBlue
import com.example.ui.theme.ProfessionalBlueDark
import com.example.ui.theme.ProfessionalBodyText
import com.example.ui.theme.ProfessionalBorder
import com.example.ui.theme.ProfessionalBorderDark
import com.example.ui.theme.ProfessionalCardBg
import com.example.ui.theme.ProfessionalContainerBlue
import com.example.ui.theme.ProfessionalNavyText
import com.example.ui.theme.ProfessionalSubtleText

@Composable
fun WelcomeScreen(
    onNavigateToLogin: () -> Unit,
    onNavigateToRegister: () -> Unit,
    onQuickDemoEnter: () -> Unit
) {
    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ProfessionalBackground)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // TOP & CENTER HERO CONTENT
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f, fill = false)
                    .padding(horizontal = 32.dp, vertical = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Spacer(modifier = Modifier.height(24.dp))

                // Regional Pill Badge
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = ProfessionalContainerBlue,
                    border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "🇬🇳 Guinée (GNF)",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = ProfessionalBlue
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // MA Brand Icon in Sapphire Box with subtle shadow
                Surface(
                    modifier = Modifier
                        .size(84.dp)
                        .shadow(
                            elevation = 16.dp,
                            shape = RoundedCornerShape(26.dp),
                            ambientColor = Color(0x33005AC1),
                            spotColor = Color(0x4D005AC1)
                        ),
                    shape = RoundedCornerShape(26.dp),
                    color = ProfessionalBlue
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_moud_aff_logo_1787328886858),
                            contentDescription = "Logo MOUD AFF",
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(RoundedCornerShape(26.dp)),
                            contentScale = ContentScale.Crop
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Brand Headline
                Text(
                    text = "MOUD AFF",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = (-0.5).sp,
                    color = ProfessionalNavyText,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Slogan exact hierarchy from Professional Polish design
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = "Transférez.",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Medium,
                        color = ProfessionalBodyText,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "Recevez.",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Medium,
                        color = ProfessionalBodyText,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "En toute simplicité.",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Normal,
                        color = ProfessionalSubtleText,
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))
            }

            // BOTTOM SHEET CARD (Rounded-t-40px, elevated, clean white surface)
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 20.dp,
                        shape = RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp),
                        ambientColor = Color(0x14000000),
                        spotColor = Color(0x1A000000)
                    )
                    .border(
                        1.dp,
                        Color(0xFFF1F5F9),
                        RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp)
                    ),
                shape = RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp),
                color = ProfessionalCardBg
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // [ SE CONNECTER ] Pill Button
                    Button(
                        onClick = onNavigateToLogin,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .shadow(
                                elevation = 6.dp,
                                shape = RoundedCornerShape(28.dp),
                                ambientColor = Color(0x22005AC1),
                                spotColor = Color(0x33005AC1)
                            )
                            .testTag("login_button_welcome"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ProfessionalBlue,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(28.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "SE CONNECTER",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold,
                                letterSpacing = 0.8.sp
                            )
                        }
                    }

                    // [ CRÉER UN COMPTE ] Outlined Pill Button
                    OutlinedButton(
                        onClick = onNavigateToRegister,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .testTag("register_button_welcome"),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = Color.Transparent,
                            contentColor = ProfessionalBlue
                        ),
                        border = androidx.compose.foundation.BorderStroke(2.dp, ProfessionalSubtleText.copy(alpha = 0.5f)),
                        shape = RoundedCornerShape(28.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.PersonAdd,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                                tint = ProfessionalBlue
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "CRÉER UN COMPTE",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold,
                                letterSpacing = 0.8.sp,
                                color = ProfessionalBlue
                            )
                        }
                    }

                    // Quick Demo Option (Accessible & clean)
                    Surface(
                        onClick = onQuickDemoEnter,
                        shape = RoundedCornerShape(20.dp),
                        color = ProfessionalContainerBlue,
                        border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder),
                        modifier = Modifier
                            .padding(top = 4.dp)
                            .testTag("quick_demo_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.TouchApp,
                                contentDescription = null,
                                tint = ProfessionalBlue,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Essai rapide (Compte Démo)",
                                fontSize = 12.sp,
                                color = ProfessionalNavyText,
                                fontWeight = FontWeight.Medium
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                tint = ProfessionalSubtleText,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }

                    // Bottom Polish Tagline (Rapide • Simple • Sécurisé)
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "RAPIDE",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = ProfessionalSubtleText,
                                letterSpacing = 2.sp
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Box(
                                modifier = Modifier
                                    .size(4.dp)
                                    .clip(CircleShape)
                                    .background(ProfessionalBorderDark)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "SIMPLE",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = ProfessionalSubtleText,
                                letterSpacing = 2.sp
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Box(
                                modifier = Modifier
                                    .size(4.dp)
                                    .clip(CircleShape)
                                    .background(ProfessionalBorderDark)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "SÉCURISÉ",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = ProfessionalSubtleText,
                                letterSpacing = 2.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Bottom Navigation indicator pill
                        Box(
                            modifier = Modifier
                                .width(128.dp)
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp))
                                .background(ProfessionalBorder)
                        )
                    }
                }
            }
        }
    }
}
