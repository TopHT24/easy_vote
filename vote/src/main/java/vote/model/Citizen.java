package vote.model;


/**
 * Citizen who can vote.
 */
public class Citizen {
    private final String name;
    private final String sex;
    private final int age;
    private final String code;


    /**
     * Build a citizen from its name, age and sex.
     */
    Citizen(final String name, final String sex, final int age, final String code) {
        this.name = name;
        this.sex = sex;
        this.age = age;
        this.code = code;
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

    public String getCode() {
        return this.code;
    }
}
