package com.omitkrish.logger;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ApplicationLoggerApplication implements CommandLineRunner {


    private final static Logger logger = LoggerFactory.getLogger(ApplicationLoggerApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(ApplicationLoggerApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
//logger level hierarchy
        //ALL<DEBUG<INFO<WARN<ERROR<TRACE<FATAL
        logger.debug("this is debug");
        logger.info("this is info");
        logger.warn("this is warn");
        logger.error("this is error");
        logger.trace("this is trace");
    }
}
