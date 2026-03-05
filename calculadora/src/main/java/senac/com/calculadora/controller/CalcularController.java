package senac.com.calculadora.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calcular")
@CrossOrigin
public class CalcularController {

    @GetMapping("/somar")
    public ResponseEntity<Double> somar(
            @RequestParam double num1,
            @RequestParam double num2) {

        double resultado = num1 + num2;
        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/subtrair")
    public ResponseEntity<Double> subtrair(
            @RequestParam double num1,
            @RequestParam double num2) {

        double resultado = num1 - num2;
        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/multiplicar")
    public ResponseEntity<Double> multiplicar(
            @RequestParam double num1,
            @RequestParam double num2) {

        double resultado = num1 * num2;
        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/dividir")
    public ResponseEntity<Double> dividir(
            @RequestParam double num1,
            @RequestParam double num2) {

        if (num2 == 0) {
            return ResponseEntity.badRequest().body(null);
        }

        double resultado = num1 / num2;
        return ResponseEntity.ok(resultado);
    }
}