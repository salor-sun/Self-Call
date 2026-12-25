package X8;

import Ma.D;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.PowerManager;
import kotlin.jvm.functions.Function2;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function2 f18624a;

    public c(Function2 function2) {
        n.g(function2, "sendEvent");
        this.f18624a = function2;
    }

    private final void a(boolean z10) {
        Function2 function2 = this.f18624a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("lowPowerMode", z10);
        D d10 = D.f10906a;
        function2.w("Expo.powerModeDidChange", bundle);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        n.g(context, "context");
        n.g(intent, "intent");
        Object systemService = context.getApplicationContext().getSystemService("power");
        n.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        a(((PowerManager) systemService).isPowerSaveMode());
    }
}
