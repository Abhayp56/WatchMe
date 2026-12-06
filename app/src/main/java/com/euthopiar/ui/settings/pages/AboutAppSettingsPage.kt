package com.euthopiar.ui.settings.pages

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.euthopiar.R
import com.euthopiar.ui.settings.components.OpenSettingsRow
import com.euthopiar.ui.settings.components.OpenSettingsSectionHeader
import com.euthopiar.ui.settings.components.SettingsScaffold
import com.euthopiar.ui.settings.components.SettingsTokens
import com.euthopiar.ui.theme.AppFontFamily

private data class SocialLink(
    val name: String,
    val handle: String,
    val url: String,
    val packageName: String,
    val icon: Int
)

private val socialLinks = listOf(
    SocialLink(
        name = "Instagram",
        handle = "@arya_voice_assistant",
        url = "https://www.instagram.com/arya_voice_assistant",
        packageName = "com.instagram.android",
        icon = R.drawable.social_instagram
    ),
    SocialLink(
        name = "YouTube",
        handle = "@arya_voice_assistant",
        url = "https://youtube.com/@arya_voice_assistant",
        packageName = "com.google.android.youtube",
        icon = R.drawable.social_youtube
    ),
    SocialLink(
        name = "GitHub",
        handle = "Abhayp56",
        url = "https://github.com/Abhayp56",
        packageName = "com.github.android",
        icon = R.drawable.social_github
    )
)

@Composable
fun AboutAppSettingsPage(onBack: () -> Unit, modifier: Modifier = Modifier) {
    val context = LocalContext.current

    SettingsScaffold(
        title = "About app",
        onBack = onBack,
        modifier = modifier
    ) { hazeState ->
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.watch_me_logo),
                contentDescription = "WatchMe app logo",
                modifier = Modifier
                    .size(104.dp)
                    .clip(RoundedCornerShape(26.dp))
                    .background(SettingsTokens.GlassFillAmoled)
                    .border(1.dp, SettingsTokens.HairlineBorder, RoundedCornerShape(26.dp))
                    .padding(6.dp)
            )

            Spacer(Modifier.height(18.dp))
            Text(
                text = "WatchMe",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 28.sp,
                    color = SettingsTokens.TextWhite96
                )
            )
            Spacer(Modifier.height(5.dp))
            Text(
                text = "Entertainment Without Limits.",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontWeight = FontWeight.Medium,
                    fontSize = 15.sp,
                    color = Color(0xFFD2CEC7)
                ),
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(14.dp))
            Text(
                text = "WatchMe is an entertainment platform created to bring movies and entertainment closer to you. Designed with a focus on simplicity and user experience, WatchMe aims to provide an enjoyable entertainment experience.",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontWeight = FontWeight.Normal,
                    fontSize = 14.sp,
                    lineHeight = 21.sp,
                    color = SettingsTokens.TextWhite72
                ),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(30.dp))
            OpenSettingsSectionHeader(title = "Meet the Creator")
            Spacer(Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Initials are a neutral placeholder, not a generated or implied photograph.
                Box(
                    modifier = Modifier
                        .size(68.dp)
                        .clip(CircleShape)
                        .background(SettingsTokens.GlassFillAmoled)
                        .border(1.dp, SettingsTokens.HairlineBorder, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "AP",
                        style = TextStyle(
                            fontFamily = AppFontFamily,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 20.sp,
                            color = Color(0xFFD2CEC7)
                        )
                    )
                }
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Abhay P.",
                        style = TextStyle(
                            fontFamily = AppFontFamily,
                            fontWeight = FontWeight.Medium,
                            fontSize = 17.sp,
                            color = SettingsTokens.TextWhite96
                        )
                    )
                    Text(
                        text = "Founder, Creator & Developer",
                        style = TextStyle(
                            fontFamily = AppFontFamily,
                            fontWeight = FontWeight.Medium,
                            fontSize = 13.sp,
                            color = SettingsTokens.TextWhite72
                        )
                    )
                    Text(
                        text = "Independent App Developer",
                        style = TextStyle(
                            fontFamily = AppFontFamily,
                            fontWeight = FontWeight.Normal,
                            fontSize = 12.sp,
                            color = SettingsTokens.TextWhite54
                        )
                    )
                }
            }

            Spacer(Modifier.height(30.dp))
            OpenSettingsSectionHeader(title = "Follow & Connect")
            socialLinks.forEach { link ->
                OpenSettingsRow(
                    title = link.name,
                    subtitle = link.handle,
                    onClick = { openSocialLink(context, link) },
                    trailingContent = {
                        Image(
                            painter = painterResource(link.icon),
                            contentDescription = "${link.name} icon",
                            modifier = Modifier.size(28.dp)
                        )
                    }
                )
            }

            Spacer(Modifier.height(34.dp))
            Text(
                text = "Made with ❤️ by Abhay",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontWeight = FontWeight.Normal,
                    fontSize = 12.sp,
                    color = SettingsTokens.TextWhite54
                ),
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "© 2026 WatchMe. All rights reserved.",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontWeight = FontWeight.Normal,
                    fontSize = 11.sp,
                    color = SettingsTokens.TextWhite45
                ),
                textAlign = TextAlign.Center
            )
        }
    }
}

private fun openSocialLink(context: Context, link: SocialLink) {
    val uri = Uri.parse(link.url)
    val appIntent = Intent(Intent.ACTION_VIEW, uri).setPackage(link.packageName)

    try {
        context.startActivity(appIntent)
    } catch (_: ActivityNotFoundException) {
        openSocialLinkInBrowser(context, uri)
    } catch (_: SecurityException) {
        openSocialLinkInBrowser(context, uri)
    }
}

private fun openSocialLinkInBrowser(context: Context, uri: Uri) {
    try {
        context.startActivity(
            Intent(Intent.ACTION_VIEW, uri).addCategory(Intent.CATEGORY_BROWSABLE)
        )
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, "No browser is available to open this link.", Toast.LENGTH_SHORT).show()
    } catch (_: SecurityException) {
        Toast.makeText(context, "Unable to open this link.", Toast.LENGTH_SHORT).show()
    }
}
