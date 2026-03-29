package com.computer.computerstore;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class PCControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser
    void testPCListPage() throws Exception {
        mockMvc.perform(get("/pcs"))
                .andExpect(status().isOk())
                .andExpect(view().name("pcs/list"));
    }

    @Test
    @WithMockUser
    void testPCAddPage() throws Exception {
        mockMvc.perform(get("/pcs/add"))
                .andExpect(status().isOk())
                .andExpect(view().name("pcs/add"));
    }
}