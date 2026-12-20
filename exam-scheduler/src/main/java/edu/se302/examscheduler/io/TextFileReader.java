package edu.se302.examscheduler.io;

import java.io.IOException;
import java.nio.file.*;
import java.nio.charset.*;
import java.util.*;
public final class TextFileReader {
    private TextFileReader() {}
    public static List<Line> readLines(Path file) throws IOException {
        byte[] bytes = Files.readAllBytes(file);
        String text;
        try { text = StandardCharsets.UTF_8.newDecoder().decode(java.nio.ByteBuffer.wrap(bytes)).toString(); }
        catch (CharacterCodingException e) { text = new String(bytes, Charset.forName("windows-1252")); }
        if (text.startsWith("\uFEFF")) text = text.substring(1);
        List<Line> lines = new ArrayList<>();
        String[] parts = text.split("\r?\n", -1);
        for (int i=0;i<parts.length;i++) lines.add(new Line(i+1, parts[i].replaceAll("^[ \t]+|[ \t]+$", "")));
        return lines;
    }
}
