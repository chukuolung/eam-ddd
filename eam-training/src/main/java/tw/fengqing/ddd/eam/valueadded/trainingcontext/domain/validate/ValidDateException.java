package tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.validate;

import tw.fengqing.ddd.core.exception.DomainException;

public class ValidDateException extends DomainException {
    public ValidDateException(String message) {
        super(message);
    }
}