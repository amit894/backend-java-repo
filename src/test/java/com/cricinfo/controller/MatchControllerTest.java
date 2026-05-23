package com.cricinfo.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class MatchControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void liveMatchesReturnSeededData() throws Exception {
        mockMvc.perform(get("/api/v1/matches").param("live", "true"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].teamA").value("India"))
                .andExpect(jsonPath("$[0].teamB").value("Australia"))
                .andExpect(jsonPath("$[0].status").value("LIVE"));
    }
}
