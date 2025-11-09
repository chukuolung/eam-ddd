package tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.exception;

import tw.fengqing.ddd.core.exception.DomainException;

public class TicketException extends DomainException {
    public TicketException(String message) {
        super(message);
    }
}