package com.server.network;

import com.server.enums.Operation;
import java.io.Serializable;

public class Request implements Serializable {
    private Operation operation;
    private String data;

    public Request() {}
    public Request(Operation operation, String data) { this.operation = operation; this.data = data; }

    public Operation getOperation() { return operation; }
    public void setOperation(Operation operation) { this.operation = operation; }
    public String getData() { return data; }
    public void setData(String data) { this.data = data; }

    @Override public String toString() { return "Request{operation=" + operation + ", data='" + data + "'}"; }
}
