package ngRxcore.service.impl;

import ngRxOccPractice.model.ToolsItem2Model;
import ngRxcore.Dao.ToolsDao;
import ngRxcore.service.ToolsService;

import java.util.List;

public class DefaultToolsService implements ToolsService {
    private ToolsDao toolsDao;

    @Override
    public List<ToolsItem2Model> getAllTools() {
        return toolsDao.findAllTools();
    }


    public void setToolsDao(final ToolsDao toolsDao) {
        this.toolsDao = toolsDao;
    }
}
