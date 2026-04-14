package com.example.postmanDemo.service;

import com.example.postmanDemo.model.StudentDetails;
import com.example.postmanDemo.response.StudentDataResopnse;
import com.github.javafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DemoService {


    private Faker faker;

    private static List<StudentDetails> studentDetails;

    DemoService(){
        faker = Faker.instance();
        studentDetails = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            StudentDetails studentDetail= new StudentDetails();
            studentDetail.setId(i);
            studentDetail.setFirstName(faker.name().firstName());
            studentDetail.setLastName(faker.name().lastName());
            studentDetail.setAge(faker.number().numberBetween(11,15));
            studentDetail.setStd(faker.number().numberBetween(6,10));
            studentDetails.add(studentDetail);
        }
    }

    public List<StudentDataResopnse> getStudentDetails(){
        List<StudentDataResopnse> studentDataResopnses = new ArrayList<>();
        for(StudentDetails student:studentDetails){
            StudentDataResopnse studentDataResopnse = new StudentDataResopnse();
            studentDataResopnse.setId(student.getId());
            studentDataResopnse.setFirstName(student.getFirstName());
            studentDataResopnse.setLastName(student.getLastName());
            studentDataResopnse.setAge(student.getAge());
            studentDataResopnse.setStd(student.getStd());
            studentDataResopnses.add(studentDataResopnse);
        }
        return studentDataResopnses;
    }


}
