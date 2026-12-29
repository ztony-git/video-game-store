package org.yearup.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.yearup.models.Order;
import org.yearup.models.User;
import org.yearup.service.OrderService;
import org.yearup.service.UserService;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "jwt.secret=VGVzdE9ubHkxVGVzdE9ubHkxVGVzdE9ubHkxVGVzdE9ubHkxVGVzdE9ubHkxVGVzdE9ubHkxVGVzdE9ubHkxVGVzdE9ubHkx",
        "jwt.token-timeout-seconds=3600"
})
@AutoConfigureMockMvc
public class OrderControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderService orderService;

    @MockitoBean
    private UserService userService;

    @Test
    void postOrder_NoUserLoggedIn_ThrowsBADREQUEST() throws Exception {
        mockMvc.perform(post("/orders")).andExpect(status().isUnauthorized());

        verifyNoInteractions(orderService);
    }

    @Test
    @WithMockUser(username = "A")
    void postOrder_UserLoggedIn_ReturnsCreated() throws Exception {
        User user = mock(User.class);
        when(user.getId()).thenReturn(200);
        when(userService.getByUserName("A")).thenReturn(user);
        when(orderService.postOrder(200)).thenReturn(new Order());

        mockMvc.perform(post("/orders")).andExpect(status().isCreated());

        verify(orderService, times(1)).postOrder(200);
    }
}
