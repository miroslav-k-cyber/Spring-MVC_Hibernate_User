package web.test;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import web.config.HibernateConfig;

import javax.sql.DataSource;
import java.sql.Connection;

public class TestDbConnection {
    public static void main(String[] args) {
        // Создаем контекст Spring только с HibernateConfig
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(HibernateConfig.class);
        
        // Получаем DataSource
        DataSource ds = context.getBean(DataSource.class);
        
        try (Connection conn = ds.getConnection()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("Соединение с базой успешно!");
            } else {
                System.out.println("Не удалось подключиться к базе.");
            }
        } catch (Exception e) {
            System.out.println("Ошибка при подключении: " + e.getMessage());
            e.printStackTrace();
        }
        
        context.close();
    }
}
