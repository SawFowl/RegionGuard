package sawfowl.regionguard.implementsapi.worldedit.cui.events;

import org.spongepowered.api.entity.living.player.server.ServerPlayer;
import org.spongepowered.api.event.Cause;
import org.spongepowered.api.event.EventContext;
import org.spongepowered.api.event.EventContextKeys;

import sawfowl.regionguard.RegionGuard;
import sawfowl.regionguard.api.events.WorldEditCUIEvent;

public abstract class ICUIEvent implements WorldEditCUIEvent {

	private final ServerPlayer player;
	public ICUIEvent(ServerPlayer player) {
		this.player = player;
	}

	@Override
	public ServerPlayer getPlayer() {
		return player;
	}

	@Override
	public Cause cause() {
		return Cause.builder().build(EventContext.builder().add(EventContextKeys.PLAYER, player).add(EventContextKeys.PLUGIN, RegionGuard.getInstance().getPluginContainer()).build());
	}

}
