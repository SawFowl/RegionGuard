package sawfowl.regionguard.implementsapi.worldedit.cui.events;

import java.util.Optional;

import org.spongepowered.api.entity.living.player.server.ServerPlayer;

import sawfowl.regionguard.api.data.Region;
import sawfowl.regionguard.api.data.Cuboid;
import sawfowl.regionguard.api.events.WorldEditCUIEvent.SelectCuboid;
import sawfowl.regionguard.implementsapi.worldedit.MultiSelectionType;

public class MultiSelectionCuboidEvent extends ICUIEvent implements SelectCuboid {

	private final String[] parameters;
	private final Cuboid cuboid;
	private final Optional<Region> optRegion;
	private final boolean isTemp;
	private final boolean isDrag;

	public MultiSelectionCuboidEvent(ServerPlayer player, Region region, boolean temp) {
		super(player);
		this.parameters = new String[] {
			region.getUniqueId().toString()
		};
		this.cuboid = region.getCuboid();
		optRegion = Optional.ofNullable(region);
		isTemp = temp;
		isDrag = false;
	}

	public MultiSelectionCuboidEvent(ServerPlayer player, Cuboid cuboid) {
		super(player);
		this.parameters = new String[] {
			player.uniqueId().toString()
		};
		this.cuboid = cuboid;
		optRegion = Optional.empty();
		isTemp = false;
		isDrag = true;
	}

	public String getTypeId() {
		return MultiSelectionType.SELECTION_CUBOID;
	}

	public String[] getParameters() {
		return this.parameters;
	}

	@Override
	public Cuboid getCuboid() {
		return cuboid;
	}

	@Override
	public Optional<Region> getRegion() {
		return optRegion;
	}

	@Override
	public boolean isTempRegion() {
		return isTemp;
	}

	@Override
	public boolean isDrag() {
		return isDrag;
	}

}
