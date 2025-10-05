public class Main {
    public static void main(String[] args) {
        Gerente g = new Gerente("Carlos", 40, 500, 1500);
        g.apresentar();
        System.out.println("Salário: " + g.calcularSalario());

        Computador pc = new Computador();
        pc.ligar();
        pc.desligar();

        Forma f1 = new Retangulo(5, 3);
        Forma f2 = new Circulo(2);
        System.out.println("Área do retângulo: " + f1.calcularArea());
        System.out.println("Área do círculo: " + f2.calcularArea());

        Empresa.mostrarTotalFuncionario();
    }
}
