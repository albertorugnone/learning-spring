package it.ar.learningspring.date4u;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.shell.core.ShellRunner;
import org.springframework.shell.core.command.annotation.EnableCommand;

@SpringBootApplication
@EnableCommand(Date4uApplication.class)
public class Date4uApplication {

    public static void main(String[] args) throws Exception {
        ApplicationContext context = SpringApplication.run(Date4uApplication.class, args);
        ShellRunner runner = context.getBean(ShellRunner.class);
        runner.run(args);
    }

}
