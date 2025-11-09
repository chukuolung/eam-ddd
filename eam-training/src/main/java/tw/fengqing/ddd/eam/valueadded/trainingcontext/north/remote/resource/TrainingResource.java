package tw.fengqing.ddd.eam.valueadded.trainingcontext.north.remote.resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tw.fengqing.ddd.core.gateway.north.Resources;
import tw.fengqing.ddd.core.stereotype.Remote;
import tw.fengqing.ddd.core.stereotype.RemoteType;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.north.local.appservice.TrainingAppService;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.north.message.TrainingResponse;

import java.util.logging.Logger;

@RestController
@RequestMapping("/trainings")
@Remote(RemoteType.Resource)
public class TrainingResource {
    private Logger logger = Logger.getLogger(TrainingResource.class.getName());

    @Autowired
    private TrainingAppService trainingAppService;

    @GetMapping(value = "/{id}")
    public ResponseEntity<TrainingResponse> findBy(@PathVariable("id") String id) {
        return Resources.with("find training by id")
                .onSuccess(HttpStatus.OK)
                .onError(HttpStatus.BAD_REQUEST)
                .onFailed(HttpStatus.NOT_FOUND)
                .execute(() -> trainingAppService.trainingOf(id));
    }
}