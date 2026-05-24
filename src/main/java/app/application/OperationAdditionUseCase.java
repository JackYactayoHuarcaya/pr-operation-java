package app.application;

import app.application.model.OperationAdditionCommand;

public interface OperationAdditionUseCase {
    public Number execute(OperationAdditionCommand command);
}
