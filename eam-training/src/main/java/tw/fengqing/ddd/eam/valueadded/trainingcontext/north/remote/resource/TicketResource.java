package tw.fengqing.ddd.eam.valueadded.trainingcontext.north.remote.resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tw.fengqing.ddd.core.gateway.north.Resources;
import tw.fengqing.ddd.core.stereotype.Remote;
import tw.fengqing.ddd.core.stereotype.RemoteType;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.north.local.appservice.NominationAppService;
import tw.fengqing.ddd.eam.valueadded.trainingcontext.north.message.NominatingCandidateRequest;

import java.util.logging.Logger;

@RestController
@RequestMapping("/tickets")
@Remote(RemoteType.Resource)
public class TicketResource {
    private Logger logger = Logger.getLogger(TicketResource.class.getName());

    @Autowired
    private NominationAppService nominationAppService;

    @PutMapping
    public ResponseEntity<?> nominate(@RequestBody NominatingCandidateRequest nominatingCandidateRequest) {
        return Resources.with("nominate ticket")
                .onSuccess(HttpStatus.ACCEPTED)
                .onError(HttpStatus.BAD_REQUEST)
                .onFailed(HttpStatus.INTERNAL_SERVER_ERROR)
                .execute(() -> nominationAppService.nominate(nominatingCandidateRequest));
    }
}