package Y;

import Ma.D;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p026bb.AbstractC1954l;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2703k;
import p198o0.C2687b0;
import p198o0.I;
import p198o0.n0;
import p225q.P;
import p225q.c0;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f18780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n0 f18781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final P f18782c = c0.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final P f18783d = c0.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f18784e;

    /* synthetic */ class a extends AbstractC1954l implements p012ab.a {
        a(Object obj) {
            super(0, obj, f.class, "invalidateNodes", "invalidateNodes()V", 0);
        }

        public final void J() {
            ((f) this.f27342r).c();
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            J();
            return D.f10906a;
        }
    }

    public f(j jVar, n0 n0Var) {
        this.f18780a = jVar;
        this.f18781b = n0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:69:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0140 A[LOOP:4: B:60:0x0112->B:70:0x0140, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x0143 A[EDGE_INSN: B:91:0x0143->B:71:0x0143 BREAK  A[LOOP:4: B:60:0x0112->B:70:0x0140], SYNTHETIC] */
    public final void c() {
        C2687b0 c2687b0Q0;
        long j10;
        androidx.compose.ui.focus.k kVarG = this.f18780a.g();
        long j11 = 255;
        if (kVarG == null) {
            P p10 = this.f18783d;
            Object[] objArr = p10.f41724b;
            long[] jArr = p10.f41723a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j12 = jArr[i10];
                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        int i12 = 0;
                        while (i12 < i11) {
                            if ((j12 & j11) < 128) {
                                ((d) objArr[(i10 << 3) + i12]).t0(o.Inactive);
                            }
                            j12 >>= 8;
                            i12++;
                            j11 = j11;
                        }
                        j10 = j11;
                        if (i11 != 8) {
                            break;
                        }
                    } else {
                        j10 = j11;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                    j11 = j10;
                }
            }
        } else if (kVarG.t1()) {
            if (this.f18782c.a(kVarG)) {
                kVarG.V1();
            }
            o oVarN = kVarG.N();
            int iA = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) | AbstractC2695f0.a(4096);
            if (!kVarG.e0().t1()) {
                p156l0.a.b("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.e.c cVarE0 = kVarG.e0();
            I iL = AbstractC2703k.l(kVarG);
            int i13 = 0;
            while (iL != null) {
                if ((iL.q0().k().j1() & iA) != 0) {
                    while (cVarE0 != null) {
                        if ((cVarE0.o1() & iA) != 0) {
                            if ((AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) & cVarE0.o1()) != 0) {
                                i13++;
                            }
                            if ((cVarE0 instanceof d) && this.f18783d.a(cVarE0)) {
                                if (i13 <= 1) {
                                    ((d) cVarE0).t0(oVarN);
                                } else {
                                    ((d) cVarE0).t0(o.ActiveParent);
                                }
                                this.f18783d.y(cVarE0);
                            }
                        }
                        cVarE0 = cVarE0.q1();
                    }
                }
                iL = iL.w0();
                cVarE0 = (iL == null || (c2687b0Q0 = iL.q0()) == null) ? null : c2687b0Q0.o();
            }
            P p11 = this.f18783d;
            Object[] objArr2 = p11.f41724b;
            long[] jArr2 = p11.f41723a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i14 = 0;
                while (true) {
                    long j13 = jArr2[i14];
                    if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i14 != length2) {
                            break;
                            break;
                        }
                        i14++;
                    } else {
                        int i15 = 8 - ((~(i14 - length2)) >>> 31);
                        for (int i16 = 0; i16 < i15; i16++) {
                            if ((j13 & 255) < 128) {
                                ((d) objArr2[(i14 << 3) + i16]).t0(o.Inactive);
                            }
                            j13 >>= 8;
                        }
                        if (i15 != 8) {
                            break;
                        } else if (i14 != length2) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                }
            }
        }
        d();
        this.f18782c.m();
        this.f18783d.m();
        this.f18784e = false;
    }

    private final void d() {
        if (this.f18780a.g() == null || this.f18780a.n() == o.Inactive) {
            this.f18780a.b();
        }
    }

    public final boolean b() {
        return this.f18784e;
    }

    public final void e() {
        if (this.f18784e) {
            return;
        }
        this.f18781b.G(new a(this));
        this.f18784e = true;
    }

    public final void f(d dVar) {
        if (this.f18783d.h(dVar)) {
            e();
        }
    }

    public final void g(androidx.compose.ui.focus.k kVar) {
        if (this.f18782c.h(kVar)) {
            e();
        }
    }
}
