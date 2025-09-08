import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);
        HelloWorld bean =
                (HelloWorld) applicationContext.getBean("helloworld");
        HelloWorld bean1 = (HelloWorld) applicationContext.getBean("helloworld");

        Cat bean2 = (Cat) applicationContext.getBean("cat");
        Cat bean3 = (Cat) applicationContext.getBean("cat");

        System.out.println(bean.getMessage() + "\n" + bean1.getMessage());

        System.out.println(bean2.getMessage() + "\n" + bean3.getMessage());

        System.out.println("Сравнение HelloWorld bean: " + bean.equals(bean1)+ " Один и тот же объект ");    // true (equals сравнивает поля)
        System.out.println("Сравнение Cat bean1 и Cat bean2: " + bean2.equals(bean3)+ " Объекты разные");   // false (разные ссылки)
    }
}