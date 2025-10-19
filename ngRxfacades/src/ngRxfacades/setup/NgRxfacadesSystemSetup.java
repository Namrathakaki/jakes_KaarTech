/*
 * Copyright (c) 2021 SAP SE or an SAP affiliate company. All rights reserved.
 */
package ngRxfacades.setup;

import static ngRxfacades.constants.NgRxfacadesConstants.PLATFORM_LOGO_CODE;

import de.hybris.platform.core.initialization.SystemSetup;

import java.io.InputStream;

import ngRxfacades.constants.NgRxfacadesConstants;
import ngRxfacades.service.NgRxfacadesService;


@SystemSetup(extension = NgRxfacadesConstants.EXTENSIONNAME)
public class NgRxfacadesSystemSetup
{
	private final NgRxfacadesService ngRxfacadesService;

	public NgRxfacadesSystemSetup(final NgRxfacadesService ngRxfacadesService)
	{
		this.ngRxfacadesService = ngRxfacadesService;
	}

	@SystemSetup(process = SystemSetup.Process.INIT, type = SystemSetup.Type.ESSENTIAL)
	public void createEssentialData()
	{
		ngRxfacadesService.createLogo(PLATFORM_LOGO_CODE);
	}

	private InputStream getImageStream()
	{
		return NgRxfacadesSystemSetup.class.getResourceAsStream("/ngRxfacades/sap-hybris-platform.png");
	}
}
