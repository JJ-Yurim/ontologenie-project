package project.example.invalid;

import java.util.List;

public record ModelGraphResponse(
        List<ModelGraphNodeResponse> nodes, List<ModelGraphEdgeResponse> edges) {}
