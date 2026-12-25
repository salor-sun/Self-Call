package O2;

import D1.C0739v;
import G1.AbstractC0879a;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: O2.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1216l implements InterfaceC1217m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f12020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p102h2.O[] f12022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f12026g = -9223372036854775807L;

    public C1216l(List list, String str) {
        this.f12020a = list;
        this.f12021b = str;
        this.f12022c = new p102h2.O[list.size()];
    }

    private boolean a(G1.H h10, int i10) {
        if (h10.a() == 0) {
            return false;
        }
        if (h10.M() != i10) {
            this.f12023d = false;
        }
        this.f12024e--;
        return this.f12023d;
    }

    @Override // O2.InterfaceC1217m
    public void b(G1.H h10) {
        if (this.f12023d) {
            if (this.f12024e != 2 || a(h10, 32)) {
                if (this.f12024e != 1 || a(h10, 0)) {
                    int iG = h10.g();
                    int iA = h10.a();
                    for (p102h2.O o10 : this.f12022c) {
                        h10.b0(iG);
                        o10.c(h10, iA);
                    }
                    this.f12025f += iA;
                }
            }
        }
    }

    @Override // O2.InterfaceC1217m
    public void c() {
        this.f12023d = false;
        this.f12026g = -9223372036854775807L;
    }

    @Override // O2.InterfaceC1217m
    public void d(boolean z10) {
        if (this.f12023d) {
            AbstractC0879a.g(this.f12026g != -9223372036854775807L);
            for (p102h2.O o10 : this.f12022c) {
                o10.a(this.f12026g, 1, this.f12025f, 0, null);
            }
            this.f12023d = false;
        }
    }

    @Override // O2.InterfaceC1217m
    public void e(p102h2.r rVar, L.d dVar) {
        for (int i10 = 0; i10 < this.f12022c.length; i10++) {
            L.a aVar = (L.a) this.f12020a.get(i10);
            dVar.a();
            p102h2.O oF = rVar.f(dVar.c(), 3);
            oF.e(new C0739v.b().j0(dVar.b()).W(this.f12021b).y0("application/dvbsubs").k0(Collections.singletonList(aVar.f11911c)).n0(aVar.f11909a).P());
            this.f12022c[i10] = oF;
        }
    }

    @Override // O2.InterfaceC1217m
    public void f(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f12023d = true;
        this.f12026g = j10;
        this.f12025f = 0;
        this.f12024e = 2;
    }
}
