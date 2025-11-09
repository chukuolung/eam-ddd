package tw.fengqing.ddd.eam.valueadded.trainingcontext.north.local.appservice;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import tw.fengqing.ddd.core.exception.ApplicationException;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.south.port.repository.TicketRepository;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.north.message.NominatingCandidateRequest;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.course.CourseId;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.tickethistory.StateTransit;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.tickethistory.TicketHistory;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.south.port.repository.TicketHistoryRepository;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.training.Training;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.training.TrainingId;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.south.port.repository.TrainingRepository;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.validate.ValidDate;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.south.port.repository.ValidDateRepository;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.validate.ValidDateType;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.ticket.Ticket;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.ticket.TicketId;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.ticket.TicketStatus;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.ticket.TrainingRole;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringJUnitConfig(locations = "/spring-mybatis.xml")
public class NominationAppServiceIT {
    @Autowired
    private TrainingRepository trainingRepository;
    @Autowired
    private TicketRepository ticketRepository;
    @Autowired
    private ValidDateRepository validDateRepository;
    @Autowired
    private TicketHistoryRepository ticketHistoryRepository;

    @Autowired
    private NominationAppService nominationAppService;

    private final TrainingId trainingId = TrainingId.from("trc10a32-7585-4fc9-aa94-7329d9ab2a81");
    private final CourseId courseId = CourseId.from("co31e26a-9b16-48a8-8068-3f601f566295");
    private final TicketId ticketId = TicketId.from("ti1cdc3c-667c-4bb0-8088-201d8dff3c82");
    private Training training;
    private Ticket ticket;
    private ValidDate validDate;
    private final String candidateId = "201905051000";

    @BeforeEach
    public void setup() {
        training = createTraining();
        ticket = createTicket();
        validDate = createValidDate();

        // clean dirty data;
        trainingRepository.remove(training);
        ticketRepository.remove(ticket);
        validDateRepository.remove(validDate);
        ticketHistoryRepository.deleteBy(ticketId);

        // prepare new data;
        trainingRepository.add(this.training);
        ticketRepository.add(ticket);
        validDateRepository.add(validDate);
    }

    @Test
    public void should_nominate_candidate_to_nominee() {
        // given
        NominatingCandidateRequest nominatingCandidateRequest = createNominationRequest();

        // when
        nominationAppService.nominate(nominatingCandidateRequest);

        // then
        Optional<Ticket> optionalAvailableTicket = ticketRepository.ticketOf(ticketId, TicketStatus.Available);
        assertThat(optionalAvailableTicket.isPresent()).isFalse();

        Optional<Ticket> optionalConfirmedTicket = ticketRepository.ticketOf(ticketId, TicketStatus.WaitForConfirm);
        assertThat(optionalConfirmedTicket.isPresent()).isTrue();
        Ticket ticket = optionalConfirmedTicket.get();
        assertThat(ticket.id()).isEqualTo(ticketId);
        assertThat(ticket.trainingId()).isEqualTo(trainingId);
        assertThat(ticket.status()).isEqualTo(TicketStatus.WaitForConfirm);
        assertThat(ticket.nomineeId()).isEqualTo(candidateId);

        Optional<TicketHistory> optionalTicketHistory = ticketHistoryRepository.latest(ticketId);
        assertThat(optionalTicketHistory.isPresent()).isTrue();
        TicketHistory ticketHistory = optionalTicketHistory.get();
        Assertions.assertThat(ticketHistory.ticketId()).isEqualTo(ticketId);
        assertThat(ticketHistory.getStateTransit()).isEqualTo(StateTransit.from(TicketStatus.Available).to(TicketStatus.WaitForConfirm));
    }

    @Test
    public void should_rollback_if_DomainException_had_been_thrown() {
        // given
        NominatingCandidateRequest nominatingCandidateRequest = createNominationRequest();

        // removing valid date in order to throw DomainException
        validDateRepository.remove(validDate);

        // when
        try {
            nominationAppService.nominate(nominatingCandidateRequest);
        } catch (ApplicationException e) {
            // then
            Optional<Ticket> optionalAvailableTicket = ticketRepository.ticketOf(ticketId, TicketStatus.Available);
            assertThat(optionalAvailableTicket.isPresent()).isTrue();
            Ticket ticket = optionalAvailableTicket.get();
            assertThat(ticket.id()).isEqualTo(ticketId);
            assertThat(ticket.trainingId()).isEqualTo(trainingId);
            assertThat(ticket.status()).isEqualTo(TicketStatus.Available);
            assertThat(ticket.nomineeId()).isEqualTo(null);
        }
    }

    private Training createTraining() {
        LocalDateTime beginTime = LocalDateTime.of(2020, 9, 2, 9, 0, 0);
        LocalDateTime endTime = LocalDateTime.of(2020, 9, 3, 17, 0, 0);
        return new Training(trainingId, "DDD", "DDD by FengQing", beginTime, endTime, "Taipei Room", courseId);
    }

    private Ticket createTicket() {
        return new Ticket(ticketId, trainingId);
    }

    private ValidDate createValidDate() {
        LocalDateTime deadline = LocalDateTime.of(2020, 7, 10, 0, 0, 0);
        return new ValidDate(trainingId, deadline, ValidDateType.PODeadline);
    }

    private NominatingCandidateRequest createNominationRequest() {
        String ticketId = this.ticketId.value();
        String trainingId = this.trainingId.value();
        String candidateName = "ray chu";
        String candidateEmail = "raychu@eam.com";
        String nominatorId = "201001010111";
        String nominatorName = "reann lee";
        String nominatorEmail = "reann.leea@eam.com";
        TrainingRole nominatorRole = TrainingRole.Coordinator;

        return new NominatingCandidateRequest(
                ticketId,
                trainingId,
                candidateId,
                candidateName,
                candidateEmail,
                nominatorId,
                nominatorName,
                nominatorEmail,
                nominatorRole);
    }
}