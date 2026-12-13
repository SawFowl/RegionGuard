package sawfowl.regionguard.configure.configs;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.spongepowered.configurate.objectmapping.ConfigSerializable;
import org.spongepowered.configurate.objectmapping.meta.Setting;

import sawfowl.regionguard.api.data.config.CuiConfig;
import sawfowl.regionguard.api.data.config.CuiSelections;
import sawfowl.regionguard.implementsapi.worldedit.MultiSelectionColors;

@ConfigSerializable
public class ICuiConfig implements CuiConfig {

	public ICuiConfig(){}

	@Setting("Colors")
	private Map<String, IColors> colors = defaultCuiColors(new HashMap<>());

	@Setting("Spaces")
	private Map<String, Integer> spaces = defaultCuiSpaces(new HashMap<>());

	@Override
	public Map<String, Colors> getColors() {
		return Collections.unmodifiableMap(colors);
	}

	@Override
	public Map<String, Integer> getSpaces() {
		return Collections.unmodifiableMap(spaces);
	}

	private Map<String, IColors> defaultCuiColors(Map<String, IColors> cuiColors) {
		
		cuiColors.put(CuiSelections.DEFAULT, new IColors());
		cuiColors.put(CuiSelections.CLAIM, new IColors(MultiSelectionColors.YELLOW));
		cuiColors.put(CuiSelections.ARENA, new IColors(MultiSelectionColors.GREEN));
		cuiColors.put(CuiSelections.ADMIN, new IColors(MultiSelectionColors.RED));
		cuiColors.put(CuiSelections.SUBDIVISION, new IColors(MultiSelectionColors.GRAY));
		cuiColors.put(CuiSelections.TEMP, new IColors(MultiSelectionColors.PURPLE));
		cuiColors.put(CuiSelections.DRAG, new IColors( MultiSelectionColors.BURLYWOOD));
		
		return cuiColors;
	}

	private Map<String, Integer> defaultCuiSpaces(Map<String, Integer> cuiSpaces) {
		cuiSpaces.put(CuiSelections.DEFAULT, 5);
		cuiSpaces.put(CuiSelections.CLAIM, 3);
		cuiSpaces.put(CuiSelections.ARENA, 3);
		cuiSpaces.put(CuiSelections.ADMIN, 3);
		cuiSpaces.put(CuiSelections.SUBDIVISION, 3);
		cuiSpaces.put(CuiSelections.TEMP, 3);
		cuiSpaces.put(CuiSelections.DRAG, 3);
		return cuiSpaces;
	}

}
