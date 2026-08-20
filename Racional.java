public class Racional {
    private int numerador;
    private int denominador;

    public Racional() {
        this.numerador = 1;
        this.denominador = 1;
    }


    public Racional(int numerador, int denominador) {
        if (denominador == 0) {
            throw new IllegalArgumentException("El denominador no puede ser cero.");
        }
        this.numerador = numerador;
        this.denominador = denominador;
        simplificar();
    }

    // Para calcular el maximo comun divisor, esto es usado para simplificar la fracción
    private int mcd(int a, int b) {
        return (b == 0) ? Math.abs(a) : mcd(b, a % b);
    }

    private void simplificar() {
        int divisorComun = mcd(this.numerador, this.denominador); 
        this.numerador /= divisorComun;
        this.denominador /= divisorComun;

        // Mantener el signo negativo siempre en el numerador
        if (this.denominador < 0) {
            this.numerador = -this.numerador;
            this.denominador = -this.denominador;
        }
    }

    public Racional sumar(Racional otro) {
        int num = (this.numerador * otro.denominador) + (otro.numerador * this.denominador);
        int den = this.denominador * otro.denominador;
        return new Racional(num, den);
    }

    public Racional restar(Racional otro) {
        int num = (this.numerador * otro.denominador) - (otro.numerador * this.denominador);
        int den = this.denominador * otro.denominador;
        return new Racional(num, den);
    }

    public Racional multiplicar(Racional otro) {
        int num = this.numerador * otro.numerador;
        int den = this.denominador * otro.denominador;
        return new Racional(num, den);
    }

    public Racional dividir(Racional otro) {
        if (otro.numerador == 0) {
            throw new ArithmeticException("No se puede dividir entre cero.");
        }
        int num = this.numerador * otro.denominador;
        int den = this.denominador * otro.numerador;
        return new Racional(num, den);
    }

    // Formateo
    public void imprimirFraccion() {
        System.out.println(this.numerador + "/" + this.denominador);
    }

    // Impresión en formato flotante con precisión especificada
    public void imprimirFlotante(int precision) {
        double valor = (double) this.numerador / this.denominador;
        System.out.printf("%." + precision + "f%n", valor);
    }

    // Getters
    public int getNumerador() {
        return numerador;
    }

    public int getDenominador() {
        return denominador;
    }
}