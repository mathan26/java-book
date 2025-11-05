package com.example.patterns.structural.adapter;

public class SquarePegAdapter extends RoundPeg {
    private final SquarePeg peg;
    public SquarePegAdapter(SquarePeg peg) { super(0); this.peg = peg; }
    @Override
    public double getRadius() {
        // Smallest circle radius that fits the square peg
        return (peg.getWidth() * Math.sqrt(2)) / 2.0;
    }
}


