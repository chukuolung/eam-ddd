package tw.fengqing.ddd.eam.projectcontext.domain.exception;

import tw.fengqing.ddd.core.exception.DomainException;

public class IssueException extends DomainException {
    public IssueException(String message) {
        super(message);
    }
}