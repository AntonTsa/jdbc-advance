package org.example.jdbc.advanced.populate.data;

import lombok.Getter;

/**
 * Enum of data for project_worker table.
 */
@Getter
public enum ProjectWorker {
    /** Project 1 - Worker 1. */
    O_O(1, 1),
    /** Project 1 - Worker 2. */
    TW_TW(2, 2),
    /** Project 2 - Worker 3. */
    TW_TH(2, 3),
    /** Project 3 - Worker 3. */
    TH_TH(3, 3),
    /** Project 3 - Worker 4. */
    TH_FO(3, 4),
    /** Project 3 - Worker 6. */
    TH_SI(3, 6),
    /** Project 3 - Worker 8. */
    TH_EI(3, 8),
    /** Project 3 - Worker 10. */
    TH_TE(3, 10),
    /** Project 4 - Worker 5. */
    FO_FI(4, 5),
    /** Project 5 - Worker 4. */
    FI_FO(5, 4),
    /** Project 5 - Worker 6. */
    FI_SI(5, 6),
    /** Project 5 - Worker 9. */
    FI_NI(5, 9),
    /** Project 5 - Worker 10. */
    FI_TE(5, 10),
    /** Project 6 - Worker 7. */
    SI_SE(6, 7),
    /** Project 6 - Worker 1. */
    SI_O(6, 1),
    /** Project 7 - Worker 2. */
    SE_TW(7, 2),
    /** Project 7 - Worker 3. */
    SE_TH(7, 3),
    /** Project 7 - Worker 8. */
    SE_EI(7, 8),
    /** Project 8 - Worker 9. */
    SE_NI(8, 9),
    /** Project 8 - Worker 5. */
    EI_FI(8, 5),
    /** Project 9 - Worker 2. */
    NI_TW(9, 2),
    /** Project 10 - Worker 1. */
    TE_O(10, 1),
    /** Project 10 - Worker 2. */
    TE_TW(10, 2),
    /** Project 10 - Worker 3. */
    TE_TH(10, 3),
    /** Project 10 - Worker 4. */
    TE_FO(10, 4),
    /** Project 10 - Worker 6. */
    TE_SI(10, 6);

    private final int projectId;
    private final int workerId;

    ProjectWorker(int projectId, int workerId) {
        this.projectId = projectId;
        this.workerId = workerId;
    }
}
