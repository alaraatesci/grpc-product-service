package com.example.product.client;

import com.example.product.Product;
import com.example.product.ProductListRequest;
import com.example.product.ProductListResponse;
import com.example.product.ProductRequest;
import com.example.product.ProductServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;

public class ProductClient {

    public static void main(String[] args) {

        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("localhost", 9090)
                .usePlaintext()
                .build();

        ProductServiceGrpc.ProductServiceBlockingStub stub =
                ProductServiceGrpc.newBlockingStub(channel);

        try {
            System.out.println("=== GetProduct Tests ===");

            int[] productIds = {101, 102, 103};

            for (int productId : productIds) {
                ProductRequest request = ProductRequest.newBuilder()
                        .setProductId(productId)
                        .build();

                Product product = stub.getProduct(request);

                System.out.println(
                        "ID: " + product.getProductId()
                                + ", Name: " + product.getName()
                                + ", Price: " + product.getPrice()
                                + ", Category: " + product.getCategory()
                                + ", Available: " + product.getAvailable()
                                + ", Rating: " + product.getRating()
                );
            }

            System.out.println("\n=== GetAvailableProducts Test ===");

            ProductListResponse response = stub.getAvailableProducts(
                    ProductListRequest.newBuilder().build()
            );

            for (Product product : response.getProductsList()) {
                System.out.println(
                        product.getProductId()
                                + " - "
                                + product.getName()
                                + " - Rating: "
                                + product.getRating()
                );
            }

            System.out.println("\n=== NOT_FOUND Test ===");

            try {
                ProductRequest unknownRequest = ProductRequest.newBuilder()
                        .setProductId(999)
                        .build();

                stub.getProduct(unknownRequest);

            } catch (StatusRuntimeException e) {
                if (e.getStatus().getCode() == Status.Code.NOT_FOUND) {
                    System.out.println("NOT_FOUND verified successfully.");
                } else {
                    System.out.println("Unexpected status: " + e.getStatus());
                }
            }

            System.out.println("\n=== Deadline Test ===");

            ProductServiceGrpc.ProductServiceBlockingStub deadlineStub =
                    stub.withDeadlineAfter(2, TimeUnit.SECONDS);

            try {
                ProductRequest deadlineRequest = ProductRequest.newBuilder()
                        .setProductId(9999)
                        .build();

                deadlineStub.getProduct(deadlineRequest);

                System.out.println("Deadline test did not expire.");

            } catch (StatusRuntimeException e) {
                if (e.getStatus().getCode() == Status.Code.DEADLINE_EXCEEDED) {
                    System.out.println("DEADLINE_EXCEEDED verified successfully.");
                } else {
                    System.out.println("Unexpected status: " + e.getStatus());
                }
            }

            System.out.println("\n=== StreamProducts Test ===");

            Iterator<Product> products = stub.streamProducts(
                    ProductListRequest.newBuilder().build()
            );

            while (products.hasNext()) {
                Product product = products.next();

                System.out.println(
                        "Received: "
                                + product.getProductId()
                                + " - "
                                + product.getName()
                                + " - Rating: "
                                + product.getRating()
                );
            }

            System.out.println("\n=== Serialization Test ===");

            ProductRequest serializationRequest = ProductRequest.newBuilder()
                    .setProductId(150)
                    .build();

            byte[] bytes = serializationRequest.toByteArray();

            System.out.print("Serialized bytes: ");

            for (byte b : bytes) {
                System.out.printf("%02X ", b);
            }

            System.out.println();

            ProductRequest parsedRequest =
                    ProductRequest.parseFrom(bytes);

            System.out.println(
                    "Parsed productId: " + parsedRequest.getProductId()
            );

            if (parsedRequest.getProductId() == 150) {
                System.out.println("Serialization verified successfully.");
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            channel.shutdown();

            try {
                if (!channel.awaitTermination(5, TimeUnit.SECONDS)) {
                    channel.shutdownNow();
                }
            } catch (InterruptedException e) {
                channel.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }
    }
}
