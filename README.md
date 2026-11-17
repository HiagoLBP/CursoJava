# ☕ CursoJava — Práticas de Programação Orientada a Objetos em Java

Repositório de estudos dedicado aos conceitos centrais de **Programação Orientada a Objetos (POO)** na linguagem **Java**, abordando modelagem de domínios, relações de composição, enumerações e manipulação eficiente de textos.

---

## 📌 Conteúdo dos Módulos Práticos

Os módulos estão organizados dentro do diretório [`Estudos/src`](./Estudos/src):

### 1. 🏢 Composição e Enumerações (`ExercicioEnumComposicao`)
* **Conceito:** Relações de associação "tem-um" (*has-a*), contratos de trabalho e níveis profissionais.
* **Classes Principais:**
  * `Worker`: Gerencia dados do trabalhador, salário base e lista de contratos.
  * `HourContract`: Modela o valor por hora, horas trabalhadas e cálculo de rendimentos.
  * `Department`: Associação do trabalhador a um departamento específico.
  * `WorkerLevel`: Enumeração que define o nível do profissional (`JUNIOR`, `MID_LEVEL`, `SENIOR`).

### 2. 📝 Otimização com StringBuilder (`ExerciciodemoStringBuilder`)
* **Conceito:** Construção e concatenação performática de cadeias de caracteres sem sobrecarga de memória via `StringBuilder`.
* **Classes Principais:**
  * `Post`: Postagem com título, conteúdo, contagem de curtidas, data formatada e lista de comentários.
  * `Comment`: Modela comentários associados a uma publicação.

### 3. 🛒 Sistema de Pedidos e Compras (`ExerciciodeFixacao`)
* **Conceito:** Domínio integrado de e-commerce e processamento de compras.
* **Classes Principais:**
  * `Order`: Ordem de compra com data, status e totalização.
  * `OrderStatus`: Enumeração do ciclo de vida do pedido (`PENDING_PAYMENT`, `PROCESSING`, `SHIPPED`, `DELIVERED`).
  * `OrderItem`: Item do pedido com quantidade, preço unitário e subtotal calculado.
  * `Product`: Produto com nome e valor.
  * `Client`: Cliente com nome, e-mail e data de nascimento.

---

## 📂 Estrutura do Projeto

```
CursoJava/
├── Estudos/
│   └── src/
│       ├── ExercicioEnumComposicao/
│       │   ├── entities/
│       │   └── Main.java
│       ├── ExerciciodemoStringBuilder/
│       │   ├── entities/
│       │   └── Main.java
│       └── ExerciciodeFixacao/
│           ├── entities/
│           └── Main.java
└── README.md
```

---

## 🚀 Como Executar os Exemplos

Certifique-se de ter o **JDK 17+** ou **JDK 21** instalado.

### Executando via Terminal:
Navegue até o diretório de fontes:

```bash
cd Estudos/src

# Exemplo: Compilar e rodar o Sistema de Pedidos
javac ExerciciodeFixacao/Main.java ExerciciodeFixacao/entities/*.java ExerciciodeFixacao/entities/enums/*.java
java ExerciciodeFixacao.Main
```

### Executando em IDEs:
Você pode abrir o projeto diretamente no **VS Code** ou **IntelliJ IDEA** e executar a classe `Main.java` de qualquer um dos três módulos desejados.

---

## 👨‍💻 Autor

Desenvolvido por **[Hiago L. B. P.](https://github.com/HiagoLBP)**.
