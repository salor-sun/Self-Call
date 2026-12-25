package com.lalstef.p042selfcall.panicgesture;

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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\b\u0007*\u0001\u001c\u0018\u0000  2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u001b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u0003J)\u0010\u0010\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0003R\u0016\u0010\u0015\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/lalstef/selfcall/panicgesture/PanicGestureService;", "Landroid/app/Service;", "<init>", "()V", "LMa/D;", "k", "j", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onCreate", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "onDestroy", "q", "I", "transitionCount", "", "r", "J", "lastTransitionAt", "s", "lastTriggeredAt", "com/lalstef/selfcall/panicgesture/PanicGestureService$b", "t", "Lcom/lalstef/selfcall/panicgesture/PanicGestureService$b;", "screenReceiver", "u", "a", "panic-gesture_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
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
    private final b screenReceiver = new b();

    /* JADX INFO: renamed from: com.lalstef.selfcall.panicgesture.PanicGestureService$a, reason: from kotlin metadata */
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

    public static final class b extends BroadcastReceiver {
        b() {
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
                if (PanicGestureService.this.lastTriggeredAt <= 0 || jElapsedRealtime - PanicGestureService.this.lastTriggeredAt >= 10000) {
                    PanicGestureService panicGestureService = PanicGestureService.this;
                    panicGestureService.transitionCount = jElapsedRealtime - panicGestureService.lastTransitionAt <= 1500 ? 1 + PanicGestureService.this.transitionCount : 1;
                    PanicGestureService.this.lastTransitionAt = jElapsedRealtime;
                    if (PanicGestureService.this.transitionCount >= 3) {
                        PanicGestureService.this.transitionCount = 0;
                        PanicGestureService.this.j();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        Log.d("PanicGestureService", "Panic gesture detected — ringing the prepared call");
        this.lastTriggeredAt = SystemClock.elapsedRealtime();
        try {
            sendBroadcast(new Intent("com.lalstef.selfcall.callengine.TRIGGER_PREPARED_CALL").setClassName(getPackageName(), "com.lalstef.selfcall.callengine.PreparedCallReceiver"));
        } catch (Throwable th) {
            Log.e("PanicGestureService", "Failed to hand the gesture to the call engine", th);
        }
    }

    private final void k() {
        Object systemService = getSystemService("notification");
        n.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            a.a();
            notificationManager.createNotificationChannel(h.a("panic-gesture", getString(i.f44619a), 2));
        }
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        Notification notificationB = new U0.n.d(this, "panic-gesture").p(p304v8.h.f44618a).j(getString(i.f44622d)).i(getString(i.f44621c)).q(new U0.n.b().h(getString(i.f44621c))).n(false).h(launchIntentForPackage != null ? PendingIntent.getActivity(this, 0, launchIntentForPackage, 201326592) : null).a(0, getString(i.f44620b), PendingIntent.getService(this, 1, new Intent(this, (Class<?>) PanicGestureService.class).setAction("com.lalstef.selfcall.panicgesture.DISARM"), 201326592)).b();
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
        V0.b.i(this, this.screenReceiver, intentFilter, 4);
        f33205v = true;
        INSTANCE.e();
    }

    @Override // android.app.Service
    public void onDestroy() {
        try {
            unregisterReceiver(this.screenReceiver);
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
        if (n.c(intent != null ? intent.getAction() : null, "com.lalstef.selfcall.panicgesture.DISARM")) {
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
