package C2;

import G1.AbstractC0879a;
import G1.H;
import G1.Y;
import java.util.Arrays;
import p102h2.InterfaceC2473q;
import p102h2.J;
import p102h2.v;
import p102h2.w;
import p102h2.x;
import p102h2.y;

/* JADX INFO: loaded from: classes.dex */
final class b extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private y f2413n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f2414o;

    private static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private y f2415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private y.a f2416b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f2417c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f2418d = -1;

        public a(y yVar, y.a aVar) {
            this.f2415a = yVar;
            this.f2416b = aVar;
        }

        public void a(long j10) {
            this.f2417c = j10;
        }

        @Override // C2.g
        public long b(InterfaceC2473q interfaceC2473q) {
            long j10 = this.f2418d;
            if (j10 < 0) {
                return -1L;
            }
            long j11 = -(j10 + 2);
            this.f2418d = -1L;
            return j11;
        }

        @Override // C2.g
        public J c() {
            AbstractC0879a.g(this.f2417c != -1);
            return new x(this.f2415a, this.f2417c);
        }

        @Override // C2.g
        public void d(long j10) {
            long[] jArr = this.f2416b.f37057a;
            this.f2418d = jArr[Y.k(jArr, j10, true, true)];
        }
    }

    b() {
    }

    private int n(H h10) {
        int i10 = (h10.f()[2] & 255) >> 4;
        if (i10 == 6 || i10 == 7) {
            h10.c0(4);
            h10.V();
        }
        int iJ = v.j(h10, i10);
        h10.b0(0);
        return iJ;
    }

    private static boolean o(byte[] bArr) {
        return bArr[0] == -1;
    }

    public static boolean p(H h10) {
        return h10.a() >= 5 && h10.M() == 127 && h10.O() == 1179402563;
    }

    @Override // C2.i
    protected long f(H h10) {
        if (o(h10.f())) {
            return n(h10);
        }
        return -1L;
    }

    @Override // C2.i
    protected boolean h(H h10, long j10, i.b bVar) {
        byte[] bArrF = h10.f();
        y yVar = this.f2413n;
        if (yVar == null) {
            y yVar2 = new y(bArrF, 17);
            this.f2413n = yVar2;
            bVar.f2455a = yVar2.g(Arrays.copyOfRange(bArrF, 9, h10.j()), null).b().W("audio/ogg").P();
            return true;
        }
        if ((bArrF[0] & 127) == 3) {
            y.a aVarF = w.f(h10);
            y yVarB = yVar.b(aVarF);
            this.f2413n = yVarB;
            this.f2414o = new a(yVarB, aVarF);
            return true;
        }
        if (!o(bArrF)) {
            return true;
        }
        a aVar = this.f2414o;
        if (aVar != null) {
            aVar.a(j10);
            bVar.f2456b = this.f2414o;
        }
        AbstractC0879a.e(bVar.f2455a);
        return false;
    }

    @Override // C2.i
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f2413n = null;
            this.f2414o = null;
        }
    }
}
