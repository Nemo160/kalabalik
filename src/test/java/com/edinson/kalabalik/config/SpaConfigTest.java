package com.edinson.kalabalik.config;

import com.edinson.kalabalik.TestcontainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.forwardedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
@ActiveProfiles("test")
class SpaConfigTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldServeTheAppAtTheRoot() throws Exception {
        mockMvc.perform(get("/")).andExpect(forwardedUrl("/index.html"));
    }

    @Test
    void shouldServeTheAppForAPageAddress() throws Exception {
        mockMvc.perform(get("/u/eddie"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Stand-in frontend")));
    }

    @Test
    void shouldAnswer404ForUnknownApiAddressesAndMissingFiles() throws Exception {
        mockMvc.perform(get("/api/nope")).andExpect(status().isNotFound());
        mockMvc.perform(get("/assets/old.js")).andExpect(status().isNotFound());
    }
}
