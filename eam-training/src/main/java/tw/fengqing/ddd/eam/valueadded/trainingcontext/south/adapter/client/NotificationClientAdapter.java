package tw.fengqing.ddd.eam.valueadded.trainingcontext.south.adapter.client;

import org.springframework.stereotype.Component;
import tw.fengqing.ddd.core.stereotype.Adapter;
import tw.fengqing.ddd.core.stereotype.PortType;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.south.port.client.NotificationClient;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.notification.Notification;

@Adapter(PortType.Client)
@Component
public class NotificationClientAdapter implements NotificationClient {
    @Override
    public void send(Notification notification) {
        System.out.println("send the notification");
    }
}