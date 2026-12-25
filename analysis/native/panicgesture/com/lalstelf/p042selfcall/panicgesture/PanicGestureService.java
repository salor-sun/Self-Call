/* original: panicgesture/PanicGestureService */
package com.lalstelf.selfcall.panicgesture;

import U0.w;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.IBinder;
import android.os.SystemClock;
import android.service.quicksettings.TileService;
import android.util.Log;
import com.swmansion.reanimated.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p177m7.h;
import p290u8.a;
import p304v8.i;

/* JADX INFO: renamed from: com.lalstelf.selfcall.panicgesture.PanicGestureService */
public final class PanicGestureService extends Service {

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static volatile boolean f33205v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static volatile Function1 f33206w;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int transitionCount;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long lastTransitionAt;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private long lastTriggeredAt;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final ScreenOnOffReceiver screenReceiver = new ScreenOnOffReceiver();

    /* JADX INFO: renamed from: com.lalstelf.selfcall.panicgesture.PanicGestureService$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e() {
            try {
                Function1 function1B = b();
                if (function1B != null) {
                    function1B.c(Boolean.valueOf(c()));
                }
            } catch (Throwable th) {
                Log.w("PanicGestureService", "armed listener failed", th);
            }
        }

        public final Function1 b() {
            return PanicGestureService.f33206w;
        }

        public final boolean c() {
            return PanicGestureService.f33205v;
        }

        public final boolean d(Context context) {
            n.g(context, "context");
            return context.getSharedPreferences("panic-gesture", 0).getBoolean("configured", false);
        }

        public final void f(Context context) {
            n.g(context, "context");
            try {
                TileService.requestListeningState(context, new ComponentName(context, (Class<?>) PanicTileService.class));
            } catch (Throwable th) {
                Log.w("PanicGestureService", "requestListeningState failed", th);
            }
        }

        public final void g(Function1 function1) {
            PanicGestureService.f33206w = function1;
        }

        public final void h(Context context, boolean z10) {
            n.g(context, "context");
            context.getSharedPreferences("panic-gesture", 0).edit().putBoolean("configured", z10).apply();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final class ScreenOnOffReceiver extends BroadcastReceiver {
        ScreenOnOffReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            n.g(context, "context");
            n.g(intent, "intent");
            String action = intent.getAction();
            if (action == null) {
                return;
            }
            if (n.c(action, "android.intent.action.SCREEN_ON") || n.c(action, "android.intent.action.SCREEN_OFF")) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (lastTriggeredAt <= 0 || jElapsedRealtime - lastTriggeredAt >= 10000) {
                    transitionCount = jElapsedRealtime - lastTransitionAt <= 1500 ? 1 + transitionCount : 1;
                    lastTransitionAt = jElapsedRealtime;
                    if (transitionCount >= 3) {
                        transitionCount = 0;
                        j();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        Log.d("PanicGestureService", "Panic gesture detected — ringing the prepared call");
        lastTriggeredAt = SystemClock.elapsedRealtime();
        try {
            sendBroadcast(new Intent("com.lalstelf.selfcall.callengine.TRIGGER_PREPARED_CALL").setClassName(getPackageName(), "com.lalstelf.selfcall.callengine.PreparedCallReceiver"));
        } catch (Throwable th) {
            Log.e("PanicGestureService", "Failed to hand the gesture to the call engine", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        Object systemService = getSystemService("notification");
        n.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            a.a();
            notificationManager.createNotificationChannel(h.a("panic-gesture", getString(i.f44619a), 2));
        }
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        Notification notificationB = new U0.n.d(this, "panic-gesture").p(p304v8.h.f44618a).j(getString(i.f44622d)).i(getString(i.f44621c)).q(new U0.n.b().h(getString(i.f44621c))).n(false).h(launchIntentForPackage != null ? PendingIntent.getActivity(this, 0, launchIntentForPackage, 201326592) : null).a(0, getString(i.f44620b), PendingIntent.getService(this, 1, new Intent(this, (Class<?>) PanicGestureService.class).setAction("com.lalstelf.selfcall.panicgesture.DISARM"), 201326592)).b();
        n.f(notificationB, "build(...)");
        try {
            w.a(this, 24601, notificationB, i10 >= 34 ? 1073741824 : 0);
        } catch (Throwable th) {
            Log.e("PanicGestureService", "startForeground failed", th);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        V0.b.i(this, screenReceiver, intentFilter, 4);
        f33205v = true;
        INSTANCE.e();
    }

    @Override // android.app.Service
    public void onDestroy() {
        try {
            unregisterReceiver(screenReceiver);
        } catch (Throwable th) {
            Log.w("PanicGestureService", "unregisterReceiver failed", th);
        }
        f33205v = false;
        Companion companion = INSTANCE;
        companion.e();
        companion.f(this);
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (n.c(intent != null ? intent.getAction() : null, "com.lalstelf.selfcall.panicgesture.DISARM")) {
            stopSelf();
            return 2;
        }
        Companion companion = INSTANCE;
        if (!companion.d(this)) {
            stopSelf();
            return 2;
        }
        k();
        companion.f(this);
        return 1;
    }
}