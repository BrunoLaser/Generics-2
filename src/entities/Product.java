package entities;

/**
 * Representa um produto com nome e preço.
 * <p>
 * Esta classe implementa a interface {@link Comparable} para permitir que
 * objetos
 * {@code Product} tenham uma ordem natural baseada em seu preço.
 * Para manter a consistência do contrato, os métodos {@code equals} e
 * {@code hashCode}
 * também devem ser implementados se a comparação for mais complexa.
 */
public class Product implements Comparable<Product> {

    private String name;
    private Double price;

    /**
     * @param name  O nome do produto.
     * @param price O preço do produto.
     */
    public Product(String name, Double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    /**
     * Retorna uma representação textual do produto.
     *
     * @return Uma string formatada como "Nome, Preço" (ex: "TV, 900.00").
     */
    @Override
    public String toString() {
        return name + ", " + String.format("%.2f", price);
    }

    /**
     * Compara este produto com outro com base no preço.
     * Este é o método que define a "ordem natural" dos produtos.
     *
     * @param other O outro {@code Product} a ser comparado.
     * @return um valor negativo, zero ou um valor positivo se o preço deste produto
     *         for menor, igual ou maior que o preço do outro produto.
     */
    @Override
    public int compareTo(Product other) {
        return price.compareTo(other.getPrice());
    }

}
