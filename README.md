# Notification Service

O **Notification Service** é um microsserviço de alta performance desenvolvido para centralizar o envio de notificações multiplataforma. O projeto foi construído utilizando os conceitos mais modernos de engenharia de software para garantir que o sistema seja testável, escalável e de fácil manutenção.

##  Arquitetura

O sistema adota a **Arquitetura Hexagonal (Ports & Adapters)**, garantindo o desacoplamento total entre o núcleo de negócio e as tecnologias externas.

* **Ports (Interfaces):** Definem os contratos e regras específicas para a entrada e saída de dados, protegendo a lógica de negócio.
* **Adapters (Implementações):** Atuam como a ponte entre o mundo externo e o domínio. Eles definem as implementações técnicas (como APIs de terceiros ou protocolos de rede) que são utilizadas em tempo de execução.



---

##  Design Patterns Utilizados

Para garantir a qualidade e a flexibilidade do código, foram aplicados os seguintes padrões de projeto:

### **Static Factory Method**
Método de classe estático utilizado para criar objetos imutáveis sem a necessidade de instanciação manual por construtores públicos.
* **Objetivo:** Garantir a integridade dos dados e a consistência do objeto `Notification` desde o momento da sua criação, entregando um objeto sempre válido para o sistema.

### **Strategy**
Define o algoritmo específico (Bean) que deve ser utilizado em runtime de acordo com a nomenclatura configurada.
* **Objetivo:** Realizar a injeção do Adapter correto (SMS ou E-mail) com base no `TypeNotification` recebido na requisição, permitindo que novos canais sejam adicionados sem alterar a lógica central.



---

##  Tecnologias e Integrações

* **Java & Spring Boot:** Base do ecossistema e gerenciamento de Injeção de Dependências.
* **SDK Twilio:** Adaptador especializado para o envio de mensagens SMS globais.
* **JavaMail:** Adaptador para disparos de e-mail via protocolo SMTP.
* **Bean Validation:** Validação rigorosa de formatos de E-mail e Telefones (Padrão Brasil +55).

---

##  Validações Integradas

O serviço conta com validações customizadas via **Regex** para garantir que os dados de entrada estejam corretos antes de atingirem a camada de negócio:

* **Telefones:** Validação do padrão brasileiro `+55 (DDD) 9XXXX-XXXX`.
* **E-mails:** Validação de sintaxe padrão RFC.

---

##  Tratamento de Erros

O projeto utiliza um **GlobalExceptionHandler** para interceptar exceções em toda a aplicação. Isso garante que o cliente da API receba respostas padronizadas e claras, utilizando o `getReasonPhrase()` do HTTP Status para descrições amigáveis e precisas.
