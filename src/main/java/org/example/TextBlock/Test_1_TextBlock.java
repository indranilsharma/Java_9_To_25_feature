package org.example.TextBlock;

public class Test_1_TextBlock {
    public static void main(String[] args) {
        var multiline = "This is a\n" + "   multiline  string\n" + "with new line inside";
        var textBlock = """
                This is a
                multiline  string
                with new line inside
                """;
        System.out.println("multiline = " + multiline);


        System.out.println("textBlock = " + textBlock);

        var sql = """
                SELECT name,gpa FROM student
                WHERE name = 'Indranil'
                OR
                age = '24'
                """;
        System.out.println("sql = " +sql);

        var json = """
                {
                "id": 123,
                "Amount" : 23.33,
                "Status" : "Completed"
                }
                """;

        System.out.println("json = " + json);
    }
}
