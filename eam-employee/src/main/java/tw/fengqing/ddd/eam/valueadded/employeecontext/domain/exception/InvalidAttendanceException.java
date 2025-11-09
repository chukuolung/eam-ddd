package tw.fengqing.ddd.eam.valueadded.employeecontext.domain.exception;

import tw.fengqing.ddd.core.exception.DomainException;

public class InvalidAttendanceException extends DomainException {
    public InvalidAttendanceException(String message) {
        super(message);
    }
}