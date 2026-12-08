package com.example.course.entities.enums;

public enum OrderStatus {
    WAITING_PAYMENT(1),
    PAID(2),
    SHIPPED(3),
    DELIVERED(4),
    CANCELLED(5);

    private int code;
    private OrderStatus(int code){
        this.code = code;
    }
    public int getCode(){
        return this.code;
    }
    public static OrderStatus valueOf(int code){
        for (OrderStatus value : OrderStatus.values()){//OrderStatus.values() percorre o array inteiro dos tipos enumerados e
            if (value.getCode() == code){
                return value;
            }
        }
        throw new IllegalArgumentException("Invalid Order Status");
    }
}
