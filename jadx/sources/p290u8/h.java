package p290u8;

import Ma.D;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.lalstef.p042selfcall.callengine.AlarmReceiver;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f43543a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f43544b = new Object();

    private h() {
    }

    private final AlarmManager a(Context context) {
        Object systemService = context.getSystemService("alarm");
        n.e(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        return (AlarmManager) systemService;
    }

    private final void b(Context context, String str, long j10) {
        PendingIntent pendingIntentG = g(context, str, 134217728);
        if (pendingIntentG == null) {
            return;
        }
        AlarmManager alarmManagerA = a(context);
        try {
            if (c(context)) {
                alarmManagerA.setExactAndAllowWhileIdle(0, j10, pendingIntentG);
                return;
            }
            Log.w("CallEngine", "exact alarms not permitted — scheduling inexact alarm for " + str);
            alarmManagerA.setAndAllowWhileIdle(0, j10, pendingIntentG);
        } catch (Throwable th) {
            Log.e("CallEngine", "failed to arm alarm for " + str, th);
        }
    }

    private final void f(Context context, String str) {
        PendingIntent pendingIntentG = g(context, str, 536870912);
        if (pendingIntentG == null) {
            return;
        }
        try {
            a(context).cancel(pendingIntentG);
            pendingIntentG.cancel();
        } catch (Throwable th) {
            Log.w("CallEngine", "failed to cancel alarm for " + str, th);
        }
    }

    private final PendingIntent g(Context context, String str, int i10) {
        return PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) AlarmReceiver.class).setAction("com.lalstef.selfcall.callengine.FIRE").setData(Uri.parse("selfcall://scheduled-call/" + str)).putExtra("callId", str), i10 | 67108864);
    }

    public final boolean c(Context context) {
        n.g(context, "context");
        return Build.VERSION.SDK_INT < 31 || a(context).canScheduleExactAlarms();
    }

    public final void d(Context context, String str) {
        n.g(context, "context");
        n.g(str, "id");
        synchronized (f43544b) {
            f43543a.f(context, str);
            i.f43545a.j(context, str);
        }
        j.f43547a.a("cancelled");
    }

    public final void e(Context context) {
        n.g(context, "context");
        synchronized (f43544b) {
            try {
                Iterator it = i.f43545a.k(context).iterator();
                while (it.hasNext()) {
                    f43543a.f(context, f.f43542a.d((JSONObject) it.next()));
                }
                i.f43545a.c(context);
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
        j.f43547a.a("cancelled");
    }

    public final void h(Context context) {
        n.g(context, "context");
        synchronized (f43544b) {
            try {
                List<JSONObject> listK = i.f43545a.k(context);
                Log.d("CallEngine", "re-arming " + listK.size() + " scheduled call(s)");
                for (JSONObject jSONObject : listK) {
                    h hVar = f43543a;
                    f fVar = f.f43542a;
                    hVar.b(context, fVar.d(jSONObject), fVar.g(jSONObject));
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(Context context, JSONObject jSONObject) {
        n.g(context, "context");
        n.g(jSONObject, "call");
        synchronized (f43544b) {
            i.f43545a.a(context, jSONObject);
            h hVar = f43543a;
            f fVar = f.f43542a;
            hVar.b(context, fVar.d(jSONObject), fVar.g(jSONObject));
            D d10 = D.f10906a;
        }
        j.f43547a.a("scheduled");
    }
}
