package com.taskflow.service;

import com.taskflow.model.*;
import com.taskflow.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class TaskService {

    @Autowired private TaskRepository taskRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private ProjectRepository projectRepository;
    @Autowired private CommentRepository commentRepository;

    // ---- TASK CRUD ----

    public Task createTask(String title, String description, String priority,
                           String status, LocalDateTime dueDate,
                           Long assignedToId, Long projectId) {

        Task task = Task.builder()
                .title(title)
                .description(description)
                .priority(priority != null ? Task.Priority.valueOf(priority.toUpperCase()) : Task.Priority.MEDIUM)
                .status(status != null ? Task.Status.valueOf(status.toUpperCase()) : Task.Status.TODO)
                .dueDate(dueDate)
                .build();

        if (assignedToId != null) {
            User user = userRepository.findById(assignedToId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            task.setAssignedTo(user);
        }

        if (projectId != null) {
            Project project = projectRepository.findById(projectId)
                    .orElseThrow(() -> new RuntimeException("Project not found"));
            task.setProject(project);
        }

        return taskRepository.save(task);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
    }

    public Task updateTask(Long id, String title, String description, String priority,
                           String status, LocalDateTime dueDate,
                           Long assignedToId, Long projectId) {

        Task task = getTaskById(id);

        if (title != null) task.setTitle(title);
        if (description != null) task.setDescription(description);
        if (priority != null) task.setPriority(Task.Priority.valueOf(priority.toUpperCase()));
        if (status != null) task.setStatus(Task.Status.valueOf(status.toUpperCase()));
        if (dueDate != null) task.setDueDate(dueDate);

        if (assignedToId != null) {
            User user = userRepository.findById(assignedToId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            task.setAssignedTo(user);
        }

        if (projectId != null) {
            Project project = projectRepository.findById(projectId)
                    .orElseThrow(() -> new RuntimeException("Project not found"));
            task.setProject(project);
        }

        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        Task task = getTaskById(id);
        taskRepository.delete(task);
    }

    public Task updateStatus(Long id, String status) {
        Task task = getTaskById(id);
        task.setStatus(Task.Status.valueOf(status.toUpperCase()));
        return taskRepository.save(task);
    }

    public List<Task> getTasksByUser(Long userId) {
        return taskRepository.findByAssignedToId(userId);
    }

    public List<Task> getTasksByProject(Long projectId) {
        return taskRepository.findByProjectId(projectId);
    }

    public List<Task> searchTasks(String keyword) {
        return taskRepository.searchTasks(keyword);
    }

    // ---- DASHBOARD STATS ----

    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalTasks", taskRepository.count());
        stats.put("todo", taskRepository.countByStatus(Task.Status.TODO));
        stats.put("inProgress", taskRepository.countByStatus(Task.Status.IN_PROGRESS));
        stats.put("inReview", taskRepository.countByStatus(Task.Status.IN_REVIEW));
        stats.put("done", taskRepository.countByStatus(Task.Status.DONE));
        stats.put("totalProjects", projectRepository.count());
        stats.put("totalUsers", userRepository.count());
        return stats;
    }

    // ---- COMMENTS ----

    public Comment addComment(Long taskId, Long authorId, String content) {
        Task task = getTaskById(taskId);
        User author = userRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Comment comment = Comment.builder()
                .content(content)
                .task(task)
                .author(author)
                .build();

        return commentRepository.save(comment);
    }

    public List<Comment> getCommentsByTask(Long taskId) {
        return commentRepository.findByTaskIdOrderByCreatedAtAsc(taskId);
    }

    public void deleteComment(Long commentId) {
        commentRepository.deleteById(commentId);
    }

    // ---- PROJECTS ----

    public Project createProject(String name, String description, String color, Long ownerId) {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Project project = Project.builder()
                .name(name)
                .description(description)
                .color(color)
                .owner(owner)
                .build();

        return projectRepository.save(project);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
    }

    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }
}
