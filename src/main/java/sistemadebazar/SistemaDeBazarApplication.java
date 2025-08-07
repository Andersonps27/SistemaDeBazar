package sistemadebazar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SistemaDeBazarApplication {
    public static void main(String[] args) {
        SpringApplication.run(SistemaDeBazarApplication.class, args);

        System.out.println("======================================");
        System.out.println("SISTEMA DE BAZAR INICIADO COM SUCESSO!");
        System.out.println("======================================");
        System.out.println("🌐 Aplicacao: http://localhost:8080");
        System.out.println("🗄️  Console H2: http://localhost:8080/h2-console");
        System.out.println("📊 JDBC URL: jdbc:h2:mem:bazardb");
        System.out.println("👤 Usuario: sa (sem senha)");
        System.out.println("======================================");
    }
}