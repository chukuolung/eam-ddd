package tw.fengqing.ddd.eam.valueadded.employeecontext.domain.exception;

import tw.fengqing.ddd.core.exception.DomainException;

public class InvalidPhoneNumberException extends DomainException {
    public InvalidPhoneNumberException(String message) {
        super(message);
    }
}
