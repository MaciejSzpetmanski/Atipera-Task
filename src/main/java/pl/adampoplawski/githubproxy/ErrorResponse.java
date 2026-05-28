package pl.adampoplawski.githubproxy;

record ErrorResponse(
        int status,
        String message
) {
}
