package main.java.com.models;

import java.util.Objects;

public class Symbol {
    private char symbol;

    public char getSymbol() {
        return symbol;
    }

    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this)
            return true;
        if (obj == null || obj == "")
            return false;
        if (obj.getClass() != this.getClass())
            return false;
        Symbol o = (Symbol) obj;
        return o.getSymbol() == this.getSymbol();
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.getSymbol());
    }
}
