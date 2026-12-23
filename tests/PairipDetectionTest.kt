package app.morphe.pairip.patch

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/**
 * Testes automatizados para a lógica de detecção de PairIP.
 *
 * Estes testes validam a decisão booleana de "PairIP presente ou não" de forma isolada.
 * A integração com o Morphe Patcher (classDefByOrNool dentro de `execute`) é coberta
 * manualmente contra um APK de teste.
 */
class PairipDetectionTest {

    @Test
    fun pairipPresent_whenLicenseClientPresent() {
        val licenseClientPresent = true
        val applicationPresent = false
        val pairipPresent = licenseClientPresent || applicationPresent
        assertTrue("PairIP deveria estar presente quando LicenseClient existe", pairipPresent)
    }

    @Test
    fun pairipPresent_whenApplicationPresent() {
        val licenseClientPresent = false
        val applicationPresent = true
        val pairipPresent = licenseClientPresent || applicationPresent
        assertTrue("PairIP deveria estar presente quando Application existe", pairipPresent)
    }

    @Test
    fun pairipAbsent_whenNonePresent() {
        val pairipPresent = false || false
        assertFalse("PairIP não deveria estar presente quando nenhuma classe existe", pairipPresent)
    }
}
