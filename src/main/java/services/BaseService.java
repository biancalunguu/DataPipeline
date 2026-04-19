package services;

import mediator.PipelineMediator;
import model.JobContext;

public abstract class BaseService {
    protected PipelineMediator mediator;

    public BaseService(PipelineMediator mediator) {
        this.mediator = mediator;
    }

    public abstract void process(JobContext context);
}
