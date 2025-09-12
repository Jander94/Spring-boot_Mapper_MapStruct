## Descrição
Projeto de estudo sobre mapeamento de objetos usando a biblioteca MapStruct em uma API Spring Boot. O foco é demonstrar a conversão entre Entities e DTOs e um caso de retorno agregado (endereço com pessoas).

## Tecnologias
- Java: 21
- Spring Boot: 3.5.5
- MapStruct: 1.6.3
- PostgreSQL

## Pré-requisitos
- Java 21 instalado (`java -version`)
- Maven Wrapper (já incluso no projeto) ou Maven instalado
- PostgreSQL acessível e um database criado (`mapper-db`)

## Configuração
- Crie o banco de dados `mapper-db` no PostgreSQL.
- Ajuste as credenciais em `src/main/resources/application.properties` se necessário:
```
spring.datasource.url=jdbc:postgresql://localhost:5432/mapper-db
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
```

## Como executar
- Dev (hot reload padrão do Spring Boot):
```
./mvnw spring-boot:run
```

- Build e execução via JAR:
```
./mvnw clean package
java -jar target/relacionamento-mapper-0.0.1-SNAPSHOT.jar
```

## Inserção de UFs manualmente
Inserir UFs para fins de teste:
```sql
insert into public.uf (id, nome, sigla) values
	(1, 'Minas Gerais', 'MG'),
	(2, 'São Paulo', 'SP'),
	(3, 'Distrito Federal', 'DF');
```

## Endpoints

### Endereço
- POST `/endereco`
  - Cria um endereço.
  - Observação: O campo `uf` deve referenciar uma `Uf` existente na base.
  - Exemplo de request:
```
POST /endereco
Content-Type: application/json

{
  "logradouro": "Rua das acácias",
  "numero": 10,
  "bairro": "Centro",
  "uf": {"id": 1, "nome": "Distrito Federal", "sigla": "DF"}
}
```
  - Exemplo de resposta:
```
{
  "id": 10,
  "logradouro": "Rua A",
  "numero": 123,
  "bairro": "Centro",
  "uf": { "id": 1, "sigla": "SP", "nome": "São Paulo" }
}
```

- GET `/endereco`
  - Lista todos os endereços.
  - Resposta: `EnderecoDTO[]`.

- GET `/endereco/filtro?id_endereco={id}`
  - Retorna um `EnderecoComPessoasDTO` contendo o endereço e a lista de pessoas associadas.
  - Exemplo:
```
GET /endereco/filtro?id_endereco=10

{
  "id": 10,
  "logradouro": "Rua A",
  "numero": 123,
  "bairro": "Centro",
  "uf": { "id": 1, "sigla": "SP", "nome": "São Paulo" },
  "pessoas": [
    { "id": 5, "nome": "João", "cpf": "12345678900", "endereco": {
      "id": 10,
      "logradouro": "Rua 2",
      "numero": 20,
      "bairro": "Centro",
      "uf": {
        "id": 2,
        "sigla": "SP",
        "nome": "São Paulo"
      }
      }
    },
    ...
  ]
}
```

### Pessoa Física
- GET `/pessoa`
  - Lista todas as pessoas.
  - Resposta: `PessoaFisicaDTO[]`.

- POST `/pessoa`
  - Cria uma pessoa física.
  - Importante: informe um `endereco` existente. Não há cascata no `ManyToOne`, portanto enviar um endereço sem `id` resultará em erro de entidade transiente.
  - Exemplo de request:
```
POST /pessoa
Content-Type: application/json

{
  "nome": "João",
  "cpf": 78910,
  "endereco":{
    "id": 4,
    "logradouro": "Rua 2",
    "numero": 20,
    "bairro": "Centro",
    "uf": {
      "id": 2,
      "sigla": "SP",
      "nome": "São Paulo"
    }
  }
}
```
  - Exemplo de resposta:
```
{
  "id": 6,
  "nome": "Maria",
  "cpf": "98765432100",
  "endereco": { "id": 10, "logradouro": "Rua A", "numero": 123, "bairro": "Centro", "uf": { "id": 1, "sigla": "SP", "nome": "São Paulo" } }
}
```

## Estrutura de mapeamento (MapStruct)
- `EnderecoMapper` e `PessoaFisicaMapper` usam `componentModel = "spring"` para injeção.
- Mapeamentos de listas e objetos aninhados são gerados automaticamente (nomes de propriedades compatíveis).
- Para detalhes e opções (ex.: formatação, políticas de campos não mapeados), consulte a documentação oficial do MapStruct.

## Observações de build
- O projeto usa Java 21, mas caso encontre erro de compilação relacionado a nível de linguagem, ajuste o `maven-compiler-plugin` para compilar com 21 (exemplo):
```xml
<properties>
  <java.version>21</java.version>
  <org.mapstruct.version>1.6.3</org.mapstruct.version>
  </properties>

<build>
  <plugins>
    <plugin>
      <groupId>org.apache.maven.plugins</groupId>
      <artifactId>maven-compiler-plugin</artifactId>
      <version>3.13.0</version>
      <configuration>
        <source>21</source>
        <target>21</target>
        <annotationProcessorPaths>
          <path>
            <groupId>org.mapstruct</groupId>
            <artifactId>mapstruct-processor</artifactId>
            <version>${org.mapstruct.version}</version>
          </path>
        </annotationProcessorPaths>
      </configuration>
    </plugin>
  </plugins>
</build>
```

## Troubleshooting
- Erro ao salvar `PessoaFisica`: verifique se o `endereco.id` foi informado e existe.
- Erro de FK ao salvar `Endereco`: verifique se `uf.id` existe.
- Erro de compilação (nível de linguagem): alinhe `source/target` do `maven-compiler-plugin` para 21.

## Referências
- MapStruct – documentação e exemplos: https://github.com/mapstruct/mapstruct/blob/main/readme.md