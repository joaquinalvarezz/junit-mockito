package java.com.mobydigital.preacademy.junit_mockito.controller;

import com.mobydigital.preacademy.junit_mockito.controller.UserController;
import com.mobydigital.preacademy.junit_mockito.dto.UserDto;
import com.mobydigital.preacademy.junit_mockito.service.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Test
    void getAllUsers_ShouldReturnOkAndList() throws Exception {
        UserDto user = new UserDto();
        user.setId(1L);
        user.setName("Carlos");

        when(userService.getAllUsers()).thenReturn(List.of(user));

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Carlos"));
    }

    @Test
    void getUserById_ShouldReturnOkAndUser() {
        Assertions.assertNotNull(null);
        // TODO: implementar test en base a la firma del mismo
    }
}
