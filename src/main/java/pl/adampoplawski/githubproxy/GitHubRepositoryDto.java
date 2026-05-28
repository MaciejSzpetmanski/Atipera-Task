package pl.adampoplawski.githubproxy;

record GitHubRepositoryDto(
        String name,
        GitHubOwnerDto owner,
        boolean fork
) {
}
