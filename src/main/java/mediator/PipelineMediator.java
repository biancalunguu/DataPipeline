package mediator;

import services.BaseService;
import statemachine.PipelineEvent;

public interface PipelineMediator {
    void notify(BaseService sender, PipelineEvent event);
}