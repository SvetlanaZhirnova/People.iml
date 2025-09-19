import java.util.OptionalInt;

public class Person {
    protected final String name;
    protected final String surname;
    private Integer age;
    private String address;


    protected Person(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    protected Person(String name, String surname, int age) {
        this(name, surname);
        this.age = age;
    }

    protected Person(String name, String surname, Integer age, String address) {
        this(name, surname, age);
        this.address = address;
    }


    public boolean hasAge() {
        return age != null;
    }

    public boolean hasAddress() {
        return address != null;
    }


    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public OptionalInt getAge() {
        return age != null ? OptionalInt.of(age) : OptionalInt.empty();
    }

    public String getAddress() {
        return address;
    }


    public void setAddress(String address) {
        this.address = address;
    }


    public void happyBirthday() {
        if (hasAge()) {
            age++;
        } else {
            throw new IllegalStateException("Возраст неизвестен, нельзя увеличить");
        }
    }


    public PersonBuilder newChildBuilder() {
        PersonBuilder childBuilder = new PersonBuilder();
        childBuilder.setSurname(this.surname);
        if (this.hasAge()) {
            childBuilder.setAge(0);
        }
        if (this.hasAddress()) {
            childBuilder.setAddress(this.address);
        }
        return childBuilder;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(name).append(" ").append(surname);

        if (hasAge()) {
            sb.append(", возраст: ").append(age);
        } else {
            sb.append(", возраст: неизвестен");
        }

        if (hasAddress()) {
            sb.append(", адрес: ").append(address);
        } else {
            sb.append(", адрес: неизвестен");
        }

        return sb.toString();
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + surname.hashCode();
        if (age != null) {
            result = 31 * result + age;
        }
        if (address != null) {
            result = 31 * result + address.hashCode();
        }
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Person person = (Person) obj;

        if (!name.equals(person.name)) return false;
        if (!surname.equals(person.surname)) return false;
        if (age != null ? !age.equals(person.age) : person.age != null) return false;
        return address != null ? address.equals(person.address) : person.address == null;
    }
}
