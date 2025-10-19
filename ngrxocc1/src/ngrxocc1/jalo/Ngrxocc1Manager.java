/*
 * Copyright (c) 2020 SAP SE or an SAP affiliate company. All rights reserved.
 */
package ngrxocc1.jalo;

import de.hybris.platform.jalo.JaloSession;
import de.hybris.platform.jalo.extension.ExtensionManager;

import ngrxocc1.constants.Ngrxocc1Constants;


public class Ngrxocc1Manager extends GeneratedNgrxocc1Manager
{
	public static final Ngrxocc1Manager getInstance()
	{
		final ExtensionManager em = JaloSession.getCurrentSession().getExtensionManager();
		return (Ngrxocc1Manager) em.getExtension(Ngrxocc1Constants.EXTENSIONNAME);
	}

}
