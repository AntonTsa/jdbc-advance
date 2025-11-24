package org.example.jdbc.advanced.populate.data;

import java.time.LocalDate;
import lombok.Getter;

/**
 * Enum of data for project table.
 */
@Getter
public enum Project {
    /** Project A. */
    A(1, "Project A", 2, "2020-01-01", "2020-02-01"),
    /** Project B. */
    B(2, "Project B", 5, "2019-03-15", "2019-09-15"),
    /** Project C. */
    C(3, "Project C", 1, "2018-06-01", "2019-06-01"),
    /** Project D. */
    D(4, "Project D", 2, "2021-01-10", "2021-04-10"),
    /** Project E. */
    E(5, "Project E", 2, "2017-05-01", "2020-05-01"),
    /** Project F. */
    F(6, "Project F", 3, "2022-02-01", "2022-03-05"),
    /** Project G. */
    G(7, "Project G", 4, "2016-07-01", "2018-12-01"),
    /** Project H. */
    H(8, "Project H", 4, "2015-01-01", "2016-01-01"),
    /** Project I. */
    I(9, "Project I", 5, "2014-09-01", "2015-02-01"),
    /** Project J. */
    J(10, "Project J", 5, "2013-01-15", "2020-02-15");

    private final int id;
    private final String name;
    private final int clientId;
    private final LocalDate startDate;
    private final LocalDate finishDate;

    Project(int id, String name, int clientId, String startDate, String finishDate) {
        this.id = id;
        this.name = name;
        this.clientId = clientId;
        this.startDate = LocalDate.parse(startDate);
        this.finishDate = LocalDate.parse(finishDate);

    }
}
