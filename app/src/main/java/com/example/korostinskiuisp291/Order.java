// app/src/main/java/com/example/plumbercallapp/Order.java
package com.example.plumbercallapp;

public class Order {
    private int id;
    private String name;
    private String address;
    private String problem;

    public Order() {}

    public Order(String name, String address, String problem) {
        this.name = name;
        this.address = address;
        this.problem = problem;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getProblem() { return problem; }
    public void setProblem(String problem) { this.problem = problem; }

    @Override
    public String toString() {
        return "Заказ #" + id + ": " + name + " — " + problem.substring(0, Math.min(problem.length(), 20)) + "...";
    }
}