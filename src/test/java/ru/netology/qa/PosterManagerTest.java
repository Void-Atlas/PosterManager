package ru.netology.qa;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PosterManagerTest {

    @Test
    public void shouldAddMoviesAndFindAll() {
        PosterManager manager = new PosterManager();
        manager.addMovie("Бладшот");
        manager.addMovie("Вперёд");
        manager.addMovie("Отель Белград");

        String[] expected = {"Бладшот", "Вперёд", "Отель Белград"};
        String[] actual = manager.findAll();

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldReturnLastFiveWhenExactlyFive() {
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
    public void shouldReturnLastWhenMoreThanLimit() {
        PosterManager manager = new PosterManager(3); // Лим 3 <<<<<<<<<<<<<<<<<<

        manager.addMovie("Фильм 1");
        manager.addMovie("Фильм 2");
        manager.addMovie("Фильм 3");
        manager.addMovie("Фильм 4");
        manager.addMovie("Фильм 5");
        manager.addMovie("Фильм 6");

        String[] expected = {"Фильм 6", "Фильм 5", "Фильм 4"};
        assertArrayEquals(expected, manager.findLast());
    }

    @Test
    public void shouldReturnAllWhenLessThanLimit() {
        PosterManager manager = new PosterManager(10); // Лим 10 <<<<<<<<<<<<<<<<<

        manager.addMovie("Интерстеллар");
        manager.addMovie("Начало");

        String[] expected = {"Начало", "Интерстеллар"};
        assertArrayEquals(expected, manager.findLast());
    }

    @Test
    public void shouldWorkWithZeroMovies() {
        PosterManager manager = new PosterManager();

        String[] all = manager.findAll();
        String[] last = manager.findLast();

        assertEquals(0, all.length);
        assertEquals(0, last.length);
    }

    @Test
    public void shouldUseDefaultLimit5() {
        PosterManager manager = new PosterManager();

        for (int i = 1; i <= 8; i++) {
            manager.addMovie("Фильм " + i);
        }

        String[] last = manager.findLast();
        assertEquals(5, last.length);
        assertEquals("Фильм 8", last[0]);
        assertEquals("Фильм 4", last[4]);
    }
}