package ngRxcore.Dao;

import de.hybris.platform.servicelayer.search.FlexibleSearchQuery;
import de.hybris.platform.servicelayer.search.FlexibleSearchService;
import ngRxOccPractice.model.ToolsItem2Model;

import javax.annotation.Resource;
import java.util.List;

public class DefaultToolsDao implements ToolsDao {
    private FlexibleSearchService flexibleSearchService;

    @Override
    public List<ToolsItem2Model> findAllTools() {
        final String query = "SELECT {PK} FROM {ToolsItem2}";
        return flexibleSearchService.<ToolsItem2Model>search(new FlexibleSearchQuery(query)).getResult();
    }

    public void setFlexibleSearchService(final FlexibleSearchService flexibleSearchService) {
        this.flexibleSearchService = flexibleSearchService;
    }
}