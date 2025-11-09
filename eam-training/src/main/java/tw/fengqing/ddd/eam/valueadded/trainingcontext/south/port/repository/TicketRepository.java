package tw.fengqing.ddd.eam.valueadded.trainingcontext.south.port.repository;

import java.util.Optional;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;
import tw.fengqing.ddd.core.stereotype.Port;
import tw.fengqing.ddd.core.stereotype.PortType;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.ticket.Ticket;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.ticket.TicketId;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.ticket.TicketStatus;

@Mapper
@Repository
@Port(PortType.Repository)
public interface TicketRepository {
    Optional<Ticket> ticketOf(TicketId ticketId, TicketStatus ticketStatus);
    void update(Ticket ticket);
    void add(Ticket ticket);
    void remove(Ticket ticket);
}