package com.jobhunting.dsa.linkedlist;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class LinkedListTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream capturedOut;

    @BeforeEach
    void redirectStdOut() {
        capturedOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(capturedOut));
    }

    @AfterEach
    void restoreStdOut() {
        System.setOut(originalOut);
    }

    @Test
    void constructorInitializesHeadTailAndLength() {
        LinkedList list = new LinkedList(4);

        assertEquals(4, list.getHead().value);
        assertEquals(4, list.getTail().value);
        assertSame(list.getHead(), list.getTail());
        assertEquals(1, list.getLength());
    }

    @Test
    void appendAddsNodeAfterTailAndUpdatesTailAndLength() {
        LinkedList list = new LinkedList(4);

        list.append(8);

        assertEquals(2, list.getLength());
        assertEquals(4, list.getHead().value);
        assertEquals(8, list.getTail().value);
        assertSame(list.getHead().next, list.getTail());
    }

    @Test
    void appendMultipleValuesPreservesInsertionOrder() {
        LinkedList list = new LinkedList(1);

        list.append(2);
        list.append(3);
        list.append(4);

        assertEquals(4, list.getLength());
        assertEquals(4, list.getTail().value);

        LinkedList.Node current = list.getHead();
        for (int expected = 1; expected <= 4; expected++) {
            assertEquals(expected, current.value);
            current = current.next;
        }
        assertNull(current);
    }

    @Test
    void makeEmptyClearsHeadTailAndLength() {
        LinkedList list = new LinkedList(1);
        list.append(2);

        list.makeEmpty();

        assertNull(list.getHead());
        assertNull(list.getTail());
        assertEquals(0, list.getLength());
    }

    @Test
    void appendAfterMakeEmptyReinitializesHeadAndTail() {
        LinkedList list = new LinkedList(1);
        list.makeEmpty();

        list.append(10);

        assertEquals(1, list.getLength());
        assertSame(list.getHead(), list.getTail());
        assertEquals(10, list.getHead().value);
    }

    @Test
    void printListWritesEachValueOnItsOwnLine() {
        LinkedList list = new LinkedList(1);
        list.append(2);
        list.append(3);

        list.printList();

        String expected = "1" + System.lineSeparator()
                + "2" + System.lineSeparator()
                + "3" + System.lineSeparator();
        assertEquals(expected, capturedOut.toString());
    }

    @Test
    void printAllReportsHeadTailAndLengthWhenListIsEmpty() {
        LinkedList list = new LinkedList(1);
        list.makeEmpty();

        list.printAll();

        String output = capturedOut.toString();
        assertTrue(output.contains("Head: null"));
        assertTrue(output.contains("Tail: null"));
        assertTrue(output.contains("Length:0"));
        assertTrue(output.contains("empty"));
    }

    @Test
    void printAllReportsHeadTailAndLengthWhenListIsNotEmpty() {
        LinkedList list = new LinkedList(5);
        list.append(6);

        list.printAll();

        String output = capturedOut.toString();
        assertTrue(output.contains("Head: 5"));
        assertTrue(output.contains("Tail: 6"));
        assertTrue(output.contains("Length:2"));
    }
}
