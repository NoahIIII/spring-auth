package com.noah.demo.payload;

import java.util.Objects;

/**
 * A generic API response wrapper class that encapsulates the success status,
 * message, and data of an API response.
 *
 * @param <T> the type of the data payload
 */
public final class ApiResponse<T> {
    private final boolean success;
    private final String message;
    private final T data;

    /**
     * Private constructor to enforce use of builder or static factory methods.
     */
    private ApiResponse(Builder<T> builder) {
        this.success = builder.success;
        this.message = builder.message != null ? builder.message : "";
        this.data = builder.data;
    }

    /**
     * Creates a successful response with message and data.
     *
     * @param message the response message
     * @param data    the response data
     * @param <T>     the type of the data
     * @return ApiResponse instance
     */
    public static <T> ApiResponse<T> success(String message, T data) {
        return new Builder<T>()
                .success(true)
                .message(message)
                .data(data)
                .build();
    }

    /**
     * Creates a successful response with only a message.
     *
     * @param message the response message
     * @param <T>     the type of the data
     * @return ApiResponse instance
     */
    public static <T> ApiResponse<T> success(String message) {
        return new Builder<T>()
                .success(true)
                .message(message)
                .build();
    }

    /**
     * Creates an error response with a message.
     *
     * @param message the error message
     * @param <T>     the type of the data
     * @return ApiResponse instance
     */
    public static <T> ApiResponse<T> error(String message) {
        return new Builder<T>()
                .success(false)
                .message(message)
                .build();
    }

    /**
     * Creates an error response with message and data.
     *
     * @param message the error message
     * @param data    the error data
     * @param <T>     the type of the data
     * @return ApiResponse instance
     */
    public static <T> ApiResponse<T> error(String message, T data) {
        return new Builder<T>()
                .success(false)
                .message(message)
                .data(data)
                .build();
    }

    /**
     * Builder class for creating ApiResponse instances.
     *
     * @param <T> the type of the data
     */
    public static class Builder<T> {
        private boolean success;
        private String message;
        private T data;

        public Builder<T> success(boolean success) {
            this.success = success;
            return this;
        }

        public Builder<T> message(String message) {
            this.message = message;
            return this;
        }

        public Builder<T> data(T data) {
            this.data = data;
            return this;
        }

        public ApiResponse<T> build() {
            return new ApiResponse<>(this);
        }
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }

    @Override
    public String toString() {
        return "ApiResponse{" +
                "success=" + success +
                ", message='" + message + '\'' +
                ", data=" + data +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        ApiResponse<?> that = (ApiResponse<?>) o;
        return success == that.success &&
                Objects.equals(message, that.message) &&
                Objects.equals(data, that.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(success, message, data);
    }
}