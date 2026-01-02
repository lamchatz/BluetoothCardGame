package com.example.cardgames.java;


import androidx.annotation.NonNull;

import com.example.cardgames.java.enums.Category;
import com.example.cardgames.java.enums.Value;

public record Card(Value value, Category category) implements Comparable<Card> {

    public static Card from(String input) {
        String lowerCase = input.toLowerCase();

        int last = lowerCase.length() - 1;
        return new Card(Value.parse(lowerCase.substring(0, last)), Category.parse(lowerCase.charAt(last)));
    }

    public boolean sameTo(Card card) {
        if (this == card) return true;

        if (card == null) {
            return false;
        }

        return value().equals(card.value());
    }

    public boolean hasValue(Value value) {
        return value.equals(value());
    }

    public String print() {
        return value().toString() + category();
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Card card = (Card) o;

        if (value != card.value) return false;
        return category == card.category;
    }

    @NonNull
    @Override
    public String toString() {
        return "{" + "value=" + value +
                ", category=" + category +
                '}';
    }

    @Override
    public int compareTo(Card other) {
        int catComp = category().compareTo(other.category());

        if (catComp != 0) {
            return catComp;
        }

        int thisVal = value().getVal();
        int otherVal = other.value().getVal();

        return Integer.compare(thisVal, otherVal);
    }
}
