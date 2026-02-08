Spring Framework nima?

Spring Framework — bu Java uchun mo‘ljallangan kuchli va mashhur framework bo‘lib, u enterprise darajadagi ilovalarni yaratishni osonlashtiradi. Spring asosan loose coupling (kam bog‘liqlik) va dependency management g‘oyasiga asoslanadi.

Spring’ning asosiy maqsadi

Spring quyidagi muammolarni hal qiladi:

Kodni soddaroq va toza yozish

Klasslar orasidagi bog‘liqlikni kamaytirish

Katta loyihalarni oson boshqarish

Test qilishni yengillashtirish

Spring’ning asosiy tushunchalari
 IoC (Inversion of Control)

Oddiy Java’da biz obyektlarni o‘zimiz yaratamiz:

Car car = new Car();


Spring’da esa obyektni Spring konteyneri yaratadi va boshqaradi. Bu — IoC deyiladi.

 Dependency Injection (DI)

DI — bu bir klassga kerakli boshqa klassni Spring avtomatik tarzda berishi.

Misol:
class Engine {
    public void start() {
        System.out.println("Engine started");
    }
}

class Car {
    private Engine engine;

    public Car(Engine engine) {
        this.engine = engine;
    }
}


Spring Engine obyektini yaratib, Car ga inject qiladi.

 Spring Container

Spring konteyneri:

Obyektlarni yaratadi

Ularni boshqaradi

Hayot siklini nazorat qiladi

Asosiy konteynerlar:

BeanFactory

ApplicationContext (ko‘proq ishlatiladi)

 Bean

Spring tomonidan boshqariladigan obyekt — Bean deyiladi.

@Component
public class Student {
}

Spring konfiguratsiya turlari
 XML asosida
<bean id="student" class="com.example.Student"/>

 Annotation asosida (eng mashhur)
@Component
public class Student {
}

Java Config asosida
@Configuration
public class AppConfig {

    @Bean
    public Student student() {
        return new Student();
    }
}

Spring’ning asosiy modullari

Spring Core — IoC va DI

Spring MVC — Web ilovalar uchun

Spring JDBC / ORM — Ma’lumotlar bazasi bilan ishlash

Spring Security — Xavfsizlik

Spring Boot — Tez va oson konfiguratsiya
