package com.example.demo;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Logger;

@Slf4j
@RestController
public class LogTestController {

    @GetMapping("/info")
    public String testLog() {

        log.info("[INFO] 레벨 로그");
        return "로그 출력!";
    }


    @GetMapping("/error")
    public String getErrorLog() {
        log.error("[error] 레벨 로그");
        return "error 로그 출력!";
    }

    @GetMapping("/warn")
    public String getWarnLog() {
        log.warn("[warn] 레벨 로그");
        return "warn 에러 출력!";
    }

    @GetMapping("/debug")
    public String getDebugLog() {
        log.debug("[debug] 레벨 로그");
        return "debug 에러 출력!";
    }

    @GetMapping("/trace")
    public String getTraceLog() {
        log.debug("[trace] 레벨 로그");
        return "trace 에러 출력!";
    }
}
