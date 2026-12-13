package sawfowl.regionguard.implementsapi.worldedit.cui.events;

import java.util.UUID;

import org.spongepowered.api.entity.living.player.server.ServerPlayer;

import sawfowl.regionguard.api.data.Region;
import sawfowl.regionguard.api.events.WorldEditCUIEvent.Clear;
import sawfowl.regionguard.implementsapi.worldedit.MultiSelectionType;

public class MultiSelectionClearEvent extends ICUIEvent implements Clear {

	private String[] parameters;

	public MultiSelectionClearEvent(ServerPlayer player) {
		super(player);
		parameters = new String[] {};
	}

	public MultiSelectionClearEvent(ServerPlayer player, Region region) {
		super(player);
		this.parameters = new String[] {region.getUniqueId().toString()};
	}

	public MultiSelectionClearEvent(ServerPlayer player, UUID regionUniqueId) {
		super(player);
		this.parameters = new String[] {regionUniqueId.toString()};
	}

	public String[] getParameters() {
		return this.parameters;
	}

	public String getTypeId() {
		return MultiSelectionType.SELECTION_CLEAR;
	}

}
