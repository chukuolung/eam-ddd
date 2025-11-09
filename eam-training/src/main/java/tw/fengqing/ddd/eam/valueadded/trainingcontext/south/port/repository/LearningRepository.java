package tw.fengqing.ddd.eam.valueadded.trainingcontext.south.port.repository;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;
import tw.fengqing.ddd.core.stereotype.Port;
import tw.fengqing.ddd.core.stereotype.PortType;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.course.CourseId;

@Mapper
@Repository
@Port(PortType.Repository)
public interface LearningRepository {
    boolean exists(String traineeId, CourseId courseId);
}