package pl.adampoplawski.githubproxy;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.List;

@Component
class GitHubClient {

    private final RestClient restClient;

    GitHubClient(RestClient gitHubRestClient) {
        this.restClient = gitHubRestClient;
    }

    List<GitHubRepositoryDto> getRepositories(String username) {
        try {
            GitHubRepositoryDto[] repositories = restClient.get()
                    .uri("/users/{username}/repos", username)
                    .retrieve()
                    .body(GitHubRepositoryDto[].class);

            return Arrays.asList(repositories);
        } catch (HttpClientErrorException.NotFound exception) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "GitHub user does not exist");
        }
    }

    List<GitHubBranchDto> getBranches(String ownerLogin, String repositoryName) {
        GitHubBranchDto[] branches = restClient.get()
                .uri("/repos/{owner}/{repository}/branches", ownerLogin, repositoryName)
                .retrieve()
                .body(GitHubBranchDto[].class);

        return Arrays.asList(branches);
    }
}
