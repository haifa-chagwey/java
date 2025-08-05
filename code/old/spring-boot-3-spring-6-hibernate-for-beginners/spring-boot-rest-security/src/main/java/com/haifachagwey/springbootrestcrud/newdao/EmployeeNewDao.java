package com.haifachagwey.springbootrestcrud.newdao;

import com.haifachagwey.springbootrestcrud.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

// I wish we could tell Spring:
//    Create a DAO for me
//    Plug in my entity type and primary key
//    Gime me all the basic CRUD features for free
//    => Spring Data JPA is the solution
//    One of Spring.io projects
//    we can use it with spring and also with spring boot

//    Spring Data JPA provides an interface JpaRepository

//    Advanced features for:
//    Extending and adding custom queries with JPQL
//    Query Domain Specific Language (Query DSL)
//    Defining custom methods (low-level coding)

//@RepositoryRestResource(path = "members")
public interface EmployeeNewDao extends JpaRepository<Employee, Integer> {
}
