import java.util.concurrent.ThreadLocalRandom;


public class Mary {

    int calculaValor(int a, int b, char c) {

        int resultado;

        switch (c){
            case 'X':
                resultado = a * b;
                break;
            case '-':
                resultado = a - b;
                break;
            case '+':
                resultado = a + b;
                break;
            case '/':
                resultado = a / b;
                break;
            default:
                throw new IllegalArgumentException("Operação inválida caraio!" + c);
        }

        return resultado;

    }

}
