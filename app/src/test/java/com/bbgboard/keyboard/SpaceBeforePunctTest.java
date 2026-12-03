package com.bbgboard.keyboard;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class SpaceBeforePunctTest {

    @Test
    public void marksAreSentenceEnders() {
        assertTrue(SpaceBeforePunct.isMark("."));
        assertTrue(SpaceBeforePunct.isMark(","));
        assertTrue(SpaceBeforePunct.isMark("!"));
        assertTrue(SpaceBeforePunct.isMark("?"));
        assertFalse(SpaceBeforePunct.isMark(" "));
        assertFalse(SpaceBeforePunct.isMark("a"));
        assertFalse(SpaceBeforePunct.isMark(":"));
        assertFalse(SpaceBeforePunct.isMark(null));
    }

    @Test
    public void removesSingleTrailingSpace() {
        assertTrue(SpaceBeforePunct.canRemoveGeneral("hello world "));
        assertTrue(SpaceBeforePunct.canRemoveGeneral("world "));
        assertTrue(SpaceBeforePunct.canRemoveGeneral("مرحبا "));
    }

    @Test
    public void leavesEverythingElseAlone() {
        assertFalse(SpaceBeforePunct.canRemoveGeneral("hello world"));
        assertFalse(SpaceBeforePunct.canRemoveGeneral("hello world  "));
        assertFalse(SpaceBeforePunct.canRemoveGeneral(""));
        assertFalse(SpaceBeforePunct.canRemoveGeneral(" "));
        assertFalse(SpaceBeforePunct.canRemoveGeneral(null));
    }
}
