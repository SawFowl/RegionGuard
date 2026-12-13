package sawfowl.regionguard.implementsapi.worldedit.cui.events;

import org.spongepowered.api.entity.living.player.server.ServerPlayer;

import sawfowl.regionguard.api.events.WorldEditCUIEvent.Colors;
import sawfowl.regionguard.implementsapi.worldedit.MultiSelectionColors;
import sawfowl.regionguard.implementsapi.worldedit.MultiSelectionType;

public class MultiSelectionColorEvent extends ICUIEvent implements Colors {

	private final String[] parameters;

	public MultiSelectionColorEvent(ServerPlayer player, String[] colors) {
		super(player);
		if(colors.length == 4) {
			this.parameters = colors;
		} else this.parameters = new String[]{MultiSelectionColors.RED, MultiSelectionColors.RED, MultiSelectionColors.RED, MultiSelectionColors.RED};
	}

	public String getTypeId() {
		return MultiSelectionType.COLOR;
	}

	public String[] getParameters() {
		return this.parameters;
	}

}
