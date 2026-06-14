package pl.kiraga.example.coursera.module1.webservicejpa;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasSize;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Test
    void getUsersShouldReturnAllUsers() throws Exception {
        UserEntity firstUser = createUser(1L, "John", "john@example.com");
        UserEntity secondUser = createUser(2L, "Anna", "anna@example.com");

        when(userService.findAll()).thenReturn(List.of(firstUser, secondUser));

        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("John"))
                .andExpect(jsonPath("$[0].email").value("john@example.com"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].name").value("Anna"))
                .andExpect(jsonPath("$[1].email").value("anna@example.com"));

        verify(userService).findAll();
        verifyNoMoreInteractions(userService);
    }

    @Test
    void getUsersShouldReturnEmptyListWhenNoUsersExist() throws Exception {
        when(userService.findAll()).thenReturn(List.of());

        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(0)));

        verify(userService).findAll();
        verifyNoMoreInteractions(userService);
    }

    @Test
    void getUserByIdShouldReturnUserWhenUserExists() throws Exception {
        UserEntity user = createUser(1L, "John", "john@example.com");

        when(userService.findById(1L)).thenReturn(user);

        mockMvc.perform(get("/users/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("John"))
                .andExpect(jsonPath("$.email").value("john@example.com"));

        verify(userService).findById(1L);
        verifyNoMoreInteractions(userService);
    }

    @Test
    void getUserByIdShouldReturnNotFoundWhenUserDoesNotExist() throws Exception {
        when(userService.findById(999L)).thenReturn(null);

        mockMvc.perform(get("/users/{id}", 999L))
                .andExpect(status().isNotFound())
                .andExpect(content().string(""));

        verify(userService).findById(999L);
        verifyNoMoreInteractions(userService);
    }

    @Test
    void updateUserShouldReturnUpdatedUser() throws Exception {
        UserEntity updatedUser = createUser(1L, "Updated John", "updated.john@example.com");

        when(userService.save(org.mockito.ArgumentMatchers.any(UserEntity.class)))
                .thenReturn(updatedUser);

        mockMvc.perform(put("/users/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Updated John",
                                  "email": "updated.john@example.com"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Updated John"))
                .andExpect(jsonPath("$.email").value("updated.john@example.com"));

        ArgumentCaptor<UserEntity> userCaptor = ArgumentCaptor.forClass(UserEntity.class);

        verify(userService).save(userCaptor.capture());
        verifyNoMoreInteractions(userService);

        UserEntity savedUser = userCaptor.getValue();

        assertThat(savedUser.getId()).isEqualTo(1L);
        assertThat(savedUser.getName()).isEqualTo("Updated John");
        assertThat(savedUser.getEmail()).isEqualTo("updated.john@example.com");
    }

    @Test
    void updateUserShouldReturnBadRequestWhenRequestBodyIsInvalidJson() throws Exception {
        mockMvc.perform(put("/users/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Updated John",
                                  "email":
                                }
                                """))
                .andExpect(status().isBadRequest());

        verifyNoMoreInteractions(userService);
    }

    private UserEntity createUser(Long id, String name, String email) {
        UserEntity user = new UserEntity();
        user.setId(id);
        user.setName(name);
        user.setEmail(email);
        return user;
    }

}