package com.serilum.villagespawnpoint;


import com.serilum.collective.services.Services;
import com.serilum.villagespawnpoint.config.ConfigHandler;
import com.serilum.villagespawnpoint.util.SpawnInVillageRow;

public class ModCommon {

	public static void init() {
		ConfigHandler.initConfig();
		load();
	}

	private static void load() {
		if (Services.MODLOADER.isClientSide()) {
			SpawnInVillageRow.register();
		}
	}
}