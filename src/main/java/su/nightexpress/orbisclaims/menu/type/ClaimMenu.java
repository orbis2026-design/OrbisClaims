package su.nightexpress.orbisclaims.menu.type;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import su.nightexpress.orbisclaims.api.claim.Claim;

public interface ClaimMenu {

    boolean hasPermission(@NotNull Player player, @NotNull Claim claim);
}
