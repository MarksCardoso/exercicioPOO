public class Calculadora {
    private String cor;
    private float memoria;

    public Calculadora(String cor, float memoria) {
        this.cor = cor;
        this.memoria = memoria;
    }

    public float somar(float x, float y){
        return x + y;
    }

    public float subtrair(float x, float y){
        return x - y;
    }

    public float multiplica(float x, float y){
        return x * y;
    }

    public float divide(float x, float y){
        return x / y;
    }

    public float eleve_ao_quadrado(int x){
        return x * x;
    }

    public float eleve_ao_cubo(int x){
        return x * x * x;
    }

    public void imprime_info(){
        System.out.println(getCor());
        System.out.println(getMemoria());
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public float getMemoria() {
        return memoria;
    }

    public void setMemoria(float memoria) {
        this.memoria = memoria;
    }
}
