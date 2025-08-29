public class Empresa {
    private String nome;
    private FuncionarioCaixa funcionario1;
    private FuncionarioCaixa funcionario2;

    public Empresa(String nome, FuncionarioCaixa funcionario1, FuncionarioCaixa funcionario2) {
        this.nome = nome;
        this.funcionario1 = funcionario1;
        this.funcionario2 = funcionario2;
    }

    public void imprime_info(){
        System.out.println("==== Empresa ====");
        System.out.println("Nome da Empresa: " + nome);

        System.out.println("\n--- Funcionário 1 ---");
        funcionario1.imprime_info();

        System.out.println("\n--- Funcionário 2 ---");
        funcionario2.imprime_info();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public FuncionarioCaixa getFuncionario1() {
        return funcionario1;
    }

    public void setFuncionario1(FuncionarioCaixa funcionario1) {
        this.funcionario1 = funcionario1;
    }

    public FuncionarioCaixa getFuncionario2() {
        return funcionario2;
    }

    public void setFuncionario2(FuncionarioCaixa funcionario2) {
        this.funcionario2 = funcionario2;
    }
}
