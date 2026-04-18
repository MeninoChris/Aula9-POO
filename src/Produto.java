import java.util.ArrayList;
import java.util.List;

public class Produto {
    private String nome;
    private double precoBase;
    List<Desconto> descontos = new ArrayList<>();

    public Produto(String nome, double precoBase) {
        this.nome = nome;
        this.precoBase = precoBase;
    }

    public void adicionaDescontoAbsoluto(double valor){
        descontos.add(new DescontoAbsoluto(valor));
    }

    public void adicionaDescontoRelativo(double porcentagem){
        descontos.add(new DescontoRelativo(porcentagem));
    }

    public double getPreco(){
        double preco = this.precoBase;
        for(Desconto d : descontos){
            preco = d.precoReduzido(preco);
        }
        return preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    Desconto d = new DescontoRelativo(10.0);

    private abstract class Desconto{
        public abstract double precoReduzido(double precoBase);
    }

    private class DescontoRelativo extends Desconto{
        private double porcentagem;

        public DescontoRelativo(double porcentagem) {
            if(porcentagem < 0.0){
                this.porcentagem = 0.0;
            } else if(porcentagem > 100) {
                this.porcentagem = 100;
            } else{
                this.porcentagem = porcentagem;
            }
        }

        @Override
        public double precoReduzido(double precoBase) {
            double desconto = precoBase * this.porcentagem / 100;
            return precoBase - desconto;
        }
    }

    private class DescontoAbsoluto extends Desconto{
        private double valor;

        DescontoAbsoluto(double valor){
            if(this.valor < 0) { this.valor = 0.0; }
            this.valor = valor;
        }

        @Override
        public double precoReduzido(double precoBase) {
            if(this.valor > precoBase){
                return 0.0;
            }
            return precoBase - this.valor;
        }
    }

    @Override
    public String toString() {
        return "\n nome='" + nome + '\'' +
                ", precoBase=" + precoBase +
                ", desconto= " + (this.precoBase - getPreco()) +
                ", preco Final= " + getPreco() +
                '}';
    }
}
