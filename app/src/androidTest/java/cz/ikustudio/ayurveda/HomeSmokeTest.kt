package cz.ikustudio.ayurveda

import android.content.Context
import android.content.pm.PackageManager
import android.content.res.Configuration
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.hasAnyAncestor
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasStateDescription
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

        val collapsed = activity.getString(R.string.state_collapsed)
        val expanded = activity.getString(R.string.state_expanded)
        val header = hasText(titleText) and hasClickAction() and
            SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Button)
        val button = compose.onNode(header)
        val paragraph = compose.onNodeWithText(bodyText, useUnmergedTree = true)

        button.assertIsDisplayed().assert(hasStateDescription(collapsed))
        paragraph.assertDoesNotExist()
        button.performClick().assert(hasStateDescription(expanded))
        paragraph.assertIsDisplayed().assert(!hasClickAction())
            .assert(!hasAnyAncestor(hasClickAction()))

        compose.activityRule.scenario.recreate()
        button.assert(hasStateDescription(expanded))
        paragraph.assertIsDisplayed()
        button.performClick().assert(hasStateDescription(collapsed))
        paragraph.assertDoesNotExist()
    }

    @Suppress("DEPRECATION")
    @Test
    fun installedAppHasBothLocalesAndNoInternetPermission() {
        val activity = compose.activity
        val english = activity.forLanguage("en")
        val czech = activity.forLanguage("cs")
        assertEquals("An offline guide to traditional Ayurveda", english.getString(R.string.home_subtitle))
        assertEquals("Offline průvodce tradiční ájurvédou", czech.getString(R.string.home_subtitle))
        assertEquals("How to read this app", english.getString(R.string.content_guide_title))
        assertEquals("Jak číst obsah aplikace", czech.getString(R.string.content_guide_title))
        assertEquals("Collapsed", english.getString(R.string.state_collapsed))
        assertEquals("Sbaleno", czech.getString(R.string.state_collapsed))
        assertEquals("Expanded", english.getString(R.string.state_expanded))
        assertEquals("Rozbaleno", czech.getString(R.string.state_expanded))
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
