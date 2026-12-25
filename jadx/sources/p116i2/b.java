package p116i2;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.Y;
import java.io.EOFException;
import java.util.Arrays;
import p102h2.C2465i;
import p102h2.C2470n;
import p102h2.E;
import p102h2.I;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;
import p102h2.J;
import p102h2.O;
import p102h2.r;
import p102h2.u;

/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC2472p {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final u f37524s = new u() { // from class: i2.a
        @Override // p102h2.u
        public final InterfaceC2472p[] f() {
            return b.c();
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int[] f37525t = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int[] f37526u = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final byte[] f37527v = Y.y0("#!AMR\n");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final byte[] f37528w = Y.y0("#!AMR-WB\n");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f37529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f37530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final O f37531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f37532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f37533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f37534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f37535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f37536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f37537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f37538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f37539k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private r f37540l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private O f37541m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private O f37542n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private J f37543o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f37544p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f37545q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f37546r;

    public b() {
        this(0);
    }

    public static /* synthetic */ InterfaceC2472p[] c() {
        return new InterfaceC2472p[]{new b()};
    }

    private void e() {
        AbstractC0879a.i(this.f37541m);
        Y.l(this.f37540l);
    }

    private static int f(int i10, long j10) {
        return (int) ((((long) i10) * 8000000) / j10);
    }

    private J i(long j10, boolean z10) {
        return new C2465i(j10, this.f37536h, f(this.f37537i, 20000L), this.f37537i, z10);
    }

    private int j(int i10) throws D1.J {
        if (o(i10)) {
            return this.f37532d ? f37526u[i10] : f37525t[i10];
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Illegal AMR ");
        sb2.append(this.f37532d ? "WB" : "NB");
        sb2.append(" frame type ");
        sb2.append(i10);
        throw D1.J.a(sb2.toString(), null);
    }

    private boolean l(int i10) {
        if (this.f37532d) {
            return false;
        }
        return i10 < 12 || i10 > 14;
    }

    private boolean m(long j10, long j11) {
        return Math.abs(j11 - j10) < 20000;
    }

    private boolean o(int i10) {
        if (i10 < 0 || i10 > 15) {
            return false;
        }
        return p(i10) || l(i10);
    }

    private boolean p(int i10) {
        if (this.f37532d) {
            return i10 < 10 || i10 > 13;
        }
        return false;
    }

    private void q() {
        if (this.f37546r) {
            return;
        }
        this.f37546r = true;
        boolean z10 = this.f37532d;
        String str = z10 ? "audio/amr-wb" : "audio/amr";
        this.f37541m.e(new C0739v.b().W(str).y0(z10 ? "audio/amr-wb" : "audio/3gpp").o0(z10 ? f37526u[8] : f37525t[7]).T(1).z0(z10 ? 16000 : 8000).P());
    }

    private void r(long j10, int i10) {
        int i11;
        if (this.f37543o != null) {
            return;
        }
        int i12 = this.f37530b;
        if ((i12 & 4) != 0) {
            this.f37543o = new E(new long[]{this.f37536h}, new long[]{0}, -9223372036854775807L);
        } else if ((i12 & 1) == 0 || !((i11 = this.f37537i) == -1 || i11 == this.f37534f)) {
            this.f37543o = new J.b(-9223372036854775807L);
        } else if (this.f37538j >= 20 || i10 == -1) {
            J jI = i(j10, (i12 & 2) != 0);
            this.f37543o = jI;
            this.f37541m.f(jI.m());
        }
        J j11 = this.f37543o;
        if (j11 != null) {
            this.f37540l.g(j11);
        }
    }

    private static boolean s(InterfaceC2473q interfaceC2473q, byte[] bArr) {
        interfaceC2473q.d();
        byte[] bArr2 = new byte[bArr.length];
        interfaceC2473q.o(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    private int t(InterfaceC2473q interfaceC2473q) throws D1.J {
        interfaceC2473q.d();
        interfaceC2473q.o(this.f37529a, 0, 1);
        byte b10 = this.f37529a[0];
        if ((b10 & 131) <= 0) {
            return j((b10 >> 3) & 15);
        }
        throw D1.J.a("Invalid padding bits for frame header " + ((int) b10), null);
    }

    private boolean u(InterfaceC2473q interfaceC2473q) {
        byte[] bArr = f37527v;
        if (s(interfaceC2473q, bArr)) {
            this.f37532d = false;
            interfaceC2473q.m(bArr.length);
            return true;
        }
        byte[] bArr2 = f37528w;
        if (!s(interfaceC2473q, bArr2)) {
            return false;
        }
        this.f37532d = true;
        interfaceC2473q.m(bArr2.length);
        return true;
    }

    private int v(InterfaceC2473q interfaceC2473q) throws D1.J {
        if (this.f37535g == 0) {
            try {
                int iT = t(interfaceC2473q);
                this.f37534f = iT;
                this.f37535g = iT;
                if (this.f37537i == -1) {
                    this.f37536h = interfaceC2473q.getPosition();
                    this.f37537i = this.f37534f;
                }
                if (this.f37537i == this.f37534f) {
                    this.f37538j++;
                }
                J j10 = this.f37543o;
                if (j10 instanceof E) {
                    E e10 = (E) j10;
                    long j11 = this.f37539k + this.f37533e + 20000;
                    long position = interfaceC2473q.getPosition() + ((long) this.f37534f);
                    if (!e10.b(j11, 100000L)) {
                        e10.a(j11, position);
                    }
                    if (this.f37544p && m(j11, this.f37545q)) {
                        this.f37544p = false;
                        this.f37542n = this.f37541m;
                    }
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iB = this.f37542n.b(interfaceC2473q, this.f37535g, true);
        if (iB == -1) {
            return -1;
        }
        int i10 = this.f37535g - iB;
        this.f37535g = i10;
        if (i10 > 0) {
            return 0;
        }
        this.f37542n.a(this.f37539k + this.f37533e, 1, this.f37534f, 0, null);
        this.f37533e += 20000;
        return 0;
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        this.f37533e = 0L;
        this.f37534f = 0;
        this.f37535g = 0;
        this.f37545q = j11;
        J j12 = this.f37543o;
        if (!(j12 instanceof E)) {
            if (j10 == 0 || !(j12 instanceof C2465i)) {
                this.f37539k = 0L;
                return;
            } else {
                this.f37539k = ((C2465i) j12).b(j10);
                return;
            }
        }
        long jC = ((E) j12).c(j10);
        this.f37539k = jC;
        if (m(jC, this.f37545q)) {
            return;
        }
        this.f37544p = true;
        this.f37542n = this.f37531c;
    }

    @Override // p102h2.InterfaceC2472p
    public void d(r rVar) {
        this.f37540l = rVar;
        O oF = rVar.f(0, 1);
        this.f37541m = oF;
        this.f37542n = oF;
        rVar.r();
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        return u(interfaceC2473q);
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, I i10) throws D1.J {
        e();
        if (interfaceC2473q.getPosition() == 0 && !u(interfaceC2473q)) {
            throw D1.J.a("Could not find AMR header.", null);
        }
        q();
        int iV = v(interfaceC2473q);
        r(interfaceC2473q.getLength(), iV);
        if (iV == -1) {
            J j10 = this.f37543o;
            if (j10 instanceof E) {
                long j11 = this.f37539k + this.f37533e;
                ((E) j10).d(j11);
                this.f37540l.g(this.f37543o);
                this.f37541m.f(j11);
            }
        }
        return iV;
    }

    public b(int i10) {
        this.f37530b = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f37529a = new byte[1];
        this.f37537i = -1;
        C2470n c2470n = new C2470n();
        this.f37531c = c2470n;
        this.f37542n = c2470n;
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
    }
}
