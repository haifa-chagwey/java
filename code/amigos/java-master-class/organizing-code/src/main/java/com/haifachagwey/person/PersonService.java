package com.haifachagwey.person;


import static com.haifachagwey.utils.StringUtils.isEmpty;

public class PersonService {

    public int addPerson(Person person) {
        if (isEmpty(person.getFirstName())) {
            throw new IllegalArgumentException("First name cannot be null or empty");
        }
//        Store person to DB
        return 1;
    }
}
