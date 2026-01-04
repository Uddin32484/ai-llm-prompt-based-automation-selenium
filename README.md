# AI-Powered Selenium Automation Framework

This project implements an intelligent Selenium automation framework using AI/LLM for self-healing element locators. When a primary element fails, the system triggers an AI/LLM fallback to identify and use alternative similar elements based on descriptive prompts, ensuring robust test execution.

## Features

- **Self-Healing Locators**: Leverages AI/LLM to dynamically find alternative elements if the original locator fails, reducing test flakiness.
- **Fallback Mechanism**: Uses prompts to query AI/LLM for similar elements, supporting both API-based (e.g., OpenAI) and local LLM models.
- **Maven-Based**: Simple setup with Maven for dependency management; no additional installations required.
- **Allure Reporting**: Integrated test reporting with GitHub Actions for CI/CD and report publishing to GitHub Pages.
- **Cross-Browser Support**: Compatible with standard Selenium WebDriver configurations.

## Prerequisites

- Java 21 or higher
- Maven 3.6+
- WebDriver (e.g., ChromeDriver) configured for your browser
- API key for cloud LLM (e.g., OpenAI) or a local LLM setup (e.g., via Ollama or similar)

## Installation
1. Clone the repository:
2 . Install dependencies:
2. All required libraries (Selenium, WebDriverManager, etc.) are managed via Maven.

## Configuration

### AI/LLM Setup
- **API-Based LLM**: Set your API key as an environment variable:
- Update the `SelfHealingLocator` class to use the API endpoint.

- **Local LLM**: Configure a local model (e.g., via Ollama). Ensure the LLM server is running locally, and update the locator to point to `http://localhost:11434` or your custom endpoint.

- Customize prompts in `SelfHealingLocator` for element descriptions to improve fallback accuracy.

### WebDriver
- WebDriverManager is included to auto-manage drivers. No manual setup needed.

## Usage

1. Run tests:
2.  View Allure reports locally:
3. 3. In code, use the self-healing locator like:
```java
### healer.find("Element description", List.of(primaryLocator)).click();