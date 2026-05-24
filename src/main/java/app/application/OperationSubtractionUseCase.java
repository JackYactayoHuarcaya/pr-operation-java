package app.application;

import app.application.model.OperationSubtractionCommand;

public interface OperationSubtractionUseCase {
    public Number execute(OperationSubtractionCommand command);
}
