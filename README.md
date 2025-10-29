# Read Me

This project is a small web API application for an account payment system built using Spring Boot. It demonstrates
the use of various Spring Boot features, including RESTful web services, and data persistence with Spring Data JPA.

The application is designed using the Hexagonal Architecture (also known as Ports and Adapters Architecture) to separate
the core business logic from the infrastructure concerns. The main packages are organized as follows:

* `controller`: Contains the REST controllers that handle HTTP requests and responses.
  This layer creates the instances of the domain services (incoming ports) and the repositories adapters (outgoing
  ports), which interact with the infrastructure repositories.
* `domain`: Contains the core domain services and business logic as implemented in domain objects (aggregates). The CQRS
  pattern is applied here, separating commands (write operations) and queries (read operations). The domain services
  represent the incoming ports, while the repository interfaces represent the outgoing ports.
* `infrastructure`: Contains the implementation details for data persistence and external systems. For now, the project
  only contains JPA-based repositories as adapters for the outgoing ports defined in the domain layer. However, the
  chosen architecture allows for easy addition of other types of adapters in the future (e.g., NoSQL)
* `config`: Contains configuration classes for autoconfiguration of the application.

Inside the `domain` package, the following structure is used:

* `framework`: Contains generic interfaces and classes that define the ports (services and adapters) for the
  domain, as well as some common abstract implementations and "guidelines". This small framework is intentionally
  tightly coupled using generic boundaries to ensure that all the implemented services and adapters follow the same
  "pattern".
* `model`: Contains the domain objects (aggregates) that represent the core business entities. An Aggregate Root
  is a domain object that encapsulates related entities and value objects, ensuring consistency and integrity of the
  business rules. The business operations are performed through the Aggregate Root, which acts as the main entry point.
  In theory, the domain model should be agnostic of the underlying persistence mechanism, but for simplicity reasons,
  the same JPA entities from the infrastructure layer are included in the Aggregate objects (not ideal).
* `service`: Contains the domain services that implement the business logic using the Domain objects. A typical command
  service operation has a predefined lifecycle: it first reads the current state of the Aggregate Root, then it performs
  the business operation on the Aggregate Root, then it validates the state of the aggregate and finally, it writes back
  the updated state to the repository.
* `repository`: Contains the repository interfaces and implementations that define the outgoing ports for data retrieval
  and persistence. A typical repository adapter uses the infrastructure objects (i.e. Spring Data JPA) to read and write
  the states of the Aggregate Root. The `read` adapter method will query the initial state of the Aggregate and the
  `write` method will persist the updated state of the Aggregate. The implementation may differ depending on the
  underlying technology (e.g., relational database, NoSQL, etc.), but the Domain model and business logic remains
  unchanged regardless of the chosen infrastructure.

Finally, the application is tested using BDD (Behavior-Driven Development) principles with Cucumber and JUnit 5.
The feature files in the test resources directory define the expected behavior of the application, while the step
definitions implement the test logic. The following step definition structure is used:

* `Given` will create or upsert data directly in the infrastructure layer to set up the initial data each test
  scenarios (background or preconditions).
* `When` steps will typically invoke the REST API endpoints using RestTemplate to simulate user actions.
* `Then` steps will verify the expected outcomes by asserting the data directly in the infrastructure layer. For this
  reason, the cucumber tests also depend on the Spring Boot context to have access to the repositories and other beans.

## To build and deploy the application in docker container

`mvn clean package`

`docker-compose up --build --force-recreate`


## To run the Integration tests

`mvn verify`
