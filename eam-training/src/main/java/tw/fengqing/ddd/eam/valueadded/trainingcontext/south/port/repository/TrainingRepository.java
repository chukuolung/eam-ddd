package tw.fengqing.ddd.eam.valueadded.trainingcontext.south.port.repository;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;
import tw.fengqing.ddd.core.stereotype.Port;
import tw.fengqing.ddd.core.stereotype.PortType;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.training.Training;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.training.TrainingId;

import java.util.Optional;

@Mapper
@Repository
@Port(PortType.Repository)
public interface TrainingRepository {
    Optional<Training> trainingOf(TrainingId trainingId);
    void add(Training training);
    void remove(Training training);
}