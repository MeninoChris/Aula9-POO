import java.util.*;

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Vestido", 100);

        p1.adicionaDescontoAbsoluto(10.0);
        p1.adicionaDescontoRelativo(20.0);
        System.out.println(p1);

        Produto p2 = new Produto("Água", 2.0);
        p2.adicionaDescontoAbsoluto(0.15);

        Produto p3 = new Produto("Carro", 100000.0);

        p3.adicionaDescontoAbsoluto(10000.0);
        p3.adicionaDescontoRelativo(7.0);

        Produto p4 = new Produto("Jogo", 400.0);

        p4.adicionaDescontoAbsoluto(50.00);
        p4.adicionaDescontoRelativo(15.0);

        List<Produto> produtos = new ArrayList<>();
        produtos.add(p1);
        produtos.add(p2);
        produtos.add(p3);
        produtos.add(p4);
        System.out.println(produtos);

        produtos.sort(Comparator.comparing(Produto::getPreco));
        System.out.println(produtos);

        List<Integer> ints = new ArrayList<>();
        ints.add(5);
        ints.add(2);
        ints.add(1000);
        ints.add(-4);
        System.out.println(ints);
        Collections.sort(ints);
        System.out.println(ints);
        Collections.reverse(ints);
        System.out.println(ints);
    }
}