package sawfowl.regionguard.implementsapi.worldedit.cui.events;

import java.util.Optional;
import java.util.UUID;

import org.spongepowered.api.entity.living.player.server.ServerPlayer;

import sawfowl.regionguard.api.data.Region;
import sawfowl.regionguard.api.events.WorldEditCUIEvent.Clear;
import sawfowl.regionguard.implementsapi.worldedit.MultiSelectionType;

public class MultiSelectionClearEvent extends ICUIEvent implements Clear {

	private String[] parameters;
	private Optional<UUID> optRegion;

	public MultiSelectionClearEvent(ServerPlayer player) {
		super(player);
		parameters = new String[] {};
		optRegion = Optional.empty();
	}

	public MultiSelectionClearEvent(ServerPlayer player, Region region) {
		super(player);
		this.parameters = new String[] {region.getUniqueId().toString()};
		optRegion = Optional.ofNullable(region.getUniqueId());
	}

	public MultiSelectionClearEvent(ServerPlayer player, UUID regionUniqueId) {
		super(player);
		this.parameters = new String[] {regionUniqueId.toString()};
		optRegion = Optional.ofNullable(regionUniqueId);
	}

	public String[] getParameters() {
		return this.parameters;
	}

	public String getTypeId() {
		return MultiSelectionType.SELECTION_CLEAR;
	}

	@Override
	public Optional<UUID> getRegionUniqueId() {
		return optRegion;
	}

}
