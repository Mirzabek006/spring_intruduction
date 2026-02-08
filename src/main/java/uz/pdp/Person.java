package uz.pdp;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
@Lazy
public class Person {
    private String fullName;
    private Integer age;

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    private void init() {
        System.out.println("Person bean is initalized" + this);
    }

    private void destroy() {
        System.out.println("Person bean is destroyed" + this);
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "fullName='" + fullName + '\'' +
                ", age=" + age +
                '}';
    }
}
