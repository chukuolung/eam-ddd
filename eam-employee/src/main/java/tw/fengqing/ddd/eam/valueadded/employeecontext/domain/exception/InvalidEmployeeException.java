package tw.fengqing.ddd.eam.valueadded.employeecontext.domain.exception;

import tw.fengqing.ddd.core.exception.DomainException;

public class InvalidEmployeeException extends DomainException {
    public InvalidEmployeeException(String message) {
        super(message);
    }
}