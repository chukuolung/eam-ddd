package tw.fengqing.ddd.eam.projectcontext.domain.issue;

import tw.fengqing.ddd.eam.projectcontext.south.port.IssueRepository;
import tw.fengqing.ddd.eam.projectcontext.domain.changehistory.ChangeHistory;
import tw.fengqing.ddd.eam.projectcontext.south.port.ChangeHistoryRepository;
import tw.fengqing.ddd.eam.projectcontext.domain.changehistory.Operator;
import tw.fengqing.ddd.eam.projectcontext.domain.exception.IssueException;

import java.util.Optional;

public class IssueService {
    private IssueRepository issueRepo;
    private ChangeHistoryRepository changeHistoryRepo;

    public void assign(IssueId issueId, IssueOwner owner, Operator operator) {
        Optional<Issue> optIssue = issueRepo.issueOf(issueId);
        Issue issue = optIssue.orElseThrow(() -> issueNotFoundError(issueId));

        ChangeHistory changeHistory = issue.assignTo(owner, operator);

        issueRepo.update(issue);
        changeHistoryRepo.add(changeHistory);
    }

    private IssueException issueNotFoundError(IssueId issueId) {
        return new IssueException(String.format("issue with id {%s} was not found", issueId.id()));
    }

    public void setIssueRepository(IssueRepository issueRepo) {
        this.issueRepo = issueRepo;
    }

    public void setChangeHistoryRepository(ChangeHistoryRepository changeHistoryRepo) {
        this.changeHistoryRepo = changeHistoryRepo;
    }
}