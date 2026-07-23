# Text Analysis

A Java command-line application that analyzes verbal tics in a text transcript. Users provide a text file and a set of words to track, and the program reports the total count, tic density, and percentage breakdown for each word.

## Features

- Reads text from a user-selected file
- Accepts comma- or space-separated search terms
- Cleans and tokenizes text
- Counts case-insensitive word occurrences
- Calculates total tic count and tic density
- Reports each tic's percentage of the total
- Includes JUnit 4 tests

## Technologies

Java, Maven, JUnit 4, System Rules, file I/O, ArrayLists, and string parsing.

## Project Structure

```text
Text-Analysis/
├── src/
│   ├── main/java/edu/nyu/cs/assignment4/TextAnalysis.java
│   └── test/java/edu/nyu/cs/assignment4/tests/TextAnalysisTest.java
├── data/
│   └── trump_speech_010621.txt
├── sample-output/
│   ├── example_output.txt
│   └── trump_speech_010621_output.txt
├── pom.xml
├── .gitignore
└── README.md
```

## Run the Program

```bash
mvn compile
java -cp target/classes edu.nyu.cs.assignment4.TextAnalysis
```

When prompted for a file, enter:

```text
data/trump_speech_010621.txt
```

Then enter words such as:

```text
uh, like, um, so
```

## Run the Tests

```bash
mvn test
```

## Example Output

```text
Total number of tics: 87
Density of tics: 0.01

uh        / 0   / 0% of all tics
like      / 32  / 37% of all tics
um        / 0   / 0% of all tics
so        / 55  / 63% of all tics
```

## Skills Demonstrated

Java methods and control flow, defensive input handling, text tokenization, file reading, collections, unit testing, and Maven project organization.
