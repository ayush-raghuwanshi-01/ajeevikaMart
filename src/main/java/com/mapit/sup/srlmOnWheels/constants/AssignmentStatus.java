package com.mapit.sup.srlmOnWheels.constants;

import java.util.Set;

public interface AssignmentStatus {

  
    Integer PENDING = 1;
    Integer ACCEPTED = 2;
    Integer REJECTED = 3;
    Integer IN_PROGRESS = 4;
    Integer COMPLETED = 5;
    Integer EXPIRED = 6;
    Integer CANCELLED = 7;

    Set<Integer> VALID_STATUSES = Set.of(
            PENDING, ACCEPTED, REJECTED, IN_PROGRESS, COMPLETED, EXPIRED, CANCELLED
    );

    static boolean isValid(Integer statusId) {
        return statusId != null && VALID_STATUSES.contains(statusId);
    }
}
