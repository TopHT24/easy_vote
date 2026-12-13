package vote.model;


/**
 * Citizen who can vote.
 */
public class Citizen {
    private final String name;
    private final String sex;
    private final int age;


    /**
     * Build a citizen from its name, age and sex.
     */
    Citizen(final String name, final String sex, final int age) {
        this.name = name;
        this.sex = sex;
        this.age = age;
    }

    public String getName() {
        return this.name;
    }

    public String getSex() {
        return this.sex;
    }

    public int getAge() {
        return this.age;
    }
}
