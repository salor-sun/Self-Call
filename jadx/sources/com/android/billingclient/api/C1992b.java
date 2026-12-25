package com.android.billingclient.api;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.AbstractC2267v;
import com.google.android.gms.internal.play_billing.B3;
import com.google.android.gms.internal.play_billing.B4;
import com.google.android.gms.internal.play_billing.C2155a;
import com.google.android.gms.internal.play_billing.C2205i1;
import com.google.android.gms.internal.play_billing.C2227m3;
import com.google.android.gms.internal.play_billing.C2237o3;
import com.google.android.gms.internal.play_billing.C2256s3;
import com.google.android.gms.internal.play_billing.C2266u3;
import com.google.android.gms.internal.play_billing.C2276w3;
import com.google.android.gms.internal.play_billing.C2286y3;
import com.google.android.gms.internal.play_billing.D4;
import com.google.android.gms.internal.play_billing.G4;
import com.google.android.gms.internal.play_billing.I3;
import com.google.android.gms.internal.play_billing.InterfaceC2208j;
import com.google.android.gms.internal.play_billing.J0;
import com.google.android.gms.internal.play_billing.N3;
import com.google.android.gms.internal.play_billing.O0;
import com.google.android.gms.internal.play_billing.P3;
import com.google.android.gms.internal.play_billing.Q;
import com.google.android.gms.internal.play_billing.T2;
import com.google.android.gms.internal.play_billing.W2;
import com.google.android.gms.internal.play_billing.v4;
import com.google.android.gms.internal.play_billing.x4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;
import p327x3.C3097b;
import p327x3.C3111p;
import p327x3.C3115u;
import p327x3.InterfaceC3098c;
import p327x3.InterfaceC3104i;
import p327x3.InterfaceC3105j;
import p327x3.InterfaceC3112q;
import p327x3.InterfaceC3113s;
import p327x3.InterfaceC3120z;

/* JADX INFO: renamed from: com.android.billingclient.api.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1992b extends AbstractC1991a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f28072A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f28073B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f28074C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f28075D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f28076E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f28077F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private C1998h f28078G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f28079H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f28080I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private com.google.android.gms.internal.play_billing.X f28081J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private volatile InterfaceC3104i f28082K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private ExecutorService f28083L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final Long f28084M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.G f28085N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f28086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile int f28087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f28089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f28090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile y0 f28091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f28092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Z f28093h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile InterfaceC2208j f28094i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile I f28095j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f28096k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f28097l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f28098m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f28099n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f28100o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f28101p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f28102q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f28103r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f28104s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f28105t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f28106u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f28107v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f28108w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f28109x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f28110y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f28111z;

    C1992b(String str, Context context, Z z10, ExecutorService executorService, AbstractC1991a.C0380a c0380a) {
        this.f28086a = new Object();
        this.f28087b = 0;
        this.f28090e = new Handler(Looper.getMainLooper());
        this.f28098m = 0;
        this.f28081J = com.google.android.gms.internal.play_billing.X.s();
        Long lValueOf = Long.valueOf(new Random().nextLong());
        this.f28084M = lValueOf;
        this.f28085N = AbstractC2267v.a();
        this.f28088c = "9.1.0";
        String strJ = J();
        this.f28089d = strJ;
        this.f28092g = context.getApplicationContext();
        N3 n3M = P3.M();
        n3M.C("9.1.0");
        if (strJ != null) {
            n3M.D(strJ);
        }
        n3M.u(this.f28092g.getPackageName());
        n3M.q(lValueOf.longValue());
        n3M.B(c0380a.f28034l);
        n3M.n(Build.VERSION.SDK_INT);
        n3M.t(926300087L);
        e0(n3M, context);
        try {
            n3M.o(this.f28092g.getPackageManager().getPackageInfo(this.f28092g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error getting app version code.", th);
        }
        this.f28093h = new g0(this.f28092g, (P3) n3M.j());
        this.f28092g.getPackageName();
        this.f28079H = c0380a.f28034l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final /* synthetic */ Bundle A(String str, String str2) {
        InterfaceC2208j interfaceC2208j;
        try {
            synchronized (this.f28086a) {
                interfaceC2208j = this.f28094i;
            }
            return interfaceC2208j == null ? com.google.android.gms.internal.play_billing.Q.d(a0.f28055j, B3.SERVICE_RESET_TO_NULL) : interfaceC2208j.x1(3, this.f28092g.getPackageName(), str, str2, null);
        } catch (DeadObjectException e10) {
            return com.google.android.gms.internal.play_billing.Q.e(a0.f28055j, B3.LAUNCH_BILLING_FLOW_EXCEPTION, Y.a(e10));
        } catch (Exception e11) {
            return com.google.android.gms.internal.play_billing.Q.e(a0.f28053h, B3.LAUNCH_BILLING_FLOW_EXCEPTION, Y.a(e11));
        }
    }

    private static final String A0(int i10) {
        if (i10 == 0) {
            return "DISCONNECTED";
        }
        if (i10 != 1) {
            return i10 != 2 ? "CLOSED" : "CONNECTED";
        }
        return "CONNECTING";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler B() {
        return Looper.myLooper() == null ? this.f28090e : new Handler(Looper.myLooper());
    }

    private final L C(C1995e c1995e, B3 b10, String str, Exception exc) {
        com.google.android.gms.internal.play_billing.Q.n("BillingClient", str, exc);
        j0(b10, 7, c1995e, Y.a(exc));
        return new L(c1995e.c(), c1995e.a(), new ArrayList(), new ArrayList());
    }

    private final C1995e D(int i10) {
        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Service connection is valid. No need to re-initialize.");
        C2276w3 c2276w3D = C2286y3.D();
        c2276w3D.q(6);
        v4 v4VarC = x4.C();
        v4VarC.r(true);
        v4VarC.n(i10 > 0);
        v4VarC.o(i10);
        c2276w3D.p(v4VarC);
        r0((C2286y3) c2276w3D.j());
        return a0.f28054i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C1995e E() {
        int[] iArr = {0, 3};
        synchronized (this.f28086a) {
            for (int i10 = 0; i10 < 2; i10++) {
                if (this.f28087b == iArr[i10]) {
                    return a0.f28055j;
                }
            }
            return a0.f28053h;
        }
    }

    private final O0 F(final int i10) {
        if (this.f28079H && !z0()) {
            return G4.a(new D4() { // from class: com.android.billingclient.api.o
                @Override // com.google.android.gms.internal.play_billing.D4
                public final Object a(B4 b10) {
                    return C1992b.S0(this.f28252a, i10, b10);
                }
            });
        }
        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Already connected or not opted into auto reconnection.");
        return J0.a(a0.f28054i);
    }

    private final /* synthetic */ Object G(InterfaceC3098c interfaceC3098c, C3097b c3097b) {
        InterfaceC2208j interfaceC2208j;
        try {
            if (!y0(f0.b())) {
                B3 b10 = B3.SERVICE_CONNECTION_NOT_READY;
                C1995e c1995e = a0.f28055j;
                h0(b10, 3, c1995e);
                interfaceC3098c.a(c1995e);
            } else if (TextUtils.isEmpty(c3097b.a())) {
                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Please provide a valid purchase token.");
                B3 b11 = B3.EMPTY_PURCHASE_TOKEN;
                C1995e c1995e2 = a0.f28052g;
                h0(b11, 3, c1995e2);
                interfaceC3098c.a(c1995e2);
            } else if (this.f28101p) {
                synchronized (this.f28086a) {
                    interfaceC2208j = this.f28094i;
                }
                if (interfaceC2208j != null) {
                    String packageName = this.f28092g.getPackageName();
                    String strA = c3097b.a();
                    String str = this.f28089d;
                    long jLongValue = this.f28084M.longValue();
                    int i10 = com.google.android.gms.internal.play_billing.Q.f31560a;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.Q.c(bundle, "9.1.0", str, jLongValue);
                    Bundle bundleN2 = interfaceC2208j.n2(9, packageName, strA, bundle);
                    interfaceC3098c.a(a0.a(com.google.android.gms.internal.play_billing.Q.b(bundleN2, "BillingClient"), com.google.android.gms.internal.play_billing.Q.i(bundleN2, "BillingClient")));
                    return null;
                }
                L(interfaceC3098c, a0.f28055j, B3.SERVICE_RESET_TO_NULL, null);
            } else {
                B3 b12 = B3.API_VERSION_NOT_V9;
                C1995e c1995e3 = a0.f28046a;
                h0(b12, 3, c1995e3);
                interfaceC3098c.a(c1995e3);
            }
            return null;
        } catch (DeadObjectException e10) {
            L(interfaceC3098c, a0.f28055j, B3.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e10);
            return null;
        } catch (Exception e11) {
            L(interfaceC3098c, a0.f28053h, B3.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e11);
            return null;
        }
    }

    private final /* synthetic */ Object H(InterfaceC3105j interfaceC3105j) {
        InterfaceC2208j interfaceC2208j;
        p327x3.H h10 = null;
        try {
            if (!y0(f0.b())) {
                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Service disconnected.");
                B3 b10 = B3.SERVICE_CONNECTION_NOT_READY;
                C1995e c1995e = a0.f28055j;
                h0(b10, 13, c1995e);
                interfaceC3105j.a(c1995e, null);
            } else if (this.f28107v) {
                synchronized (this.f28086a) {
                    interfaceC2208j = this.f28094i;
                }
                if (interfaceC2208j == null) {
                    o0(interfaceC3105j, a0.f28055j, B3.SERVICE_RESET_TO_NULL, null);
                } else if (f0.j() && this.f28073B) {
                    String str = this.f28088c;
                    C2205i1 c2205i1B = d0.b(str, 24, this.f28092g, c0.GET_BILLING_CONFIG.a());
                    T2 t2C = W2.C();
                    C2227m3 c2227m3C = C2237o3.C();
                    c2227m3C.n(str);
                    t2C.n("PLAY_BILLING_LIBRARY_VERSION", (C2237o3) c2227m3C.j());
                    C2227m3 c2227m3C2 = C2237o3.C();
                    c2227m3C2.n(this.f28092g.getPackageName());
                    t2C.n("CALLING_PACKAGE", (C2237o3) c2227m3C2.j());
                    Bundle bundleA = d0.a(c2205i1B, (W2) t2C.j());
                    if (!TextUtils.isEmpty(null)) {
                        bundleA.putString("accountName", null);
                    }
                    interfaceC2208j.U(bundleA, new i0(interfaceC3105j, this.f28093h, this.f28098m));
                } else {
                    String packageName = this.f28092g.getPackageName();
                    String str2 = this.f28089d;
                    long jLongValue = this.f28084M.longValue();
                    int i10 = com.google.android.gms.internal.play_billing.Q.f31560a;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.Q.c(bundle, "9.1.0", str2, jLongValue);
                    if (!TextUtils.isEmpty(null)) {
                        bundle.putString("accountName", null);
                    }
                    interfaceC2208j.P(18, packageName, bundle, new J(interfaceC3105j, this.f28093h, this.f28098m, h10));
                }
            } else {
                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Current client doesn't support get billing config.");
                B3 b11 = B3.GET_BILLING_CONFIG_NOT_SUPPORTED;
                C1995e c1995e2 = a0.f28071z;
                h0(b11, 13, c1995e2);
                interfaceC3105j.a(c1995e2, null);
            }
        } catch (DeadObjectException e10) {
            o0(interfaceC3105j, a0.f28055j, B3.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e10);
        } catch (Exception e11) {
            o0(interfaceC3105j, a0.f28053h, B3.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e11);
        }
        return null;
    }

    private final String I(C2000j c2000j) {
        if (TextUtils.isEmpty(null)) {
            return this.f28092g.getPackageName();
        }
        return null;
    }

    private static String J() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00a6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void K(p327x3.C3111p r10, p327x3.InterfaceC3112q r11) throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r3 = r10.a()
            java.lang.String r10 = "BillingClient"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La8 android.os.DeadObjectException -> Laa
            r0.<init>()     // Catch: java.lang.Exception -> La8 android.os.DeadObjectException -> Laa
            java.lang.String r1 = "Consuming purchase with token: "
            r0.append(r1)     // Catch: java.lang.Exception -> La8 android.os.DeadObjectException -> Laa
            r0.append(r3)     // Catch: java.lang.Exception -> La8 android.os.DeadObjectException -> Laa
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> La8 android.os.DeadObjectException -> Laa
            com.google.android.gms.internal.play_billing.Q.l(r10, r0)     // Catch: java.lang.Exception -> La8 android.os.DeadObjectException -> Laa
            java.lang.Object r10 = r9.f28086a     // Catch: java.lang.Exception -> La8 android.os.DeadObjectException -> Laa
            monitor-enter(r10)     // Catch: java.lang.Exception -> La8 android.os.DeadObjectException -> Laa
            com.google.android.gms.internal.play_billing.j r0 = r9.f28094i     // Catch: java.lang.Throwable -> La1
            monitor-exit(r10)     // Catch: java.lang.Throwable -> La1
            if (r0 != 0) goto L41
            com.android.billingclient.api.e r4 = com.android.billingclient.api.a0.f28055j     // Catch: java.lang.Exception -> L39 android.os.DeadObjectException -> L3d
            com.google.android.gms.internal.play_billing.B3 r5 = com.google.android.gms.internal.play_billing.B3.SERVICE_RESET_TO_NULL     // Catch: java.lang.Exception -> L39 android.os.DeadObjectException -> L3d
            java.lang.String r6 = "Service has been reset to null."
            r7 = 0
            r1 = r9
            r2 = r11
            r1.n0(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            return
        L2f:
            r0 = move-exception
        L30:
            r10 = r0
            r7 = r10
            goto Lac
        L34:
            r0 = move-exception
        L35:
            r10 = r0
            r7 = r10
            goto Lb7
        L39:
            r0 = move-exception
            r1 = r9
        L3b:
            r2 = r11
            goto L30
        L3d:
            r0 = move-exception
            r1 = r9
        L3f:
            r2 = r11
            goto L35
        L41:
            r1 = r9
            r2 = r11
            boolean r10 = r1.f28101p     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            if (r10 == 0) goto L76
            android.content.Context r10 = r1.f28092g     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            java.lang.String r10 = r10.getPackageName()     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            boolean r11 = r1.f28101p     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            java.lang.String r4 = r1.f28089d     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            java.lang.Long r5 = r1.f28084M     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            long r5 = r5.longValue()     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            java.lang.String r7 = "9.1.0"
            android.os.Bundle r8 = new android.os.Bundle     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            r8.<init>()     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            if (r11 == 0) goto L63
            com.google.android.gms.internal.play_billing.Q.c(r8, r7, r4, r5)     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
        L63:
            r11 = 9
            android.os.Bundle r10 = r0.g1(r11, r10, r3, r8)     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            java.lang.String r11 = "RESPONSE_CODE"
            int r11 = r10.getInt(r11)     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            java.lang.String r0 = "BillingClient"
            java.lang.String r10 = com.google.android.gms.internal.play_billing.Q.i(r10, r0)     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            goto L83
        L76:
            android.content.Context r10 = r1.f28092g     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            java.lang.String r10 = r10.getPackageName()     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            r11 = 3
            int r11 = r0.G(r11, r10, r3)     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            java.lang.String r10 = ""
        L83:
            com.android.billingclient.api.e r4 = com.android.billingclient.api.a0.a(r11, r10)     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            if (r11 != 0) goto L94
            java.lang.String r10 = "BillingClient"
            java.lang.String r11 = "Successfully consumed purchase."
            com.google.android.gms.internal.play_billing.Q.l(r10, r11)     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            r2.a(r4, r3)     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            return
        L94:
            com.google.android.gms.internal.play_billing.B3 r5 = com.google.android.gms.internal.play_billing.B3.BILLING_RESULT_RECEIVED_FROM_PHONESKY     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            java.lang.String r10 = "Error consuming purchase with token. Response code: "
            java.lang.String r6 = com.android.billingclient.api.AbstractC2004n.a(r11, r10)     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            r7 = 0
            r1.n0(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
            return
        La1:
            r0 = move-exception
            r2 = r11
        La3:
            r11 = r0
            monitor-exit(r10)     // Catch: java.lang.Throwable -> La6
            throw r11     // Catch: java.lang.Exception -> L2f android.os.DeadObjectException -> L34
        La6:
            r0 = move-exception
            goto La3
        La8:
            r0 = move-exception
            goto L3b
        Laa:
            r0 = move-exception
            goto L3f
        Lac:
            com.android.billingclient.api.e r4 = com.android.billingclient.api.a0.f28053h
            com.google.android.gms.internal.play_billing.B3 r5 = com.google.android.gms.internal.play_billing.B3.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION
            java.lang.String r6 = "Error consuming purchase!"
            r1 = r9
            r1.n0(r2, r3, r4, r5, r6, r7)
            return
        Lb7:
            com.android.billingclient.api.e r4 = com.android.billingclient.api.a0.f28055j
            com.google.android.gms.internal.play_billing.B3 r5 = com.google.android.gms.internal.play_billing.B3.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION
            java.lang.String r6 = "Error consuming purchase!"
            r1 = r9
            r1.n0(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.C1992b.K(x3.p, x3.q):void");
    }

    private final void L(InterfaceC3098c interfaceC3098c, C1995e c1995e, B3 b10, Exception exc) {
        com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error in acknowledge purchase!", exc);
        j0(b10, 3, c1995e, Y.a(exc));
        interfaceC3098c.a(c1995e);
    }

    static /* bridge */ /* synthetic */ C1995e L0(Exception exc) {
        return exc instanceof DeadObjectException ? a0.f28055j : a0.f28053h;
    }

    public static /* synthetic */ void M(C1992b c1992b, InterfaceC3120z interfaceC3120z) {
        B3 b10 = B3.EXECUTE_ASYNC_TIMEOUT;
        C1995e c1995e = a0.f28056k;
        c1992b.h0(b10, 7, c1995e);
        interfaceC3120z.a(c1995e, new C2001k(com.google.android.gms.internal.play_billing.S.s(), com.google.android.gms.internal.play_billing.S.s()));
    }

    public static /* synthetic */ void N(C1992b c1992b, C1995e c1995e) {
        if (c1992b.f28091f.d() != null) {
            c1992b.f28091f.d().n(c1995e, null);
        } else {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "No valid listener is set in BroadcastManager");
        }
    }

    public static /* synthetic */ Object S0(C1992b c1992b, int i10, B4 b10) {
        c1992b.v0(new F(c1992b, b10), i10);
        return "reconnectIfNeeded";
    }

    public static /* synthetic */ Object T0(C1992b c1992b, InterfaceC3112q interfaceC3112q, C3111p c3111p) throws Throwable {
        if (c1992b.y0(f0.b())) {
            c1992b.K(c3111p, interfaceC3112q);
            return null;
        }
        B3 b10 = B3.SERVICE_CONNECTION_NOT_READY;
        C1995e c1995e = a0.f28055j;
        c1992b.h0(b10, 4, c1995e);
        interfaceC3112q.a(c1995e, c3111p.a());
        return null;
    }

    public static /* synthetic */ Object U0(C1992b c1992b, InterfaceC3120z interfaceC3120z, C2000j c2000j) {
        if (!c1992b.y0(f0.b())) {
            B3 b10 = B3.SERVICE_CONNECTION_NOT_READY;
            C1995e c1995e = a0.f28055j;
            c1992b.h0(b10, 7, c1995e);
            interfaceC3120z.a(c1995e, new C2001k(com.google.android.gms.internal.play_billing.S.s(), com.google.android.gms.internal.play_billing.S.s()));
            return null;
        }
        if (c1992b.f28106u) {
            L lG0 = c1992b.G0(c2000j);
            interfaceC3120z.a(a0.a(lG0.a(), lG0.b()), new C2001k(lG0.c(), lG0.d()));
            return null;
        }
        com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Querying product details is not supported.");
        B3 b11 = B3.PRODUCT_DETAILS_NOT_SUPPORTED;
        C1995e c1995e2 = a0.f28064s;
        c1992b.h0(b11, 7, c1995e2);
        interfaceC3120z.a(c1995e2, new C2001k(com.google.android.gms.internal.play_billing.S.s(), com.google.android.gms.internal.play_billing.S.s()));
        return null;
    }

    public static /* synthetic */ Object V0(C1992b c1992b, InterfaceC3098c interfaceC3098c, C3097b c3097b) {
        c1992b.G(interfaceC3098c, c3097b);
        return null;
    }

    static /* bridge */ /* synthetic */ void W(C1992b c1992b, int i10) {
        c1992b.f28098m = i10;
        c1992b.f28077F = i10 >= 29;
        c1992b.f28076E = i10 >= 28;
        c1992b.f28075D = i10 >= 27;
        c1992b.f28074C = i10 >= 26;
        c1992b.f28073B = i10 >= 24;
        c1992b.f28072A = i10 >= 23;
        c1992b.f28111z = i10 >= 22;
        c1992b.f28110y = i10 >= 21;
        c1992b.f28109x = i10 >= 20;
        c1992b.f28108w = i10 >= 19;
        c1992b.f28107v = i10 >= 18;
        c1992b.f28106u = i10 >= 17;
        c1992b.f28105t = i10 >= 16;
        c1992b.f28104s = i10 >= 15;
        c1992b.f28103r = i10 >= 14;
        c1992b.f28102q = i10 >= 12;
        c1992b.f28101p = i10 >= 9;
        c1992b.f28100o = i10 >= 8;
        c1992b.f28099n = i10 >= 6;
    }

    static /* bridge */ /* synthetic */ void Y(C1992b c1992b, int i10) {
        if (i10 != 0) {
            c1992b.t0(0);
            return;
        }
        synchronized (c1992b.f28086a) {
            try {
                if (c1992b.f28087b == 3) {
                    return;
                }
                c1992b.t0(2);
                y0 y0Var = c1992b.f28091f != null ? c1992b.f28091f : null;
                if (y0Var != null) {
                    y0Var.h(c1992b.f28110y);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* bridge */ /* synthetic */ boolean c0(C1992b c1992b) {
        boolean z10;
        synchronized (c1992b.f28086a) {
            z10 = true;
            if (c1992b.f28087b != 1) {
                z10 = false;
            }
        }
        return z10;
    }

    private static final void e0(N3 n10, Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                n10.A((int) (memoryInfo.totalMem / 1048576));
                n10.v(Build.BRAND);
                n10.y(Build.MODEL);
                n10.x(Build.MANUFACTURER);
                n10.w(Build.FINGERPRINT);
            }
        } catch (RuntimeException e10) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Runtime error while populating device info.", e10);
        }
    }

    private final p327x3.U f0(int i10, C1995e c1995e, B3 b10, String str, Exception exc) {
        j0(b10, 9, c1995e, Y.a(exc));
        com.google.android.gms.internal.play_billing.Q.n("BillingClient", str, exc);
        return new p327x3.U(c1995e, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x01e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x018c  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fc  */
    public final p327x3.U g0(String str, boolean z10, int i10) {
        InterfaceC2208j interfaceC2208j;
        int i11;
        int i12;
        Bundle bundleL0;
        C1995e c1995eA;
        B3 b10;
        ArrayList<String> stringArrayList;
        ArrayList<String> stringArrayList2;
        ArrayList<String> stringArrayList3;
        int i13;
        boolean z11;
        p327x3.A a10;
        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        boolean z12 = this.f28101p;
        boolean z13 = this.f28108w;
        boolean zA = this.f28078G.a();
        boolean zB = this.f28078G.b();
        long jLongValue = this.f28084M.longValue();
        Bundle bundle = new Bundle();
        com.google.android.gms.internal.play_billing.Q.c(bundle, "9.1.0", this.f28089d, jLongValue);
        if (z12 && zA) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        if (z13 && zB) {
            bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        if (z10) {
            bundle.putBoolean("includeSuspendedSubscriptions", true);
        }
        String string = null;
        do {
            try {
                synchronized (this.f28086a) {
                    interfaceC2208j = this.f28094i;
                }
                if (interfaceC2208j == null) {
                    return f0(9, a0.f28055j, B3.SERVICE_RESET_TO_NULL, "Service has been reset to null", null);
                }
                if (z10 && !this.f28074C) {
                    return f0(9, a0.f28069x, B3.INCLUDE_SUSPENDED_SUBSCRIPTIONS_NOT_SUPPORTED, "Include suspended subscriptions is not supported", null);
                }
                if (this.f28101p) {
                    if (this.f28074C) {
                        i12 = 26;
                    } else if (this.f28073B) {
                        i12 = 24;
                    } else {
                        if (this.f28108w) {
                            i12 = 19;
                        } else {
                            i11 = 9;
                        }
                        bundleL0 = interfaceC2208j.L0(i11, this.f28092g.getPackageName(), str, string, bundle);
                    }
                    i11 = i12;
                    bundleL0 = interfaceC2208j.L0(i11, this.f28092g.getPackageName(), str, string, bundle);
                } else {
                    bundleL0 = interfaceC2208j.m0(3, this.f28092g.getPackageName(), str, string);
                }
                C1995e c1995e = a0.f28053h;
                if (bundleL0 == null) {
                    com.google.android.gms.internal.play_billing.Q.m("BillingClient", String.format("%s got null owned items list", "getPurchase()"));
                    b10 = B3.NULL_OWNED_ITEMS_LIST;
                } else {
                    int iB = com.google.android.gms.internal.play_billing.Q.b(bundleL0, "BillingClient");
                    String strI = com.google.android.gms.internal.play_billing.Q.i(bundleL0, "BillingClient");
                    C1995e.a aVarD = C1995e.d();
                    aVarD.d(iB);
                    aVarD.b(strI);
                    c1995eA = aVarD.a();
                    if (iB != 0) {
                        com.google.android.gms.internal.play_billing.Q.m("BillingClient", String.format("%s failed. Response code: %s", "getPurchase()", Integer.valueOf(iB)));
                        b10 = B3.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                    } else if (bundleL0.containsKey("INAPP_PURCHASE_ITEM_LIST") && bundleL0.containsKey("INAPP_PURCHASE_DATA_LIST") && bundleL0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList4 = bundleL0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList5 = bundleL0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList6 = bundleL0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList4 == null) {
                            com.google.android.gms.internal.play_billing.Q.m("BillingClient", String.format("Bundle returned from %s contains null SKUs list.", "getPurchase()"));
                            b10 = B3.NULL_SKUS_LIST;
                        } else if (stringArrayList5 == null) {
                            com.google.android.gms.internal.play_billing.Q.m("BillingClient", String.format("Bundle returned from %s contains null purchases list.", "getPurchase()"));
                            b10 = B3.NULL_PURCHASES_LIST;
                        } else if (stringArrayList6 == null) {
                            com.google.android.gms.internal.play_billing.Q.m("BillingClient", String.format("Bundle returned from %s contains null signatures list.", "getPurchase()"));
                            b10 = B3.NULL_SIGNATURES_LIST;
                        } else {
                            c1995eA = a0.f28054i;
                            b10 = B3.REASON_UNSPECIFIED;
                        }
                    } else {
                        com.google.android.gms.internal.play_billing.Q.m("BillingClient", String.format("Bundle returned from %s doesn't contain required fields.", "getPurchase()"));
                        b10 = B3.MISSING_REQUIRED_PURCHASE_KEY;
                    }
                    if (c1995eA != a0.f28054i) {
                        return f0(9, c1995eA, b10, "Purchase bundle invalid", null);
                    }
                    stringArrayList = bundleL0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                    stringArrayList2 = bundleL0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                    stringArrayList3 = bundleL0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                    z11 = false;
                    for (i13 = 0; i13 < stringArrayList2.size(); i13++) {
                        String str2 = stringArrayList2.get(i13);
                        String str3 = stringArrayList3.get(i13);
                        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i13))));
                        try {
                            a10 = new p327x3.A(str2, str3);
                            this.f28081J.isEmpty();
                            if (TextUtils.isEmpty(a10.j())) {
                                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "BUG: empty/null token!");
                                z11 = true;
                            }
                            arrayList.add(a10);
                        } catch (JSONException e10) {
                            return f0(9, a0.f28053h, B3.ERROR_DECODING_PURCHASE_DATA, "Got an exception trying to decode the purchase!", e10);
                        }
                    }
                    if (z11) {
                        h0(B3.EMPTY_PURCHASE_TOKEN, 9, c1995e);
                    }
                    string = bundleL0.getString("INAPP_CONTINUATION_TOKEN");
                    com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
                }
                c1995eA = c1995e;
                if (c1995eA != a0.f28054i) {
                    return f0(9, c1995eA, b10, "Purchase bundle invalid", null);
                }
                stringArrayList = bundleL0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                stringArrayList2 = bundleL0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                stringArrayList3 = bundleL0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                z11 = false;
                while (i13 < stringArrayList2.size()) {
                    String str4 = stringArrayList2.get(i13);
                    String str5 = stringArrayList3.get(i13);
                    com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i13))));
                    a10 = new p327x3.A(str4, str5);
                    this.f28081J.isEmpty();
                    if (TextUtils.isEmpty(a10.j())) {
                        com.google.android.gms.internal.play_billing.Q.m("BillingClient", "BUG: empty/null token!");
                        z11 = true;
                    }
                    arrayList.add(a10);
                }
                if (z11) {
                    h0(B3.EMPTY_PURCHASE_TOKEN, 9, c1995e);
                }
                string = bundleL0.getString("INAPP_CONTINUATION_TOKEN");
                com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
            } catch (DeadObjectException e11) {
                return f0(9, a0.f28055j, B3.GET_PURCHASE_SERVICE_CALL_EXCEPTION, "Got exception trying to get purchases try to reconnect", e11);
            } catch (Exception e12) {
                return f0(9, a0.f28053h, B3.GET_PURCHASE_SERVICE_CALL_EXCEPTION, "Got exception trying to get purchases try to reconnect", e12);
            }
        } while (!TextUtils.isEmpty(string));
        return new p327x3.U(a0.f28054i, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(B3 b10, int i10, C1995e c1995e) {
        try {
            int i11 = Y.f28021a;
            p0(Y.b(b10, i10, c1995e, null, I3.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    private final void i0(B3 b10, int i10, C1995e c1995e, long j10) {
        try {
            int i11 = Y.f28021a;
            try {
                this.f28093h.i(Y.b(b10, 2, c1995e, null, I3.BROADCAST_ACTION_UNSPECIFIED), this.f28098m, j10);
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th2);
        }
    }

    private final void j0(B3 b10, int i10, C1995e c1995e, String str) {
        try {
            int i11 = Y.f28021a;
            p0(Y.b(b10, i10, c1995e, str, I3.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    private void k(Context context, p327x3.C c10, C1998h c1998h, String str, Z z10, AbstractC1991a.C0380a c0380a) {
        this.f28092g = context.getApplicationContext();
        N3 n3M = P3.M();
        n3M.C(str);
        String str2 = this.f28089d;
        if (str2 != null) {
            n3M.D(str2);
        }
        n3M.u(this.f28092g.getPackageName());
        n3M.q(this.f28084M.longValue());
        n3M.B(c0380a.f28034l);
        n3M.n(Build.VERSION.SDK_INT);
        n3M.t(926300087L);
        e0(n3M, context);
        try {
            n3M.o(this.f28092g.getPackageManager().getPackageInfo(this.f28092g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error getting app version code.", th);
        }
        if (z10 != null) {
            this.f28093h = z10;
        } else {
            this.f28093h = new g0(this.f28092g, (P3) n3M.j());
        }
        if (c10 == null) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f28091f = new y0(this.f28092g, c10, null, null, null, this.f28093h);
        this.f28078G = c1998h;
        this.f28092g.getPackageName();
        this.f28079H = c0380a.f28034l;
    }

    private final void k0(B3 b10, int i10, C1995e c1995e, long j10, boolean z10) {
        try {
            int i11 = Y.f28021a;
            q0(Y.b(b10, 2, c1995e, null, I3.BROADCAST_ACTION_UNSPECIFIED), j10, z10);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    private void l(Context context, p327x3.C c10, C1998h c1998h, p327x3.E e10, InterfaceC3113s interfaceC3113s, String str, Z z10, AbstractC1991a.C0380a c0380a) {
        this.f28092g = context.getApplicationContext();
        N3 n3M = P3.M();
        n3M.C(str);
        String str2 = this.f28089d;
        if (str2 != null) {
            n3M.D(str2);
        }
        n3M.u(this.f28092g.getPackageName());
        n3M.q(this.f28084M.longValue());
        n3M.B(c0380a.f28034l);
        n3M.n(Build.VERSION.SDK_INT);
        n3M.t(926300087L);
        e0(n3M, context);
        try {
            n3M.o(this.f28092g.getPackageManager().getPackageInfo(this.f28092g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error getting app version code.", th);
        }
        if (z10 != null) {
            this.f28093h = z10;
        } else {
            this.f28093h = new g0(this.f28092g, (P3) n3M.j());
        }
        if (c10 == null) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f28091f = new y0(this.f28092g, c10, null, e10, interfaceC3113s, this.f28093h);
        this.f28078G = c1998h;
        this.f28080I = e10 != null;
        this.f28079H = c0380a.f28034l;
    }

    private final void l0(B3 b10, int i10, C1995e c1995e, String str, long j10, boolean z10) {
        try {
            int i11 = Y.f28021a;
            q0(Y.b(b10, 2, c1995e, str, I3.BROADCAST_ACTION_UNSPECIFIED), j10, z10);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    public static /* synthetic */ Object m(C1992b c1992b, InterfaceC3105j interfaceC3105j) {
        c1992b.H(interfaceC3105j);
        return null;
    }

    private void m0(int i10) {
        try {
            int i11 = Y.f28021a;
            r0(Y.c(i10, I3.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    private final void n0(InterfaceC3112q interfaceC3112q, String str, C1995e c1995e, B3 b10, String str2, Exception exc) {
        com.google.android.gms.internal.play_billing.Q.n("BillingClient", str2, exc);
        j0(b10, 4, c1995e, Y.a(exc));
        interfaceC3112q.a(c1995e, str);
    }

    private final void o0(InterfaceC3105j interfaceC3105j, C1995e c1995e, B3 b10, Exception exc) {
        com.google.android.gms.internal.play_billing.Q.n("BillingClient", "getBillingConfig got an exception.", exc);
        j0(b10, 13, c1995e, Y.a(exc));
        interfaceC3105j.a(c1995e, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p0(C2266u3 c2266u3) {
        try {
            this.f28093h.l(c2266u3, this.f28098m);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    private final void q0(C2266u3 c2266u3, long j10, boolean z10) {
        try {
            this.f28093h.f(c2266u3, this.f28098m, j10, z10);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    static Future r(Callable callable, long j10, final Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            final Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new Runnable() { // from class: x3.G
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = futureSubmit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable2 = runnable;
                    future.cancel(true);
                    Q.m("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }, (long) (j10 * 0.95d));
            return futureSubmit;
        } catch (Exception e10) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Async task throws exception!", e10);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0(C2286y3 c2286y3) {
        try {
            this.f28093h.g(c2286y3, this.f28098m);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    public static /* synthetic */ void s(C1992b c1992b, InterfaceC3112q interfaceC3112q, C3111p c3111p) {
        B3 b10 = B3.EXECUTE_ASYNC_TIMEOUT;
        C1995e c1995e = a0.f28056k;
        c1992b.h0(b10, 4, c1995e);
        interfaceC3112q.a(c1995e, c3111p.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0(B3 b10, C1995e c1995e, int i10) {
        try {
            int i11 = Y.f28021a;
            C2256s3 c2256s3 = (C2256s3) Y.b(b10, 6, c1995e, null, I3.BROADCAST_ACTION_UNSPECIFIED).s();
            v4 v4VarC = x4.C();
            v4VarC.n(i10 > 0);
            v4VarC.o(i10);
            c2256s3.q(v4VarC);
            p0((C2266u3) c2256s3.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    public static /* synthetic */ void t(C1992b c1992b, p327x3.B b10) {
        B3 b11 = B3.EXECUTE_ASYNC_TIMEOUT;
        C1995e c1995e = a0.f28056k;
        c1992b.h0(b11, 9, c1995e);
        b10.a(c1995e, com.google.android.gms.internal.play_billing.S.s());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t0(int i10) {
        synchronized (this.f28086a) {
            try {
                if (this.f28087b == 3) {
                    return;
                }
                com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Setting clientState from " + A0(this.f28087b) + " to " + A0(i10));
                this.f28087b = i10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void u(C1992b c1992b, InterfaceC3105j interfaceC3105j) {
        B3 b10 = B3.EXECUTE_ASYNC_TIMEOUT;
        C1995e c1995e = a0.f28056k;
        c1992b.h0(b10, 13, c1995e);
        interfaceC3105j.a(c1995e, null);
    }

    private final synchronized void u0() {
        ExecutorService executorService = this.f28083L;
        if (executorService != null) {
            executorService.shutdownNow();
            this.f28083L = null;
        }
    }

    public static /* synthetic */ void v(C1992b c1992b, InterfaceC3098c interfaceC3098c) {
        B3 b10 = B3.EXECUTE_ASYNC_TIMEOUT;
        C1995e c1995e = a0.f28056k;
        c1992b.h0(b10, 3, c1995e);
        interfaceC3098c.a(c1995e);
    }

    private final void v0(InterfaceC3104i interfaceC3104i, int i10) {
        B3 b10;
        C1995e c1995eD;
        C1995e c1995e;
        synchronized (this.f28086a) {
            try {
                if (z0()) {
                    c1995eD = D(i10);
                } else {
                    if (this.f28087b == 1) {
                        com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Client is already in the process of connecting to billing service.");
                        B3 b11 = B3.BILLING_CLIENT_CONNECTING;
                        c1995e = a0.f28049d;
                        s0(b11, c1995e, i10);
                    } else if (this.f28087b == 3) {
                        com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                        B3 b12 = B3.BILLING_CLIENT_CLOSED;
                        c1995e = a0.f28055j;
                        s0(b12, c1995e, i10);
                    } else {
                        t0(1);
                        if (i10 == 0) {
                            this.f28082K = interfaceC3104i;
                            i10 = 0;
                        }
                        w0();
                        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Starting in-app billing setup.");
                        this.f28095j = new I(this, interfaceC3104i, i10, null);
                        this.f28095j.f();
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage("com.android.vending");
                        List<ResolveInfo> listQueryIntentServices = this.f28092g.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            b10 = B3.INTENT_SERVICE_NOT_FOUND;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                    b10 = B3.INVALID_PHONESKY_PACKAGE;
                                    com.google.android.gms.internal.play_billing.Q.m("BillingClient", "The device doesn't have valid Play Store.");
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.f28088c);
                                    synchronized (this.f28086a) {
                                        try {
                                            if (this.f28087b == 2) {
                                                c1995eD = D(i10);
                                            } else if (this.f28087b != 1) {
                                                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                                B3 b13 = B3.BILLING_CLIENT_TRANSITIONED_OUT_OF_CONNECTING;
                                                c1995e = a0.f28055j;
                                                s0(b13, c1995e, i10);
                                            } else {
                                                I i11 = this.f28095j;
                                                if ((i10 <= 0 || Build.VERSION.SDK_INT < 29) ? this.f28092g.bindService(intent2, i11, 1) : this.f28092g.bindService(intent2, 1, q(), i11)) {
                                                    com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Service was bonded successfully.");
                                                    c1995eD = null;
                                                } else {
                                                    b10 = B3.BILLING_SERVICE_BLOCKED;
                                                    com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Connection to Billing service is blocked.");
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            } else {
                                b10 = B3.INVALID_PHONESKY_PACKAGE;
                                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        }
                        t0(0);
                        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Billing service unavailable on device.");
                        C1995e c1995e2 = a0.f28047b;
                        s0(b10, c1995e2, i10);
                        c1995eD = c1995e2;
                    }
                    c1995eD = c1995e;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c1995eD != null) {
            interfaceC3104i.a(c1995eD);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w0() {
        synchronized (this.f28086a) {
            if (this.f28095j != null) {
                try {
                    this.f28092g.unbindService(this.f28095j);
                    this.f28094i = null;
                    this.f28095j = null;
                } catch (Throwable th) {
                    try {
                        com.google.android.gms.internal.play_billing.Q.n("BillingClient", "There was an exception while unbinding service!", th);
                        this.f28094i = null;
                        this.f28095j = null;
                    } catch (Throwable th2) {
                        this.f28094i = null;
                        this.f28095j = null;
                        throw th2;
                    }
                }
            }
        }
    }

    private final boolean x0(long j10) {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                j10 = 0;
            }
            C1995e c1995e = (C1995e) F(1).get(j10, TimeUnit.MILLISECONDS);
            if (c1995e.c() == 0) {
                com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Reconnection succeeded with result: " + c1995e.c());
            } else {
                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Reconnection failed with result: " + c1995e.c());
            }
        } catch (Exception e10) {
            if (e10 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error during reconnection attempt: ", e10);
        }
        return z0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean y0(long j10) {
        com.google.android.gms.internal.play_billing.D dB = com.google.android.gms.internal.play_billing.D.b(this.f28085N);
        int iA = f0.a();
        long jA = j10;
        for (int i10 = 1; i10 <= iA; i10++) {
            try {
                long jMax = Math.max(0L, jA);
                if (jMax <= 0) {
                    com.google.android.gms.internal.play_billing.Q.m("BillingClient", "No time remaining for reconnection attempt.");
                    return z0();
                }
                C1995e c1995e = (C1995e) F(i10).get(jMax, TimeUnit.MILLISECONDS);
                if (c1995e.c() == 0) {
                    com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Reconnection succeeded with result: " + c1995e.c());
                    return z0();
                }
                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Reconnection failed with result: " + c1995e.c());
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                jA = j10 - dB.a(timeUnit);
                long jPow = ((long) Math.pow(2.0d, i10 - 1)) * 1000;
                if (jA < jPow) {
                    com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return z0();
                }
                if (i10 < iA && jPow > 0) {
                    try {
                        Thread.sleep(jPow);
                        jA = j10 - dB.a(timeUnit);
                    } catch (InterruptedException e10) {
                        Thread.currentThread().interrupt();
                        com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error sleeping during reconnection attempt: ", e10);
                    }
                }
            } catch (Exception e11) {
                if (e11 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error during reconnection attempt: ", e11);
            }
        }
        com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Max retries reached.");
        return z0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final /* synthetic */ Bundle z(int i10, String str, String str2, C1994d c1994d, Bundle bundle) {
        InterfaceC2208j interfaceC2208j;
        try {
            synchronized (this.f28086a) {
                interfaceC2208j = this.f28094i;
            }
            return interfaceC2208j == null ? com.google.android.gms.internal.play_billing.Q.d(a0.f28055j, B3.SERVICE_RESET_TO_NULL) : interfaceC2208j.D0(i10, this.f28092g.getPackageName(), str, str2, null, bundle);
        } catch (DeadObjectException e10) {
            return com.google.android.gms.internal.play_billing.Q.e(a0.f28055j, B3.LAUNCH_BILLING_FLOW_EXCEPTION, Y.a(e10));
        } catch (Exception e11) {
            return com.google.android.gms.internal.play_billing.Q.e(a0.f28053h, B3.LAUNCH_BILLING_FLOW_EXCEPTION, Y.a(e11));
        }
    }

    private final boolean z0() {
        boolean z10;
        synchronized (this.f28086a) {
            try {
                z10 = false;
                if (this.f28087b == 2 && this.f28094i != null && this.f28095j != null) {
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    final L G0(C2000j c2000j) {
        InterfaceC2208j interfaceC2208j;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strC = c2000j.c();
        com.google.android.gms.internal.play_billing.S sB = c2000j.b();
        int size = sB.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 20;
            ArrayList<C2000j.b> arrayList3 = new ArrayList(sB.subList(i10, i11 > size ? size : i11));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i12 = 0; i12 < size2; i12++) {
                arrayList4.add(((C2000j.b) arrayList3.get(i12)).c());
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str = this.f28088c;
            bundle.putString("playBillingLibraryVersion", str);
            try {
                synchronized (this.f28086a) {
                    interfaceC2208j = this.f28094i;
                }
                if (interfaceC2208j == null) {
                    return C(a0.f28055j, B3.SERVICE_RESET_TO_NULL, "Service has been reset to null.", null);
                }
                boolean z10 = this.f28108w && this.f28078G.b();
                I(c2000j);
                I(c2000j);
                I(c2000j);
                I(c2000j);
                C2155a c2155aA = C2155a.a(z10, true, true, true, false, true);
                Bundle bundleG2 = interfaceC2208j.g2(true != this.f28109x ? 17 : 20, this.f28092g.getPackageName(), strC, bundle, com.google.android.gms.internal.play_billing.Q.g(str, this.f28089d, arrayList3, null, null, c2155aA, this.f28084M.longValue()));
                if (bundleG2 == null) {
                    return C(a0.f28036B, B3.NULL_BUNDLE_FROM_GET_SKU_DETAILS_SERVICE_CALL, "queryProductDetailsAsync got empty product details response.", null);
                }
                if (!bundleG2.containsKey("DETAILS_LIST")) {
                    int iB = com.google.android.gms.internal.play_billing.Q.b(bundleG2, "BillingClient");
                    String strI = com.google.android.gms.internal.play_billing.Q.i(bundleG2, "BillingClient");
                    return iB != 0 ? C(a0.a(iB, strI), B3.BILLING_RESULT_RECEIVED_FROM_PHONESKY, AbstractC2004n.a(iB, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : C(a0.a(6, strI), B3.MISSING_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                }
                ArrayList<String> stringArrayList = bundleG2.getStringArrayList("DETAILS_LIST");
                if (stringArrayList == null) {
                    return C(a0.f28036B, B3.NULL_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "queryProductDetailsAsync got null response list", null);
                }
                ArrayList arrayList5 = new ArrayList();
                int size3 = stringArrayList.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    try {
                        C1999i c1999i = new C1999i(stringArrayList.get(i13));
                        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Got product details: ".concat(c1999i.toString()));
                        arrayList5.add(c1999i);
                    } catch (JSONException e10) {
                        return C(a0.a(6, "Error trying to decode SkuDetails."), B3.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e10);
                    }
                }
                ArrayList<String> stringArrayList2 = bundleG2.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                new ArrayList();
                try {
                    ArrayList arrayList6 = new ArrayList();
                    if (stringArrayList2 == null) {
                        for (C2000j.b bVar : arrayList3) {
                            Iterator it = arrayList5.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    arrayList6.add(new C2002l(new JSONObject().put("productId", bVar.c()).put("type", bVar.d()).put("statusCode", 0).toString()));
                                    break;
                                }
                                C1999i c1999i2 = (C1999i) it.next();
                                if (bVar.c().equals(c1999i2.e()) && bVar.d().equals(c1999i2.f())) {
                                    break;
                                }
                            }
                        }
                    } else {
                        Iterator<String> it2 = stringArrayList2.iterator();
                        while (it2.hasNext()) {
                            C2002l c2002l = new C2002l(it2.next());
                            com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Got unfetchedProduct: ".concat(c2002l.toString()));
                            arrayList6.add(c2002l);
                        }
                    }
                    arrayList.addAll(arrayList5);
                    arrayList2.addAll(arrayList6);
                    i10 = i11;
                } catch (JSONException e11) {
                    return C(a0.a(6, "Error trying to decode SkuDetails."), B3.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e11);
                }
            } catch (DeadObjectException e12) {
                return C(a0.f28055j, B3.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e12);
            } catch (Exception e13) {
                return C(a0.f28053h, B3.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e13);
            }
        }
        return new L(0, "", arrayList, arrayList2);
    }

    final Z J0() {
        return this.f28093h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final C1995e M0(final C1995e c1995e) {
        if (Thread.interrupted()) {
            return c1995e;
        }
        this.f28090e.post(new Runnable() { // from class: com.android.billingclient.api.t
            @Override // java.lang.Runnable
            public final void run() {
                C1992b.N(this.f28273q, c1995e);
            }
        });
        return c1995e;
    }

    @Override // com.android.billingclient.api.AbstractC1991a
    public void a(final C3097b c3097b, final InterfaceC3098c interfaceC3098c) {
        if (r(new Callable() { // from class: com.android.billingclient.api.s
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1992b.V0(this.f28270a, interfaceC3098c, c3097b);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.u
            @Override // java.lang.Runnable
            public final void run() {
                C1992b.v(this.f28275q, interfaceC3098c);
            }
        }, B(), q()) == null) {
            C1995e c1995eE = E();
            h0(B3.MISSING_RESULT_FROM_EXECUTE_ASYNC, 3, c1995eE);
            interfaceC3098c.a(c1995eE);
        }
    }

    public final void a0(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.f28090e.post(runnable);
        }
    }

    @Override // com.android.billingclient.api.AbstractC1991a
    public void b(final C3111p c3111p, final InterfaceC3112q interfaceC3112q) {
        if (r(new Callable() { // from class: com.android.billingclient.api.x
            @Override // java.util.concurrent.Callable
            public final Object call() throws Throwable {
                C1992b.T0(this.f28281a, interfaceC3112q, c3111p);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.y
            @Override // java.lang.Runnable
            public final void run() {
                C1992b.s(this.f28287q, interfaceC3112q, c3111p);
            }
        }, B(), q()) == null) {
            C1995e c1995eE = E();
            h0(B3.MISSING_RESULT_FROM_EXECUTE_ASYNC, 4, c1995eE);
            interfaceC3112q.a(c1995eE, c3111p.a());
        }
    }

    @Override // com.android.billingclient.api.AbstractC1991a
    public void c() {
        m0(12);
        synchronized (this.f28086a) {
            try {
                if (this.f28091f != null) {
                    this.f28091f.g();
                    try {
                        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Unbinding from service.");
                        w0();
                    } catch (Throwable th) {
                        com.google.android.gms.internal.play_billing.Q.n("BillingClient", "There was an exception while unbinding from the service while ending connection!", th);
                    }
                    try {
                        u0();
                        t0(3);
                    } catch (Throwable th2) {
                        try {
                            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "There was an exception while shutting down the executor service while ending connection!", th2);
                            t0(3);
                        } catch (Throwable th3) {
                            t0(3);
                            this.f28082K = null;
                            throw th3;
                        }
                    }
                    this.f28082K = null;
                } else {
                    com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Unbinding from service.");
                    w0();
                    u0();
                    t0(3);
                    this.f28082K = null;
                }
            } catch (Throwable th4) {
                com.google.android.gms.internal.play_billing.Q.n("BillingClient", "There was an exception while shutting down broadcast manager while ending connection!", th4);
            }
            throw th;
        }
    }

    @Override // com.android.billingclient.api.AbstractC1991a
    public void d(C3115u c3115u, final InterfaceC3105j interfaceC3105j) {
        if (r(new Callable() { // from class: com.android.billingclient.api.v
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1992b.m(this.f28277a, interfaceC3105j);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.w
            @Override // java.lang.Runnable
            public final void run() {
                C1992b.u(this.f28279q, interfaceC3105j);
            }
        }, B(), q()) == null) {
            C1995e c1995eE = E();
            h0(B3.MISSING_RESULT_FROM_EXECUTE_ASYNC, 13, c1995eE);
            interfaceC3105j.a(c1995eE, null);
        }
    }

    @Override // com.android.billingclient.api.AbstractC1991a
    public final boolean e() {
        if (this.f28079H) {
            return true;
        }
        return z0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.android.billingclient.api.b] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v0, types: [long] */
    /* JADX WARN: Type inference failed for: r6v1, types: [long] */
    @Override // com.android.billingclient.api.AbstractC1991a
    public C1995e f(Activity activity, C1994d c1994d) {
        boolean zG;
        long j10;
        Future futureR;
        ?? r10;
        ?? r11;
        ?? r12;
        B3 b3A;
        Object obj;
        boolean z10;
        int i10;
        long jNextLong = new Random().nextLong();
        if (this.f28091f == null || this.f28091f.d() == null) {
            B3 b10 = B3.MISSING_LISTENER;
            C1995e c1995e = a0.f28039E;
            i0(b10, 2, c1995e, jNextLong);
            return c1995e;
        }
        c1994d.a();
        if (!x0(f0.c())) {
            B3 b11 = B3.SERVICE_CONNECTION_NOT_READY;
            C1995e c1995e2 = a0.f28055j;
            i0(b11, 2, c1995e2, jNextLong);
            M0(c1995e2);
            return c1995e2;
        }
        synchronized (this.f28086a) {
            try {
                zG = this.f28095j != null ? this.f28095j.g() : false;
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayListL = c1994d.l();
        List listM = c1994d.m();
        String string = null;
        android.support.v4.media.session.b.a(com.google.android.gms.internal.play_billing.Y.a(arrayListL, null));
        C1994d.b bVar = (C1994d.b) com.google.android.gms.internal.play_billing.Y.a(listM, null);
        final String strE = bVar.c().e();
        final String strF = bVar.c().f();
        if (strF.equals("subs") && !this.f28096k) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Current client doesn't support subscriptions.");
            B3 b12 = B3.SUBSCRIPTIONS_NOT_SUPPORTED;
            C1995e c1995e3 = a0.f28057l;
            k0(b12, 2, c1995e3, jNextLong, zG);
            M0(c1995e3);
            return c1995e3;
        }
        if (c1994d.w() && !this.f28099n) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Current client doesn't support extra params for buy intent.");
            B3 b13 = B3.EXTRA_PARAMS_NOT_SUPPORTED;
            C1995e c1995e4 = a0.f28051f;
            k0(b13, 2, c1995e4, jNextLong, zG);
            M0(c1995e4);
            return c1995e4;
        }
        if (arrayListL.size() > 1 && !this.f28105t) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Current client doesn't support multi-item purchases.");
            B3 b14 = B3.MULTI_ITEM_NOT_SUPPORTED;
            C1995e c1995e5 = a0.f28061p;
            k0(b14, 2, c1995e5, jNextLong, zG);
            M0(c1995e5);
            return c1995e5;
        }
        if (!listM.isEmpty() && !this.f28106u) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Current client doesn't support purchases with ProductDetails.");
            B3 b15 = B3.PRODUCT_DETAILS_NOT_SUPPORTED;
            C1995e c1995e6 = a0.f28064s;
            k0(b15, 2, c1995e6, jNextLong, zG);
            M0(c1995e6);
            return c1995e6;
        }
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            String strD = ((C1994d.b) it.next()).d();
            if (strD != null && strD.contains(":") && !this.f28076E) {
                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Current Play Store version doesn't support gift code purchase.");
                B3 b16 = B3.GIFT_CODE_PURCHASE_NOT_SUPPORTED;
                C1995e c1995e7 = a0.f28063r;
                k0(b16, 2, c1995e7, jNextLong, zG);
                M0(c1995e7);
                return c1995e7;
            }
        }
        C1995e c1995eF = c1994d.f();
        if (c1995eF != a0.f28054i) {
            k0(B3.INVALID_BILLING_FLOW_PARAMS, 2, c1995eF, jNextLong, zG);
            M0(c1995eF);
            return c1995eF;
        }
        boolean z11 = zG;
        if (this.f28099n) {
            long j11 = jNextLong;
            final Bundle bundleF = com.google.android.gms.internal.play_billing.Q.f(c1994d, this.f28101p, this.f28108w, this.f28078G.a(), this.f28078G.b(), this.f28080I, this.f28088c, this.f28089d, this.f28084M.longValue(), this.f28092g.getPackageName(), j11);
            if (arrayListL.isEmpty()) {
                ArrayList<String> arrayList = new ArrayList<>(listM.size() - 1);
                ArrayList<String> arrayList2 = new ArrayList<>(listM.size() - 1);
                ArrayList<String> arrayList3 = new ArrayList<>();
                ArrayList<String> arrayList4 = new ArrayList<>();
                ArrayList<String> arrayList5 = new ArrayList<>();
                ArrayList<Integer> arrayList6 = new ArrayList<>();
                for (int i11 = 0; i11 < listM.size(); i11++) {
                    C1994d.b bVar2 = (C1994d.b) listM.get(i11);
                    C1999i c1999iC = bVar2.c();
                    if (!c1999iC.j().isEmpty()) {
                        arrayList3.add(c1999iC.j());
                    }
                    String strD2 = bVar2.d();
                    arrayList4.add(strD2);
                    String strK = c1999iC.k(strD2);
                    if (!TextUtils.isEmpty(strK)) {
                        arrayList5.add(strK);
                    }
                    if (i11 > 0) {
                        arrayList.add(((C1994d.b) listM.get(i11)).c().e());
                        arrayList2.add(((C1994d.b) listM.get(i11)).c().f());
                    }
                }
                bundleF.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList4);
                if (!arrayList6.isEmpty()) {
                    bundleF.putIntegerArrayList("autoPayBalanceThresholdList", arrayList6);
                }
                if (!arrayList3.isEmpty()) {
                    bundleF.putStringArrayList("skuDetailsTokens", arrayList3);
                }
                if (!arrayList5.isEmpty()) {
                    bundleF.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList5);
                }
                if (!arrayList.isEmpty()) {
                    bundleF.putStringArrayList("additionalSkus", arrayList);
                    bundleF.putStringArrayList("additionalSkuTypes", arrayList2);
                }
            } else {
                ArrayList<String> arrayList7 = new ArrayList<>();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                Iterator it2 = arrayListL.iterator();
                if (it2.hasNext()) {
                    android.support.v4.media.session.b.a(it2.next());
                    throw null;
                }
                if (!arrayList7.isEmpty()) {
                    bundleF.putStringArrayList("skuDetailsTokens", arrayList7);
                }
                if (arrayListL.size() > 1) {
                    ArrayList<String> arrayList8 = new ArrayList<>(arrayListL.size() - 1);
                    ArrayList<String> arrayList9 = new ArrayList<>(arrayListL.size() - 1);
                    if (arrayListL.size() > 1) {
                        android.support.v4.media.session.b.a(arrayListL.get(1));
                        throw null;
                    }
                    bundleF.putStringArrayList("additionalSkus", arrayList8);
                    bundleF.putStringArrayList("additionalSkuTypes", arrayList9);
                }
            }
            if (bundleF.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.f28103r) {
                B3 b17 = B3.OFFER_ID_TOKEN_NOT_SUPPORTED;
                C1995e c1995e8 = a0.f28062q;
                k0(b17, 2, c1995e8, j11, z11);
                M0(c1995e8);
                return c1995e8;
            }
            if (TextUtils.isEmpty(bVar.c().i())) {
                z10 = false;
            } else {
                bundleF.putString("skuPackageName", bVar.c().i());
                z10 = true;
            }
            if (!TextUtils.isEmpty(null)) {
                bundleF.putString("accountName", null);
            }
            Intent intent = activity.getIntent();
            if (intent == null) {
                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Activity's intent is null.");
            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                bundleF.putString("proxyPackage", stringExtra);
                try {
                    bundleF.putString("proxyPackageVersion", this.f28092g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                } catch (PackageManager.NameNotFoundException unused) {
                    bundleF.putString("proxyPackageVersion", "package not found");
                }
            }
            if (this.f28076E) {
                i10 = 28;
            } else if (this.f28106u && !listM.isEmpty()) {
                i10 = 17;
            } else if (this.f28104s && z10) {
                i10 = 15;
            } else {
                i10 = this.f28101p ? 9 : 6;
            }
            final int i12 = i10;
            final C1994d c1994d2 = c1994d;
            futureR = r(new Callable() { // from class: com.android.billingclient.api.q
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f28258a.z(i12, strE, strF, c1994d2, bundleF);
                }
            }, 5000L, null, this.f28090e, q());
            r10 = c1994d2;
            j10 = j11;
        } else {
            j10 = jNextLong;
            futureR = r(new Callable() { // from class: com.android.billingclient.api.r
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f28267a.A(strE, strF);
                }
            }, 5000L, null, this.f28090e, q());
            r10 = jNextLong;
        }
        try {
            if (futureR == null) {
                try {
                    B3 b18 = B3.MISSING_RESULT_FROM_EXECUTE_ASYNC;
                    C1995e c1995e9 = a0.f28048c;
                    k0(b18, 2, c1995e9, j10, z11);
                    M0(c1995e9);
                    return c1995e9;
                } catch (CancellationException e10) {
                    e = e10;
                    r12 = j10;
                    com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    B3 b19 = B3.LAUNCH_BILLING_FLOW_TIMEOUT;
                    C1995e c1995e10 = a0.f28056k;
                    l0(b19, 2, c1995e10, Y.a(e), r12, z11);
                    M0(c1995e10);
                    return c1995e10;
                } catch (TimeoutException e11) {
                    e = e11;
                    r12 = j10;
                    com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    B3 b110 = B3.LAUNCH_BILLING_FLOW_TIMEOUT;
                    C1995e c1995e11 = a0.f28056k;
                    l0(b110, 2, c1995e11, Y.a(e), r12, z11);
                    M0(c1995e11);
                    return c1995e11;
                } catch (Exception e12) {
                    e = e12;
                    r11 = j10;
                    com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                    B3 b20 = B3.LAUNCH_BILLING_FLOW_EXCEPTION;
                    C1995e c1995e12 = a0.f28055j;
                    l0(b20, 2, c1995e12, Y.a(e), r11, z11);
                    M0(c1995e12);
                    return c1995e12;
                }
            }
            long j12 = j10;
            Bundle bundle = (Bundle) futureR.get(5000L, TimeUnit.MILLISECONDS);
            int iB = com.google.android.gms.internal.play_billing.Q.b(bundle, "BillingClient");
            String strI = com.google.android.gms.internal.play_billing.Q.i(bundle, "BillingClient");
            if (iB == 0) {
                Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                intent2.putExtra("BUY_INTENT", (PendingIntent) bundle.getParcelable("BUY_INTENT"));
                intent2.putExtra("billingClientTransactionId", j12);
                intent2.putExtra("wasServiceAutoReconnected", z11);
                activity.startActivity(intent2);
                return a0.f28054i;
            }
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", AbstractC2004n.a(iB, "Unable to buy item, Error response code: "));
            C1995e c1995eA = a0.a(iB, strI);
            try {
                if (bundle == null || (obj = bundle.get("LOG_REASON")) == null) {
                    b3A = B3.REASON_UNSPECIFIED;
                } else if (obj instanceof Integer) {
                    b3A = B3.a(((Integer) obj).intValue());
                } else {
                    com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                    b3A = B3.REASON_UNSPECIFIED;
                }
            } catch (Throwable th2) {
                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th2.getMessage())));
                b3A = B3.REASON_UNSPECIFIED;
            }
            if (b3A == B3.REASON_UNSPECIFIED) {
                b3A = B3.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            }
            B3 b21 = b3A;
            if (bundle != null) {
                try {
                    string = bundle.getString("ADDITIONAL_LOG_DETAILS");
                } catch (Throwable th3) {
                    com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th3.getMessage())));
                }
            }
            try {
                l0(b21, 2, c1995eA, string, j12, z11);
                M0(c1995eA);
                return c1995eA;
            } catch (CancellationException e13) {
                e = e13;
                r12 = j12;
                z11 = z11;
                com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                B3 b111 = B3.LAUNCH_BILLING_FLOW_TIMEOUT;
                C1995e c1995e13 = a0.f28056k;
                l0(b111, 2, c1995e13, Y.a(e), r12, z11);
                M0(c1995e13);
                return c1995e13;
            } catch (TimeoutException e14) {
                e = e14;
                r12 = j12;
                z11 = z11;
                com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                B3 b112 = B3.LAUNCH_BILLING_FLOW_TIMEOUT;
                C1995e c1995e14 = a0.f28056k;
                l0(b112, 2, c1995e14, Y.a(e), r12, z11);
                M0(c1995e14);
                return c1995e14;
            } catch (Exception e15) {
                e = e15;
                r11 = j12;
                z11 = z11;
                com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                B3 b22 = B3.LAUNCH_BILLING_FLOW_EXCEPTION;
                C1995e c1995e15 = a0.f28055j;
                l0(b22, 2, c1995e15, Y.a(e), r11, z11);
                M0(c1995e15);
                return c1995e15;
            }
        } catch (CancellationException e16) {
            e = e16;
            r12 = r10;
        } catch (TimeoutException e17) {
            e = e17;
            r12 = r10;
        } catch (Exception e18) {
            e = e18;
            r11 = r10;
        }
    }

    @Override // com.android.billingclient.api.AbstractC1991a
    public void h(final C2000j c2000j, final InterfaceC3120z interfaceC3120z) {
        if (r(new Callable() { // from class: com.android.billingclient.api.z
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1992b.U0(this.f28299a, interfaceC3120z, c2000j);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.A
            @Override // java.lang.Runnable
            public final void run() {
                C1992b.M(this.f27943q, interfaceC3120z);
            }
        }, B(), q()) == null) {
            C1995e c1995eE = E();
            h0(B3.MISSING_RESULT_FROM_EXECUTE_ASYNC, 7, c1995eE);
            interfaceC3120z.a(c1995eE, new C2001k(com.google.android.gms.internal.play_billing.S.s(), com.google.android.gms.internal.play_billing.S.s()));
        }
    }

    @Override // com.android.billingclient.api.AbstractC1991a
    public final void i(p327x3.D d10, final p327x3.B b10) {
        if (r(new C(this, b10, d10.c(), d10.a()), 30000L, new Runnable() { // from class: com.android.billingclient.api.p
            @Override // java.lang.Runnable
            public final void run() {
                C1992b.t(this.f28255q, b10);
            }
        }, B(), q()) == null) {
            C1995e c1995eE = E();
            h0(B3.MISSING_RESULT_FROM_EXECUTE_ASYNC, 9, c1995eE);
            b10.a(c1995eE, com.google.android.gms.internal.play_billing.S.s());
        }
    }

    @Override // com.android.billingclient.api.AbstractC1991a
    public void j(InterfaceC3104i interfaceC3104i) {
        v0(interfaceC3104i, 0);
    }

    final synchronized ExecutorService q() {
        try {
            if (this.f28083L == null) {
                this.f28083L = Executors.newFixedThreadPool(com.google.android.gms.internal.play_billing.Q.f31560a, new B(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f28083L;
    }

    C1992b(String str, C1998h c1998h, Context context, p327x3.Q q10, Z z10, ExecutorService executorService, AbstractC1991a.C0380a c0380a) {
        this.f28086a = new Object();
        this.f28087b = 0;
        this.f28090e = new Handler(Looper.getMainLooper());
        this.f28098m = 0;
        this.f28081J = com.google.android.gms.internal.play_billing.X.s();
        Long lValueOf = Long.valueOf(new Random().nextLong());
        this.f28084M = lValueOf;
        this.f28085N = AbstractC2267v.a();
        this.f28088c = "9.1.0";
        String strJ = J();
        this.f28089d = strJ;
        this.f28092g = context.getApplicationContext();
        N3 n3M = P3.M();
        n3M.C("9.1.0");
        if (strJ != null) {
            n3M.D(strJ);
        }
        n3M.u(this.f28092g.getPackageName());
        n3M.q(lValueOf.longValue());
        n3M.B(c0380a.f28034l);
        n3M.n(Build.VERSION.SDK_INT);
        n3M.t(926300087L);
        e0(n3M, context);
        try {
            n3M.o(this.f28092g.getPackageManager().getPackageInfo(this.f28092g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error getting app version code.", th);
        }
        this.f28093h = new g0(this.f28092g, (P3) n3M.j());
        com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f28091f = new y0(this.f28092g, null, null, null, null, this.f28093h);
        this.f28078G = c1998h;
        this.f28092g.getPackageName();
        this.f28079H = c0380a.f28034l;
    }

    C1992b(String str, C1998h c1998h, Context context, p327x3.C c10, Z z10, ExecutorService executorService, AbstractC1991a.C0380a c0380a) {
        this.f28086a = new Object();
        this.f28087b = 0;
        this.f28090e = new Handler(Looper.getMainLooper());
        this.f28098m = 0;
        this.f28081J = com.google.android.gms.internal.play_billing.X.s();
        this.f28084M = Long.valueOf(new Random().nextLong());
        this.f28085N = AbstractC2267v.a();
        this.f28088c = "9.1.0";
        this.f28089d = J();
        k(context, c10, c1998h, "9.1.0", null, c0380a);
    }

    C1992b(String str, C1998h c1998h, Context context, p327x3.C c10, p327x3.E e10, InterfaceC3113s interfaceC3113s, Z z10, ExecutorService executorService, AbstractC1991a.C0380a c0380a) {
        this.f28086a = new Object();
        this.f28087b = 0;
        this.f28090e = new Handler(Looper.getMainLooper());
        this.f28098m = 0;
        this.f28081J = com.google.android.gms.internal.play_billing.X.s();
        this.f28084M = Long.valueOf(new Random().nextLong());
        this.f28085N = AbstractC2267v.a();
        this.f28088c = "9.1.0";
        this.f28089d = J();
        l(context, c10, c1998h, e10, interfaceC3113s, "9.1.0", null, c0380a);
    }
}
