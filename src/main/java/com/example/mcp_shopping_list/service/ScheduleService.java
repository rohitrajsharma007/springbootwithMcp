package com.example.mcp_shopping_list.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;
import com.example.mcp_shopping_list.model.Match;
import java.util.List;

@Service
public class ScheduleService {

    private final List<Match> matches = List.of(
        new Match("MI", "CSK", "2025-04-01"),
        new Match("RCB", "KKR", "2025-04-02")
    );

    @Tool(description = "Get all matches for IPL 2025")
    public List<Match> getAllMatches() {
        return matches;
    }
}
