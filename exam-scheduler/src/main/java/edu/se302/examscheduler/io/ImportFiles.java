package edu.se302.examscheduler.io;

import java.nio.file.Path;
public record ImportFiles(Path students, Path courses, Path attendance, Path classrooms) {
    public boolean isComplete() { return students != null && courses != null && attendance != null && classrooms != null; }
}
