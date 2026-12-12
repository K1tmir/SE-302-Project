package edu.se302.examscheduler.io;

/** One trimmed line of a file with its line number (starting from 1). */
public record Line(int number, String text) {
}
