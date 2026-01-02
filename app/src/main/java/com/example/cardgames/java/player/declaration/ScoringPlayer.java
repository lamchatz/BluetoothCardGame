package com.example.cardgames.java.player.declaration;


import com.example.cardgames.java.Card;

import java.util.Collection;

public interface ScoringPlayer extends Player {
    void gather(Collection<Card> cards);

    void jackPot(Card card);

    int totalScore();
    int totalCardsGathered();
    void addMostCardsGatheredPoints();
}
