package project.example.invalid;

import java.time.Instant;

public record AnalysisRun(long id, String status, Instant startedAt, Instant finishedAt) {}
