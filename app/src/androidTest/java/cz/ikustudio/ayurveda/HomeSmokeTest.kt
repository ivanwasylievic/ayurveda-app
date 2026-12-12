package cz.ikustudio.ayurveda

import android.content.Context
import android.content.pm.PackageManager
import android.content.res.Configuration
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.hasAnyAncestor
import androidx.compose.ui.test.hasRole
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HomeSmokeTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun launchRendersHomeAndLocalDisclaimer() {
        for (id in listOf(R.string.app_name, R.string.home_subtitle, R.string.home_disclaimer, R.string.content_guide_title)) {
            compose.onNodeWithText(compose.activity.getString(id)).assertIsDisplayed()
        }
    }

    @Test
    fun contentGuideAccessibilityAndInteractivity() {
        val activity = compose.activity
        val titleText = activity.getString(R.string.content_guide_title)
        val bodyText = activity.getString(R.string.content_guide_body)

        val nodeMatcher = hasText(titleText) and hasRole(Role.Button)

        compose.onNode(nodeMatcher).assertIsDisplayed()
        compose.onNodeWithText(bodyText).assertIsNotDisplayed()

        compose.onNode(nodeMatcher).performClick()
        compose.onNodeWithText(bodyText).assertIsDisplayed()

        compose.onNode(nodeMatcher).performClick()
        compose.onNodeWithText(bodyText).assertIsNotDisplayed()
    }

    @Suppress("DEPRECATION")
    @Test
    fun installedAppHasBothLocalesAndNoInternetPermission() {
        val activity = compose.activity
        val english = activity.forLanguage("en")
        val czech = activity.forLanguage("cs")
        assertEquals("An offline guide to traditional Ayurveda", english.getString(R.string.home_subtitle))
        assertEquals("Offline průvodce tradiční ájurvédou", czech.getString(R.string.home_subtitle))
        val permissions = activity.packageManager
            .getPackageInfo(activity.packageName, PackageManager.GET_PERMISSIONS)
            .requestedPermissions.orEmpty()
        assertFalse("android.permission.INTERNET" in permissions)
        assertFalse("android.permission.ACCESS_NETWORK_STATE" in permissions)
    }

    private fun Context.forLanguage(language: String): Context =
        createConfigurationContext(Configuration(resources.configuration).apply {
            setLocale(Locale.forLanguageTag(language))
        })
}
