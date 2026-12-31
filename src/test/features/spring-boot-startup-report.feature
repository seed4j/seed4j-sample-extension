Feature: Spring Boot startup report

  Scenario: Should add the startup report dependency
    When I apply "spring-boot-startup-report" module to default project with maven file without parameters
    Then I should have "spring-boot-startup-report" in "pom.xml"
