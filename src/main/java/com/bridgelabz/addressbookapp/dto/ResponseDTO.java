package com.bridgelabz.addressbookapp.dto;

// Every REST call answers with this JSON: {"message": "...", "data": ...}
public record ResponseDTO(String message, Object data) {
}
