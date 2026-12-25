package expo.modules.battery;

import Ma.D;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import kotlin.jvm.functions.Function2;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function2 f34910a;

    public a(Function2 function2) {
        n.g(function2, "sendEvent");
        this.f34910a = function2;
    }

    private final void a(BatteryModule.BatteryState batteryState) {
        Function2 function2 = this.f34910a;
        Bundle bundle = new Bundle();
        bundle.putInt("batteryState", batteryState.getValue());
        D d10 = D.f10906a;
        function2.w("Expo.batteryStateDidChange", bundle);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        n.g(context, "context");
        n.g(intent, "intent");
        a(b.a(intent.getIntExtra("status", -1)));
    }
}
