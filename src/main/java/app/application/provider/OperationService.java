package app.application.provider;

import app.application.model.OperationAdditionCommand;
import app.application.model.OperationSubtractionCommand;

public interface OperationService {
    public Number addition(OperationAdditionCommand command);
    public Number subtraction(OperationSubtractionCommand command);
}
