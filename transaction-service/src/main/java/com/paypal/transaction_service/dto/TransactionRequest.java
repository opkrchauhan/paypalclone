package com.paypal.transaction_service.dto;

public class TransactionRequest {
    private Long senderId;
    private Long receiverId;
    private double amount;

    public TransactionRequest(Long senderId, Long receiverId, double amount) {
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.amount = amount;
    }

    public Long getSenderId() {
        return senderId;
    }

    public void setSenderId(Long senderId) {
        this.senderId = senderId;
    }

    public Long getReceiverId() {
        return getReceiverId();
    }

    public void setRecieverName(Long receiverId) {
        this.receiverId = receiverId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
