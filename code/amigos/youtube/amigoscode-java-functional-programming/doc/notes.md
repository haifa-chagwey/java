    new Predicate<Person>() {
        @Override
        public boolean test(Person person) {
            return FEMALE.equals(person.gender);
        }
    };
    and
    person -> FEMALE.equals(person.gender);

    both implements the test method of the Predicate interface and returns a instance of this implementation.