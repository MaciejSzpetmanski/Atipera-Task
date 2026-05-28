package pl.adampoplawski.githubproxy;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "github")
record GitHubProperties(String baseUrl) {
}
