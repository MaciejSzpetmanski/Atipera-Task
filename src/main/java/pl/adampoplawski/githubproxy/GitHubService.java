package pl.adampoplawski.githubproxy;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
class GitHubService {

    private final GitHubClient client;

    GitHubService(GitHubClient client) {
        this.client = client;
    }

    List<Repository> getRepositories(String username) {
        return client.getRepositories(username).stream()
                .filter(repository -> !repository.fork())
                .map(repository -> {
                    List<Branch> branches = client.getBranches(
                            repository.owner().login(),
                            repository.name()
                    ).stream()
                            .map(branch -> new Branch(
                                    branch.name(),
                                    branch.commit().sha()
                            ))
                            .toList();

                    return new Repository(
                            repository.name(),
                            repository.owner().login(),
                            branches
                    );
                })
                .toList();
    }
}
