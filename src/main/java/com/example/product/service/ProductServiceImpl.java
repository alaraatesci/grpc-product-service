package com.example.product.service;

import com.example.product.Product;
import com.example.product.ProductListRequest;
import com.example.product.ProductListResponse;
import com.example.product.ProductRequest;
import com.example.product.ProductServiceGrpc;
import com.example.product.repository.ProductRepository;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;

public class ProductServiceImpl extends ProductServiceGrpc.ProductServiceImplBase {

    private final ProductRepository repository;

    public ProductServiceImpl() {
        this.repository = new ProductRepository();
    }

    @Override
    public void getProduct(
            ProductRequest request,
            StreamObserver<Product> responseObserver) {

        try {
            if (request.getProductId() == 9999
                    && "true".equalsIgnoreCase(System.getenv("DEADLINE_TEST"))) {

                Thread.sleep(3000);
            }

            repository.findById(request.getProductId())
                    .ifPresentOrElse(
                            product -> {
                                responseObserver.onNext(product);
                                responseObserver.onCompleted();
                            },
                            () -> responseObserver.onError(
                                    Status.NOT_FOUND
                                            .withDescription(
                                                    "Product not found: " + request.getProductId())
                                            .asRuntimeException()
                            )
                    );

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            responseObserver.onError(
                    Status.CANCELLED
                            .withDescription("Request interrupted")
                            .withCause(e)
                            .asRuntimeException()
            );

        } catch (Exception e) {
            responseObserver.onError(
                    Status.INTERNAL
                            .withDescription("Failed to retrieve product")
                            .withCause(e)
                            .asRuntimeException()
            );
        }
    }

    @Override
    public void getAvailableProducts(
            ProductListRequest request,
            StreamObserver<ProductListResponse> responseObserver) {

        try {
            ProductListResponse response = ProductListResponse.newBuilder()
                    .addAllProducts(repository.findAvailable())
                    .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();

        } catch (Exception e) {
            responseObserver.onError(
                    Status.INTERNAL
                            .withDescription("Failed to retrieve available products")
                            .withCause(e)
                            .asRuntimeException()
            );
        }
    }

    @Override
    public void streamProducts(
            ProductListRequest request,
            StreamObserver<Product> responseObserver) {

        try {
            for (Product product : repository.findAvailable()) {
                responseObserver.onNext(product);
            }

            responseObserver.onCompleted();

        } catch (Exception e) {
            responseObserver.onError(
                    Status.INTERNAL
                            .withDescription("Failed to stream products")
                            .withCause(e)
                            .asRuntimeException()
            );
        }
    }
}
