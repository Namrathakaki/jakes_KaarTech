package ngRxfacades.Facades.impl;


import de.hybris.platform.webservicescommons.mapping.DataMapper;
import ngRxOccPractice.model.ToolsItem2Model;
import ngRxcore.service.ToolsService;
import ngRxfacades.Data.ToolData;
import ngRxfacades.Facades.ToolsFacade;
import java.util.List;
import java.util.stream.Collectors;

public class DefaultToolsFacade implements ToolsFacade {
    private ToolsService toolsService;
    private DataMapper dataMapper;

    public DefaultToolsFacade() {}


    public void setToolsService(ToolsService toolsService) {
        this.toolsService = toolsService;
    }

    public void setDataMapper(DataMapper dataMapper) {
        this.dataMapper = dataMapper;
    }

    @Override
    public List<ToolData> getAllTools() {
        List<ToolsItem2Model> tools = toolsService.getAllTools();
        return tools.stream()
                .map(tool -> dataMapper.map(tool, ToolData.class))
                .collect(Collectors.toList());
    }
}
