public class Funcionario  extends Pessoa {
    protected double salarioBase;

    public Funcionario(String nome, int idade, double salarioBase) {
        super(nome, idade);
        this.salarioBase = salarioBase;
        int totalfuncionarios = Empresa.totalfuncionarios;
    }

    @Override
    public double calcularSalario () {
        return salarioBase;
    }
}
