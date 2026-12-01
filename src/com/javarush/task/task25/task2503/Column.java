package com.javarush.task.task25.task2503;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import static com.javarush.task.task17.task1722.Solution.values;

public enum Column implements Columnable {
    Customer("Customer"),
    BankName("Bank Name"),
    AccountNumber("Account Number"),
    Amount("Available Amount");

    private String columnName;

    private static int[] realOrder;

    private Column(String columnName) {
        this.columnName = columnName;
    }

    /**
     * Задает новый порядок отображения колонок, который хранится в массиве realOrder.
     * realOrder[индекс в энуме] = порядок отображения; -1, если колонка не отображается.
     *
     * @param newOrder новая последовательность колонок, в которой они будут отображаться в таблице
     * @throws IllegalArgumentException при дубликате колонки
     */
    public static void configureColumns(Column... newOrder) {
        realOrder = new int[Column.values().length];
        for (Column column : Column.values()) {
            realOrder[column.ordinal()] = -1;
            boolean isFound = false;

            for (int i = 0; i < newOrder.length; i++) {
                if (column == newOrder[i]) {
                    if (isFound) {
                        throw new IllegalArgumentException("Column '" + column.columnName + "' is already configured.");
                    }
                    realOrder[column.ordinal()] = i;
                    isFound = true;
                }
            }
        }
    }

    /**
     * Вычисляет и возвращает список отображаемых колонок в сконфигурированом порядке (см. метод configureColumns)
     * Используется поле realOrder.
     *
     * @return список колонок
     */
    public static List<Column> getVisibleColumns() {
        List<Column> visibleColumns = new LinkedList<>(Collections.nCopies(values().length, null));
        for (int index = 0; index < values().length; index++) {
            if (realOrder[index] >= 0) {
                visibleColumns.set(realOrder[index], values()[index]);
            }
        }
        visibleColumns.removeAll(Collections.singleton(null));

        return visibleColumns;
    }

    @Override
    public String getColumnName() {
        return columnName;
    }

    @Override
    public boolean isShown() {
        return realOrder[ordinal()] >= 0;
    }

    @Override
    public void hide() {
        realOrder[ordinal()] = -1;
    }
}
