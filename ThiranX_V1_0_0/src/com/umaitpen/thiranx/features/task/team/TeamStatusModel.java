package com.umaitpen.thiranx.features.task.team;

import com.umaitpen.thiranx.data.dto.Employee;
import com.umaitpen.thiranx.data.dto.Task;
import com.umaitpen.thiranx.data.repository.ThiranXDB;

import java.util.List;

class TeamStatusModel {

    private final TeamStatusView teamStatusView;

    TeamStatusModel(TeamStatusView teamStatusView) {
        this.teamStatusView = teamStatusView;
    }

    List<Employee> getDirectReports(Long managerId) {
        return ThiranXDB.getInstance().getDirectReports(managerId);
    }

    List<Task> getTasksFor(Long employeeId) {
        return ThiranXDB.getInstance().getTasksAssignedTo(employeeId);
    }
}
