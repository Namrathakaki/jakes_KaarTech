/*
 * Copyright (c) 2020 SAP SE or an SAP affiliate company. All rights reserved.
 */
package ngrxocc1.facades;

import de.hybris.platform.core.servicelayer.data.SearchPageData;

import java.util.List;

import ngrxocc1.data.UserData;
import ngrxocc1.dto.SampleWsDTO;
import ngrxocc1.dto.TestMapWsDTO;


public interface SampleFacades
{
	SampleWsDTO getSampleWsDTO(final String value);

	UserData getUser(String id);

	List<UserData> getUsers();

	SearchPageData<UserData> getUsers(SearchPageData<?> params);

	void updateUser(String id, UserData user);

	TestMapWsDTO getMap();
}
