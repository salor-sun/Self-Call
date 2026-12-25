package p114i0;

import p198o0.C2714w;
import p198o0.I;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I f37399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2509e f37400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D f37401c = new D();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C2714w f37402d = new C2714w();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f37403e;

    public G(I i10) {
        this.f37399a = i10;
        this.f37400b = new C2509e(i10.v());
    }

    public final void a() {
        this.f37400b.c();
    }

    public final int b(E e10, M m10, boolean z10) {
        int i10;
        boolean z11;
        boolean z12;
        if (this.f37403e) {
            return H.a(false, false, false);
        }
        boolean z13 = true;
        try {
            this.f37403e = true;
            C2511g c2511gB = this.f37401c.b(e10, m10);
            int iM = c2511gB.b().m();
            while (true) {
                if (i10 >= iM) {
                    z11 = true;
                    break;
                }
                C c10 = (C) c2511gB.b().n(i10);
                i10 = (c10.i() || c10.l()) ? 0 : i10 + 1;
                z11 = false;
                break;
            }
            int iM2 = c2511gB.b().m();
            for (int i11 = 0; i11 < iM2; i11++) {
                C c11 = (C) c2511gB.b().n(i11);
                if (z11 || r.b(c11)) {
                    I.H0(this.f37399a, c11.h(), this.f37402d, c11.m(), false, 8, null);
                    if (!this.f37402d.isEmpty()) {
                        this.f37400b.b(c11.f(), this.f37402d, r.b(c11));
                        this.f37402d.clear();
                    }
                }
            }
            boolean zD = this.f37400b.d(c2511gB, z10);
            if (c2511gB.d()) {
                z12 = false;
                break;
            }
            int iM3 = c2511gB.b().m();
            int i12 = 0;
            while (true) {
                if (i12 >= iM3) {
                    z12 = false;
                    break;
                }
                C c12 = (C) c2511gB.b().n(i12);
                if (r.j(c12) && c12.o()) {
                    z12 = true;
                    break;
                }
                i12++;
            }
            int iM4 = c2511gB.b().m();
            int i13 = 0;
            while (true) {
                if (i13 >= iM4) {
                    z13 = false;
                    break;
                }
                if (((C) c2511gB.b().n(i13)).o()) {
                    break;
                }
                i13++;
            }
            return H.a(zD, z12, z13);
        } finally {
            this.f37403e = false;
        }
    }

    public final void c() {
        if (this.f37403e) {
            return;
        }
        this.f37401c.a();
        this.f37400b.e();
    }
}
