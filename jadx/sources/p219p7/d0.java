package p219p7;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;
import p177m7.C2661a;
import p261s7.a;
import p317w7.p;

/* JADX INFO: loaded from: classes2.dex */
final class d0 extends AbstractC2801h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap f41284g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f41285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile Handler f41286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final c0 f41287j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a f41288k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f41289l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f41290m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile Executor f41291n;

    d0(Context context, Looper looper, Executor executor) {
        c0 c0Var = new c0(this, null);
        this.f41287j = c0Var;
        this.f41285h = context.getApplicationContext();
        this.f41286i = new p(looper, c0Var);
        this.f41288k = a.a();
        this.f41289l = 5000L;
        this.f41290m = 300000L;
        this.f41291n = executor;
    }

    @Override // p219p7.AbstractC2801h
    protected final C2661a c(a0 a0Var, ServiceConnection serviceConnection, String str, Executor executor) {
        C2661a c2661aJ;
        AbstractC2807n.g(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f41284g;
        synchronized (map) {
            try {
                b0 b0Var = (b0) map.get(a0Var);
                if (executor == null) {
                    executor = this.f41291n;
                }
                if (b0Var == null) {
                    b0Var = new b0(this, a0Var);
                    b0Var.b(serviceConnection, serviceConnection, str);
                    c2661aJ = b0Var.j(str, executor);
                    map.put(a0Var, b0Var);
                } else {
                    this.f41286i.removeMessages(0, a0Var);
                    if (b0Var.f(serviceConnection)) {
                        String string = a0Var.toString();
                        StringBuilder sb2 = new StringBuilder(string.length() + 81);
                        sb2.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb2.append(string);
                        throw new IllegalStateException(sb2.toString());
                    }
                    b0Var.b(serviceConnection, serviceConnection, str);
                    int iE = b0Var.e();
                    if (iE == 1) {
                        serviceConnection.onServiceConnected(b0Var.i(), b0Var.h());
                    } else if (iE == 2) {
                        c2661aJ = b0Var.j(str, executor);
                    }
                    c2661aJ = null;
                }
                if (b0Var.d()) {
                    return C2661a.f39357v;
                }
                if (c2661aJ == null) {
                    c2661aJ = new C2661a(-1);
                }
                return c2661aJ;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p219p7.AbstractC2801h
    protected final void e(a0 a0Var, ServiceConnection serviceConnection, String str) {
        AbstractC2807n.g(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f41284g;
        synchronized (map) {
            try {
                b0 b0Var = (b0) map.get(a0Var);
                if (b0Var == null) {
                    String string = a0Var.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 50);
                    sb2.append("Nonexistent connection status for service config: ");
                    sb2.append(string);
                    throw new IllegalStateException(sb2.toString());
                }
                if (!b0Var.f(serviceConnection)) {
                    String string2 = a0Var.toString();
                    StringBuilder sb3 = new StringBuilder(string2.length() + 76);
                    sb3.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb3.append(string2);
                    throw new IllegalStateException(sb3.toString());
                }
                b0Var.c(serviceConnection, str);
                if (b0Var.g()) {
                    this.f41286i.sendMessageDelayed(this.f41286i.obtainMessage(0, a0Var), this.f41289l);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ HashMap f() {
        return this.f41284g;
    }

    final /* synthetic */ Context g() {
        return this.f41285h;
    }

    final /* synthetic */ Handler h() {
        return this.f41286i;
    }

    final /* synthetic */ a i() {
        return this.f41288k;
    }

    final /* synthetic */ long j() {
        return this.f41290m;
    }
}
