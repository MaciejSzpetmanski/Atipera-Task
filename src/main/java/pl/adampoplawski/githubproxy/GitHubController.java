package pl.adampoplawski.githubproxy;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
class GitHubController {

    private final GitHubService service;

    GitHubController(GitHubService service) {
        this.service = service;
    }

    @GetMapping("/users/{username}/repositories")
    List<Repository> getRepositories(@PathVariable String username) {
        return service.getRepositories(username);
    }
}
