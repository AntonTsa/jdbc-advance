package org.example.jdbc.advanced.populate.data;

import lombok.Getter;

/**
 * Enum of data for client table.
 */
@Getter
public enum Client {
    /** Client A. */
    A(1,"Client A Ltd."),
    /** Client B. */
    B(2, "Client B LLC"),
    /** Client C. */
    C(3, "Client C GmbH"),
    /** Client D. */
    D(4, "Client D Inc."),
    /** Client E. */
    E(5, "Client E SA");

    private final int id;
    private final String name;

    /** Constructor. */
    Client(int id, String name) {
        this.id = id;
        this.name = name;
    }
}
