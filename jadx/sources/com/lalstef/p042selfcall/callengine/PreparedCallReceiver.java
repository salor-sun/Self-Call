package com.lalstef.p042selfcall.callengine;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.swmansion.reanimated.BuildConfig;
import kotlin.Metadata;
import p026bb.n;
import p290u8.d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/lalstef/selfcall/callengine/PreparedCallReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "LMa/D;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "call-engine_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class PreparedCallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        n.g(context, "context");
        n.g(intent, "intent");
        if (n.c(intent.getAction(), "com.lalstef.selfcall.callengine.TRIGGER_PREPARED_CALL")) {
            try {
                d dVar = d.f43507a;
                if (dVar.c(context)) {
                    dVar.a(context);
                }
            } catch (Throwable th) {
                Log.e("CallEngine", "prepared-call trigger failed", th);
            }
        }
    }
}
