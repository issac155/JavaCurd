package com.example.curd.Service;

import com.example.curd.Model.StudentModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class StudentService {

    List<StudentModel>student = new ArrayList<>(
            Arrays.asList(
                new StudentModel(1,"Issac","mmissac15@gmail.com")
            )
    );


    public List<StudentModel> getStudent() {
        return  student;
    }


    public StudentModel getStudentById(int rollNo) {

        int index = 0;
        for(int i=0;i<student.size();i++){
            if(student.get(i).getRollNo()==rollNo){
                index=i;

            }
        }
        return  student.get(index);

    }

    public void addStudent(StudentModel studentmodel) {
        student.add(studentmodel);
    }



public  String updateStudent(StudentModel studentModel) {
    int index=0;
    boolean found = false ;

    for (int i =0;i<student.size();i++){
        if(student.get(i).getRollNo()==studentModel.getRollNo()){
            index=i;
            found=true;
            break;

        }
    }
    if(found){
        return "not found";
    }else{
        student.set(index,studentModel);
        return "Sucess";

    }


}
}