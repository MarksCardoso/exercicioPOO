public class Main {
    public static void main(String[] args) {
        Calculadora calc1 = new Calculadora("Vermelho", 0);
        Calculadora calc2 = new Calculadora("Amarelo", 0);

        FuncionarioCaixa f1 = new FuncionarioCaixa("Marks","Tramandai",calc1);
        FuncionarioCaixa f2 = new FuncionarioCaixa("Carlos","Capao da Canoa",calc2);

        System.out.println(f1.somar(2,2));
        System.out.println(f1.subtrair(5,4));
        System.out.println(f1.multiplica(2,3));
        System.out.println("\n");
        System.out.println(f2.divide(6,3));
        System.out.println(f2.somar(7,2));
        System.out.println(f2.multiplica(8,3));

        Empresa e1 = new Empresa("Undercloud", f1, f2);

        e1.imprime_info();
    }

}