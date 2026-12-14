# COMP301 – Building a gRPC-Based Product Service

**Student Name:** Alara Ateşci  
**Student ID:** 20241604046  
**Course:** COMP301 – Software Architectures  
**Assignment:** Building a gRPC-Based Product Service

## Prerequisites

- Java 21
- Maven 3.x
- gRPC Java
- Protocol Buffers

## Technologies

- Java 21
- gRPC
- Protocol Buffers
- Maven

## Project Structure

- `src/main/proto/product.proto` - Protobuf service and message definitions
- `src/main/java/com/example/product/repository` - In-memory product repository
- `src/main/java/com/example/product/service` - gRPC service implementation
- `src/main/java/com/example/product/server` - gRPC server
- `src/main/java/com/example/product/client` - gRPC client

## Product Service

The service provides the following RPC operations:

- `GetProduct` - Retrieves a product by ID.
- `GetAvailableProducts` - Returns all available products.
- `StreamProducts` - Streams available products individually using server-side streaming.

The gRPC server runs on:

- **Host:** `localhost`
- **Port:** `9090`

## Product Data

The in-memory repository contains eight products across the required categories:

- Electronics
- Books
- Home
- Accessories

The repository contains both available and unavailable products.

## Error Handling

When a requested product does not exist, the service returns the gRPC `NOT_FOUND` status.

The client configures a 2-second deadline using `withDeadlineAfter(2, TimeUnit.SECONDS)`. For deadline testing, the server enables a controlled 3-second delay when the `DEADLINE_TEST` environment variable is set to `true`. This causes the client request to exceed its 2-second deadline and verifies `DEADLINE_EXCEEDED`. For normal execution, the controlled delay is disabled by default.

## Server Streaming

`StreamProducts` uses server-side streaming to send available products individually with `onNext()` and completes the stream with `onCompleted()`.

The client processes each product as it arrives.

## Serialization

A `ProductRequest` with product ID `150` is serialized using Protocol Buffers.

Expected serialized bytes:

`08 96 01`

The serialized data is parsed back and the decoded product ID is verified as `150`.

## Schema Evolution

The `Product` message includes a `rating` field using the next available Protobuf field number (`7`).

Ratings are assigned to the sample products and displayed by the client.

## Build

From the project root:

```bash
mvn clean compile
```

## Run the Server

Open a terminal in the project root and run:

```bash
mvn exec:java -Dexec.mainClass="com.example.product.server.ProductServer"
```

The server starts on `localhost:9090`.

## Run the Client

Open a second terminal in the project root and run:

```bash
mvn exec:java -Dexec.mainClass="com.example.product.client.ProductClient"
```

The client connects to the gRPC server at `localhost:9090` and demonstrates:

- Unary product lookup
- Available product retrieval
- `NOT_FOUND` error handling
- 2-second deadline handling
- Server-side streaming
- Protobuf serialization and deserialization
- Product rating display

## Verification

The implementation has been tested for:

- Successful Maven compilation
- Product lookup for existing product IDs
- `NOT_FOUND` for an unknown product ID
- `GetAvailableProducts` returning only available products
- Server-side streaming of available products
- Serialization of product ID `150` to `08 96 01`
- Deserialization back to product ID `150`
- Product rating generation and display
- gRPC server running on port `9090`

## Incomplete Features

There are no known incomplete features for the requirements of this laboratory assignment.
