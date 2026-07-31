package org.mql.spring.universite;


import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class UniversityTools {

    private final List<String> students = new ArrayList<>();

    @Tool(name = "get_semester_modules",
    		description = "return the list of the semester's modules ")
    
    public List<String> getModules() {
        return List.of("DevOps", "Jakarta EE", "JavaScript");
    }
    
    @Tool(name="add_student",
    		description = "add a student to the list by his name")
    
    public String addStudent(String name) {
        students.add(name);
        return name + " added successfully";
    }
    
    @Tool(name = "list_students",
    		description = "return the list of all registered students")
    
    public List<String> getStudents() {
        return students;
    }
}