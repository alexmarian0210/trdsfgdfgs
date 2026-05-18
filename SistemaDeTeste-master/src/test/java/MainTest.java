import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    // Teste para o Método 1: Login
    @Test
    public void testMetodoLogin() {
        assertTrue(Main.metodoLogin("Admin", "123456"), "Deveria logar com dados corretos");
        assertTrue(Main.metodoLogin("Admin", ""), "Deveria logar com senha vazia (regra do sistema)");
        assertFalse(Main.metodoLogin("Errado", "123456"), "Não deveria logar com usuário incorreto");
    }

    // Teste para o Método 2: Pares
    @Test
    public void testMetodoPares() {
        assertTrue(Main.metodoPares(8), "8 deveria ser reconhecido como par");
        assertFalse(Main.metodoPares(15), "15 não deveria ser reconhecido como par");
    }

    // Teste para o Método 3: Primos
    @Test
    public void testMetodoPrimos() {
        assertTrue(Main.metodoPrimos(11), "11 deveria ser reconhecido como primo");
        assertFalse(Main.metodoPrimos(9), "9 não é primo (divisível por 3)");
        assertFalse(Main.metodoPrimos(1), "1 não é considerado número primo");
    }

    // Teste para o Método 4: Soma
    @Test
    public void testMetodoSoma() {
        assertEquals(10, Main.metodoSoma(7, 3), "A soma de 7 + 3 deve ser 10");
        assertEquals(-2, Main.metodoSoma(5, -7), "A soma de 5 + (-7) deve ser -2");
    }
}
