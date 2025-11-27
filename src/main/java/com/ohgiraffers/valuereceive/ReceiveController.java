package com.ohgiraffers.valuereceive;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/data")
public class ReceiveController {

    // 1. 문자열로 받기 (Content-Type: text/plain)
    // @RequestBody String을 사용
    @PostMapping("/string")
    public ResponseEntity<String> receiveString(@RequestBody String data) {
        System.out.println("1. Received String: " + data);
        return ResponseEntity.ok("Server received text: " + data);
    }

    // 2. JSON 형태의 객체로 받기 (Content-Type: application/json)
    // @RequestBody DTO를 사용
    @PostMapping("/json-object")
    public ResponseEntity<MyData> receiveJsonObject(@RequestBody MyData data) {
        System.out.println("2. Received JSON Object: " + data.toString());
        System.out.println(data.getName());
        return ResponseEntity.ok(data);
    }

    // 3 & 4. Form Data 형태로 받기 (x-www-form-urlencoded 또는 multipart/form-data)
    // @ModelAttribute DTO를 사용 (데이터는 쿼리 파라미터처럼 처리됨)
    @PostMapping("/form-data")
    public ResponseEntity<String> receiveFormData(@ModelAttribute MyData data, MultipartFile file) {
        System.out.println("3/4. Received Form Data: " + data.toString());
        System.out.println(file.getOriginalFilename());
        return ResponseEntity.ok("Server received Form Data: " + data.getName() + " and " + data.getValue());
    }
}
