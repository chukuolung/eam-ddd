package tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.notification;

import tw.fengqing.ddd.core.exception.DomainException;

public class MailTemplateException extends DomainException {
    public MailTemplateException(String message) {
        super(message);
    }
}