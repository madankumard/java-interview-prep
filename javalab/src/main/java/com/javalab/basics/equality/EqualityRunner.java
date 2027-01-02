package com.javalab.basics.equality;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class EqualityRunner {

    public static void main(String[] args) {
        System.out.println("-- primitives: == compares values --");
        int a = 1000;
        int b = 1000;
        System.out.println("a == b                      : " + (a == b));

        System.out.println("-- strings --");
        String literal = "java";
        String sameLiteral = "java";
        String created = new String("java");
        System.out.println("literal == sameLiteral      : " + (literal == sameLiteral));
        System.out.println("created == literal          : " + (created == literal));
        System.out.println("created.equals(literal)     : " + created.equals(literal));

        System.out.println("-- class WITHOUT equals(): LibraryCard --");
        var card = new LibraryCard("C-42");
        var sameNumber = new LibraryCard("C-42");
        System.out.println("card == sameNumber          : " + (card == sameNumber));
        System.out.println("card.equals(sameNumber)     : " + card.equals(sameNumber));
        System.out.println("Objects.equals(card, sameNumber):" + Objects.equals(card, sameNumber));

        System.out.println("-- class WITH equals(): Book --");
        var book = new Book("978-0134685991", "Effective Java");
        var sameIsbn = new Book("978-0134685991", "Effective Java, 3rd ed.");
        System.out.println("book == sameIsbn            : " + (book == sameIsbn));
        System.out.println("book.equals(sameIsbn)       : " + book.equals(sameIsbn));
        System.out.println("Objects.equals(book, sameIsbn): " + Objects.equals(book, sameIsbn));

        System.out.println("-- HashSet uses hashCode() and equals() --");
        Set<Book> shelf = new HashSet<>();
        shelf.add(book);
        System.out.println("shelf.contains(sameIsbn)    : " + shelf.contains(sameIsbn));

        System.out.println("-- null safety --");
        Book missing = null;
        System.out.println("Objects.equals(missing, book): " + Objects.equals(missing, book));
    }
}
