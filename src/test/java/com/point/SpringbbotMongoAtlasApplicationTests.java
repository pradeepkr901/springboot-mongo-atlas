package com.point;

import com.point.model.Task;
import com.point.repository.TaskRepository;
import com.point.service.TaskService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.AssertionsKt.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@SpringBootTest
@ExtendWith(MockitoExtension.class)

class SpringbbotMongoAtlasApplicationTests {
    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void testAddTask() {
        Task task = new Task(null,"Test Dec",1,"John",5);
        Task savedTask = new Task("123","Test Dec",1,"John",5);
        when(taskRepository.save(any(Task.class))).thenReturn(savedTask);
        Task result=taskService.addTask(task);
        assertNotNull(result);
        assertEquals("Test Dec",result.getDescription());
        verify(taskRepository,times(1)).save(any(Task.class));
    }






}
