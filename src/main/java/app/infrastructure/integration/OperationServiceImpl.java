package app.infrastructure.integration;

import app.application.model.OperationAdditionCommand;
import app.application.model.OperationSubtractionCommand;
import app.application.provider.OperationService;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class OperationServiceImpl implements OperationService {
    @Override
    public Number addition(OperationAdditionCommand command) {
           return command.numberOne().doubleValue() + command.numberTwo().doubleValue();
    }

    @Override
    public Number subtraction(OperationSubtractionCommand command) {
        return command.numberOne().doubleValue() - command.numberTwo().doubleValue();
    }
}
