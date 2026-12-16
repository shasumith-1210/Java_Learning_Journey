// Topic - 5 : CSV Student Record Parser

/*
 * CSV STUDENT RECORD PARSER
 *
 * This program extracts fields from a simple comma-separated student record.
 * It demonstrates split(), parsing, and StringTokenizer.
 */

import java.util.Arrays;
import java.util.StringTokenizer;

public class CSVStudentRecordParser {
    public static void main(String[] args) {
        String record = "ST102,Aarav Shah,Computer Science,87.5";

        // Parsing Fields with split()
        String[] fields = record.split(",");
        System.out.println("Fields : " + Arrays.toString(fields));

        // Reading Individual Fields
        String studentId = fields[0];
        String studentName = fields[1];
        String department = fields[2];
        double marks = Double.parseDouble(fields[3]);

        // Displaying the Student Record
        System.out.println("Student ID : " + studentId);
        System.out.println("Name : " + studentName);
        System.out.println("Department : " + department);
        System.out.println("Marks : " + marks);

        // Tokenizing the Same Record
        StringTokenizer tokenizer = new StringTokenizer(record, ",");
        while (tokenizer.hasMoreTokens()) {
            System.out.println("Token : " + tokenizer.nextToken());
        }
    }
}
