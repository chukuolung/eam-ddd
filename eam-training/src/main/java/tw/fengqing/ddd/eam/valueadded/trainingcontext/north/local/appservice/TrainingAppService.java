package tw.fengqing.ddd.eam.valueadded.trainingcontext.north.local.appservice;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tw.fengqing.ddd.core.exception.ApplicationDomainException;
import tw.fengqing.ddd.core.exception.ApplicationInfrastructureException;
import tw.fengqing.ddd.core.exception.ApplicationValidationException;
import tw.fengqing.ddd.core.exception.DomainException;
import tw.fengqing.ddd.core.stereotype.Local;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.north.message.TrainingResponse;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.training.Training;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.training.TrainingId;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.training.TrainingService;

@Service
@Local
public class TrainingAppService {
    @Autowired
    private TrainingService trainingService;

    public TrainingResponse trainingOf(String trainingId) {
        if (StringUtils.isEmpty(trainingId)) {
            throw new ApplicationValidationException("TrainingId can not be null or empty");
        }
        try {
            Training training = trainingService.trainingOf(TrainingId.from(trainingId));
            // todo: fetch the course detail by training.courseId() by CourseService;
            return TrainingResponse.from(training);
        } catch (DomainException ex) {
            throw new ApplicationDomainException(ex.getMessage(), ex);
        } catch (Exception ex) {
            throw new ApplicationInfrastructureException(ex.getMessage(), ex);
        }
    }
}