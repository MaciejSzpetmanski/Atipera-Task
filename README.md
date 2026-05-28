# GitHub Repository Proxy

Application exposes a proxy endpoint for listing GitHub repositories that are not forks.

## Stack

- Java 25
- Spring Boot 4
- Gradle Kotlin DSL

## Run

```bash
gradle bootRun
```

## Test

```bash
gradle test
```

## Endpoint

```http
GET /users/{username}/repositories
```

## Successful response

```json
[
  {
    "repositoryName": "first-repository",
    "ownerLogin": "octocat",
    "branches": [
      {
        "name": "main",
        "lastCommitSha": "111aaa"
      }
    ]
  }
]
```

## Not existing GitHub user response

```json
{
  "status": 404,
  "message": "GitHub user does not exist"
}
```
