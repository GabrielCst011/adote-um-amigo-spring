# 🐾 Adote um Amigo - Sistema de Adoção de Animais

## 📋 Sobre o Projeto

Este projeto foi desenvolvido como atividade prática da disciplina de Java na faculdade FECAF. O objetivo era replicar e adaptar o exemplo de API REST com Spring Boot apresentado em sala de aula, criando uma aplicação completa de gerenciamento de animais para adoção.

## 🎯 Objetivo da Atividade

Aplicar os conceitos de Spring Boot aprendidos em aula para criar uma API REST funcional, incluindo:
- Configuração de projeto Spring Boot
- Criação de Controllers REST
- Modelagem de dados com POJOs
- Carregamento de dados a partir de arquivo JSON
- Implementação de endpoints GET
- Configuração de CORS para integração com front-end

## 🛠️ Tecnologias Utilizadas

### Backend
- **Java 21**
- **Spring Boot 4.0.0-RC1**
- **Maven** - Gerenciamento de dependências
- **Jackson** - Serialização/Deserialização JSON

### Frontend
- **HTML5**
- **CSS3** - Design responsivo e animações
- **JavaScript (Vanilla)** - Consumo da API REST
- **Interface gerada com auxílio de IA** - Para demonstração da API

## 📁 Estrutura do Projeto

```
project-1-spring/
├── src/
│   └── main/
│       ├── java/br/com/fecaf/
│       │   ├── App.java                    # Classe principal Spring Boot
│       │   ├── controller/
│       │   │   └── AnimalController.java   # Controller REST
│       │   └── model/
│       │       └── Animal.java             # Modelo de dados
│       └── resources/
│           └── data/
│               └── animals.json            # Base de dados (20 animais)
├── index.html                              # Interface web
├── pom.xml                                 # Configuração Maven
└── README.md
```

## 🚀 Como Executar

### Pré-requisitos
- Java 21 ou superior
- Maven instalado
- Navegador web moderno

### Executando o Backend

1. Clone o repositório ou extraia os arquivos do projeto

2. Navegue até a pasta do projeto:
```bash
cd project-1-spring
```

3. Execute o projeto com Maven:
```bash
mvn spring-boot:run
```

4. O servidor estará disponível em: `http://localhost:8080`

### Executando o Frontend

1. Certifique-se de que o backend está rodando

2. Abra o arquivo `index.html` no navegador

3. A aplicação carregará automaticamente os dados da API

## 📡 Endpoints da API

### Listar todos os animais
```
GET http://localhost:8080/api/v1/animals
```

**Resposta:**
```json
[
  {
    "id": 1,
    "nome": "Max",
    "idade": "2 anos",
    "raca": "Labrador",
    "cor": "Preto",
    "sexo": "Macho",
    "porte": "Grande",
    "castrado": true,
    "vacinas": "Completa",
    "url": "https://images.pexels.com/photos/162149/..."
  }
]
```

### Buscar animal por ID
```
GET http://localhost:8080/api/v1/animals/{id}
```

**Exemplo:**
```
GET http://localhost:8080/api/v1/animals/1
```

**Resposta:**
```json
{
  "id": 1,
  "nome": "Max",
  "idade": "2 anos",
  "raca": "Labrador",
  "cor": "Preto",
  "sexo": "Macho",
  "porte": "Grande",
  "castrado": true,
  "vacinas": "Completa",
  "url": "https://images.pexels.com/photos/162149/..."
}
```

## 🎨 Funcionalidades do Frontend

- ✅ Listagem de todos os animais em grid responsivo
- ✅ Filtros por nome, sexo, porte e status de castração
- ✅ Visualização detalhada de cada animal em modal
- ✅ Design moderno com animações e transições suaves
- ✅ Responsivo para dispositivos móveis
- ✅ Tratamento de erros de conexão com a API

## 💡 Conceitos Aplicados

### Spring Boot
- `@SpringBootApplication` - Configuração automática
- `@RestController` - Criação de endpoints REST
- `@RequestMapping` - Mapeamento de rotas
- `@GetMapping` - Endpoints HTTP GET
- `@PathVariable` - Parâmetros de URL
- `@CrossOrigin` - Configuração CORS
- `@PostConstruct` - Inicialização de dados

### Java
- POJOs (Plain Old Java Objects)
- Getters e Setters
- Anotações Jackson para mapeamento JSON
- Método `toString()` customizado
- Manipulação de coleções (List)

### Padrões de Projeto
- MVC (Model-View-Controller)
- REST API
- Separação de responsabilidades

## 📊 Base de Dados

O projeto utiliza um arquivo JSON com 20 animais cadastrados, incluindo:
- 🐕 Cães de diversas raças (Labrador, Golden Retriever, Beagle, etc.)
- 🐱 Gatos (Siamês, Persa, Maine Coon, Sphynx)
- 🐾 Animais SRD (Sem Raça Definida)

Cada animal possui informações completas sobre idade, raça, cor, sexo, porte, status de castração, vacinas e foto.

## 🎓 Aprendizados

Este projeto permitiu aplicar na prática:
- Configuração e estruturação de um projeto Spring Boot
- Criação de APIs RESTful
- Integração entre backend e frontend
- Manipulação de dados JSON
- Boas práticas de desenvolvimento Java
- Versionamento e documentação de código

## 👨‍💻 Autor

Projeto desenvolvido como atividade acadêmica - FECAF

## 🤖 Observações

O front-end (index.html) foi gerado com auxílio de Inteligência Artificial para demonstrar o consumo da API REST desenvolvida. O foco principal da atividade foi a implementação do backend com Spring Boot.

## 📝 Licença

Este projeto foi desenvolvido para fins educacionais.
