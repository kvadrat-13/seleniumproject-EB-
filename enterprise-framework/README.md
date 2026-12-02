# Enterprise Selenium framework
A current, AI-assisted reconstruction organized around December 2019–June 2020 milestones. Original historical commits are preserved; new code was authored in the present, not in 2019–2020. Java 25, Selenium 4.54.0 and current CI tooling intentionally modernize the original Java 8 training project.

## Run
Install JDK 25, Maven 3.9+, and Chrome or Firefox. Selenium Manager resolves local drivers.
```sh
mvn clean test
mvn test -Dbrowser=firefox
mvn test -Dgroups=smoke
docker compose up -d
mvn test -DgridUrl=http://localhost:4444
docker compose down
```
Run commands from this module. Jenkins requires Java, Maven and a browser on its agent. GitHub Actions runs both browsers on pull requests. The embedded synthetic shop has no external accounts or production data. The demo credentials are intentionally public test fixture values.

## Maintenance
Dependabot checks Maven, GitHub Actions and Docker Compose dependencies weekly. CI runs with read-only repository permissions, bounded execution time and two parallel data-provider sessions. Legacy root code is not part of the supported build.

## Architecture
DriverFactory creates local or remote sessions; Fixture packages the HTML as a data URL accessible to local and remote browsers; ShopPage encapsulates interactions and explicit waits; ShopTest isolates parallel data-driven sessions with ThreadLocal and always cleans up. BrowserTest and BoundaryTest cover navigation and error handling. Surefire produces XML and HTML test reports where available; failed ShopTest scenarios capture screenshots under target/screenshots.

## Coverage
Smoke: title and successful login. Regression: five invalid login inputs, cart quantity changes, checkout and logout, empty cart and unsupported browser. This is a demonstration suite, not evidence of production coverage. Runtime validation must pass before merging.

## History
December: Maven/browser setup. January: page objects. February: grouped and data-driven tests. March: browsers/waits/boundaries. April: parallel isolation and evidence. May: Grid, Docker and CI. June: stabilization and documentation. These labels describe the reconstruction sequence, not original authorship dates.
