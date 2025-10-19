package ngRxOccPractice.controllers;

import ngRxfacades.Data.ToolData;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

import ngRxfacades.Facades.ToolsFacade;

@RestController
@RequestMapping("/{baseSiteId}/tools") // just the endpoint
public class ToolsController {

    @Resource(name = "toolsFacade")
    private ToolsFacade toolsFacade;

    @GetMapping(value = "/all", produces = {"application/json", "application/xml"})
    public List<ToolData> getAllTools() {
        return toolsFacade.getAllTools();
    }
}
