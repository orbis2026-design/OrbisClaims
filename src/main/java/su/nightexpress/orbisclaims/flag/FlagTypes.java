package su.nightexpress.orbisclaims.flag;

import su.nightexpress.orbisclaims.api.flag.FlagType;
import su.nightexpress.orbisclaims.flag.type.BooleanFlagType;
import su.nightexpress.orbisclaims.flag.type.DoubleFlagType;
import su.nightexpress.orbisclaims.flag.type.IntegerFlagType;

public class FlagTypes {

    public static final FlagType<Boolean> BOOLEAN = new BooleanFlagType();
    public static final FlagType<Integer> INTEGER = new IntegerFlagType();
    public static final FlagType<Double>  DOUBLE  = new DoubleFlagType();
}
