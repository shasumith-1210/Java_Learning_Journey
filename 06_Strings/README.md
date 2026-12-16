# 06 - Strings

A practical Java module covering String fundamentals, important String APIs, mutable text classes, tokenization, and real-world text-processing programs.

## What You'll Learn

- String creation, immutability, comparison, and concatenation
- Important methods of `String`
- `StringBuffer` and `StringBuilder` methods
- Formatting and conversion
- `StringTokenizer` and `Character` utility methods
- Practical text processing through mini programs

## Concepts

| File | Coverage |
|---|---|
| StringIntroduction.java | String basics and length |
| StringDeclarationAndInitialization.java | Literals, constructors, empty and blank strings |
| StringImmutability.java | Immutable objects and reassignment |
| StringComparison.java | Content, reference, and lexicographical comparison |
| StringMethods.java | Searching, extraction, replacement, whitespace, splitting, formatting, and more |
| StringConcatenation.java | `+`, `concat()`, and `join()` |
| StringBufferDemo.java | Mutable and synchronized character sequences |
| StringBuilderDemo.java | Mutable character sequences and capacity |
| StringFormatting.java | Format specifiers and formatted output |
| StringConversion.java | String-to-primitive and primitive-to-String conversion |
| StringTokenizerDemo.java | Tokenization, delimiters, and enumeration methods |
| CharacterMethodsDemo.java | Character classification, conversion, and code points |
| CommonMistakes.java | Common String errors and safe practices |

## Practice Programs

| File | Description |
|---|---|
| CustomerSupportTicketFormatter.java | Clean and format support-ticket details |
| ContactInformationManager.java | Normalize and check contact details |
| ProductSKUFormatter.java | Generate consistent product SKUs |
| PasswordPolicyChecker.java | Check basic password rules |
| CSVStudentRecordParser.java | Parse a simple CSV-style student record |
| ApplicationLogAnalyzer.java | Count application log severity levels |
| ChatMessageFormatter.java | Format chat messages and detect sample blocked words |
| InvoiceTextGenerator.java | Generate a formatted invoice |
| WebsiteAddressInspector.java | Inspect basic components of a website address |
| SurveyResponseAnalyzer.java | Classify simple survey feedback |

## Folder Structure

```text
06_Strings/
├── README.md
├── .gitignore
├── Concepts/
    ├── StringIntroduction.java
    ├── StringDeclarationAndInitialization.java
    ├── StringImmutability.java
    ├── StringComparison.java
    ├── StringMethods.java
    ├── StringConcatenation.java
    ├── StringBufferDemo.java
    ├── StringBuilderDemo.java
    ├── StringFormatting.java
    ├── StringConversion.java
    ├── StringTokenizerDemo.java
    ├── CharacterMethodsDemo.java
    ├── CommonMistakes.java
└── Problems/
    ├── CustomerSupportTicketFormatter.java
    ├── ContactInformationManager.java
    ├── ProductSKUFormatter.java
    ├── PasswordPolicyChecker.java
    ├── CSVStudentRecordParser.java
    ├── ApplicationLogAnalyzer.java
    ├── ChatMessageFormatter.java
    ├── InvoiceTextGenerator.java
    ├── WebsiteAddressInspector.java
    └── SurveyResponseAnalyzer.java
```

## Java Version

Use Java 17 or newer for all examples in this module. Some methods shown in `StringMethods.java`, such as `isBlank()`, `strip()`, `repeat()`, `lines()`, `formatted()`, and `translateEscapes()`, require newer Java versions.

## Learning Outcome

You should be able to choose appropriate String APIs, understand immutable and mutable text handling, tokenize input, and build small text-processing programs.

Next module: OOPs (Object-Oriented Programming)
