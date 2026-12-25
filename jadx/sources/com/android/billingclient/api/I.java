package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.AbstractBinderC2203i;
import com.google.android.gms.internal.play_billing.B3;
import com.google.android.gms.internal.play_billing.C2256s3;
import com.google.android.gms.internal.play_billing.C2266u3;
import com.google.android.gms.internal.play_billing.C2276w3;
import com.google.android.gms.internal.play_billing.C2286y3;
import com.google.android.gms.internal.play_billing.C2291z3;
import com.google.android.gms.internal.play_billing.D3;
import com.google.android.gms.internal.play_billing.G3;
import com.google.android.gms.internal.play_billing.InterfaceC2208j;
import com.google.android.gms.internal.play_billing.o4;
import com.google.android.gms.internal.play_billing.q4;
import com.google.android.gms.internal.play_billing.u4;
import com.google.android.gms.internal.play_billing.v4;
import com.google.android.gms.internal.play_billing.x4;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import p327x3.InterfaceC3104i;

/* JADX INFO: loaded from: classes.dex */
final class I implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC3104i f27958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.D f27959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.D f27960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f27961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ C1992b f27962e;

    /* synthetic */ I(C1992b c1992b, InterfaceC3104i interfaceC3104i, int i10, p327x3.H h10) {
        Objects.requireNonNull(c1992b);
        this.f27962e = c1992b;
        this.f27959b = com.google.android.gms.internal.play_billing.D.c(c1992b.f28085N);
        this.f27960c = com.google.android.gms.internal.play_billing.D.c(c1992b.f28085N);
        this.f27958a = interfaceC3104i;
        this.f27961d = i10;
    }

    /* JADX WARN: Code duplicated, block: B:152:0x017f A[EDGE_INSN: B:152:0x017f->B:77:0x017f BREAK  A[LOOP:0: B:29:0x00a9->B:74:0x015e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x011a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0140  */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x0140, please report this as an issue */
    public static /* synthetic */ Object a(I i10) {
        Bundle bundle;
        InterfaceC2208j interfaceC2208j;
        int i11;
        long j10;
        long j11;
        C1992b c1992b = i10.f27962e;
        synchronized (c1992b.f28086a) {
            try {
                if (c1992b.f28087b != 3) {
                    int i12 = 0;
                    boolean z10 = true;
                    boolean z11 = c1992b.f28087b == 1;
                    if (TextUtils.isEmpty(null)) {
                        bundle = null;
                    } else {
                        bundle = new Bundle();
                        bundle.putString("accountName", null);
                        com.google.android.gms.internal.play_billing.Q.c(bundle, c1992b.f28088c, c1992b.f28089d, c1992b.f28084M.longValue());
                    }
                    B3 b10 = B3.REASON_UNSPECIFIED;
                    synchronized (c1992b.f28086a) {
                        interfaceC2208j = c1992b.f28094i;
                    }
                    if (interfaceC2208j != null) {
                        String packageName = i10.f27962e.f28092g.getPackageName();
                        try {
                            if (interfaceC2208j.j0(25, packageName, "inapp") != 0) {
                                Bundle bundle2 = bundle;
                                boolean z12 = z11;
                                int iJ0 = 3;
                                int i13 = 29;
                                while (true) {
                                    if (i13 < 3) {
                                        i13 = 0;
                                        break;
                                    }
                                    try {
                                        com.google.android.gms.internal.play_billing.Q.l("BillingClient", AbstractC2004n.a(i13, "trying subs apiVersion: "));
                                        iJ0 = bundle2 == null ? interfaceC2208j.j0(i13, packageName, "subs") : interfaceC2208j.c2(i13, packageName, "subs", bundle2);
                                        if (iJ0 == 0) {
                                            com.google.android.gms.internal.play_billing.Q.l("BillingClient", AbstractC2004n.a(i13, "highestLevelSupportedForSubs: "));
                                            break;
                                        }
                                        i13--;
                                    } catch (Exception e10) {
                                        i10.m(e10, z12);
                                        return null;
                                    }
                                }
                                C1992b c1992b2 = i10.f27962e;
                                c1992b2.f28097l = i13 >= 5;
                                if (i13 < 3) {
                                    z10 = false;
                                }
                                c1992b2.f28096k = z10;
                                if (i13 < 3) {
                                    b10 = B3.SUBSCRIPTIONS_NOT_SUPPORTED;
                                    com.google.android.gms.internal.play_billing.Q.l("BillingClient", "In-app billing API does not support subscription on this device.");
                                }
                                for (int i14 = 29; i14 >= 3; i14--) {
                                    com.google.android.gms.internal.play_billing.Q.l("BillingClient", AbstractC2004n.a(i14, "trying inapp apiVersion: "));
                                    iJ0 = bundle2 == null ? interfaceC2208j.j0(i14, packageName, "inapp") : interfaceC2208j.c2(i14, packageName, "inapp", bundle2);
                                    if (iJ0 == 0) {
                                        c1992b2.f28098m = i14;
                                        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "mHighestLevelSupportedForInApp: " + c1992b2.f28098m);
                                        break;
                                    }
                                }
                                C1992b.W(c1992b2, c1992b2.f28098m);
                                if (c1992b2.f28098m < 3) {
                                    b10 = B3.ONE_TIME_PRODUCT_NOT_SUPPORTED;
                                    com.google.android.gms.internal.play_billing.Q.m("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                }
                                C1992b.Y(c1992b2, iJ0);
                                if (iJ0 == 0) {
                                    i10.j(z12, 0);
                                    i10.k(a0.f28054i);
                                    return null;
                                }
                                C1995e c1995e = a0.f28047b;
                                i10.i(c1995e, b10, null, z12, 0);
                                i10.k(c1995e);
                                return null;
                            }
                            C1992b c1992b3 = i10.f27962e;
                            long jB = w0.b(c1992b3.f28092g);
                            long jC = w0.c(c1992b3.f28092g);
                            double dA = w0.a(c1992b3.f28092g);
                            boolean z13 = z11;
                            long jD = w0.d(c1992b3.f28092g);
                            Exception e11 = null;
                            while (true) {
                                long j12 = i12;
                                if (j12 > jB) {
                                    i11 = i12;
                                    break;
                                }
                                j10 = jC;
                                try {
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(z13);
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putString("callingPackage", c1992b3.f28092g.getPackageName());
                                        j11 = jD;
                                        try {
                                            com.google.android.gms.internal.play_billing.Q.c(bundle3, c1992b3.f28088c, c1992b3.f28089d, c1992b3.f28084M.longValue());
                                            if (c1992b3.f28078G != null && c1992b3.f28078G.a()) {
                                                bundle3.putBoolean("enablePendingPurchases", true);
                                            }
                                            if (c1992b3.f28078G != null) {
                                                try {
                                                    if (c1992b3.f28078G.b()) {
                                                        try {
                                                            bundle3.putBoolean("enablePendingPurchaseForSubscriptions", true);
                                                        } catch (Exception e12) {
                                                            e11 = e12;
                                                            i11 = i12;
                                                            if (j12 == jB) {
                                                                i10.l(e11, z13, i11);
                                                                return null;
                                                            }
                                                            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Transient error during initialize(), retrying in " + j10 + "ms", e11);
                                                            try {
                                                                Thread.sleep(j10);
                                                                long j13 = j11;
                                                                i12 = i11 + 1;
                                                                jC = (long) Math.min(j10 * dA, j13);
                                                                jD = j13;
                                                                interfaceC2208j = interfaceC2208j;
                                                            } catch (InterruptedException e13) {
                                                                Thread.currentThread().interrupt();
                                                                i10.l(e13, z13, i11);
                                                                return null;
                                                            }
                                                        }
                                                    }
                                                } catch (Exception e14) {
                                                    e11 = e14;
                                                }
                                            }
                                            i11 = i12;
                                            try {
                                                try {
                                                    try {
                                                        interfaceC2208j.T1(25, c1992b3.f28092g.getPackageName(), bundle3, new K(c1992b3, i10, boolValueOf, i11, null));
                                                        return null;
                                                    } catch (Exception e15) {
                                                        e11 = e15;
                                                        if (j12 == jB) {
                                                            i10.l(e11, z13, i11);
                                                            return null;
                                                        }
                                                        com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Transient error during initialize(), retrying in " + j10 + "ms", e11);
                                                        Thread.sleep(j10);
                                                        long j14 = j11;
                                                        i12 = i11 + 1;
                                                        jC = (long) Math.min(j10 * dA, j14);
                                                        jD = j14;
                                                        interfaceC2208j = interfaceC2208j;
                                                    }
                                                } catch (Exception e16) {
                                                    e11 = e16;
                                                    if (j12 == jB) {
                                                        i10.l(e11, z13, i11);
                                                        return null;
                                                    }
                                                    com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Transient error during initialize(), retrying in " + j10 + "ms", e11);
                                                    Thread.sleep(j10);
                                                    long j15 = j11;
                                                    i12 = i11 + 1;
                                                    jC = (long) Math.min(j10 * dA, j15);
                                                    jD = j15;
                                                    interfaceC2208j = interfaceC2208j;
                                                }
                                            } catch (SecurityException e17) {
                                                e = e17;
                                                i10.l(e, z13, i11);
                                                return null;
                                            }
                                        } catch (Exception e18) {
                                            e11 = e18;
                                            i11 = i12;
                                        }
                                    } catch (SecurityException e19) {
                                        e = e19;
                                        i11 = i12;
                                    }
                                } catch (Exception e20) {
                                    e11 = e20;
                                    i11 = i12;
                                    j11 = jD;
                                }
                                long j16 = j11;
                                i12 = i11 + 1;
                                jC = (long) Math.min(j10 * dA, j16);
                                jD = j16;
                                interfaceC2208j = interfaceC2208j;
                            }
                            i10.l(e11, z13, i11);
                            return null;
                        } catch (Exception e21) {
                            i10.m(e21, z11);
                            return null;
                        }
                    }
                    C1992b c1992b4 = i10.f27962e;
                    c1992b4.t0(0);
                    int i15 = i10.f27961d;
                    B3 b11 = B3.SERVICE_RESET_TO_NULL;
                    C1995e c1995e2 = a0.f28055j;
                    c1992b4.s0(b11, c1995e2, i15);
                    i10.k(c1995e2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return null;
    }

    public static /* synthetic */ void b(I i10) {
        C1992b c1992b = i10.f27962e;
        c1992b.t0(0);
        B3 b10 = B3.EXECUTE_ASYNC_TIMEOUT;
        C1995e c1995e = a0.f28056k;
        c1992b.s0(b10, c1995e, i10.f27961d);
        i10.k(c1995e);
    }

    private final Long h(boolean z10) {
        try {
            if (z10) {
                synchronized (this.f27962e.f28086a) {
                    try {
                        com.google.android.gms.internal.play_billing.D d10 = this.f27959b;
                        if (!d10.g()) {
                            return null;
                        }
                        d10.f();
                        return Long.valueOf(d10.a(TimeUnit.MILLISECONDS));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            synchronized (this.f27962e.f28086a) {
                try {
                    com.google.android.gms.internal.play_billing.D d11 = this.f27960c;
                    if (!d11.g()) {
                        return null;
                    }
                    d11.f();
                    return Long.valueOf(d11.a(TimeUnit.MILLISECONDS));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception getting connection establishment duration.", th3);
        }
        com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception getting connection establishment duration.", th3);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(C1995e c1995e, B3 b10, String str, boolean z10, int i10) {
        try {
            C2291z3 c2291z3D = D3.D();
            c2291z3D.t(c1995e.c());
            c2291z3D.o(c1995e.a());
            c2291z3D.r(b10);
            c2291z3D.p(i10);
            if (str != null) {
                c2291z3D.n(str);
            }
            Long lH = h(z10);
            if (!z10) {
                o4 o4VarC = q4.C();
                o4VarC.n(c2291z3D);
                if (lH != null) {
                    o4VarC.o(lH.longValue());
                }
                this.f27962e.f28093h.a((q4) o4VarC.j());
                return;
            }
            v4 v4VarC = x4.C();
            int i11 = this.f27961d;
            v4VarC.n(i11 > 0);
            v4VarC.o(i11);
            v4VarC.q(i10);
            if (lH != null) {
                v4VarC.p(lH.longValue());
            }
            C1992b c1992b = this.f27962e;
            C2256s3 c2256s3F = C2266u3.F();
            c2256s3F.o(c2291z3D);
            c2256s3F.r(6);
            c2256s3F.q(v4VarC);
            c1992b.p0((C2266u3) c2256s3F.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(boolean z10, int i10) {
        try {
            Long lH = h(z10);
            if (!z10) {
                o4 o4VarC = q4.C();
                C2291z3 c2291z3D = D3.D();
                c2291z3D.t(0);
                c2291z3D.p(i10);
                o4VarC.n(c2291z3D);
                if (lH != null) {
                    o4VarC.o(lH.longValue());
                }
                this.f27962e.f28093h.a((q4) o4VarC.j());
                return;
            }
            C2276w3 c2276w3D = C2286y3.D();
            c2276w3D.q(6);
            v4 v4VarC = x4.C();
            int i11 = this.f27961d;
            v4VarC.n(i11 > 0);
            v4VarC.o(i11);
            v4VarC.q(i10);
            if (lH != null) {
                v4VarC.p(lH.longValue());
            }
            C1992b c1992b = this.f27962e;
            c2276w3D.p(v4VarC);
            c1992b.r0((C2286y3) c2276w3D.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(C1995e c1995e) {
        C1992b c1992b = this.f27962e;
        synchronized (c1992b.f28086a) {
            try {
                if (c1992b.f28087b == 3) {
                    return;
                }
                try {
                    this.f27958a.a(c1995e);
                } catch (Throwable th) {
                    com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception while calling onBillingSetupFinished.", th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void l(Exception exc, boolean z10, int i10) {
        B3 b10;
        com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception while invoking initialize AIDL method", exc);
        if (exc instanceof DeadObjectException) {
            b10 = B3.INITIALIZE_DEAD_OBJECT_EXCEPTION;
        } else if (exc instanceof RemoteException) {
            b10 = B3.INITIALIZE_REMOTE_EXCEPTION;
        } else {
            b10 = exc instanceof SecurityException ? B3.INITIALIZE_SECURITY_EXCEPTION : B3.INITIALIZE_SERVICE_CALL_EXCEPTION;
        }
        B3 b11 = b10;
        String strA = Y.a(exc);
        this.f27962e.t0(0);
        i(C1992b.L0(exc), b11, strA, z10, i10);
        k(C1992b.L0(exc));
    }

    private final void m(Exception exc, boolean z10) {
        B3 b10;
        com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception while checking if billing is supported; try to reconnect", exc);
        if (exc instanceof DeadObjectException) {
            b10 = B3.IS_BILLING_SUPPORTED_DEAD_OBJECT_EXCEPTION;
        } else if (exc instanceof RemoteException) {
            b10 = B3.IS_BILLING_SUPPORTED_REMOTE_EXCEPTION;
        } else {
            b10 = exc instanceof SecurityException ? B3.IS_BILLING_SUPPORTED_SECURITY_EXCEPTION : B3.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION;
        }
        B3 b11 = b10;
        String strA = b11.equals(B3.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION) ? Y.a(exc) : null;
        this.f27962e.t0(0);
        i(C1992b.L0(exc), b11, strA, z10, 0);
        k(C1992b.L0(exc));
    }

    public final void f() {
        synchronized (this.f27962e.f28086a) {
            com.google.android.gms.internal.play_billing.D d10 = this.f27959b;
            d10.d();
            d10.e();
        }
    }

    final boolean g() {
        return this.f27961d > 0;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Billing service died.");
        try {
            C1992b c1992b = this.f27962e;
            if (C1992b.c0(c1992b)) {
                Z z10 = c1992b.f28093h;
                C2256s3 c2256s3F = C2266u3.F();
                c2256s3F.r(6);
                C2291z3 c2291z3D = D3.D();
                c2291z3D.r(B3.BINDING_DIED);
                c2256s3F.o(c2291z3D);
                v4 v4VarC = x4.C();
                int i10 = this.f27961d;
                v4VarC.n(i10 > 0);
                v4VarC.o(i10);
                c2256s3F.q(v4VarC);
                z10.m((C2266u3) c2256s3F.j());
            } else {
                c1992b.f28093h.b(G3.D());
            }
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
        C1992b c1992b2 = this.f27962e;
        synchronized (c1992b2.f28086a) {
            if (c1992b2.f28087b != 3 && c1992b2.f28087b != 0) {
                c1992b2.t0(0);
                c1992b2.w0();
                try {
                    this.f27958a.b();
                } catch (Throwable th2) {
                    com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Billing service connected.");
        C1992b c1992b = this.f27962e;
        synchronized (c1992b.f28086a) {
            try {
                if (c1992b.f28087b == 3) {
                    return;
                }
                c1992b.f28094i = AbstractBinderC2203i.o2(iBinder);
                if (C1992b.r(new Callable() { // from class: com.android.billingclient.api.G
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        I.a(this.f27956a);
                        return null;
                    }
                }, 30000L, new Runnable() { // from class: com.android.billingclient.api.H
                    @Override // java.lang.Runnable
                    public final void run() {
                        I.b(this.f27957q);
                    }
                }, c1992b.B(), c1992b.q()) == null) {
                    int i10 = this.f27961d;
                    C1995e c1995eE = c1992b.E();
                    c1992b.s0(B3.MISSING_RESULT_FROM_EXECUTE_ASYNC, c1995eE, i10);
                    k(c1995eE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Billing service disconnected.");
        try {
            C1992b c1992b = this.f27962e;
            if (C1992b.c0(c1992b)) {
                Z z10 = c1992b.f28093h;
                C2256s3 c2256s3F = C2266u3.F();
                c2256s3F.r(6);
                C2291z3 c2291z3D = D3.D();
                c2291z3D.r(B3.SERVICE_DISCONNECTED);
                c2256s3F.o(c2291z3D);
                v4 v4VarC = x4.C();
                int i10 = this.f27961d;
                v4VarC.n(i10 > 0);
                v4VarC.o(i10);
                c2256s3F.q(v4VarC);
                z10.m((C2266u3) c2256s3F.j());
            } else {
                c1992b.f28093h.d(u4.D());
            }
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
        C1992b c1992b2 = this.f27962e;
        synchronized (c1992b2.f28086a) {
            try {
                if (f0.i()) {
                    if (c1992b2.f28087b != 3 && c1992b2.f28087b != 0) {
                        com.google.android.gms.internal.play_billing.D d10 = this.f27960c;
                        d10.d();
                        d10.e();
                    }
                    return;
                }
                com.google.android.gms.internal.play_billing.D d11 = this.f27960c;
                d11.d();
                d11.e();
                if (c1992b2.f28087b == 3) {
                    return;
                }
                c1992b2.t0(0);
                try {
                    this.f27958a.b();
                } catch (Throwable th2) {
                    com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
