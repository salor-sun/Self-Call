package com.android.billingclient.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.android.billingclient.api.C1995e;
import com.google.android.gms.internal.play_billing.B3;
import com.google.android.gms.internal.play_billing.B4;
import com.google.android.gms.internal.play_billing.C2266u3;
import com.google.android.gms.internal.play_billing.C2286y3;
import com.google.android.gms.internal.play_billing.D4;
import com.google.android.gms.internal.play_billing.G4;
import com.google.android.gms.internal.play_billing.I3;
import com.google.android.gms.internal.play_billing.InterfaceC2243q;
import com.google.android.gms.internal.play_billing.J0;
import com.google.android.gms.internal.play_billing.O0;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p327x3.C3097b;
import p327x3.C3111p;
import p327x3.InterfaceC3098c;
import p327x3.InterfaceC3104i;
import p327x3.InterfaceC3112q;
import p327x3.InterfaceC3113s;
import p327x3.InterfaceC3120z;

/* JADX INFO: loaded from: classes.dex */
final class X extends C1992b {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final Context f28016O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private volatile int f28017P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private volatile InterfaceC2243q f28018Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private volatile W f28019R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private volatile ScheduledExecutorService f28020S;

    X(String str, Context context, Z z10, ExecutorService executorService, AbstractC1991a.C0380a c0380a) {
        super(null, context, null, null, c0380a);
        this.f28017P = 0;
        this.f28016O = context;
    }

    public static /* synthetic */ Object g1(X x10, int i10, B4 b10) {
        String str;
        try {
            if (x10.f28018Q == null) {
                throw null;
            }
            InterfaceC2243q interfaceC2243q = x10.f28018Q;
            String packageName = x10.f28016O.getPackageName();
            if (i10 == 2) {
                str = "LAUNCH_BILLING_FLOW";
            } else if (i10 == 3) {
                str = "ACKNOWLEDGE_PURCHASE";
            } else if (i10 == 4) {
                str = "CONSUME_ASYNC";
            } else if (i10 != 5) {
                str = i10 != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION";
            } else {
                str = "IS_FEATURE_SUPPORTED";
            }
            interfaceC2243q.y1(packageName, str, new V(b10));
            return "billingOverrideService.getBillingOverride";
        } catch (Exception e10) {
            x10.q1(B3.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, a0.f28040F);
            com.google.android.gms.internal.play_billing.Q.n("BillingClientTesting", "An error occurred while retrieving billing override.", e10);
            b10.b(0);
            return "billingOverrideService.getBillingOverride";
        }
    }

    private final int j1(O0 o10) {
        try {
            return ((Integer) o10.get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e10) {
            q1(B3.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, 28, a0.f28040F);
            com.google.android.gms.internal.play_billing.Q.n("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e10);
            return 0;
        } catch (Exception e11) {
            if (e11 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            q1(B3.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, a0.f28040F);
            com.google.android.gms.internal.play_billing.Q.n("BillingClientTesting", "An error occurred while retrieving billing override.", e11);
            return 0;
        }
    }

    private final synchronized ScheduledExecutorService k1() {
        try {
            if (this.f28020S == null) {
                this.f28020S = Executors.newSingleThreadScheduledExecutor();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f28020S;
    }

    private final synchronized void l1() {
        r1(27);
        try {
            try {
                p327x3.K k10 = null;
                if (this.f28019R != null && this.f28018Q != null) {
                    com.google.android.gms.internal.play_billing.Q.l("BillingClientTesting", "Unbinding from Billing Override Service.");
                    this.f28016O.unbindService(this.f28019R);
                    this.f28019R = new W(this, k10);
                }
                this.f28018Q = null;
                if (this.f28020S != null) {
                    this.f28020S.shutdownNow();
                    this.f28020S = null;
                }
            } catch (RuntimeException e10) {
                com.google.android.gms.internal.play_billing.Q.n("BillingClientTesting", "There was an exception while ending Billing Override Service connection!", e10);
            }
            this.f28017P = 3;
        } catch (Throwable th) {
            this.f28017P = 3;
            throw th;
        }
    }

    private final synchronized void m1() {
        if (e1()) {
            com.google.android.gms.internal.play_billing.Q.l("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
            r1(26);
            return;
        }
        if (this.f28017P == 1) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
            return;
        }
        if (this.f28017P == 3) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
            q1(B3.BILLING_CLIENT_CLOSED, 26, a0.a(-1, "Billing Override Service connection is disconnected."));
            return;
        }
        this.f28017P = 1;
        com.google.android.gms.internal.play_billing.Q.l("BillingClientTesting", "Starting Billing Override Service setup.");
        this.f28019R = new W(this, null);
        Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
        intent.setPackage("com.google.android.apps.play.billingtestcompanion");
        Context context = this.f28016O;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        B3 b10 = B3.REASON_UNSPECIFIED;
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            b10 = B3.INTENT_SERVICE_NOT_FOUND;
        } else {
            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
            if (serviceInfo != null) {
                String str = serviceInfo.packageName;
                String str2 = serviceInfo.name;
                if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                    b10 = B3.BILLING_SERVICE_BLOCKED;
                    com.google.android.gms.internal.play_billing.Q.m("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                } else {
                    ComponentName componentName = new ComponentName(str, str2);
                    Intent intent2 = new Intent(intent);
                    intent2.setComponent(componentName);
                    if (context.bindService(intent2, this.f28019R, 1)) {
                        com.google.android.gms.internal.play_billing.Q.l("BillingClientTesting", "Billing Override Service was bonded successfully.");
                        return;
                    } else {
                        b10 = B3.BILLING_SERVICE_BLOCKED;
                        com.google.android.gms.internal.play_billing.Q.m("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                    }
                }
            }
        }
        this.f28017P = 0;
        com.google.android.gms.internal.play_billing.Q.l("BillingClientTesting", "Billing Override Service unavailable on device.");
        q1(b10, 26, a0.a(2, "Billing Override Service unavailable on device."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n1(int i10) {
        return i10 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C1995e o1(int i10, int i11) {
        C1995e c1995eA = a0.a(i11, "Billing override value was set by a license tester.");
        q1(B3.LICENSE_TESTER_BILLING_OVERRIDE, i10, c1995eA);
        return c1995eA;
    }

    private final O0 p1(final int i10) {
        if (e1()) {
            return G4.a(new D4() { // from class: com.android.billingclient.api.P
                @Override // com.google.android.gms.internal.play_billing.D4
                public final Object a(B4 b10) {
                    return X.g1(this.f27981a, i10, b10);
                }
            });
        }
        com.google.android.gms.internal.play_billing.Q.m("BillingClientTesting", "Billing Override Service is not ready.");
        q1(B3.BILLING_OVERRIDE_SERVICE_CONNECTION_NOT_READY, 28, a0.a(-1, "Billing Override Service connection is disconnected."));
        return J0.a(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q1(B3 b10, int i10, C1995e c1995e) {
        int i11 = Y.f28021a;
        C2266u3 c2266u3B = Y.b(b10, i10, c1995e, null, I3.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(c2266u3B, "ApiFailure should not be null");
        J0().m(c2266u3B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r1(int i10) {
        int i11 = Y.f28021a;
        C2286y3 c2286y3C = Y.c(i10, I3.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(c2286y3C, "ApiSuccess should not be null");
        J0().h(c2286y3C);
    }

    private final void s1(int i10, p073f1.a aVar, Runnable runnable) {
        J0.c(J0.b(p1(i10), 28500L, TimeUnit.MILLISECONDS, k1()), new U(this, i10, aVar, runnable), q());
    }

    @Override // com.android.billingclient.api.C1992b, com.android.billingclient.api.AbstractC1991a
    public final void a(final C3097b c3097b, final InterfaceC3098c interfaceC3098c) {
        Objects.requireNonNull(interfaceC3098c);
        s1(3, new p073f1.a() { // from class: x3.J
            @Override // p073f1.a
            public final void accept(Object obj) {
                interfaceC3098c.a((C1995e) obj);
            }
        }, new Runnable() { // from class: com.android.billingclient.api.Q
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.b*/.a(c3097b, interfaceC3098c);
            }
        });
    }

    @Override // com.android.billingclient.api.C1992b, com.android.billingclient.api.AbstractC1991a
    public final void b(final C3111p c3111p, final InterfaceC3112q interfaceC3112q) {
        s1(4, new p073f1.a() { // from class: x3.I
            @Override // p073f1.a
            public final void accept(Object obj) {
                interfaceC3112q.a((C1995e) obj, c3111p.a());
            }
        }, new Runnable() { // from class: com.android.billingclient.api.O
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.b*/.b(c3111p, interfaceC3112q);
            }
        });
    }

    @Override // com.android.billingclient.api.C1992b, com.android.billingclient.api.AbstractC1991a
    public final void c() {
        l1();
        super.c();
    }

    public final synchronized boolean e1() {
        return (this.f28017P != 2 || this.f28018Q == null || this.f28019R == null) ? false : true;
    }

    @Override // com.android.billingclient.api.C1992b, com.android.billingclient.api.AbstractC1991a
    public final C1995e f(final Activity activity, final C1994d c1994d) {
        p073f1.a aVar = new p073f1.a() { // from class: com.android.billingclient.api.S
            @Override // p073f1.a
            public final void accept(Object obj) {
                super/*com.android.billingclient.api.b*/.M0((C1995e) obj);
            }
        };
        Callable callable = new Callable() { // from class: com.android.billingclient.api.T
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return super/*com.android.billingclient.api.b*/.f(activity, c1994d);
            }
        };
        int iJ1 = j1(p1(2));
        if (n1(iJ1)) {
            C1995e c1995eO1 = o1(2, iJ1);
            aVar.accept(c1995eO1);
            return c1995eO1;
        }
        try {
            return (C1995e) callable.call();
        } catch (Exception e10) {
            B3 b10 = B3.BILLING_OVERRIDE_SERVICE_FALLBACK_ERROR;
            C1995e c1995e = a0.f28053h;
            q1(b10, 2, c1995e);
            com.google.android.gms.internal.play_billing.Q.n("BillingClientTesting", "An internal error occurred.", e10);
            return c1995e;
        }
    }

    @Override // com.android.billingclient.api.C1992b, com.android.billingclient.api.AbstractC1991a
    public final void h(final C2000j c2000j, final InterfaceC3120z interfaceC3120z) {
        s1(7, new p073f1.a() { // from class: com.android.billingclient.api.M
            @Override // p073f1.a
            public final void accept(Object obj) {
                C2001k c2001k = new C2001k(new ArrayList(), new ArrayList());
                interfaceC3120z.a((C1995e) obj, c2001k);
            }
        }, new Runnable() { // from class: com.android.billingclient.api.N
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.b*/.h(c2000j, interfaceC3120z);
            }
        });
    }

    @Override // com.android.billingclient.api.C1992b, com.android.billingclient.api.AbstractC1991a
    public final void j(InterfaceC3104i interfaceC3104i) {
        m1();
        super.j(interfaceC3104i);
    }

    X(String str, C1998h c1998h, Context context, p327x3.Q q10, Z z10, ExecutorService executorService, AbstractC1991a.C0380a c0380a) {
        super((String) null, c1998h, context, (p327x3.Q) null, (Z) null, (ExecutorService) null, c0380a);
        this.f28017P = 0;
        this.f28016O = context;
    }

    X(String str, C1998h c1998h, Context context, p327x3.C c10, Z z10, ExecutorService executorService, AbstractC1991a.C0380a c0380a) {
        super((String) null, c1998h, context, c10, (Z) null, (ExecutorService) null, c0380a);
        this.f28017P = 0;
        this.f28016O = context;
    }

    X(String str, C1998h c1998h, Context context, p327x3.C c10, p327x3.E e10, InterfaceC3113s interfaceC3113s, Z z10, ExecutorService executorService, AbstractC1991a.C0380a c0380a) {
        super(null, c1998h, context, c10, e10, interfaceC3113s, null, null, c0380a);
        this.f28017P = 0;
        this.f28016O = context;
    }
}
