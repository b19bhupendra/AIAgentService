package com.aiagent.tools;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class CalculatorTools {

    private static final Logger log = LoggerFactory.getLogger(CalculatorTools.class);

    // @tool annotation : This tells Spring AI that this Java method is available as a tool.
    //The description is important because Gemini uses it to understand when this method should be called.
    @Tool(description = "Add two numbers and return their sum")
    public int add(@ToolParam(description = "First Number")int a, @ToolParam(description = "Second Number")int b){
        log.info("Calculator tool executed: add({},{})", a, b);
        return a+b;
    }

    @Tool(description = "Subtract the second number from the first number")
    public int subtract(@ToolParam(description = "First Number")int x, @ToolParam(description = "Second Number")int y){
        log.info("Calculator tool substract method:: substract({},{})", x,y);
        return x-y;
    }
}
