package cz.ikustudio.ayurveda

import java.io.File
import javax.xml.parsers.DocumentBuilderFactory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.w3c.dom.Element

class OfflineResourcesTest {
    private val sourceMain = File(requireNotNull(System.getProperty("sourceMain")))

    @Test
    fun allTranslatableDefaultStringsHaveNonBlankCzechTranslations() {
        val defaults = readStrings("values")
        val czech = readStrings("values-cs")
        val translatedKeys = defaults.filterValues { it.getAttribute("translatable") != "false" }.keys
        assertEquals(translatedKeys, czech.keys)
        assertTrue(translatedKeys.containsAll(listOf("home_subtitle", "home_disclaimer")))
        for (key in translatedKeys) {
            assertTrue(defaults.getValue(key).textContent.isNotBlank())
            assertTrue(czech.getValue(key).textContent.isNotBlank())
        }
    }

    private fun readStrings(folder: String): Map<String, Element> {
        val factory = DocumentBuilderFactory.newInstance()
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true)
        val elements = factory.newDocumentBuilder()
            .parse(File(sourceMain, "res/$folder/strings.xml"))
            .getElementsByTagName("string")
        val entries = (0 until elements.length).map {
            val element = elements.item(it) as Element
            element.getAttribute("name") to element
        }
        return entries.toMap().also { assertEquals(entries.size, it.size) }
    }
}
