package p219p7;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import com.google.android.gms.common.util.l;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import p177m7.C2661a;
import p261s7.a;

/* JADX INFO: loaded from: classes2.dex */
final class b0 implements ServiceConnection, e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f41229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f41230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f41231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IBinder f41232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a0 f41233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ComponentName f41234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ d0 f41235g;

    public b0(d0 d0Var, a0 a0Var) {
        Objects.requireNonNull(d0Var);
        this.f41235g = d0Var;
        this.f41233e = a0Var;
        this.f41229a = new HashMap();
        this.f41230b = 2;
    }

    public final void a(String str) {
        a0 a0Var = this.f41233e;
        d0 d0Var = this.f41235g;
        d0Var.h().removeMessages(1, a0Var);
        d0Var.i().b(d0Var.g(), this);
        this.f41231c = false;
        this.f41230b = 2;
    }

    public final void b(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f41229a.put(serviceConnection, serviceConnection2);
    }

    public final void c(ServiceConnection serviceConnection, String str) {
        this.f41229a.remove(serviceConnection);
    }

    public final boolean d() {
        return this.f41231c;
    }

    public final int e() {
        return this.f41230b;
    }

    public final boolean f(ServiceConnection serviceConnection) {
        return this.f41229a.containsKey(serviceConnection);
    }

    public final boolean g() {
        return this.f41229a.isEmpty();
    }

    public final IBinder h() {
        return this.f41232d;
    }

    public final ComponentName i() {
        return this.f41234f;
    }

    final /* synthetic */ C2661a j(String str, Executor executor) throws Throwable {
        try {
            Intent intentA = O.a(this.f41235g.g(), this.f41233e);
            this.f41230b = 3;
            StrictMode.VmPolicy vmPolicyA = l.a();
            try {
                d0 d0Var = this.f41235g;
                a aVarI = d0Var.i();
                Context contextG = d0Var.g();
                a0 a0Var = this.f41233e;
                try {
                    boolean zC = aVarI.c(contextG, str, intentA, this, 4225, executor);
                    this.f41231c = zC;
                    if (zC) {
                        d0Var.h().sendMessageDelayed(d0Var.h().obtainMessage(1, a0Var), d0Var.j());
                        C2661a c2661a = C2661a.f39357v;
                        StrictMode.setVmPolicy(vmPolicyA);
                        return c2661a;
                    }
                    this.f41230b = 2;
                    try {
                        d0Var.i().b(d0Var.g(), this);
                    } catch (IllegalArgumentException unused) {
                    }
                    C2661a c2661a2 = new C2661a(16);
                    StrictMode.setVmPolicy(vmPolicyA);
                    return c2661a2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    StrictMode.setVmPolicy(vmPolicyA);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (M e10) {
            return e10.f41207q;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        d0 d0Var = this.f41235g;
        synchronized (d0Var.f()) {
            try {
                d0Var.h().removeMessages(1, this.f41233e);
                this.f41232d = iBinder;
                this.f41234f = componentName;
                Iterator it = this.f41229a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f41230b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        d0 d0Var = this.f41235g;
        synchronized (d0Var.f()) {
            try {
                d0Var.h().removeMessages(1, this.f41233e);
                this.f41232d = null;
                this.f41234f = componentName;
                Iterator it = this.f41229a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f41230b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
