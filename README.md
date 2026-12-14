# COMP301 gRPC Product Service

**Student Name:** Alara Ateşci  
**Student ID:** 20241604046

A gRPC-based Product Service implemented using Java, Protocol Buffers, and Maven.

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

The service provides:

- `GetProduct` - Retrieves a product by ID.
- `GetAvailableProducts` - Returns all available products.
- `StreamProducts` - Streams available products individually using server-side streaming.

The server runs on `localhost:9090`.

## Product Data

The repository contains at least seven products from these categories:

- Electronics
- Books
- Home
- Accessories

The products include both available and unavailable products.

## Error Handling

When a requested product does not exist, the service returns the gRPC `NOT_FOUND` status.

The client also demonstrates a 2-second deadline and verifies `DEADLINE_EXCEEDED` using a controlled delay during testing.

## Serialization

A `ProductRequest` with product ID `150` is serialized.

Expected serialized bytes:

`08 96 01`

The bytes are parsed back and the product ID is verified as `150`.

## Schema Evolution

The `Product` message includes a `rating` field using the next available protobuf field number.

Product ratings are assigned and displayed by the client.

## Build

```bash
mvn clean compile
