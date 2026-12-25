package com.lalstef.p042selfcall.callengine;

import U0.w;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.telecom.Connection;
import android.telecom.ConnectionRequest;
import android.telecom.ConnectionService;
import android.telecom.DisconnectCause;
import android.telecom.PhoneAccountHandle;
import android.util.Log;
import com.lalstef.p042selfcall.callengine.CallConnectionService;
import com.swmansion.reanimated.BuildConfig;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p177m7.h;
import p290u8.a;
import p290u8.m;
import p290u8.o;
import p290u8.p;
import p290u8.u;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\r\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/lalstef/selfcall/callengine/CallConnectionService;", "Landroid/telecom/ConnectionService;", "<init>", "()V", "LMa/D;", "e", "Landroid/telecom/PhoneAccountHandle;", "connectionManagerPhoneAccount", "Landroid/telecom/ConnectionRequest;", "request", "Landroid/telecom/Connection;", "onCreateIncomingConnection", "(Landroid/telecom/PhoneAccountHandle;Landroid/telecom/ConnectionRequest;)Landroid/telecom/Connection;", "onCreateIncomingConnectionFailed", "(Landroid/telecom/PhoneAccountHandle;Landroid/telecom/ConnectionRequest;)V", "onCreateOutgoingConnection", "", "uuid", "c", "(Ljava/lang/String;)V", "q", "a", "call-engine_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class CallConnectionService extends ConnectionService {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final ConcurrentHashMap f33201r = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.lalstef.selfcall.callengine.CallConnectionService$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ConcurrentHashMap a() {
            return CallConnectionService.f33201r;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(m mVar, String str) {
        try {
            int state = mVar.getState();
            if (!f33201r.containsKey(str) || state == 4 || state == 6) {
                return;
            }
            Log.d("CallEngine", "ring timeout — ending " + str + " as missed");
            mVar.c();
        } catch (Throwable th) {
            Log.e("CallEngine", "ring timeout handling failed", th);
        }
    }

    private final void e() {
        try {
            Object systemService = getSystemService("notification");
            n.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 26) {
                a.a();
                NotificationChannel notificationChannelA = h.a("call-engine", getString(p.f43563b), 0);
                notificationChannelA.setLockscreenVisibility(0);
                notificationManager.createNotificationChannel(notificationChannelA);
            }
            U0.n.d dVarF = new U0.n.d(this, "call-engine").n(true).j(getString(p.f43562a)).p(o.f43560a).o(-2).f("service");
            n.f(dVarF, "setCategory(...)");
            Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
            if (launchIntentForPackage != null) {
                dVarF.h(PendingIntent.getActivity(this, 4567, launchIntentForPackage, 201326592));
            }
            w.a(this, 4567, dVarF.b(), i10 >= 29 ? 4 : 0);
        } catch (Throwable th) {
            Log.e("CallEngine", "startForeground failed", th);
        }
    }

    public final void c(String uuid) {
        n.g(uuid, "uuid");
        try {
            u uVar = u.f43572a;
            uVar.f(this);
            uVar.l();
        } catch (Throwable th) {
            Log.e("CallEngine", "end-of-call cleanup failed", th);
        }
        ConcurrentHashMap concurrentHashMap = f33201r;
        concurrentHashMap.remove(uuid);
        if (concurrentHashMap.isEmpty()) {
            try {
                w.b(this, 1);
            } catch (Throwable th2) {
                Log.w("CallEngine", "stopForeground failed: " + th2);
            }
        }
        a.f33203a.a(this);
    }

    @Override // android.telecom.ConnectionService
    public Connection onCreateIncomingConnection(PhoneAccountHandle connectionManagerPhoneAccount, ConnectionRequest request) {
        String schemeSpecificPart;
        n.g(request, "request");
        Bundle extras = request.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        final String string = extras.getString("com.lalstef.selfcall.CALL_UUID");
        if (string == null) {
            string = UUID.randomUUID().toString();
            n.f(string, "toString(...)");
        }
        String string2 = extras.getString("com.lalstef.selfcall.CALLER_NAME");
        String str = "";
        if (string2 == null) {
            string2 = "";
        }
        String string3 = extras.getString("com.lalstef.selfcall.RING_MODE");
        if (string3 == null) {
            string3 = "sound";
        }
        long j10 = extras.getLong("com.lalstef.selfcall.RING_TIMEOUT_MS", 0L);
        String string4 = extras.getString("com.lalstef.selfcall.AUDIO_MESSAGE");
        Uri address = request.getAddress();
        if (address != null && (schemeSpecificPart = address.getSchemeSpecificPart()) != null) {
            str = schemeSpecificPart;
        }
        Log.d("CallEngine", "onCreateIncomingConnection uuid=" + string + " name=" + string2 + " withheld=" + q.i0(str) + " ringMode=" + string3 + " timeout=" + j10);
        final m mVar = new m(this, string, string4);
        mVar.setConnectionCapabilities(66);
        mVar.setInitializing();
        mVar.setExtras(extras);
        f33201r.put(string, mVar);
        mVar.setRinging();
        mVar.setInitialized();
        int i10 = q.i0(str) ? 2 : 1;
        mVar.setCallerDisplayName(string2, i10);
        mVar.setAddress(Uri.fromParts("tel", str, null), i10);
        e();
        a.f33203a.d(this);
        p290u8.n.f43559a.l(this, true);
        u.f43572a.d(this, string3);
        if (j10 > 0) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: u8.c
                @Override // java.lang.Runnable
                public final void run() {
                    CallConnectionService.d(mVar, string);
                }
            }, j10);
        }
        return mVar;
    }

    @Override // android.telecom.ConnectionService
    public void onCreateIncomingConnectionFailed(PhoneAccountHandle connectionManagerPhoneAccount, ConnectionRequest request) {
        super.onCreateIncomingConnectionFailed(connectionManagerPhoneAccount, request);
        Log.w("CallEngine", "onCreateIncomingConnectionFailed: " + request);
    }

    @Override // android.telecom.ConnectionService
    public Connection onCreateOutgoingConnection(PhoneAccountHandle connectionManagerPhoneAccount, ConnectionRequest request) {
        Connection connectionCreateFailedConnection = Connection.createFailedConnection(new DisconnectCause(1));
        n.f(connectionCreateFailedConnection, "createFailedConnection(...)");
        return connectionCreateFailedConnection;
    }
}
