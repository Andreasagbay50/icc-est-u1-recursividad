package icc.est.u1.recursividad;

/**
 *
 * @author ASUS VIVOBOOK
 */
public class Ejercicios {

    public int sumaConsecutivas(int num) {

        // caso base
        if (num == 1)
            return num;

        return num + sumaConsecutivas(num - 1);
    }

    public int sumaConsecutivasPasos(int num) {

        // caso base
        if (num == 1)
            return num;

        int resultadoRecursivo = sumaConsecutivasPasos(num - 1);

        int resultadoOperacion = num + resultadoRecursivo;

        System.out.println(
                "resultadoOp " + resultadoOperacion
                + " = " + num
                + " + sumaConsecutivasPasos("
                + (num - 1) + ")");

        return resultadoOperacion;
    }

    public int getPotencia(int base, int exponente) {

        // caso base
        if (exponente == 1)
            return base;

        return base * getPotencia(base, exponente - 1);
    }
     public int sumaDigitos(int num){
        if (num < 10)
            return num;
        //caso recursivo
        //6 + sD(45)
        //5+4
        //r -> 4
        return (num % 10 ) + sumaDigitos(num/10);
    }
}

