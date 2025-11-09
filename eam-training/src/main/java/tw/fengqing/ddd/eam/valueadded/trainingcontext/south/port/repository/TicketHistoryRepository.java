package tw.fengqing.ddd.eam.valueadded.trainingcontext.south.port.repository;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;
import java.util.Optional;

import tw.fengqing.ddd.core.stereotype.Port;
import tw.fengqing.ddd.core.stereotype.PortType;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.ticket.TicketId;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.tickethistory.TicketHistory;

@Mapper
@Repository
@Port(PortType.Repository)
public interface TicketHistoryRepository {
    Optional<TicketHistory> latest(TicketId ticketId);
    void add(TicketHistory ticketHistory);
    void deleteBy(TicketId ticketId);
}