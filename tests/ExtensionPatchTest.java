package app.morphe.pairip.extension;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * Testes automatizados para a extensão {@link ExtensionPatch}.
 *
 * Executar com JUnit (ex: javac + junit-platform-console-standalone). Estes testes
 * validam o comportamento da extensão de forma isolada, sem depender do Morphe Patcher.
 */
public class ExtensionPatchTest {

    @Test
    public void isPairipPresent_returnsFalse_whenNoPairipClassesOnClasspath() {
        // Sem classes PairIP no classpath de teste: deve retornar false.
        assertFalse("Esperado false quando não há classes PairIP", ExtensionPatch.isPairipPresent());
    }

    @Test
    public void pairipCompatibilityNotice_isNonEmpty() {
        String notice = ExtensionPatch.pairipCompatibilityNotice();
        assertNotNull("Aviso não deve ser null", notice);
        assertTrue("Aviso não deve estar vazio", !notice.isEmpty());
    }
}
