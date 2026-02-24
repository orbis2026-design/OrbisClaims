package su.nightexpress.orbisclaims.api.event.region;

import org.jetbrains.annotations.NotNull;
import su.nightexpress.orbisclaims.api.claim.RegionClaim;
import su.nightexpress.orbisclaims.api.event.ClaimEvent;

public abstract class RegionEvent extends ClaimEvent {

    protected final RegionClaim regionClaim;

    public RegionEvent(@NotNull RegionClaim regionClaim) {
        super(regionClaim);
        this.regionClaim = regionClaim;
    }

    @NotNull
    public RegionClaim getRegionClaim() {
        return regionClaim;
    }
}
