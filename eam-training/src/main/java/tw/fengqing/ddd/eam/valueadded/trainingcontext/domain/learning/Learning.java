package tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.learning;

import tw.fengqing.ddd.core.stereotype.Aggregate;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.course.CourseId;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.domain.training.TrainingId;

@Aggregate
public class Learning {
    private String learningId;
    private CourseId courseId;
    private TrainingId trainingId;
    private String traineeId;

    public Learning(String learningId, CourseId courseId, TrainingId trainingId, String traineeId) {
        this.learningId = learningId;
        this.courseId = courseId;
        this.traineeId = traineeId;
        this.traineeId = traineeId;
    }
}