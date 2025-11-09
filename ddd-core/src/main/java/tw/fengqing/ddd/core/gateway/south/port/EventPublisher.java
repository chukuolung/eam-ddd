package tw.fengqing.ddd.core.gateway.south.port;

import tw.fengqing.ddd.core.event.Event;

public interface EventPublisher<T extends Event> {
    void publish(T event);
}