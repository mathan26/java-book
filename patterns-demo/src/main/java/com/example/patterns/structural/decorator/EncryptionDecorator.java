package com.example.patterns.structural.decorator;

import java.util.Base64;

public class EncryptionDecorator implements DataSource {
    private final DataSource wrappee;

    public EncryptionDecorator(DataSource wrappee) { this.wrappee = wrappee; }

    @Override
    public void write(String data) {
        String enc = Base64.getEncoder().encodeToString(data.getBytes());
        wrappee.write(enc);
    }

    @Override
    public String read() {
        String enc = wrappee.read();
        return new String(Base64.getDecoder().decode(enc));
    }
}


