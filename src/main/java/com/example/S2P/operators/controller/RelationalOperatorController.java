package com.example.S2P.operators.controller;

import com.example.S2P.operators.service.RelationalOperatorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/relational")
public class RelationalOperatorController {

    private final RelationalOperatorService service;

    public RelationalOperatorController(RelationalOperatorService service) {
        this.service = service;
    }

    @GetMapping("/greater")
    public boolean greater(@RequestParam int a, @RequestParam int b) {
        return service.isGreater(a, b);
    }

    @GetMapping("/less")
    public boolean less(@RequestParam int a, @RequestParam int b) {
        return service.isLess(a, b);
    }

    @GetMapping("/greater-equal")
    public boolean greaterEqual(@RequestParam int a, @RequestParam int b) {
        return service.isGreaterOrEqual(a, b);
    }

    @GetMapping("/less-equal")
    public boolean lessEqual(@RequestParam int a, @RequestParam int b) {
        return service.isLessOrEqual(a, b);
    }

    @GetMapping("/equal")
    public boolean equal(@RequestParam int a, @RequestParam int b) {
        return service.isEqual(a, b);
    }

    @GetMapping("/not-equal")
    public boolean notEqual(@RequestParam int a, @RequestParam int b) {
        return service.isNotEqual(a, b);
    }

}
