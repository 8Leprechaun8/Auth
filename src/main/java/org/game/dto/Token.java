package org.game.dto;

public class Token {

    public Token() {
    }

    public Token(String value) {
        this.value = value;
    }

    private String value;

    public String getValue(){
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return value;
    }
}
