package tw.fengqing.ddd.eam.valueadded.employeecontext.domain.exception;

import tw.fengqing.ddd.core.exception.DomainException;

public class InvalidIdCardException extends DomainException {
    public InvalidIdCardException(String message) {
        super(message);
    }
}