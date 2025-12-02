# Projeto Genéricos - Cálculo do Produto Mais Caro

Este é um projeto de exemplo em Java que demonstra o uso de **Generics** para criar um serviço de cálculo reutilizável. O programa lê uma lista de produtos de um arquivo de texto, cada um com um nome e um preço, e utiliza um serviço genérico para identificar e exibir o produto mais caro.

## Objetivo

O principal objetivo é ilustrar os seguintes conceitos de Java:

- **Generics**: Criação de classes e métodos que operam com tipos parametrizados, promovendo a reutilização de código e a segurança de tipo.
- **Interface `Comparable`**: Implementação do método `compareTo` para definir uma ordem natural para os objetos.
- **Tratamento de Exceções**: Uso de blocos `try-catch` para lidar com erros de I/O (leitura de arquivo) e de formatação de dados.
- **Leitura de Arquivos**: Uso de `FileReader` e `BufferedReader` para processar dados de um arquivo de texto.

## Estrutura do Projeto

- `src/App.java`: Classe principal (entry point) que orquestra a leitura do arquivo, a chamada ao serviço de cálculo e a exibição do resultado no console.
- `src/entities/Product.java`: Classe de modelo que representa um produto. Ela encapsula os dados (nome e preço) e implementa `Comparable<Product>` para permitir que os produtos sejam comparados com base no preço.
- `src/services/CalculationService.java`: Contém um método estático e genérico `max()` que pode encontrar o maior elemento em qualquer lista de objetos que implementem a interface `Comparable`.
- `src/assets/arquivo.txt`: Arquivo de entrada de exemplo contendo os dados dos produtos.

## Como Executar

1. **Pré-requisitos**: Certifique-se de ter o JDK (Java Development Kit) instalado e configurado em seu ambiente.
2. **Arquivo de Entrada**: O programa espera encontrar um arquivo de texto em `src/assets/arquivo.txt`. Cada linha deve conter o nome de um produto e seu preço, separados por vírgula.

    Exemplo de `arquivo.txt`:

    ```
    TV,900.00
    Notebook,1200.00
    Tablet,450.50
    ```

3. **Compilação e Execução**: Compile e execute a classe `App.java` a partir da sua IDE ou via linha de comando. O programa irá ler o arquivo, processar os dados e imprimir o produto mais caro no console.
