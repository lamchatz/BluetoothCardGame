package com.example.cardgames.java.enums;

import java.util.Arrays;
import java.util.List;

public enum Category {
    HEART(Colour.RED), DIAMOND(Colour.RED), CLUB(Colour.BLACK), SPADES(Colour.BLACK), FOLD(Colour.BLACK);

    private final Colour colour;

    Category(Colour colour) {
        this.colour = colour;
    }

    public Colour getColour() {
        return colour;
    }

    public static Category parse(char c) {
        return switch (c) {
            case 'h' -> HEART;
            case 'd' -> DIAMOND;
            case 'c' -> CLUB;
            case 's' -> SPADES;
            case 'f' -> FOLD;
            default -> throw new IllegalArgumentException(String.format("Could not match: %s to a Category", c));
        };
    }

    public static List<Category> playableValues() {
        return Arrays.asList(HEART, DIAMOND, SPADES, CLUB);
    }


    @Override
    public String toString() {
        return String.valueOf(name().charAt(0));
    }
}
