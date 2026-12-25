package expo.modules.battery;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final BatteryModule.BatteryState a(int i10) {
        if (i10 == 2) {
            return BatteryModule.BatteryState.CHARGING;
        }
        if (i10 == 3) {
            return BatteryModule.BatteryState.UNPLUGGED;
        }
        if (i10 != 4) {
            return i10 != 5 ? BatteryModule.BatteryState.UNKNOWN : BatteryModule.BatteryState.FULL;
        }
        return BatteryModule.BatteryState.UNPLUGGED;
    }
}
