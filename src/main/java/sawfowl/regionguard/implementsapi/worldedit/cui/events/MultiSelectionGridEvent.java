package sawfowl.regionguard.implementsapi.worldedit.cui.events;

import org.spongepowered.api.entity.living.player.server.ServerPlayer;

import sawfowl.regionguard.api.events.WorldEditCUIEvent.Grid;
import sawfowl.regionguard.implementsapi.worldedit.MultiSelectionType;

public class MultiSelectionGridEvent extends ICUIEvent implements Grid {

	final String[] parameters;
	private final double spacing;

	public MultiSelectionGridEvent(ServerPlayer player, double spacing) {
		super(player);
		this.parameters = new String[] { String.valueOf(spacing),
				MultiSelectionType.GRID_CULL};
		this.spacing = spacing;
	}

	public String[] getParameters() {
		return this.parameters;
	}

	public String getTypeId() {
		return MultiSelectionType.GRID;
	}

	@Override
	public double getSpacing() {
		return spacing;
	}

}
