package com.lalstef.p042selfcall.callengine;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.swmansion.reanimated.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p026bb.n;
import p290u8.d;
import p290u8.f;
import p290u8.i;
import p290u8.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/lalstef/selfcall/callengine/AlarmReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "LMa/D;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "call-engine_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class AlarmReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f33199a = new a(null);

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String stringExtra;
        n.g(context, "context");
        n.g(intent, "intent");
        if (n.c(intent.getAction(), "com.lalstef.selfcall.callengine.FIRE") && (stringExtra = intent.getStringExtra("callId")) != null) {
            i iVar = i.f43545a;
            JSONObject jSONObjectJ = iVar.j(context, stringExtra);
            if (jSONObjectJ == null) {
                Log.w("CallEngine", "alarm for unknown call " + stringExtra + " — already cancelled?");
                return;
            }
            iVar.b(context, jSONObjectJ);
            j.f43547a.a("fired");
            try {
                d.f43507a.b(context, f.f43542a.h(jSONObjectJ));
            } catch (Throwable th) {
                Log.e("CallEngine", "ringing scheduled call " + stringExtra + " failed", th);
            }
        }
    }
}
