package template.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import template.dao.OperationDao;
import template.model.Operation;

@Service
public class OperationService {

	@Autowired
	private OperationDao operationDao;

	public Operation getOperation() {
		return this.operationDao.getLastOrNewOperation();
	}
}
