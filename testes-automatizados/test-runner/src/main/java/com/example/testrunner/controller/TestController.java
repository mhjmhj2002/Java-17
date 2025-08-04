package com.example.testrunner.controller;

import com.example.testrunner.selenium.UserCrudUiTest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/run-tests")
public class TestController {
    @GetMapping
    public ResponseEntity<String> runTests() {
        try {
            UserCrudUiTest.runTest();
            return ResponseEntity.ok("Testes concluídos com sucesso.");
        } catch (Exception e) {
            return ResponseEntity.status(500)
                .body("Falha nos testes: " + e.getMessage());
        }
    }
}
