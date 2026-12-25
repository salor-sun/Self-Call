package com.android.billingclient.api;

import android.content.Context;
import com.google.android.gms.internal.play_billing.C2178d4;
import com.google.android.gms.internal.play_billing.C2190f4;
import com.google.android.gms.internal.play_billing.C2256s3;
import com.google.android.gms.internal.play_billing.C2266u3;
import com.google.android.gms.internal.play_billing.C2276w3;
import com.google.android.gms.internal.play_billing.C2286y3;
import com.google.android.gms.internal.play_billing.C2291z3;
import com.google.android.gms.internal.play_billing.D3;
import com.google.android.gms.internal.play_billing.G3;
import com.google.android.gms.internal.play_billing.I3;
import com.google.android.gms.internal.play_billing.J3;
import com.google.android.gms.internal.play_billing.M3;
import com.google.android.gms.internal.play_billing.N3;
import com.google.android.gms.internal.play_billing.P3;
import com.google.android.gms.internal.play_billing.X3;
import com.google.android.gms.internal.play_billing.n4;
import com.google.android.gms.internal.play_billing.q4;
import com.google.android.gms.internal.play_billing.u4;

/* JADX INFO: loaded from: classes.dex */
final class g0 implements Z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private P3 f28162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h0 f28163c;

    g0(Context context, P3 p10) {
        this.f28163c = new h0(context);
        this.f28162b = p10;
    }

    private final void o(C2266u3 c2266u3, P3 p10) {
        if (c2266u3 == null) {
            return;
        }
        try {
            C2178d4 c2178d4E = C2190f4.E();
            c2178d4E.t(p10);
            c2178d4E.n(c2266u3);
            this.f28163c.a((C2190f4) c2178d4E.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to log.", th);
        }
    }

    private final void p(C2286y3 c2286y3, P3 p10) {
        if (c2286y3 == null) {
            return;
        }
        try {
            C2178d4 c2178d4E = C2190f4.E();
            c2178d4E.t(p10);
            c2178d4E.o(c2286y3);
            this.f28163c.a((C2190f4) c2178d4E.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.Z
    public final void a(q4 q4Var) {
        try {
            h0 h0Var = this.f28163c;
            C2178d4 c2178d4E = C2190f4.E();
            c2178d4E.t(this.f28162b);
            c2178d4E.u(q4Var);
            h0Var.a((C2190f4) c2178d4E.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.Z
    public final void b(G3 g10) {
        try {
            C2178d4 c2178d4E = C2190f4.E();
            c2178d4E.t(this.f28162b);
            c2178d4E.p(g10);
            this.f28163c.a((C2190f4) c2178d4E.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.Z
    public final void c(C2286y3 c2286y3, long j10, boolean z10) {
        P3 p10;
        try {
            C2276w3 c2276w3 = (C2276w3) c2286y3.s();
            X3 x10 = (X3) c2286y3.F().s();
            x10.n(z10);
            c2276w3.o(x10);
            C2286y3 c2286y4 = (C2286y3) c2276w3.j();
            if (j10 == 0) {
                p10 = this.f28162b;
            } else {
                N3 n10 = (N3) this.f28162b.s();
                n10.r(j10);
                p10 = (P3) n10.j();
            }
            p(c2286y4, p10);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.Z
    public final void d(u4 u4Var) {
        if (u4Var == null) {
            return;
        }
        try {
            C2178d4 c2178d4E = C2190f4.E();
            c2178d4E.t(this.f28162b);
            c2178d4E.v(u4Var);
            this.f28163c.a((C2190f4) c2178d4E.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.Z
    public final void e(C1995e c1995e, long j10) {
        P3 p10;
        try {
            J3 j3C = M3.C();
            j3C.r(4);
            j3C.n(I3.IN_APP_BILLING_RESULT_UPDATE_ACTION);
            if (c1995e != null) {
                C2291z3 c2291z3D = D3.D();
                c2291z3D.t(c1995e.c());
                c2291z3D.o(c1995e.a());
                j3C.o(c2291z3D);
            }
            C2178d4 c2178d4E = C2190f4.E();
            if (j10 == 0) {
                p10 = this.f28162b;
            } else {
                N3 n10 = (N3) this.f28162b.s();
                n10.r(j10);
                p10 = (P3) n10.j();
            }
            c2178d4E.t(p10);
            c2178d4E.q(j3C);
            this.f28163c.a((C2190f4) c2178d4E.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.Z
    public final void f(C2266u3 c2266u3, int i10, long j10, boolean z10) {
        P3 p10;
        try {
            N3 n10 = (N3) this.f28162b.s();
            n10.p(i10);
            this.f28162b = (P3) n10.j();
            C2256s3 c2256s3 = (C2256s3) c2266u3.s();
            X3 x10 = (X3) c2266u3.I().s();
            x10.n(z10);
            c2256s3.p(x10);
            C2266u3 c2266u4 = (C2266u3) c2256s3.j();
            if (j10 == 0) {
                p10 = this.f28162b;
            } else {
                N3 n11 = (N3) this.f28162b.s();
                n11.r(j10);
                p10 = (P3) n11.j();
            }
            o(c2266u4, p10);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.Z
    public final void g(C2286y3 c2286y3, int i10) {
        try {
            N3 n10 = (N3) this.f28162b.s();
            n10.p(i10);
            this.f28162b = (P3) n10.j();
            h(c2286y3);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.Z
    public final void h(C2286y3 c2286y3) {
        try {
            p(c2286y3, this.f28162b);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.Z
    public final void i(C2266u3 c2266u3, int i10, long j10) {
        try {
            N3 n10 = (N3) this.f28162b.s();
            n10.p(i10);
            P3 p10 = (P3) n10.j();
            this.f28162b = p10;
            if (j10 != 0) {
                N3 n11 = (N3) p10.s();
                n11.r(j10);
                p10 = (P3) n11.j();
            }
            o(c2266u3, p10);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.Z
    public final void j(long j10) {
        P3 p10;
        try {
            J3 j3C = M3.C();
            j3C.r(4);
            j3C.n(I3.PLAY_BILLING_ACTIVITY_CREATED_ACTION);
            M3 m10 = (M3) j3C.j();
            C2178d4 c2178d4E = C2190f4.E();
            if (j10 == 0) {
                p10 = this.f28162b;
            } else {
                N3 n10 = (N3) this.f28162b.s();
                n10.r(j10);
                p10 = (P3) n10.j();
            }
            c2178d4E.t(p10);
            c2178d4E.r(m10);
            this.f28163c.a((C2190f4) c2178d4E.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.Z
    public final void k(n4 n4Var) {
        try {
            C2178d4 c2178d4E = C2190f4.E();
            c2178d4E.t(this.f28162b);
            J3 j3C = M3.C();
            j3C.p("ProxyBillingBroadcastReceiver");
            j3C.r(2);
            j3C.q(n4Var);
            c2178d4E.q(j3C);
            this.f28163c.a((C2190f4) c2178d4E.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.Z
    public final void l(C2266u3 c2266u3, int i10) {
        try {
            N3 n10 = (N3) this.f28162b.s();
            n10.p(i10);
            this.f28162b = (P3) n10.j();
            m(c2266u3);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.Z
    public final void m(C2266u3 c2266u3) {
        try {
            o(c2266u3, this.f28162b);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.Z
    public final void n(C2266u3 c2266u3, long j10, boolean z10) {
        P3 p10;
        try {
            C2256s3 c2256s3 = (C2256s3) c2266u3.s();
            X3 x10 = (X3) c2266u3.I().s();
            x10.n(z10);
            c2256s3.p(x10);
            C2266u3 c2266u4 = (C2266u3) c2256s3.j();
            if (j10 == 0) {
                p10 = this.f28162b;
            } else {
                N3 n10 = (N3) this.f28162b.s();
                n10.r(j10);
                p10 = (P3) n10.j();
            }
            o(c2266u4, p10);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to log.", th);
        }
    }
}
