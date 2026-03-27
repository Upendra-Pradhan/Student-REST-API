package com.upendra.studentRestAPI.Repository;

import com.upendra.studentRestAPI.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Integer> {

}
