package X8;

import Ma.D;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.util.Log;
import kotlin.jvm.functions.Function2;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function2 f18622a;

    public a(Function2 function2) {
        n.g(function2, "sendEvent");
        this.f18622a = function2;
    }

    private final void a(float f10) {
        Function2 function2 = this.f18622a;
        Bundle bundle = new Bundle();
        bundle.putFloat("batteryLevel", f10);
        D d10 = D.f10906a;
        function2.w("Expo.batteryLevelDidChange", bundle);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        n.g(context, "context");
        n.g(intent, "intent");
        Intent intentRegisterReceiver = context.getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            Log.e("Battery", "ACTION_BATTERY_CHANGED unavailable. Events wont be received");
            return;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("level", -1);
        int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
        a((intExtra == -1 || intExtra2 == -1) ? -1.0f : intExtra / intExtra2);
    }
}
