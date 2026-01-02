package com.example.cardgames.java.player.declaration;


import com.example.cardgames.java.Card;
import com.example.cardgames.java.enums.Value;

public interface Player {
    void draw(Card card);
    Card play(Card card);
    boolean has(Card card);
    boolean has(Value value);
    boolean hasNoCards();
    int numberOfCards();
    String getName();
    void print();
}
