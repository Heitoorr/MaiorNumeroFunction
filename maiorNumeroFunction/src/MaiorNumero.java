public class MaiorNumero {
    public static int descobrirMaior(int numero1, int numero2) {
        int vencedor;
        if (numero1 > numero2) {
            vencedor = numero1;
        } else {
            vencedor = numero2;
        }
        return vencedor;
    }

    static void main(String[] args) {
        int resultado = descobrirMaior(1, 2);
        System.out.println("O maior número é: " + resultado);
    }
}

