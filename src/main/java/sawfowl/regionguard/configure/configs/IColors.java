package sawfowl.regionguard.configure.configs;

import org.spongepowered.configurate.objectmapping.ConfigSerializable;
import org.spongepowered.configurate.objectmapping.meta.Setting;

import sawfowl.regionguard.api.data.config.CuiConfig.Colors;
import sawfowl.regionguard.implementsapi.worldedit.MultiSelectionColors;

@ConfigSerializable
public class IColors implements Colors {

	@Setting("FirstPosition")
	private String first = MultiSelectionColors.BLUE;
	@Setting("SecondPosition")
	private String second = MultiSelectionColors.ORANGE;
	@Setting("Grid")
	private String grid = MultiSelectionColors.RED;
	@Setting("Edge")
	private String edge = MultiSelectionColors.RED;
	public IColors(){}
	public IColors(String grid) {
		this.grid = grid;
	}

	@Override
	public String getFirstPosition() {
		return first;
	}

	@Override
	public String getSecondPosition() {
		return second;
	}

	@Override
	public String getGrid() {
		return grid;
	}

	@Override
	public String getEdge() {
		return edge;
	}

}
