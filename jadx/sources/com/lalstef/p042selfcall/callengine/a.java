package com.lalstef.p042selfcall.callengine;

import android.app.NotificationManager;
import android.content.Context;
import android.util.Log;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f33203a = new a();

    private a() {
    }

    public final void a(Context context) {
        n.g(context, "context");
        try {
            context.getApplicationContext().getSharedPreferences("selfcall-call-watchdog", 0).edit().remove("inFlightSince").commit();
        } catch (Throwable th) {
            Log.w("CallEngine", "watchdog clear failed: " + th);
        }
    }

    public final long b(Context context) {
        n.g(context, "context");
        if (!CallConnectionService.INSTANCE.a().isEmpty()) {
            return 0L;
        }
        try {
            return context.getApplicationContext().getSharedPreferences("selfcall-call-watchdog", 0).getLong("inFlightSince", 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public final boolean c(Context context) {
        n.g(context, "context");
        Object systemService = context.getSystemService("notification");
        NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
        return notificationManager != null && notificationManager.isNotificationPolicyAccessGranted();
    }

    public final void d(Context context) {
        n.g(context, "context");
        try {
            context.getApplicationContext().getSharedPreferences("selfcall-call-watchdog", 0).edit().putLong("inFlightSince", System.currentTimeMillis()).commit();
        } catch (Throwable th) {
            Log.w("CallEngine", "watchdog mark failed: " + th);
        }
    }
}
