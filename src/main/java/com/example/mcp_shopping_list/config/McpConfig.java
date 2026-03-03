import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.ai.tool.ToolCallbackProvider;
import com.example.mcp_shopping_list.service.ScheduleService;
@Configuration
public class McpConfig {

    @Bean
    public ToolCallbackProvider tools(ScheduleService scheduleService) {
        return MethodToolCallbackProvider
                .builder()
                .toolObjects(scheduleService)
                .build();
    }
}
