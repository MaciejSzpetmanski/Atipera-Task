package pl.adampoplawski.githubproxy;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.wiremock.spring.ConfigureWireMock;
import org.wiremock.spring.EnableWireMock;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@EnableWireMock(
        @ConfigureWireMock(baseUrlProperties = "github.base-url")
)
class GitHubProxyApplicationIT {

    @LocalServerPort
    private int port;

    private final TestRestTemplate restTemplate = new TestRestTemplate();

    @Test
    void shouldReturnOnlyNonForkRepositoriesWithBranches() {
        stubFor(get("/users/octocat/repos")
                .willReturn(okJson("""
                        [
                          {
                            "name": "first-repository",
                            "fork": false,
                            "owner": {
                              "login": "octocat"
                            }
                          },
                          {
                            "name": "forked-repository",
                            "fork": true,
                            "owner": {
                              "login": "octocat"
                            }
                          }
                        ]
                        """)));

        stubFor(get("/repos/octocat/first-repository/branches")
                .willReturn(okJson("""
                        [
                          {
                            "name": "main",
                            "commit": {
                              "sha": "111aaa"
                            }
                          },
                          {
                            "name": "develop",
                            "commit": {
                              "sha": "222bbb"
                            }
                          }
                        ]
                        """)));

        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:%d/users/octocat/repositories".formatted(port),
                String.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualToIgnoringWhitespace("""
                [
                  {
                    "repositoryName": "first-repository",
                    "ownerLogin": "octocat",
                    "branches": [
                      {
                        "name": "main",
                        "lastCommitSha": "111aaa"
                      },
                      {
                        "name": "develop",
                        "lastCommitSha": "222bbb"
                      }
                    ]
                  }
                ]
                """);

        verify(0, getRequestedFor(urlEqualTo("/repos/octocat/forked-repository/branches")));
    }

    @Test
    void shouldReturn404ForNotExistingGithubUser() {
        stubFor(get("/users/missing/repos")
                .willReturn(notFound()));

        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:%d/users/missing/repositories".formatted(port),
                String.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).isEqualToIgnoringWhitespace("""
                {
                  "status": 404,
                  "message": "GitHub user does not exist"
                }
                """);
    }
}
