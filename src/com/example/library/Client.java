package com.example.library;

public class Client {
    private long id;
    private String name;

    public Client(long id, String name) {
        this.id = id;
        this.name = name;
    }
    //gets
    public long getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
    //sets
    public void setName(String name){
        this.name = name;
    }
    public void setId(long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}



