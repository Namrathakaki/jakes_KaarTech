/*
 * Copyright (c) 2021 SAP SE or an SAP affiliate company. All rights reserved.
 */
package ngRxcore.setup;

import static ngRxcore.constants.NgRxcoreConstants.PLATFORM_LOGO_CODE;

import de.hybris.platform.core.initialization.SystemSetup;

import java.io.InputStream;

import ngRxcore.constants.NgRxcoreConstants;
import ngRxcore.service.NgRxcoreService;


@SystemSetup(extension = NgRxcoreConstants.EXTENSIONNAME)
public class NgRxcoreSystemSetup
{
	private final NgRxcoreService ngRxcoreService;

	public NgRxcoreSystemSetup(final NgRxcoreService ngRxcoreService)
	{
		this.ngRxcoreService = ngRxcoreService;
	}

	@SystemSetup(process = SystemSetup.Process.INIT, type = SystemSetup.Type.ESSENTIAL)
	public void createEssentialData()
	{
		ngRxcoreService.createLogo(PLATFORM_LOGO_CODE);
	}

	private InputStream getImageStream()
	{
		return NgRxcoreSystemSetup.class.getResourceAsStream("/ngRxcore/sap-hybris-platform.png");
	}
}
