package p310w0;

import K0.n;
import K0.o;
import K0.r;
import Ma.D;
import T.f;
import Z.c;
import Z.e;
import android.os.Trace;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p001a0.i0;
import p001a0.j0;
import p026bb.p;
import p198o0.AbstractC2691d0;
import p198o0.AbstractC2695f0;
import p198o0.I;
import p198o0.W;
import p198o0.m0;
import p225q.AbstractC2869n;
import p225q.F;
import p225q.L;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC2869n f44861a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f44865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f44866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f44867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f44868h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p310w0.a f44862b = new p310w0.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f44863c = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final L f44864d = new L(0, 1, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f44869i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p012ab.a f44870j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final c f44871k = new c(0.0f, 0.0f, 0.0f, 0.0f);

    static final class a extends p implements p012ab.a {
        a() {
            super(0);
        }

        public final void a() {
            b.this.f44868h = null;
            b bVar = b.this;
            Trace.beginSection("OnPositionedDispatch");
            try {
                bVar.c();
                D d10 = D.f10906a;
            } finally {
                Trace.endSection();
            }
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    public b(AbstractC2869n abstractC2869n) {
        this.f44861a = abstractC2869n;
    }

    private final void b(AbstractC2691d0 abstractC2691d0, c cVar) {
        while (abstractC2691d0 != null) {
            m0 m0VarL2 = abstractC2691d0.l2();
            long jT1 = abstractC2691d0.t1();
            cVar.m(e.e((((long) Float.floatToRawIntBits(n.g(jT1))) << 32) | (((long) Float.floatToRawIntBits(n.h(jT1))) & 4294967295L)));
            abstractC2691d0 = abstractC2691d0.t2();
            if (m0VarL2 != null) {
                float[] fArrA = m0VarL2.a();
                if (!j0.a(fArrA)) {
                    i0.g(fArrA, cVar);
                }
            }
        }
    }

    private final void e(I i10, boolean z10, int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        int i18;
        int iW = i10.w();
        if (!z10) {
            i15 = i11;
            i16 = i12;
            i17 = i13;
            i18 = i14;
            if (!this.f44862b.f(iW, i15, i16, i17, i18)) {
            }
            h();
        }
        i15 = i11;
        i16 = i12;
        i17 = i13;
        i18 = i14;
        I iW0 = i10.w0();
        this.f44862b.d(iW, i15, i16, i17, i18, iW0 != null ? iW0.w() : -1, i10.q0().p(AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET)), i10.q0().p(AbstractC2695f0.a(16)));
        h();
    }

    private final void f(I i10, boolean z10) {
        AbstractC2691d0 abstractC2691d0S0 = i10.s0();
        W wJ0 = i10.j0();
        int iA0 = wJ0.A0();
        int iV0 = wJ0.v0();
        c cVar = this.f44871k;
        cVar.g(0.0f, 0.0f, iA0, iV0);
        b(abstractC2691d0S0, cVar);
        int iB = (int) cVar.b();
        int iD = (int) cVar.d();
        int iC = (int) cVar.c();
        int iA = (int) cVar.a();
        int iW = i10.w();
        if (z10 || !this.f44862b.i(iW, iB, iD, iC, iA)) {
            I iW0 = i10.w0();
            this.f44862b.d(iW, iB, iD, iC, iA, iW0 != null ? iW0.w() : -1, i10.q0().p(AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET)), i10.q0().p(AbstractC2695f0.a(16)));
        }
        h();
    }

    private final void g(I i10) {
        I.c cVarF0 = i10.F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i11 = 0; i11 < iO; i11++) {
            I i12 = (I) objArr[i11];
            f(i12, false);
            g(i12);
        }
    }

    private final long l(I i10) {
        AbstractC2691d0 abstractC2691d0S0 = i10.s0();
        long jC = e.f19049b.c();
        AbstractC2691d0 abstractC2691d0W = i10.W();
        while (abstractC2691d0W != null && abstractC2691d0W != abstractC2691d0S0) {
            m0 m0VarL2 = abstractC2691d0W.l2();
            jC = o.c(jC, abstractC2691d0W.t1());
            abstractC2691d0W = abstractC2691d0W.t2();
            if (m0VarL2 != null) {
                float[] fArrA = m0VarL2.a();
                int iC = c.c(fArrA);
                if (iC == 3) {
                    continue;
                } else {
                    if ((iC & 2) == 0) {
                        return n.f8087b.a();
                    }
                    jC = i0.f(fArrA, jC);
                }
            }
        }
        return o.d(jC);
    }

    private final void m(I i10) {
        long jT0;
        long jT1 = i10.s0().t1();
        I iW0 = i10.w0();
        if (iW0 != null) {
            if (!c.d(iW0.r0())) {
                m(iW0);
            }
            long jR0 = iW0.r0();
            if (c.d(jR0)) {
                if (iW0.u0()) {
                    jT0 = l(iW0);
                    iW0.I1(jT0);
                    iW0.J1(false);
                } else {
                    jT0 = iW0.t0();
                }
                jT1 = !c.d(jT0) ? n.f8087b.a() : n.k(n.k(jR0, jT0), jT1);
            } else {
                jT1 = n.f8087b.a();
            }
        }
        i10.H1(jT1);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x009d A[LOOP:2: B:24:0x0068->B:34:0x009d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a0 A[EDGE_INSN: B:52:0x00a0->B:35:0x00a0 BREAK  A[LOOP:2: B:24:0x0068->B:34:0x009d], SYNTHETIC] */
    public final void c() {
        long jB = T.b.b();
        boolean z10 = this.f44865e;
        boolean z11 = z10 || this.f44866f;
        if (z10) {
            this.f44865e = false;
            L l10 = this.f44864d;
            Object[] objArr = l10.f41685a;
            int i10 = l10.f41686b;
            for (int i11 = 0; i11 < i10; i11++) {
                ((p012ab.a) objArr[i11]).invoke();
            }
            p310w0.a aVar = this.f44862b;
            long[] jArr = aVar.f44858a;
            int i12 = aVar.f44860c;
            for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
                long j10 = jArr[i13 + 2];
                if ((((int) (j10 >> 61)) & 1) != 0) {
                    this.f44863c.c(67108863 & ((int) j10), jArr[i13], jArr[i13 + 1], jB);
                }
            }
            F fE = this.f44863c.e();
            Object[] objArr2 = fE.f41780c;
            long[] jArr2 = fE.f41778a;
            int length = jArr2.length - 2;
            if (length >= 0) {
                int i14 = 0;
                while (true) {
                    long j11 = jArr2[i14];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i14 != length) {
                            break;
                            break;
                        }
                        i14++;
                    } else {
                        int i15 = 8 - ((~(i14 - length)) >>> 31);
                        for (int i16 = 0; i16 < i15; i16++) {
                            if ((255 & j11) < 128) {
                                android.support.v4.media.session.b.a(objArr2[(i14 << 3) + i16]);
                            }
                            j11 >>= 8;
                        }
                        if (i15 != 8) {
                            break;
                        } else if (i14 != length) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                }
            }
            this.f44862b.a();
        }
        if (this.f44866f) {
            this.f44866f = false;
            this.f44863c.b(jB);
        }
        if (z11) {
            this.f44863c.a(jB);
        }
        if (this.f44867g) {
            this.f44867g = false;
            this.f44862b.b();
        }
        this.f44863c.f(jB);
    }

    public final p310w0.a d() {
        return this.f44862b;
    }

    public final void h() {
        this.f44865e = true;
    }

    public final void i(I i10) {
        this.f44865e = true;
        this.f44862b.e(i10.w());
        o(true);
    }

    public final void j(I i10) {
        if (f.f16464b) {
            long jL = l(i10);
            if (!c.d(jL)) {
                g(i10);
                return;
            }
            i10.I1(jL);
            i10.J1(false);
            I.c cVarF0 = i10.F0();
            Object[] objArr = cVarF0.f7230q;
            int iO = cVarF0.o();
            for (int i11 = 0; i11 < iO; i11++) {
                k((I) objArr[i11], false);
            }
            i(i10);
        }
    }

    public final void k(I i10, boolean z10) {
        if (f.f16464b) {
            W wJ0 = i10.j0();
            int iA0 = wJ0.A0();
            int iV0 = wJ0.v0();
            long jR0 = i10.r0();
            long jA0 = i10.a0();
            int i11 = (int) (jA0 >> 32);
            int i12 = (int) (jA0 & 4294967295L);
            m(i10);
            long jR1 = i10.r0();
            if (!c.d(jR1)) {
                f(i10, z10);
                return;
            }
            i10.E1(r.c((((long) iA0) << 32) | (4294967295L & ((long) iV0))));
            int iG = n.g(jR1);
            int iH = n.h(jR1);
            int i13 = iG + iA0;
            int i14 = iH + iV0;
            if (!z10 && n.f(jR1, jR0) && i11 == iA0 && i12 == iV0) {
                return;
            }
            e(i10, z10, iG, iH, i13, i14);
        }
    }

    public final void n(I i10) {
        this.f44862b.g(i10.w());
        h();
        this.f44867g = true;
    }

    public final void o(boolean z10) {
        boolean z11 = (z10 && this.f44868h == null) ? false : true;
        long jD = this.f44863c.d();
        if (jD >= 0 || !z11) {
            if (this.f44869i == jD && z11) {
                return;
            }
            Object obj = this.f44868h;
            if (obj != null) {
                T.b.e(obj);
            }
            long jB = T.b.b();
            long jMax = Math.max(jD, ((long) 16) + jB);
            this.f44869i = jMax;
            this.f44868h = T.b.c(jMax - jB, this.f44870j);
        }
    }

    public final void p(I i10, boolean z10, boolean z11) {
        if (i10.a()) {
            this.f44862b.j(i10.w(), z10, z11);
        }
    }

    public final void q(long j10, long j11, float[] fArr, int i10, int i11) {
        int iC = c.c(fArr);
        d dVar = this.f44863c;
        if ((iC & 2) != 0) {
            fArr = null;
        }
        this.f44866f = dVar.g(j10, j11, fArr, i10, i11) || this.f44866f;
    }
}
