package tw.fengqing.ddd.eam.valueadded.employeecontext.domain.exception;

import tw.fengqing.ddd.core.exception.DomainException;

public class InvalidEmployeeIdException extends DomainException {
    public InvalidEmployeeIdException(String message) {
        super(message);
    }
}
