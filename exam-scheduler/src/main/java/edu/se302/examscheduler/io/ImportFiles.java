package edu.se302.examscheduler.io;

import java.nio.file.Path;

/** The four input files chosen in the Import dialog (design 3.2). */
public record ImportFiles(Path students, Path courses, Path attendance, Path classrooms) {

    /** @return true if all four files are chosen */
    public boolean isComplete() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
