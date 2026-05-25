package com.bfhl.api.controller;

import com.bfhl.api.model.BfhlRequest;
import com.bfhl.api.model.BfhlResponse;
import com.bfhl.api.service.BfhlService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    private final BfhlService bfhlService;

    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    /**
     * POST /bfhl
     * Accepts a JSON body with a "data" array and returns separated
     * numbers, alphabets, and user metadata.
     */
    @PostMapping
    public ResponseEntity<BfhlResponse> handlePost(@Valid @RequestBody BfhlRequest request) {
        BfhlResponse response = bfhlService.process(request.getData());
        return ResponseEntity.ok(response);
    }

    // ── Error handlers ───────────────────────────────────────────────────────

    /** Handles missing / malformed JSON body */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleMalformedJson(HttpMessageNotReadableException ex) {
        Map<String, Object> error = new HashMap<>();
        error.put("is_success", false);
        error.put("error", "Malformed JSON request body");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    /** Handles @Valid constraint violations (e.g. missing "data" field) */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, Object> error = new HashMap<>();
        error.put("is_success", false);
        StringBuilder msg = new StringBuilder("Validation failed: ");
        for (FieldError fe : ex.getBindingResult().getFieldErrors()) {
            msg.append(fe.getField()).append(" - ").append(fe.getDefaultMessage()).append("; ");
        }
        error.put("error", msg.toString().trim());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    /** Catch-all for unexpected errors */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGenericError(Exception ex) {
        Map<String, Object> error = new HashMap<>();
        error.put("is_success", false);
        error.put("error", "An internal error occurred: " + ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
