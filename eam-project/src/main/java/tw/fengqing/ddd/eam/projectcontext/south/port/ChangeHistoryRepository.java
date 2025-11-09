package tw.fengqing.ddd.eam.projectcontext.south.port;

import tw.fengqing.ddd.core.stereotype.Port;
import tw.fengqing.ddd.core.stereotype.PortType;
import tw.fengqing.ddd.eam.projectcontext.domain.changehistory.ChangeHistory;

@Port(PortType.Repository)
public interface ChangeHistoryRepository {
    void add(ChangeHistory changeHistory);
}