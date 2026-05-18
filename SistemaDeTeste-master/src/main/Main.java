import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados para o Método 1
        System.out.print("Digite seu usuário: ");
        String usuario = sc.nextLine();

        System.out.print("Digite sua Senha: ");
        String senha = sc.nextLine();

        // Execução do Método 1: Login
        if (metodoLogin(usuario, senha)) {
            if (senha.isEmpty()) {
                System.out.println("\n[AVISO]: Login realizado com senha vazia.");
            } else {
                System.out.println("\n[SUCESSO]: Login realizado!");
            }
        } else {
            System.out.println("\n[ERRO]: Acesso negado!");
        }
        
        sc.close();
    }

    // ==========================================
    // METODO 1: Método de Login
    // ==========================================
    public static boolean metodoLogin(String usuario, String senha) {
        Admin user = new Admin();
        return usuario.equals(user.getLoginUser()) && 
               (senha.equals(user.getLoginPassword()) || senha.isEmpty());
    }

    // ==========================================
    // METODO 2: Método de Pares
    // ==========================================
    public static boolean metodoPares(int numero) {
        return numero % 2 == 0;
    }

    // ==========================================
    // METODO 3: Método de Primos
    // ==========================================
    public static boolean metodoPrimos(int numero) {
        if (numero <= 1) return false;
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) return false;
        }
        return true;
    }

    // ==========================================
    // METODO 4: Método de Soma
    // ==========================================
    public static int metodoSoma(int a, int b) {
        return a + b;
    }
}