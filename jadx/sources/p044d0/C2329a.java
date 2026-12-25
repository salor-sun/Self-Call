package p044d0;

import p001a0.h0;
import p026bb.n;
import p225q.P;
import p225q.c0;

/* JADX INFO: renamed from: d0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2329a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C2331c f33983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C2331c f33984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private P f33985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private P f33986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f33987e;

    public final boolean i(C2331c c2331c) {
        if (!this.f33987e) {
            h0.a("Only add dependencies during a tracking");
        }
        P p10 = this.f33985c;
        if (p10 != null) {
            n.d(p10);
            p10.h(c2331c);
        } else if (this.f33983a != null) {
            P pB = c0.b();
            C2331c c2331c2 = this.f33983a;
            n.d(c2331c2);
            pB.h(c2331c2);
            pB.h(c2331c);
            this.f33985c = pB;
            this.f33983a = null;
        } else {
            this.f33983a = c2331c;
        }
        P p11 = this.f33986d;
        if (p11 != null) {
            n.d(p11);
            return !p11.y(c2331c);
        }
        if (this.f33984b != c2331c) {
            return true;
        }
        this.f33984b = null;
        return false;
    }
}
