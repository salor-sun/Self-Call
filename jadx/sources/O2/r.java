package O2;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.AbstractC0899v;

/* JADX INFO: loaded from: classes.dex */
public final class r implements InterfaceC1217m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12156a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p102h2.O f12158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12159d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f12162g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G1.H f12157b = new G1.H(10);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f12160e = -9223372036854775807L;

    public r(String str) {
        this.f12156a = str;
    }

    @Override // O2.InterfaceC1217m
    public void b(G1.H h10) {
        AbstractC0879a.i(this.f12158c);
        if (this.f12159d) {
            int iA = h10.a();
            int i10 = this.f12162g;
            if (i10 < 10) {
                int iMin = Math.min(iA, 10 - i10);
                System.arraycopy(h10.f(), h10.g(), this.f12157b.f(), this.f12162g, iMin);
                if (this.f12162g + iMin == 10) {
                    this.f12157b.b0(0);
                    if (73 != this.f12157b.M() || 68 != this.f12157b.M() || 51 != this.f12157b.M()) {
                        AbstractC0899v.i("Id3Reader", "Discarding invalid ID3 tag");
                        this.f12159d = false;
                        return;
                    } else {
                        this.f12157b.c0(3);
                        this.f12161f = this.f12157b.L() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iA, this.f12161f - this.f12162g);
            this.f12158c.c(h10, iMin2);
            this.f12162g += iMin2;
        }
    }

    @Override // O2.InterfaceC1217m
    public void c() {
        this.f12159d = false;
        this.f12160e = -9223372036854775807L;
    }

    @Override // O2.InterfaceC1217m
    public void d(boolean z10) {
        int i10;
        AbstractC0879a.i(this.f12158c);
        if (this.f12159d && (i10 = this.f12161f) != 0 && this.f12162g == i10) {
            AbstractC0879a.g(this.f12160e != -9223372036854775807L);
            this.f12158c.a(this.f12160e, 1, this.f12161f, 0, null);
            this.f12159d = false;
        }
    }

    @Override // O2.InterfaceC1217m
    public void e(p102h2.r rVar, L.d dVar) {
        dVar.a();
        p102h2.O oF = rVar.f(dVar.c(), 5);
        this.f12158c = oF;
        oF.e(new C0739v.b().j0(dVar.b()).W(this.f12156a).y0("application/id3").P());
    }

    @Override // O2.InterfaceC1217m
    public void f(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f12159d = true;
        this.f12160e = j10;
        this.f12161f = 0;
        this.f12162g = 0;
    }
}
