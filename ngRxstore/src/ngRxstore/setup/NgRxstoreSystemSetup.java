/*
 * Copyright (c) 2021 SAP SE or an SAP affiliate company. All rights reserved.
 */
package ngRxstore.setup;

import static ngRxstore.constants.NgRxstoreConstants.PLATFORM_LOGO_CODE;

import de.hybris.platform.core.initialization.SystemSetup;

import java.io.InputStream;

import ngRxstore.constants.NgRxstoreConstants;
import ngRxstore.service.NgRxstoreService;


@SystemSetup(extension = NgRxstoreConstants.EXTENSIONNAME)
public class NgRxstoreSystemSetup
{
	private final NgRxstoreService ngRxstoreService;

	public NgRxstoreSystemSetup(final NgRxstoreService ngRxstoreService)
	{
		this.ngRxstoreService = ngRxstoreService;
	}

	@SystemSetup(process = SystemSetup.Process.INIT, type = SystemSetup.Type.ESSENTIAL)
	public void createEssentialData()
	{
		ngRxstoreService.createLogo(PLATFORM_LOGO_CODE);
	}

	private InputStream getImageStream()
	{
		return NgRxstoreSystemSetup.class.getResourceAsStream("/ngRxstore/sap-hybris-platform.png");
	}
}
