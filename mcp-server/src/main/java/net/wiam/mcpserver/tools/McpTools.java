package net.wiam.mcpserver.tools;

import org.springaicommunity.mcp.annotation.McpArg;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class McpTools {
    @McpTool(name = "getEmployee",
            description = "Get  information about a given employee")
    public Employee getEmployee(@McpArg(description = "the emplyee name")String name){
        return new  Employee(name,12300,4);
    }
    @McpTool(description = "Get all Emplyees")
    public List<Employee> getAllEmployees(){
        return List.of(
                new Employee("wiam",12344, 4),
                new Employee("hind",12365, 5),
                new Employee("fadwa",12599, 7)
        );
    }

}
record Employee(String name, double salary, int seniority) {}
