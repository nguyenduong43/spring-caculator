package org.example.springcaculator.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/caculator")
public class Caculator {
    @GetMapping("")
    public String caculator() {
        return "view";
    }
    @PostMapping()
    public String caculate(@RequestParam("operator") String operator,@RequestParam("number1") int number1,@RequestParam("number2") int number2, Model model) {
        int result = 0;
        switch (operator) {
            case "+" :
                result = number1 + number2;
                model.addAttribute("result", result);
                break;
            case "-" :
                result = number1 - number2;
                model.addAttribute("result", result);
                break;
            case "*" :
                result = number1 * number2;
                model.addAttribute("result", result);
                break;
            case "/" :
                if (number2 == 0)
                    model.addAttribute("message", "so bi chia khac 0");
                else {
                    result = number1 / number2;
                    model.addAttribute("result", result);
                }
                break;

        }
        return "view";
    }
}
