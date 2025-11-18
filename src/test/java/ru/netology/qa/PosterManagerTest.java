package ru.netology.qa;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PosterManagerTest {

    @Test
    public void shouldAddAndFindAll() {
        PosterManager manager = new PosterManager();
        manager.addMovie("Бладшот");
        manager.addMovie("Вперёд");
        manager.addMovie("Отель Белград");

        String[] expected = {"Бладшот", "Вперёд", "Отель Белград"};
        assertArrayEquals(expected, manager.findAll());
    }

    @Test
    public void shouldReturnLastFiveByDefault() {
        PosterManager manager = new PosterManager();
        manager.addMovie("Фильм 1");
        manager.addMovie("Фильм 2");
        manager.addMovie("Фильм 3");
        manager.addMovie("Фильм 4");
        manager.addMovie("Фильм 5");

        String[] expected = {"Фильм 5", "Фильм 4", "Фильм 3", "Фильм 2", "Фильм 1"};
        assertArrayEquals(expected, manager.findLast());
    }

    @Test
    public void shouldReturnOnlyLimitWhenMoreAdded() {
        PosterManager manager = new PosterManager(3);
        for (int i = 1; i <= 7; i++) {
            manager.addMovie("Фильм " + i);
        }

        String[] expected = {"Фильм 7", "Фильм 6", "Фильм 5"};
        assertArrayEquals(expected, manager.findLast());
    }

    @Test
    public void shouldReturnAllInReverseWhenLessThanLimit() {
        PosterManager manager = new PosterManager(10);
        manager.addMovie("Интерстеллар");
        manager.addMovie("Начало");

        String[] expected = {"Начало", "Интерстеллар"};
        assertArrayEquals(expected, manager.findLast());
    }

    @Test
    public void shouldReturnEmptyArraysWhenNoMovies() {
        PosterManager manager = new PosterManager();

        assertArrayEquals(new String[]{}, manager.findAll());
        assertArrayEquals(new String[]{}, manager.findLast());
    }

    @Test
    public void shouldWorkWithCustomLimit() {
        PosterManager manager = new PosterManager(7);
        for (int i = 1; i <= 9; i++) {
            manager.addMovie("Фильм " + i);
        }

        String[] expected = {"Фильм 9", "Фильм 8", "Фильм 7", "Фильм 6", "Фильм 5", "Фильм 4", "Фильм 3"};
        assertArrayEquals(expected, manager.findLast());
    }
}