package sawfowl.regionguard.api.events;

import java.util.Optional;
import java.util.UUID;

import org.spongepowered.api.entity.living.player.server.ServerPlayer;
import org.spongepowered.api.event.Event;
import org.spongepowered.math.vector.Vector3i;

import sawfowl.regionguard.api.data.Cuboid;
import sawfowl.regionguard.api.data.Region;
/**
 * This event is asynchronous. It is called on the server only if the player does not have a mod for region visualization or has disabled visualization.
 * 
 * @author SawFowl
 */
public interface WorldEditCUIEvent extends Event {

	String getTypeId();

	String[] getParameters();

	ServerPlayer getPlayer();

	/**
	 * The event of cleaning all selections.
	 */
	interface Clear extends WorldEditCUIEvent {

		/**
		 * It may contain the UUID of the region for which an attempt is being made to cancel the display of the area.<br>
		 * If it is empty, an attempt is made to cancel the display of the dynamic selection area.
		 */
		Optional<UUID> getRegionUniqueId();

	}

	/**
	 * The event of position selection.
	 */
	interface SelectPoint extends WorldEditCUIEvent {

		/**
		 * This could be the first or second highlighted position, as well as the player’s current position.
		 */
		Vector3i getPosition();

		/**
		 * Check whether the position is the first one.
		 */
		boolean isFirst();

		/**
		 * The size of the selected area.
		 */
		long getAreaSize();

	}

	/**
	 * Region selection event. However, it is also suitable for dynamic area selection. The easiest way to use it is this one.
	 */
	interface SelectCuboid extends WorldEditCUIEvent {

		/**
		 * The highlighted area.
		 */
		Cuboid getCuboid();

		/**
		 * The currently selected region, if any region has been selected.
		 */
		Optional<Region> getRegion();

		/**
		 * Check whether the currently selected region is temporary.
		 */
		boolean isTempRegion();

		/**
		 * Check whether the current selected area is dynamic.
		 */
		boolean isDrag();

	}

	/**
	 * An event that indicates how many blocks should be between the lines in the area selection grid.<br>
	 * These data are taken from the configuration, which is also accessible via the API.
	 */
	interface Grid extends WorldEditCUIEvent {

		double getSpacing();

	}

	/**
	 * The event informs which colors the selection should be colored in. The colors are provided in HEX format.<br>
	 * These data are taken from the configuration, which is also accessible via the API.
	 */
	interface Colors extends WorldEditCUIEvent {

		default String getEdge() {
			return getParameters()[0];
		}

		default String getGrid() {
			return getParameters()[1];
		}

		default String getFirstPosition() {
			return getParameters()[2];
		}

		default String getSecondPosition() {
			return getParameters()[3];
		}

	}

}
