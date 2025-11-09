package tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.learning;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tw.fengqing.ddd.core.stereotype.DomainService;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.south.port.repository.LearningRepository;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.training.Training;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.training.TrainingException;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.training.TrainingId;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.south.port.repository.TrainingRepository;

import java.util.Optional;

@Service
@DomainService
public class LearningService {
    @Autowired
    private TrainingRepository trainingRepo;
    @Autowired
    private LearningRepository learningRepo;

    public void setTrainingRepository(TrainingRepository trainingRepo) {
        this.trainingRepo = trainingRepo;
    }

    public void setLearningRepository(LearningRepository learningRepo) {
        this.learningRepo = learningRepo;
    }

    public boolean beLearned(String traineeId, TrainingId trainingId) {
        Optional<Training> optionalTraining = trainingRepo.trainingOf(trainingId);
        if (!optionalTraining.isPresent())
            throw new TrainingException(String.format("training by id {%s} can not be found.", trainingId));

        Training training = optionalTraining.get();
        return learningRepo.exists(traineeId, training.courseId());
    }
}