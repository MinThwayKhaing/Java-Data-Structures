package com.dsa.doublylinkedlist;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class DoublyLinkedListTest {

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
        DoublyLinkedList list = new DoublyLinkedList(4);

        assertEquals(4, list.getHead().value);
        assertEquals(4, list.getTail().value);
        assertSame(list.getHead(), list.getTail());
        assertEquals(1, list.getLength());
    }

    @Test
    void constructorLeavesNextAndPrevNull() {
        DoublyLinkedList list = new DoublyLinkedList(7);

        assertNull(list.getHead().next);
        assertNull(list.getHead().prev);
    }

    @Test
    void printListWritesSingleValueOnItsOwnLine() {
        DoublyLinkedList list = new DoublyLinkedList(9);

        list.printList();

        assertEquals("9" + System.lineSeparator(), capturedOut.toString());
    }

    @Test
    void printAllReportsHeadTailAndLengthWhenListIsNotEmpty() {
        DoublyLinkedList list = new DoublyLinkedList(5);

        list.printAll();

        String output = capturedOut.toString();
        assertTrue(output.contains("Head: 5"));
        assertTrue(output.contains("Tail: 5"));
        assertTrue(output.contains("Length:1"));
        assertTrue(output.contains("Doubly Linked List:"));
    }
}
