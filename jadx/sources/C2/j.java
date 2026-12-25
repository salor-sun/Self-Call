package C2;

import D1.C0739v;
import D1.J;
import G1.AbstractC0879a;
import G1.H;
import java.util.ArrayList;
import java.util.Arrays;
import p023b8.AbstractC1937u;
import p102h2.S;

/* JADX INFO: loaded from: classes.dex */
final class j extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a f2457n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2458o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f2459p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private S.c f2460q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private S.a f2461r;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final S.c f2462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final S.a f2463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f2464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final S.b[] f2465d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f2466e;

        public a(S.c cVar, S.a aVar, byte[] bArr, S.b[] bVarArr, int i10) {
            this.f2462a = cVar;
            this.f2463b = aVar;
            this.f2464c = bArr;
            this.f2465d = bVarArr;
            this.f2466e = i10;
        }
    }

    j() {
    }

    static void n(H h10, long j10) {
        if (h10.b() < h10.j() + 4) {
            h10.Y(Arrays.copyOf(h10.f(), h10.j() + 4));
        } else {
            h10.a0(h10.j() + 4);
        }
        byte[] bArrF = h10.f();
        bArrF[h10.j() - 4] = (byte) (j10 & 255);
        bArrF[h10.j() - 3] = (byte) ((j10 >>> 8) & 255);
        bArrF[h10.j() - 2] = (byte) ((j10 >>> 16) & 255);
        bArrF[h10.j() - 1] = (byte) ((j10 >>> 24) & 255);
    }

    private static int o(byte b10, a aVar) {
        return !aVar.f2465d[p(b10, aVar.f2466e, 1)].f36899a ? aVar.f2462a.f36909g : aVar.f2462a.f36910h;
    }

    static int p(byte b10, int i10, int i11) {
        return (b10 >> i11) & (255 >>> (8 - i10));
    }

    public static boolean r(H h10) {
        try {
            return S.o(1, h10, true);
        } catch (J unused) {
            return false;
        }
    }

    @Override // C2.i
    protected void e(long j10) {
        super.e(j10);
        this.f2459p = j10 != 0;
        S.c cVar = this.f2460q;
        this.f2458o = cVar != null ? cVar.f36909g : 0;
    }

    @Override // C2.i
    protected long f(H h10) {
        if ((h10.f()[0] & 1) == 1) {
            return -1L;
        }
        int iO = o(h10.f()[0], (a) AbstractC0879a.i(this.f2457n));
        long j10 = this.f2459p ? (this.f2458o + iO) / 4 : 0;
        n(h10, j10);
        this.f2459p = true;
        this.f2458o = iO;
        return j10;
    }

    @Override // C2.i
    protected boolean h(H h10, long j10, i.b bVar) throws J {
        if (this.f2457n != null) {
            AbstractC0879a.e(bVar.f2455a);
            return false;
        }
        a aVarQ = q(h10);
        this.f2457n = aVarQ;
        if (aVarQ == null) {
            return true;
        }
        S.c cVar = aVarQ.f2462a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar.f36912j);
        arrayList.add(aVarQ.f2464c);
        bVar.f2455a = new C0739v.b().W("audio/ogg").y0("audio/vorbis").S(cVar.f36907e).t0(cVar.f36906d).T(cVar.f36904b).z0(cVar.f36905c).k0(arrayList).r0(S.d(AbstractC1937u.B(aVarQ.f2463b.f36897b))).P();
        return true;
    }

    @Override // C2.i
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f2457n = null;
            this.f2460q = null;
            this.f2461r = null;
        }
        this.f2458o = 0;
        this.f2459p = false;
    }

    a q(H h10) throws J {
        S.c cVar = this.f2460q;
        if (cVar == null) {
            this.f2460q = S.l(h10);
            return null;
        }
        S.a aVar = this.f2461r;
        if (aVar == null) {
            this.f2461r = S.j(h10);
            return null;
        }
        byte[] bArr = new byte[h10.j()];
        System.arraycopy(h10.f(), 0, bArr, 0, h10.j());
        S.b[] bVarArrM = S.m(h10, cVar.f36904b);
        return new a(cVar, aVar, bArr, bVarArrM, S.b(bVarArrM.length - 1));
    }
}
