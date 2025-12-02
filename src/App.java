import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import entities.Product;
import services.CalculationService;

/**
 * Aplicação principal que lê uma lista de produtos de um arquivo,
 * encontra o produto mais caro utilizando um serviço de cálculo genérico
 * e exibe o resultado no console.
 */
public class App {
    /**
     * Ponto de entrada do programa (entry point).
     * 
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {

        List<Product> list = new ArrayList<>();
        String path = "src/assets/arquivo.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line = br.readLine();
            while (line != null) {
                String[] fields = line.split(",");
                list.add(new Product(fields[0], Double.parseDouble(fields[1])));
                line = br.readLine();
            }

            Product x = CalculationService.max(list);
            System.out.println("Most expensive:");
            System.out.println(x);

        } catch (IOException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid price format in file: " + e.getMessage());
        }

    }

}
