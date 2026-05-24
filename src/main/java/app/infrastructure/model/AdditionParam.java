package app.infrastructure.model;

import jakarta.ws.rs.QueryParam;

public record AdditionParam(@QueryParam("a") Double a, @QueryParam("b") Double b) {}
