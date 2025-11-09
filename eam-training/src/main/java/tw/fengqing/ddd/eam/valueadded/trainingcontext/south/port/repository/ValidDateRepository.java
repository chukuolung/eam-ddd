package tw.fengqing.ddd.eam.valueadded.trainingcontext.south.port.repository;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;
import tw.fengqing.ddd.core.stereotype.Port;
import tw.fengqing.ddd.core.stereotype.PortType;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.training.TrainingId;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.validate.ValidDate;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.validate.ValidDateType;

import java.util.Optional;

@Mapper
@Repository
@Port(PortType.Repository)
public interface ValidDateRepository {
    Optional<ValidDate> validDateOf(TrainingId trainingId, ValidDateType validDateType);
    void add(ValidDate validDate);
    void remove(ValidDate validDate);
}
