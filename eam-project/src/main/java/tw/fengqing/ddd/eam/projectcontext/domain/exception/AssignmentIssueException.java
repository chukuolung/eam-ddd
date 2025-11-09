package tw.fengqing.ddd.eam.projectcontext.domain.exception;

import tw.fengqing.ddd.core.exception.DomainException;

public class AssignmentIssueException extends DomainException {
    public AssignmentIssueException(String message) {
        super(message);
    }
}