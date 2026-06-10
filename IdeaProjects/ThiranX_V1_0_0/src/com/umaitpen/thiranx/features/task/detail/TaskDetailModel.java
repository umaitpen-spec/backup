package com.umaitpen.thiranx.features.task.detail;

import com.umaitpen.thiranx.data.dto.Employee;
import com.umaitpen.thiranx.data.dto.Task;
import com.umaitpen.thiranx.data.dto.TaskStatusHistory;
import com.umaitpen.thiranx.data.repository.ThiranXDB;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class TaskDetailModel {

    private final TaskDetailView taskDetailView;

    TaskDetailModel(TaskDetailView taskDetailView) {
        this.taskDetailView = taskDetailView;
    }

    List<Task> getVisibleTasks(Employee user) {
        List<Task> result = new ArrayList<>();
        if (user == null || user.getId() == null) return result;
        Long userId = user.getId();
        Set<Long> seen = new HashSet<>();

        for (Task task : ThiranXDB.getInstance().getTasksAssignedTo(userId)) {
            if (task.getId() != null && seen.add(task.getId())) result.add(task);
        }
        for (Task task : ThiranXDB.getInstance().getTasksCreatedBy(userId)) {
            if (task.getId() != null && seen.add(task.getId())) result.add(task);
        }
        result.sort(Comparator
                .comparingInt(this::priorityRank)
                .thenComparingLong(this::dueDateRank)
                .thenComparingLong(this::taskIdRank));
        return result;
    }

    List<TaskStatusHistory> getHistoryFor(Long taskId) {
        return ThiranXDB.getInstance().getStatusHistoryForTask(taskId);
    }

    String getEmployeeName(Long id) {
        if (id == null) return "-";
        Employee employee = ThiranXDB.getInstance().getEmployeeById(id);
        return (employee == null || employee.getName() == null) ? "-" : employee.getName();
    }

    private int priorityRank(Task task) {
        if (task == null || task.getPriority() == null) return Integer.MAX_VALUE;
        return task.getPriority().getRank();
    }

    private long dueDateRank(Task task) {
        if (task == null || task.getDueDate() == null) return Long.MAX_VALUE;
        return task.getDueDate();
    }

    private long taskIdRank(Task task) {
        if (task == null || task.getId() == null) return Long.MAX_VALUE;
        return task.getId();
    }
}
