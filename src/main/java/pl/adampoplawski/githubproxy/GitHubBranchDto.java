package pl.adampoplawski.githubproxy;

record GitHubBranchDto(
        String name,
        GitHubCommitDto commit
) {
}
