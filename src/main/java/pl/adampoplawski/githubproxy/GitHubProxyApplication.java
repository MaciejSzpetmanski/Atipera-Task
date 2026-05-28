package pl.adampoplawski.githubproxy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(GitHubProperties.class)
public class GitHubProxyApplication {

    public static void main(String[] args) {
        SpringApplication.run(GitHubProxyApplication.class, args);
    }
}
