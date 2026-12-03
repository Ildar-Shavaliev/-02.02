package org.example;

import java.util.NoSuchElementException;

public class Main {

    public static void main(String[] args) {
        HandMadeLinkedList<String> list = new HandMadeLinkedList<>();

        list.addFirst("второй");
        list.addFirst("первый");
        list.addLast("третий");

        System.out.println("Список: " + list);
        System.out.println("Первый: " + list.getFirst());
        System.out.println("Последний: " + list.getLast());
        System.out.println("Размер: " + list.size());

        HandMadeLinkedList<String> empty = new HandMadeLinkedList<>();
        try {
            empty.getLast();
        } catch (NoSuchElementException e) {
            System.out.println("getLast() из пустого списка бросил NoSuchElementException");
        }
    }
}

class HandMadeLinkedList<T> {

    private Node<T> head;
    private Node<T> tail;
    private int size;

    private static class Node<T> {

        T data;
        Node<T> next;
        Node<T> prev;

        Node(T data) {
            this.data = data;
        }
    }

    public void addFirst(T element) {
        Node<T> node = new Node<>(element);
        if (head == null) {
            head = tail = node;
        } else {
            node.next = head;
            head.prev = node;
            head = node;
        }
        size++;
    }

    public T getFirst() {
        if (head == null) {
            throw new NoSuchElementException("Список пуст");
        }
        return head.data;
    }

    public void addLast(T element) {
        Node<T> node = new Node<>(element);
        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
        size++;
    }

    public T getLast() {
        if (tail == null) {
            throw new NoSuchElementException("Список пуст");
        }
        return tail.data;
    }

    public int size() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        return sb.append("]").toString();
    }
}