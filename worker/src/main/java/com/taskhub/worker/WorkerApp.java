package com.taskhub.worker;

import com.taskhub.worker.service.TaskProcessor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class WorkerApp {
    private static final Logger logger = LogManager.getLogger(WorkerApp.class);

    public static void main(String[] args) throws InterruptedException {
        logger.info("TaskHub Worker starting...");
        TaskProcessor processor = new TaskProcessor();
        String sampleJson = "{\"id\":1,\"title\":\"Test Task\",\"action\":\"process\"}";

        while (true) {
            String result = processor.process(sampleJson);
            logger.info("Task result: {}", result);
            Thread.sleep(5000);
        }
    }
}
