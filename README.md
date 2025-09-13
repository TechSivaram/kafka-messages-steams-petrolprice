# Kafka Petrol Price Application ⛽

This is a Spring Boot application that demonstrates real-time data streaming using Apache Kafka. It includes a producer, a consumer, and a stream processor to simulate and process live petrol price data.

## Features ✨

* **Producer API:** A REST endpoint that allows you to publish a petrol price to a Kafka topic.
* **Consumer:** A listener that receives the petrol price updates from Kafka and prints them to the console.
* **Kafka Streams Processor:** A stream application that consumes raw price data, transforms it, and outputs a cleaned version to a new Kafka topic.
* **Single-Project Architecture:** The producer, consumer, and stream processor are all configured within a single Spring Boot application for simplicity.

---

## Prerequisites ✅

Before running the application, ensure you have the following installed:

* **Java 17 or higher**
* **Apache Kafka:** A running Kafka broker and Zookeeper (or a KRaft-based setup) on your local machine. The application is configured to connect to `localhost:9092`.

---

## Getting Started 🚀

### 1. Clone the Repository


```bash
git clone <your-repository-url>
cd <your-project-directory>

```

### 2. Configure Kafka
Ensure your Kafka server is running. If you are using a local setup, the application is configured to automatically create the necessary topics upon startup.

### 3. Build and Run the Application
You can build and run the application using Maven or your IDE (e.g., VS Code with the Spring Boot extension).

# Using Maven:

### Package the application


```bash
./mvnw clean package

```

### Run the application

```bash
java -jar target/<your-application-name>.jar

Alternatively, from your IDE, find the main class (e.g., com.example.demo.DemoApplication.java) and run its main method.

```

## Usage 🎯
Once the application is running, the consumer and stream processor will automatically start listening for messages.

### Publishing a Petrol Price
To publish a new petrol price, use your web browser or a tool like curl to make a POST request to the producer API.

```Bash

# Example using curl
curl -X POST "http://localhost:8080/api/petrol/publish?price=98.50"
You can change the price to any value.

```

### Monitoring Messages
**Producer:** The console output of your running application will show messages being produced.

**Consumer:** The console will also show messages being consumed from the raw price topic.

**Stream Processor:** The stream processor will automatically write the cleaned prices to the processed-prices-topic. You can use a console consumer to verify the output.

```Bash

# Run this command in a new terminal to see the processed prices
D:\kafka_2.13-4.1.0>.\bin\windows\kafka-console-consumer.bat --topic processed-prices-

```