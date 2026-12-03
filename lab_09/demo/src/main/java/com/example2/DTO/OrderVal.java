package com.example2;


public  class OrderVal {
    public Integer id;
    public Integer amount;
    public Integer customerId;
    public Integer totalPrice;



    public  OrderVal(){};

    public OrderVal(Integer id, Integer amount, Integer customerId, Integer totalPrice) {
        this.id = id;
        this.amount = amount ;
        this.customerId = customerId;
        this.totalPrice = totalPrice;
    }
}