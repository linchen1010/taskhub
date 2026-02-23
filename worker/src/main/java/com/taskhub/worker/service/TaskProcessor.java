package com.taskhub.worker.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.base.Strings;
import com.taskhub.worker.model.TaskMessage;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class TaskProcessor {
    private static final Logger logger = LogManager.getLogger(TaskProcessor.class);
    private final ObjectMapper mapper = new ObjectMapper();

    public String process(String json) {
        try {
            TaskMessage msg = mapper.readValue(json, TaskMessage.class);
            if (Strings.isNullOrEmpty(msg.getAction())) {
                return "error: missing action";
            }
            logger.info("Processing action: {}", msg.getAction());
            File tmpFile = File.createTempFile("task-", ".tmp");
            FileUtils.writeStringToFile(tmpFile, json, StandardCharsets.UTF_8);
            tmpFile.deleteOnExit();
            return "processed:" + msg.getAction();
        } catch (IOException e) {
            logger.error("Failed to process task", e);
            return "error: " + e.getMessage();
        }
    }
}
