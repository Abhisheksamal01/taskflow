package com.taskflow.controller;

import com.taskflow.model.Comment;
import com.taskflow.model.Task;
import com.taskflow.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    @Autowired
    private TaskService taskService;

    // GET all tasks
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    // GET task by id
    @GetMapping("/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(taskService.getTaskById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // POST create task
    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody Map<String, Object> request) {
        try {
            LocalDateTime dueDate = request.get("dueDate") != null
                    ? LocalDateTime.parse((String) request.get("dueDate"))
                    : null;

            Task task = taskService.createTask(
                    (String) request.get("title"),
                    (String) request.get("description"),
                    (String) request.get("priority"),
                    (String) request.get("status"),
                    dueDate,
                    request.get("assignedToId") != null ? Long.valueOf(request.get("assignedToId").toString()) : null,
                    request.get("projectId") != null ? Long.valueOf(request.get("projectId").toString()) : null
            );
            return ResponseEntity.ok(task);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // PUT update task
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTask(@PathVariable Long id, @RequestBody Map<String, Object> request) {
        try {
            LocalDateTime dueDate = request.get("dueDate") != null
                    ? LocalDateTime.parse((String) request.get("dueDate"))
                    : null;

            Task task = taskService.updateTask(
                    id,
                    (String) request.get("title"),
                    (String) request.get("description"),
                    (String) request.get("priority"),
                    (String) request.get("status"),
                    dueDate,
                    request.get("assignedToId") != null ? Long.valueOf(request.get("assignedToId").toString()) : null,
                    request.get("projectId") != null ? Long.valueOf(request.get("projectId").toString()) : null
            );
            return ResponseEntity.ok(task);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // PATCH update status only
    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> request) {
        try {
            Task task = taskService.updateStatus(id, request.get("status"));
            return ResponseEntity.ok(task);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // DELETE task
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id) {
        try {
            taskService.deleteTask(id);
            return ResponseEntity.ok(Map.of("message", "Task deleted successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // GET tasks by user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Task>> getTasksByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(taskService.getTasksByUser(userId));
    }

    // GET tasks by project
    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<Task>> getTasksByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(taskService.getTasksByProject(projectId));
    }

    // GET search tasks
    @GetMapping("/search")
    public ResponseEntity<List<Task>> searchTasks(@RequestParam String keyword) {
        return ResponseEntity.ok(taskService.searchTasks(keyword));
    }

    // GET dashboard stats
    @GetMapping("/stats/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboardStats() {
        return ResponseEntity.ok(taskService.getDashboardStats());
    }

    // POST add comment
    @PostMapping("/{taskId}/comments")
    public ResponseEntity<?> addComment(@PathVariable Long taskId, @RequestBody Map<String, Object> request) {
        try {
            Comment comment = taskService.addComment(
                    taskId,
                    Long.valueOf(request.get("authorId").toString()),
                    (String) request.get("content")
            );
            return ResponseEntity.ok(comment);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // GET comments by task
    @GetMapping("/{taskId}/comments")
    public ResponseEntity<List<Comment>> getComments(@PathVariable Long taskId) {
        return ResponseEntity.ok(taskService.getCommentsByTask(taskId));
    }

    // DELETE comment
    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<?> deleteComment(@PathVariable Long commentId) {
        taskService.deleteComment(commentId);
        return ResponseEntity.ok(Map.of("message", "Comment deleted"));
    }
}
