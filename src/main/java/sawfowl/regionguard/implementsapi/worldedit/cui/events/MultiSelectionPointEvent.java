package sawfowl.regionguard.implementsapi.worldedit.cui.events;

import org.spongepowered.api.entity.living.player.server.ServerPlayer;
import org.spongepowered.math.vector.Vector3i;

import sawfowl.regionguard.api.events.WorldEditCUIEvent.SelectPoint;
import sawfowl.regionguard.implementsapi.worldedit.MultiSelectionType;

public class MultiSelectionPointEvent extends ICUIEvent implements SelectPoint {

	private final String TILDE = "~";
	private final String[] parameters;
	private final boolean isFirst;
	private final Vector3i vector;
	private final long areaSize;

	// Used to force WECUI to follow player EYE
	public MultiSelectionPointEvent(ServerPlayer player, int id) {
		super(player);
		this.parameters = new String[] { 
				String.valueOf(id),
				TILDE,
				TILDE,
				TILDE,
				String.valueOf(0)};
		isFirst = id == 0;
		vector = player.blockPosition();
		areaSize = 0;
	}

	public MultiSelectionPointEvent(ServerPlayer player, int id, Vector3i pos) {
		super(player);
		this.parameters = new String[] {
				String.valueOf(id),
				String.valueOf(pos.x()),
				String.valueOf(pos.y()),
				String.valueOf(pos.z()),
				String.valueOf(0)};
		isFirst = id == 0;
		vector = pos;
		areaSize = 0;
	}

	public MultiSelectionPointEvent(ServerPlayer player, int id, Vector3i pos, long area) {
		super(player);
		this.parameters = new String[] {
				String.valueOf(id),
				String.valueOf(pos.x()),
				String.valueOf(pos.y()),
				String.valueOf(pos.z()),
				String.valueOf(area)};
		isFirst = id == 0;
		vector = pos;
		areaSize = area;
	}

	public String getTypeId() {
		return MultiSelectionType.POINT;
	}

	public String[] getParameters() {
		return parameters;
	}

	@Override
	public Vector3i getPosition() {
		return vector;
	}

	@Override
	public boolean isFirst() {
		return isFirst;
	}

	@Override
	public long getAreaSize() {
		return areaSize;
	}

}
