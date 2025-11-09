package tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.training;

import tw.fengqing.ddd.core.exception.DomainException;

public class TrainingException extends DomainException {

    public TrainingException(String message) {
        super(message);
    }
}