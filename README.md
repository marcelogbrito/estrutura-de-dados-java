# Estrutura de Dados em Java


Este projeto contém exemplos didáticos de uso das principais estruturas de dados em Java:

- **Array**
- **ArrayList**
- **LinkedList**
- **Stack**
- **Queue**
- **PriorityQueue**
- **Deque**
- **TreeSet**
- **HashSet**
- **EnumSet**
- **Map**
- **HashMap**
- **TreeMap**
- **Hashtable**
- **EnumMap**
- **BitSet**
- **Graph** (implementação própria)
- **Heap**
- **Trie** (implementação própria)

Cada estrutura possui uma classe de exemplo no diretório `src`, com comentários explicativos e demonstração das operações básicas: adição, alteração, substituição e remoção de elementos.


## Como compilar, executar e testar com Maven

1. Compile o projeto:

```bash
mvn compile
```

2. Execute uma classe de exemplo (por exemplo, ArrayList):

```bash
mvn exec:java -Dexec.mainClass="collections.ExemploArrayList"
```

3. Execute os testes automatizados:

```bash
mvn test
```

4. Para empacotar o projeto (gerar um JAR):

```bash
mvn package
```

### Exemplos de execução

Executando o exemplo de Array:

```bash
mvn exec:java -Dexec.mainClass="arrays.ExemploArray"
```

Executando o exemplo de LinkedList:

```bash
mvn exec:java -Dexec.mainClass="collections.ExemploLinkedList"
```

Executando o exemplo de Stack:

```bash
mvn exec:java -Dexec.mainClass="collections.ExemploStack"
```

Executando o exemplo de Queue:

```bash
mvn exec:java -Dexec.mainClass="collections.ExemploQueue"
```

Executando o exemplo de TreeSet:

```bash
mvn exec:java -Dexec.mainClass="collections.ExemploTreeSet"
```

## Testes

Para fins didáticos, cada classe de exemplo já imprime no console o resultado das operações. Se desejar, você pode criar testes automatizados utilizando JUnit. Veja um exemplo básico abaixo:

```java
import collections.ExemploArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ExemploArrayListTest {
		@Test
		void testAdicao() {
				ArrayList<String> lista = new ArrayList<>();
				lista.add("A");
				assertEquals(1, lista.size());
				assertEquals("A", lista.get(0));
		}
		// Implemente outros testes para remoção, alteração, etc.
}
```

Para rodar testes, adicione o JUnit ao seu classpath ou utilize uma ferramenta como Maven ou Gradle.

## Estrutura do Projeto

```
src/
	arrays/ExemploArray.java
	collections/ExemploArrayList.java
	collections/ExemploLinkedList.java
	collections/ExemploStack.java
	collections/ExemploQueue.java
	collections/ExemploTreeSet.java
	maps/ExemploMap.java
	Main.java
```

## Sobre

Este projeto é voltado para fins didáticos e pode ser expandido conforme a necessidade de estudo.
