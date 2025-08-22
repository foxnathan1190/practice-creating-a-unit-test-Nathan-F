package org.example;

import org.junit.Test;

public class MainTests {
    @Test
    public void testAdd() {
        assert Main.add(5, 23) == 28;
        assert Main.add(0, 0) == 0;
        assert Main.add(-4, -10) == -14;
    }
}
