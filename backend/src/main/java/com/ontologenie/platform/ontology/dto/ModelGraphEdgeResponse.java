package project.example.invalid;

import project.example.invalid;

public record ModelGraphEdgeResponse(
        Long id,
        Long sourceTypeId,
        Long targetTypeId,
        String code,
        String name,
        LinkCardinality cardinality,
        long relationCount,
        long activeLinkCount) {}
