package P2;

import D1.C0739v;
import D1.J;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.H;
import G1.Y;
import android.util.Pair;
import p102h2.I;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;
import p102h2.O;
import p102h2.T;
import p102h2.r;
import p102h2.u;

/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC2472p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f12739h = new u() { // from class: P2.a
        @Override // p102h2.u
        public final InterfaceC2472p[] f() {
            return b.c();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r f12740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O f12741b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InterfaceC0186b f12744e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12742c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f12743d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12745f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f12746g = -1;

    private static final class a implements InterfaceC0186b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int[] f12747m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int[] f12748n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f12749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final O f12750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final P2.c f12751c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f12752d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f12753e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final H f12754f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f12755g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final C0739v f12756h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f12757i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f12758j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f12759k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f12760l;

        public a(r rVar, O o10, P2.c cVar) throws J {
            this.f12749a = rVar;
            this.f12750b = o10;
            this.f12751c = cVar;
            int iMax = Math.max(1, cVar.f12771c / 10);
            this.f12755g = iMax;
            H h10 = new H(cVar.f12775g);
            h10.E();
            int iE = h10.E();
            this.f12752d = iE;
            int i10 = cVar.f12770b;
            int i11 = (((cVar.f12773e - (i10 * 4)) * 8) / (cVar.f12774f * i10)) + 1;
            if (iE == i11) {
                int iN = Y.n(iMax, iE);
                this.f12753e = new byte[cVar.f12773e * iN];
                this.f12754f = new H(iN * h(iE, i10));
                int i12 = ((cVar.f12771c * cVar.f12773e) * 8) / iE;
                this.f12756h = new C0739v.b().y0("audio/raw").S(i12).t0(i12).o0(h(iMax, i10)).T(cVar.f12770b).z0(cVar.f12771c).s0(2).P();
                return;
            }
            throw J.a("Expected frames per block: " + i11 + "; got: " + iE, null);
        }

        private void d(byte[] bArr, int i10, H h10) {
            for (int i11 = 0; i11 < i10; i11++) {
                for (int i12 = 0; i12 < this.f12751c.f12770b; i12++) {
                    e(bArr, i11, i12, h10.f());
                }
            }
            int iG = g(this.f12752d * i10);
            h10.b0(0);
            h10.a0(iG);
        }

        private void e(byte[] bArr, int i10, int i11, byte[] bArr2) {
            P2.c cVar = this.f12751c;
            int i12 = cVar.f12773e;
            int i13 = cVar.f12770b;
            int i14 = (i10 * i12) + (i11 * 4);
            int i15 = (i13 * 4) + i14;
            int i16 = (i12 / i13) - 4;
            int iR = (short) (((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255));
            int iMin = Math.min(bArr[i14 + 2] & 255, 88);
            int i17 = f12748n[iMin];
            int i18 = ((i10 * this.f12752d * i13) + i11) * 2;
            bArr2[i18] = (byte) (iR & 255);
            bArr2[i18 + 1] = (byte) (iR >> 8);
            for (int i19 = 0; i19 < i16 * 2; i19++) {
                byte b10 = bArr[((i19 / 8) * i13 * 4) + i15 + ((i19 / 2) % 4)];
                int i20 = i19 % 2 == 0 ? b10 & 15 : (b10 & 255) >> 4;
                int i21 = ((((i20 & 7) * 2) + 1) * i17) >> 3;
                if ((i20 & 8) != 0) {
                    i21 = -i21;
                }
                iR = Y.r(iR + i21, -32768, 32767);
                i18 += i13 * 2;
                bArr2[i18] = (byte) (iR & 255);
                bArr2[i18 + 1] = (byte) (iR >> 8);
                int i22 = iMin + f12747m[i20];
                int[] iArr = f12748n;
                iMin = Y.r(i22, 0, iArr.length - 1);
                i17 = iArr[iMin];
            }
        }

        private int f(int i10) {
            return i10 / (this.f12751c.f12770b * 2);
        }

        private int g(int i10) {
            return h(i10, this.f12751c.f12770b);
        }

        private static int h(int i10, int i11) {
            return i10 * 2 * i11;
        }

        private void i(int i10) {
            long jL1 = this.f12758j + Y.l1(this.f12760l, 1000000L, this.f12751c.f12771c);
            int iG = g(i10);
            this.f12750b.a(jL1, 1, iG, this.f12759k - iG, null);
            this.f12760l += (long) i10;
            this.f12759k -= iG;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0038 A[LOOP:0: B:6:0x001e->B:12:0x0038, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:23:0x003e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:25:0x001b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0020  */
        /* JADX WARN: Code duplicated, block: B:9:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:4:0x001b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // P2.b.InterfaceC0186b
        public boolean a(p102h2.InterfaceC2473q r7, long r8) {
            /*
                r6 = this;
                int r0 = r6.f12755g
                int r1 = r6.f12759k
                int r1 = r6.f(r1)
                int r0 = r0 - r1
                int r1 = r6.f12752d
                int r0 = G1.Y.n(r0, r1)
                P2.c r1 = r6.f12751c
                int r1 = r1.f12773e
                int r0 = r0 * r1
                r1 = 0
                int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                r2 = 1
                if (r1 != 0) goto L1d
            L1b:
                r1 = r2
                goto L1e
            L1d:
                r1 = 0
            L1e:
                if (r1 != 0) goto L3e
                int r3 = r6.f12757i
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.f12753e
                int r5 = r6.f12757i
                int r3 = r7.read(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.f12757i
                int r4 = r4 + r3
                r6.f12757i = r4
                goto L1e
            L3e:
                int r7 = r6.f12757i
                P2.c r8 = r6.f12751c
                int r8 = r8.f12773e
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.f12753e
                G1.H r9 = r6.f12754f
                r6.d(r8, r7, r9)
                int r8 = r6.f12757i
                P2.c r9 = r6.f12751c
                int r9 = r9.f12773e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f12757i = r8
                G1.H r7 = r6.f12754f
                int r7 = r7.j()
                h2.O r8 = r6.f12750b
                G1.H r9 = r6.f12754f
                r8.c(r9, r7)
                int r8 = r6.f12759k
                int r8 = r8 + r7
                r6.f12759k = r8
                int r7 = r6.f(r8)
                int r8 = r6.f12755g
                if (r7 < r8) goto L75
                r6.i(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.f12759k
                int r7 = r6.f(r7)
                if (r7 <= 0) goto L82
                r6.i(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: P2.b.a.a(h2.q, long):boolean");
        }

        @Override // P2.b.InterfaceC0186b
        public void b(int i10, long j10) {
            e eVar = new e(this.f12751c, this.f12752d, i10, j10);
            this.f12749a.g(eVar);
            this.f12750b.e(this.f12756h);
            this.f12750b.f(eVar.m());
        }

        @Override // P2.b.InterfaceC0186b
        public void c(long j10) {
            this.f12757i = 0;
            this.f12758j = j10;
            this.f12759k = 0;
            this.f12760l = 0L;
        }
    }

    /* JADX INFO: renamed from: P2.b$b, reason: collision with other inner class name */
    private interface InterfaceC0186b {
        boolean a(InterfaceC2473q interfaceC2473q, long j10);

        void b(int i10, long j10);

        void c(long j10);
    }

    private static final class c implements InterfaceC0186b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f12761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final O f12762b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final P2.c f12763c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final C0739v f12764d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f12765e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f12766f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f12767g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f12768h;

        public c(r rVar, O o10, P2.c cVar, String str, int i10) throws J {
            this.f12761a = rVar;
            this.f12762b = o10;
            this.f12763c = cVar;
            int i11 = (cVar.f12770b * cVar.f12774f) / 8;
            if (cVar.f12773e == i11) {
                int i12 = cVar.f12771c;
                int i13 = i12 * i11 * 8;
                int iMax = Math.max(i11, (i12 * i11) / 10);
                this.f12765e = iMax;
                this.f12764d = new C0739v.b().W("audio/wav").y0(str).S(i13).t0(i13).o0(iMax).T(cVar.f12770b).z0(cVar.f12771c).s0(i10).P();
                return;
            }
            throw J.a("Expected block size: " + i11 + "; got: " + cVar.f12773e, null);
        }

        @Override // P2.b.InterfaceC0186b
        public boolean a(InterfaceC2473q interfaceC2473q, long j10) {
            int i10;
            int i11;
            long j11 = j10;
            while (j11 > 0 && (i10 = this.f12767g) < (i11 = this.f12765e)) {
                int iB = this.f12762b.b(interfaceC2473q, (int) Math.min(i11 - i10, j11), true);
                if (iB == -1) {
                    j11 = 0;
                } else {
                    this.f12767g += iB;
                    j11 -= (long) iB;
                }
            }
            P2.c cVar = this.f12763c;
            int i12 = cVar.f12773e;
            int i13 = this.f12767g / i12;
            if (i13 > 0) {
                long jL1 = this.f12766f + Y.l1(this.f12768h, 1000000L, cVar.f12771c);
                int i14 = i13 * i12;
                int i15 = this.f12767g - i14;
                this.f12762b.a(jL1, 1, i14, i15, null);
                this.f12768h += (long) i13;
                this.f12767g = i15;
            }
            return j11 <= 0;
        }

        @Override // P2.b.InterfaceC0186b
        public void b(int i10, long j10) {
            e eVar = new e(this.f12763c, 1, i10, j10);
            this.f12761a.g(eVar);
            this.f12762b.e(this.f12764d);
            this.f12762b.f(eVar.m());
        }

        @Override // P2.b.InterfaceC0186b
        public void c(long j10) {
            this.f12766f = j10;
            this.f12767g = 0;
            this.f12768h = 0L;
        }
    }

    public static /* synthetic */ InterfaceC2472p[] c() {
        return new InterfaceC2472p[]{new b()};
    }

    private void e() {
        AbstractC0879a.i(this.f12741b);
        Y.l(this.f12740a);
    }

    private void f(InterfaceC2473q interfaceC2473q) throws J {
        AbstractC0879a.g(interfaceC2473q.getPosition() == 0);
        int i10 = this.f12745f;
        if (i10 != -1) {
            interfaceC2473q.m(i10);
            this.f12742c = 4;
        } else {
            if (!d.a(interfaceC2473q)) {
                throw J.a("Unsupported or unrecognized wav file type.", null);
            }
            interfaceC2473q.m((int) (interfaceC2473q.j() - interfaceC2473q.getPosition()));
            this.f12742c = 1;
        }
    }

    private void i(InterfaceC2473q interfaceC2473q) throws J {
        P2.c cVarB = d.b(interfaceC2473q);
        int i10 = cVarB.f12769a;
        if (i10 == 17) {
            this.f12744e = new a(this.f12740a, this.f12741b, cVarB);
        } else if (i10 == 6) {
            this.f12744e = new c(this.f12740a, this.f12741b, cVarB, "audio/g711-alaw", -1);
        } else if (i10 == 7) {
            this.f12744e = new c(this.f12740a, this.f12741b, cVarB, "audio/g711-mlaw", -1);
        } else {
            int iA = T.a(i10, cVarB.f12774f);
            if (iA == 0) {
                throw J.d("Unsupported WAV format type: " + cVarB.f12769a);
            }
            this.f12744e = new c(this.f12740a, this.f12741b, cVarB, "audio/raw", iA);
        }
        this.f12742c = 3;
    }

    private void j(InterfaceC2473q interfaceC2473q) {
        this.f12743d = d.c(interfaceC2473q);
        this.f12742c = 2;
    }

    private int l(InterfaceC2473q interfaceC2473q) {
        AbstractC0879a.g(this.f12746g != -1);
        return ((InterfaceC0186b) AbstractC0879a.e(this.f12744e)).a(interfaceC2473q, this.f12746g - interfaceC2473q.getPosition()) ? -1 : 0;
    }

    private void m(InterfaceC2473q interfaceC2473q) throws J {
        Pair pairE = d.e(interfaceC2473q);
        this.f12745f = ((Long) pairE.first).intValue();
        long jLongValue = ((Long) pairE.second).longValue();
        long j10 = this.f12743d;
        if (j10 != -1 && jLongValue == 4294967295L) {
            jLongValue = j10;
        }
        this.f12746g = ((long) this.f12745f) + jLongValue;
        long length = interfaceC2473q.getLength();
        if (length != -1 && this.f12746g > length) {
            AbstractC0899v.i("WavExtractor", "Data exceeds input length: " + this.f12746g + ", " + length);
            this.f12746g = length;
        }
        ((InterfaceC0186b) AbstractC0879a.e(this.f12744e)).b(this.f12745f, this.f12746g);
        this.f12742c = 4;
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        this.f12742c = j10 == 0 ? 0 : 4;
        InterfaceC0186b interfaceC0186b = this.f12744e;
        if (interfaceC0186b != null) {
            interfaceC0186b.c(j11);
        }
    }

    @Override // p102h2.InterfaceC2472p
    public void d(r rVar) {
        this.f12740a = rVar;
        this.f12741b = rVar.f(0, 1);
        rVar.r();
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        return d.a(interfaceC2473q);
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, I i10) throws J {
        e();
        int i11 = this.f12742c;
        if (i11 == 0) {
            f(interfaceC2473q);
            return 0;
        }
        if (i11 == 1) {
            j(interfaceC2473q);
            return 0;
        }
        if (i11 == 2) {
            i(interfaceC2473q);
            return 0;
        }
        if (i11 == 3) {
            m(interfaceC2473q);
            return 0;
        }
        if (i11 == 4) {
            return l(interfaceC2473q);
        }
        throw new IllegalStateException();
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
    }
}
