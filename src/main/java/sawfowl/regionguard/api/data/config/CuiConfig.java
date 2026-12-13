package sawfowl.regionguard.api.data.config;

import java.util.Map;

/**
 * Configuration for visualizing regions.<br>
 * Configuration changes via this interface are blocked.
 */
public interface CuiConfig {

	/**
	 * Color design settings.
	 */
	Map<String, Colors> getColors();

	/**
	 * Settings for the gaps in the blocks between the internal lines in the area selection.<br>
	 */
	Map<String, Integer> getSpaces();

	default Colors getClaimColors() {
		return getColors(CuiSelections.CLAIM);
	}

	default Colors getArenaColors() {
		return getColors(CuiSelections.ARENA);
	}

	default Colors getAdminColors() {
		return getColors(CuiSelections.ADMIN);
	}

	default Colors getSubdivisionColors() {
		return getColors(CuiSelections.SUBDIVISION);
	}

	default Colors getTempColors() {
		return getColors(CuiSelections.TEMP);
	}

	default Colors getDragColors() {
		return getColors(CuiSelections.DRAG);
	}

	default int getClaimSpace() {
		return getSpace(CuiSelections.CLAIM);
	}

	default int getArenaSpace() {
		return getSpace(CuiSelections.ARENA);
	}

	default int getAdminSpace() {
		return getSpace(CuiSelections.ADMIN);
	}

	default int getSubdivisionSpace() {
		return getSpace(CuiSelections.SUBDIVISION);
	}

	default int getTempSpace() {
		return getSpace(CuiSelections.TEMP);
	}

	default int getDragSpace() {
		return getSpace(CuiSelections.DRAG);
	}

	default Colors getColors(String regionType) {
		return getColors().containsKey(regionType) ? getColors().get(regionType) : getColors().get(CuiSelections.DEFAULT);
	}

	default int getSpace(String regionType) {
		return getSpaces().containsKey(regionType) ? getSpaces().get(regionType) : getSpaces().getOrDefault(CuiSelections.DEFAULT, 3);
	}

	interface Colors {

		String getFirstPosition();

		String getSecondPosition();

		String getGrid();

		String getEdge();

	}

}
