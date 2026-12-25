package p186n2;

import D1.C0739v;
import D1.J;
import G1.H;
import H1.h;
import p102h2.C2460d;
import p102h2.O;

/* JADX INFO: loaded from: classes.dex */
final class f extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H f39672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f39673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f39674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f39675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f39676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f39677g;

    public f(O o10) {
        super(o10);
        this.f39672b = new H(h.f6546a);
        this.f39673c = new H(4);
    }

    @Override // p186n2.e
    protected boolean b(H h10) throws e.a {
        int iM = h10.M();
        int i10 = (iM >> 4) & 15;
        int i11 = iM & 15;
        if (i11 == 7) {
            this.f39677g = i10;
            return i10 != 5;
        }
        throw new e.a("Video format not supported: " + i11);
    }

    @Override // p186n2.e
    protected boolean c(H h10, long j10) throws J {
        int iM = h10.M();
        long jW = j10 + (((long) h10.w()) * 1000);
        if (iM == 0 && !this.f39675e) {
            H h11 = new H(new byte[h10.a()]);
            h10.q(h11.f(), 0, h10.a());
            C2460d c2460dB = C2460d.b(h11);
            this.f39674d = c2460dB.f36945b;
            this.f39671a.e(new C0739v.b().W("video/x-flv").y0("video/avc").U(c2460dB.f36955l).F0(c2460dB.f36946c).h0(c2460dB.f36947d).u0(c2460dB.f36954k).k0(c2460dB.f36944a).P());
            this.f39675e = true;
            return false;
        }
        if (iM != 1 || !this.f39675e) {
            return false;
        }
        int i10 = this.f39677g == 1 ? 1 : 0;
        if (!this.f39676f && i10 == 0) {
            return false;
        }
        byte[] bArrF = this.f39673c.f();
        bArrF[0] = 0;
        bArrF[1] = 0;
        bArrF[2] = 0;
        int i11 = 4 - this.f39674d;
        int i12 = 0;
        while (h10.a() > 0) {
            h10.q(this.f39673c.f(), i11, this.f39674d);
            this.f39673c.b0(0);
            int iQ = this.f39673c.Q();
            this.f39672b.b0(0);
            this.f39671a.c(this.f39672b, 4);
            this.f39671a.c(h10, iQ);
            i12 = i12 + 4 + iQ;
        }
        this.f39671a.a(jW, i10, i12, 0, null);
        this.f39676f = true;
        return true;
    }
}
