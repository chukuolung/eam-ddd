package tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.ticket;

public enum TicketStatus {
    Available, WaitForConfirm, Confirm;

    public boolean isAvailable() {
        return this == Available;
    }

    public boolean isWaitForConfirm() {
        return this == WaitForConfirm;
    }
}