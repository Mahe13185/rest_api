package com.studentsData.rest_api.controller;

import com.studentsData.rest_api.model.StudentDetails;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/Student")
public class StudentAPIService {
    List<StudentDetails> studentDetails = new ArrayList<>();

    @GetMapping("/get")
    public List<StudentDetails> getStudentDetails(){
        return studentDetails;
    }

    @PostMapping()
    public String createStudentDetails(@RequestBody StudentDetails studentDetails){
        this.studentDetails.add(studentDetails);
        return "Student Details Successfully Created";
    }

    @PutMapping("/{id}")
    public String updateStudentDetails(@PathVariable String id,
                                       @RequestBody StudentDetails updatedDetails){
        for(StudentDetails stu : studentDetails){
            if(stu.getId().equals(id)){
                stu.setName(updatedDetails.getName());
                stu.setAddress(updatedDetails.getAddress());
                stu.setPhone(updatedDetails.getPhone());
                return "Student Details" + id + "Updated";
            }
        }
        return "Student Details Not found";
    }

    @DeleteMapping("/{id}")
    public String deleteStudentDetails(@PathVariable String id){
        for(StudentDetails stu : studentDetails){
            if(stu.getId().equals(id)){
                studentDetails.remove(stu);
                return "Student Details" + id + "removed";
            }
        }
        return "Student Details Not found";
    }

}
