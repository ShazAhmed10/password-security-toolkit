package io.github.shazahmed10.passwordsecuritytoolkit.cli;

import io.github.shazahmed10.passwordsecuritytoolkit.core.check.FailureReason;
import io.github.shazahmed10.passwordsecuritytoolkit.core.check.PasswordCheckResult;
import io.github.shazahmed10.passwordsecuritytoolkit.core.check.PasswordCheckService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.Console;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Arrays;

@Component
public class PasswordToolRunner implements CommandLineRunner {
    private final PasswordCheckService passwordCheckService;

    public PasswordToolRunner(PasswordCheckService passwordCheckService){
        this.passwordCheckService = passwordCheckService;
    }

    @Override
    public void run(String... args) throws Exception {
        if(args.length == 0){
            printUsage();
            return;
        }

        if(!"check".equals(args[0])){
            System.err.println("Unknown command: " + args[0]);
            printUsage();
            return;
        }

        Console console = System.console();
        char[] password;
        if(console != null){
            password = console.readPassword("Enter Password: ");
        }
        else{
            System.err.println("No terminal detected: input will be visible!");
            System.out.println("Enter Password: ");
            password = readPasswordFromStdin();
        }

        if(password == null || password.length == 0){
            System.out.println("No password entered.");
            return;
        }

        try{
            PasswordCheckResult passwordCheckResult = passwordCheckService.checkPassword(password);
            if(passwordCheckResult.passed()){
                System.out.println("Given password clears all checks.");
            }
            else{
                for(FailureReason failureReason : passwordCheckResult.getFailureReasons()){
                    System.out.println(failureReason.getMessage());
                }
            }
        } finally {
            Arrays.fill(password, '\0');
        }
    }

    private void printUsage(){
        System.err.println("""
            Usage: pwtool <command>

            Commands:
              check    Check a password's strength and breach exposure
            """);
    }

    private char[] readPasswordFromStdin() throws IOException {
        char[] passwordBuffer = new char[256];
        Reader reader = new InputStreamReader(System.in);
        int c;

        int index = 0;
        while(index <= passwordBuffer.length && (c = reader.read()) != -1){
            if(c == '\n'){
                break;
            }

            if(c == '\r'){
                continue;
            }

            passwordBuffer[index++] = (char) c;
        }

        char[] password = Arrays.copyOf(passwordBuffer, index);
        Arrays.fill(passwordBuffer, '\0');

        return password;
    }
}
