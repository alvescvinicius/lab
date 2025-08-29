package template;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import template.controller.OperationController;

@Component
public class RunAfterStartup {

	private final OperationController operationController;

	@Autowired
	public RunAfterStartup(OperationController operationController) {
		this.operationController = operationController;
	}

	@EventListener(ApplicationReadyEvent.class)
	public void runAfterStartup() throws Exception {

		try {
			this.operationController.startOperation();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
