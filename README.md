# Java HW: Number to Text Converter (Kyrgyz)

- Presentation: https://1drv.ms/p/c/76a23748d626630f/IQDSw70CQZw6TaeVKyBkD0x7AWB92ia7mT8OHJSOy9ysf0U?e=sw6aTt
- Video: ADD LINK

## Overview
A console program that converts a number from 0 to 1000000 into Kyrgyz words.

## Requirements
JDK 8 or newer.

## Run
    javac -encoding UTF-8 JavaHW.java
    java JavaHW

On Windows run `chcp 65001` first so that Kyrgyz letters are displayed.

## File mode
    java JavaHW input.txt output.txt

Each line of the input file is converted into one line of the output file.

## Example
    19856
    он тогуз миң сегиз жүз элүү алты

Type `exit` to quit.

## Tests
    javac -encoding UTF-8 JavaHW.java JavaHWTest.java
    java JavaHWTest

The `tests` folder holds 15 input/output file pairs.

## Design
One class, `JavaHW`, made of small functions:
- conversion: `convertDigit`, `convertTens`, `convertHundreds`, `convertThousands`, `convert`, `joinWords`
- validation: `isInRange`, `isNumber`, `isExitCommand`, `processInput`
- input and output: `run`, `processFile`, `main`

`JavaHWTest` runs the test files.

## Algorithms and data structures
- Two string arrays (`UNITS`, `TENS`) map a digit to its word, so lookup takes constant time.
- The number is split with `/` and `%`. Each level reuses the previous one:
  digits -> tens -> hundreds -> thousands.
- A list holds the results in file mode.

## Challenges
- 100 is "жүз" and 1000 is "миң", without "бир", while a million is "бир миллион".
- Zero is spoken only when it is the whole number.
- Kyrgyz letters need UTF-8 for files and the console.
- Very long input must not crash the program.

## Possible improvements
- Numbers above 1000000 and negative numbers.
- Decimal fractions.
- Reverse conversion from words to numbers.
- A graphical interface.

## Screenshots
![Program run](screenshots/run.png)
