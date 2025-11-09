package tw.fengqing.ddd.eam.valueadded.trainingcontext.south.port.client;

import tw.fengqing.ddd.core.stereotype.Port;
import tw.fengqing.ddd.core.stereotype.PortType;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.notification.Notification;

@Port(PortType.Client)
public interface NotificationClient {
    void send(Notification notification);
}
