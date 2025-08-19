package com.example.school.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.school.dto.StudentIdCardDTO;
import com.example.school.service.StudentIdCardService;




@RestController
@RequestMapping("/api/school/studentIdCard")
// @CrossOrigin(origins = "*") // Allows all origins

public class StudentIdCardController {

    @Autowired
    private StudentIdCardService studentIdCardService;

    @PostMapping
    public ResponseEntity<StudentIdCardDTO> createIdCard(@RequestBody StudentIdCardDTO studentIdCardDTO) {
        StudentIdCardDTO cardDTO = studentIdCardService.createIdCard(studentIdCardDTO);
        return new ResponseEntity<>(cardDTO,HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<StudentIdCardDTO>> getAllIdCard() {
        List<StudentIdCardDTO> getCard = studentIdCardService.getAllIdCard();
        return ResponseEntity.ok(getCard);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<StudentIdCardDTO> updateCard(@PathVariable Long id, @RequestBody StudentIdCardDTO studentIdCardDTO) {
        StudentIdCardDTO cardDTO =studentIdCardService.updateCard(id,studentIdCardDTO);
        return ResponseEntity.ok(cardDTO);
    }

}
// How to post id card(1 card to ONLY 1 student i.e 1-to-1 r/ship)
// {
//     "id": 0,
//     "cardNumber": 87656789,
//     "studentId": 17
//   }