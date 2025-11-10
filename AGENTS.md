# AGENTS.md
## Build
`mvn clean install`
## Lint
`mvn spotless:check`
## Test
To run a single test, use: `mvn test -Dtest=PosSystemTests` (adjust the test name as needed)
## Code Style Guidelines
### Imports
Use standard Java import conventions. Group imports by type (e.g., library imports, system/standard library imports, third-party library imports).
### Formatting
Follow the project's existing formatting conventions. This is likely enforced by the `spotless` plugin.
### Types
Use explicit types for method parameters and return values. Utilize generics where appropriate.
### Naming Conventions
- Classes: PascalCase (e.g., `PosController`)
- Methods & Variables: camelCase (e.g., `processData`, `currentLatitude`)
- Constants: UPPER_SNAKE_CASE (e.g., `MAX_RETRIES`)
### Error Handling
Use try-catch blocks appropriately. Consider using custom exception classes for better error handling and clarity (as seen in the `domain` package).
### Comments
Avoid unnecessary comments. Focus on writing clear and self-documenting code. If comments are necessary, keep them concise and informative.
### Additional Notes
- Adhere to the project's existing coding style.
- Ensure consistent use of Lombok annotations (`@Data`, `@NoArgsConstructor`, etc.).
