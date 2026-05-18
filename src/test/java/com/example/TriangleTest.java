package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class TriangleTest {

    @Test
    public void testEquilateral() {
        assertEquals("EQUILATERAL", Triangle.classify(3, 3, 3));
    }

    @Test
    public void testIsocele() {
        assertEquals("ISOCELE", Triangle.classify(3, 3, 5));
    }

    @Test
    public void testScalene() {
        assertEquals("SCALENE", Triangle.classify(3, 4, 5));
    }

    @Test
    public void testInvalide() {
        assertEquals("INVALIDE", Triangle.classify(1, 2, 10));
    }
}