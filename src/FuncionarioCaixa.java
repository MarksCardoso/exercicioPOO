public class FuncionarioCaixa {
    private String nome;
    private String endereco;
    private Calculadora calculadora;

    public FuncionarioCaixa(String nome, String endereco, Calculadora calculadora) {
        this.nome = nome;
        this.endereco = endereco;
        this.calculadora = calculadora;
    }

    public float somar(float x, float y){
        return calculadora.somar(x,y);
    }

    public float subtrair(float x, float y){
        return calculadora.subtrair(x,y);
    }

    public float multiplica(float x, float y){
        return calculadora.multiplica(x,y);
    }

    public float divide(float x, float y){
        return calculadora.divide(x,y);
    }

    public float eleve_ao_quadrado(int x){
        return calculadora.eleve_ao_quadrado(x);
    }

    public float eleve_ao_cubo(int x){
        return calculadora.eleve_ao_cubo(x);
    }

    public void imprime_info(){
        System.out.println(getNome());
        System.out.println(getEndereco());
        calculadora.imprime_info();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Calculadora getCalculadora() {
        return calculadora;
    }

    public void setCalculadora(Calculadora calculadora) {
        this.calculadora = calculadora;
    }
}
