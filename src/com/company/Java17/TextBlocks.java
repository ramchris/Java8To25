package com.company.Java17;

/**
 * Java 15+: Text Blocks (standard in Java 15, available in Java 17 LTS).
 * Multi-line string literals without escape sequences.
 * The compiler strips common leading whitespace (incidental whitespace).
 */
public class TextBlocks {

    public static void main(String[] args) {
        // Java 8: multi-line strings require concatenation and manual \n
        String jsonJava8 = "{\n" +
                "    \"name\": \"Alice\",\n" +
                "    \"age\": 30,\n" +
                "    \"city\": \"New York\"\n" +
                "}";
        System.out.println("Java 8 JSON:");
        System.out.println(jsonJava8);

        // Java 15+: text block — triple-quote delimiters
        String json = """
                {
                    "name": "Alice",
                    "age": 30,
                    "city": "New York"
                }
                """;
        System.out.println("\nText Block JSON:");
        System.out.println(json);

        // SQL queries become readable
        String query = """
                SELECT e.name, e.salary, d.name AS department
                FROM employees e
                JOIN departments d ON e.dept_id = d.id
                WHERE e.salary > 50000
                ORDER BY e.salary DESC
                """;
        System.out.println("SQL query:");
        System.out.println(query);

        // HTML templates
        String html = """
                <html>
                    <body>
                        <h1>Hello, %s!</h1>
                        <p>Welcome to Java %d.</p>
                    </body>
                </html>
                """.formatted("World", 17);
        System.out.println("HTML:");
        System.out.println(html);

        // Text block with no trailing newline — use \ line continuation
        String noNewline = """
                line one \
                line two \
                line three""";
        System.out.println("No trailing newline: [" + noNewline + "]");
    }
}
