/* original: p290u8.m */
package com.lalstelf.selfcall.callengine;

import Ma.D;
import android.os.Handler;
import android.os.Looper;
import android.telecom.Connection;
import android.telecom.DisconnectCause;
import android.util.Log;
import com.lalstelf.p042selfcall.callengine.CallConnectionService;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: renamed from: com.lalstelf.selfcall.callengine.CallConnection */
public final class CallConnection extends Connection {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f43551h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CallConnectionService f43552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f43553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f43554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f43555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f43556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f43557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f43558g;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public CallConnection(CallConnectionService callConnectionService, String str, String str2) {
        n.g(callConnectionService, "service");
        n.g(str, "uuid");
        this.f43552a = callConnectionService;
        this.f43553b = str;
        this.f43554c = str2;
    }

    private final void d(int i10) {
        if (this.f43556e) {
            return;
        }
        this.f43556e = true;
        try {
            setDisconnected(new DisconnectCause(i10));
        } catch (Throwable th) {
            Log.e("CallEngine", "setDisconnected failed", th);
        }
        try {
            this.f43552a.c(this.f43553b);
        } catch (Throwable th2) {
            Log.e("CallEngine", "onConnectionEnded failed", th2);
        }
        try {
            destroy();
        } catch (Throwable th3) {
            Log.e("CallEngine", "destroy failed", th3);
        }
        Log.d("CallEngine", "call " + this.f43553b + " ended, cause=" + i10);
    }

    private final void e() {
        if (this.f43555d) {
            return;
        }
        this.f43555d = true;
        try {
            setConnectionCapabilities(getConnectionCapabilities() | 1);
            setAudioModeIsVoip(true);
            setActive();
            CallAudioRinger uVar = CallAudioRinger.f43572a;
            uVar.f(this.f43552a);
            uVar.h(this.f43552a, this.f43554c, new android.app.Service());
        } catch (Throwable th) {
            Log.e("CallEngine", "onAnswer failed (call kept alive)", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D f(CallConnection mVar) {
        mVar.g();
        return D.f10906a;
    }

    private final void g() {
        this.f43558g = true;
        if (this.f43557f) {
            Log.d("CallEngine", "audio message finished while on hold — hang-up deferred");
        } else {
            h();
        }
    }

    private final void h() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: u8.l
            @Override // java.lang.Runnable
            public final void run() {
                CallConnection.i(this.f43550q);
            }
        }, 1500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(CallConnection mVar) {
        if (mVar.f43557f) {
            return;
        }
        mVar.d(3);
    }

    public final void c() {
        d(5);
    }

    @Override // android.telecom.Connection
    public void onAbort() {
        d(6);
    }

    @Override // android.telecom.Connection
    public void onAnswer(int i10) {
        e();
    }

    @Override // android.telecom.Connection
    public void onDisconnect() {
        d(2);
    }

    @Override // android.telecom.Connection
    public void onHold() {
        this.f43557f = true;
        Log.d("CallEngine", "call put on hold");
        try {
            setOnHold();
            CallAudioRinger.f43572a.e();
        } catch (Throwable th) {
            Log.w("CallEngine", "onHold failed: " + th);
        }
    }

    @Override // android.telecom.Connection
    public void onReject() {
        d(6);
    }

    @Override // android.telecom.Connection
    public void onUnhold() {
        this.f43557f = false;
        Log.d("CallEngine", "call taken off hold (message finished=" + this.f43558g + ")");
        try {
            setActive();
            if (this.f43558g) {
                h();
            } else {
                CallAudioRinger.f43572a.g();
            }
        } catch (Throwable th) {
            Log.w("CallEngine", "onUnhold failed: " + th);
        }
    }

    @Override // android.telecom.Connection
    public void onAnswer() {
        e();
    }

    @Override // android.telecom.Connection
    public void onReject(int i10) {
        d(6);
    }

    @Override // android.telecom.Connection
    public void onReject(String str) {
        d(6);
    }

    @Override // android.telecom.Connection
    public void onShowIncomingCallUi() {
    }
}