package org.example.jdbc.advanced.populate.data;

import lombok.Getter;

/**
 * Enum of data for worker table.
 */
@Getter
public enum Worker {
    /** Worker Ivan. **/
    IVAN(1, "Ivan Petrenko", "1998-03-15", "Trainee", 900),
    /** Worker Olena. **/
    OLENA(2, "Olena Kovalenko", "1990-07-22", "Junior", 1800),
    /** Worker Serhiy. **/
    SERHIY(3, "Serhii Melnyk", "1985-11-02", "Middle", 4200),
    /** Worker Kateryna. **/
    KATERYNA(4, "Kateryna Bondar", "1988-05-10", "Senior", 7200),
    /** Worker Andriy. **/
    ANDRIY(5, "Andriy Shevchenko", "1995-12-01", "Junior", 2500),
    /** Worker Mykola. **/
    MYKOLA(6, "Mykola Horbunov", "1982-01-20", "Senior", 12000),
    /** Worker Sofia. **/
    SOFIA(7, "Sofia Lysenko", "1999-09-09", "Trainee", 1000),
    /** Worker Dmytro. **/
    DMYTRO(8, "Dmytro Kovtun", "1992-04-04", "Middle", 5100),
    /** Worker Olha. **/
    OLHA(9, "Olha Marchenko", "1994-06-18", "Middle", 3500),
    /** Worker Pavlo. **/
    PAVLO(10, "Pavlo Kravets", "1987-02-28", "Senior", 8000);

    private final int id;
    private final String name;
    private final String birthday;
    private final String level;
    private final int salary;

    Worker(int id, String name, String birthday, String level, int salary) {
        this.id = id;
        this.name = name;
        this.birthday = birthday;
        this.level = level;
        this.salary = salary;
    }

}
