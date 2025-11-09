package tw.fengqing.ddd.eam.projectcontext.south.port;

import tw.fengqing.ddd.core.stereotype.Port;
import tw.fengqing.ddd.core.stereotype.PortType;
import tw.fengqing.ddd.eam.projectcontext.domain.issue.Issue;
import tw.fengqing.ddd.eam.projectcontext.domain.issue.IssueId;

import java.util.Optional;

@Port(PortType.Repository)
public interface IssueRepository {
    Optional<Issue> issueOf(IssueId issueId);
    void update(Issue issue);
}