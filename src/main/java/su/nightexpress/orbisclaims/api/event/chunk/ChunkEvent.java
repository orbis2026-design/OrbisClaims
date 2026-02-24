package su.nightexpress.orbisclaims.api.event.chunk;

import org.jetbrains.annotations.NotNull;
import su.nightexpress.orbisclaims.api.claim.LandClaim;
import su.nightexpress.orbisclaims.api.event.ClaimEvent;

public abstract class ChunkEvent extends ClaimEvent {

    protected final LandClaim landClaim;

    public ChunkEvent(@NotNull LandClaim landClaim) {
        super(landClaim);
        this.landClaim = landClaim;
    }

    @NotNull
    public LandClaim getChunkClaim() {
        return landClaim;
    }
}
