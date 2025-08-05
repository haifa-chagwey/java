package com.haifachagwey.testingspringbootrestapis.repository;

import com.haifachagwey.testingspringbootrestapis.models.CollegeStudent;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends CrudRepository<CollegeStudent,Integer> {

    CollegeStudent findByEmailAddress(String s);
}
