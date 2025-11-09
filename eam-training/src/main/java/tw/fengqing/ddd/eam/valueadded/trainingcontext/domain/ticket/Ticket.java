package tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.ticket;

import tw.fengqing.ddd.core.stereotype.Aggregate;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.candidate.Candidate;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.exception.TicketException;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.tickethistory.OperationType;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.tickethistory.StateTransit;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.tickethistory.TicketHistory;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.training.TrainingId;

import java.time.LocalDateTime;

@Aggregate
public class Ticket {
    private TicketId id;
    private TrainingId trainingId;
    private TicketStatus ticketStatus;
    private String nomineeId;

    public Ticket(TicketId id, TrainingId trainingId) {
        this(id, trainingId, TicketStatus.Available, null);
    }

    public Ticket(TicketId id, TrainingId trainingId, TicketStatus ticketStatus) {
        this(id, trainingId, ticketStatus, null);
    }

    public Ticket(TicketId id, TrainingId trainingId, TicketStatus ticketStatus, String nomineeId) {
        this.id = id;
        this.trainingId = trainingId;
        this.ticketStatus = ticketStatus;
        this.nomineeId = nomineeId;
    }

    public TicketHistory nominate(Candidate candidate, Nominator nominator) {
        validateTicketStatus();
        doNomination(candidate);
        return generateHistory(candidate, nominator);
    }

    private void validateTicketStatus() {
        if (!ticketStatus.isAvailable()) {
            throw new TicketException("ticket is not available, cannot be nominated.");
        }
    }

    private void doNomination(Candidate candidate) {
        this.ticketStatus = TicketStatus.WaitForConfirm;
        this.nomineeId = candidate.employeeId();
    }

    private TicketHistory generateHistory(Candidate candidate, Nominator nominator) {
        return new TicketHistory(id,
                candidate.toOwner(),
                transitState(),
                OperationType.Nomination,
                nominator.toOperator(),
                LocalDateTime.now());
    }

    private StateTransit transitState() {
        return StateTransit.from(TicketStatus.Available).to(this.ticketStatus);
    }

    public TicketStatus status() {
        return ticketStatus;
    }

    public String nomineeId() {
        return nomineeId;
    }

    public TicketId id() {
        return this.id;
    }

    public String url() {
        return String.format("http://www.eam.com/eam/tickets/%s", this.id().value());
    }

    public TrainingId trainingId() {
        return trainingId;
    }
}