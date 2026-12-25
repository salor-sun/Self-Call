package G;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes.dex */
final class Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f5719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f5722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p225q.F f5723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Lazy f5724f;

    static final class a implements p012ab.a {
        a() {
        }

        public final p225q.O a() {
            p225q.O oM = AbstractC0867w.M(Q0.this.b().size());
            Q0 q10 = Q0.this;
            int size = q10.b().size();
            for (int i10 = 0; i10 < size; i10++) {
                C0839m0 c0839m0 = (C0839m0) q10.b().get(i10);
                I.b.a(oM, AbstractC0867w.E(c0839m0), c0839m0);
            }
            return oM;
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            return I.b.b(a());
        }
    }

    public Q0(List list, int i10) {
        this.f5719a = list;
        this.f5720b = i10;
        if (!(i10 >= 0)) {
            S0.a("Invalid start index");
        }
        this.f5722d = new ArrayList();
        p225q.F f10 = new p225q.F(0, 1, null);
        int size = list.size();
        int iC = 0;
        for (int i11 = 0; i11 < size; i11++) {
            C0839m0 c0839m0 = (C0839m0) this.f5719a.get(i11);
            f10.q(c0839m0.b(), new C0815e0(i11, iC, c0839m0.c()));
            iC += c0839m0.c();
        }
        this.f5723e = f10;
        this.f5724f = Ma.j.b(new a());
    }

    public final int a() {
        return this.f5721c;
    }

    public final List b() {
        return this.f5719a;
    }

    public final p225q.O c() {
        return ((I.b) this.f5724f.getValue()).o();
    }

    public final C0839m0 d(int i10, Object obj) {
        return (C0839m0) I.b.k(c(), obj != null ? new C0836l0(Integer.valueOf(i10), obj) : Integer.valueOf(i10));
    }

    public final int e() {
        return this.f5720b;
    }

    public final List f() {
        return this.f5722d;
    }

    public final int g(C0839m0 c0839m0) {
        C0815e0 c0815e0 = (C0815e0) this.f5723e.b(c0839m0.b());
        if (c0815e0 != null) {
            return c0815e0.b();
        }
        return -1;
    }

    public final boolean h(C0839m0 c0839m0) {
        return this.f5722d.add(c0839m0);
    }

    public final void i(C0839m0 c0839m0, int i10) {
        this.f5723e.q(c0839m0.b(), new C0815e0(-1, i10, 0));
    }

    public final void j(int i10, int i11, int i12) {
        char c10;
        long j10;
        char c11;
        long j11;
        char c12 = 7;
        long j12 = -9187201950435737472L;
        if (i10 > i11) {
            p225q.F f10 = this.f5723e;
            Object[] objArr = f10.f41780c;
            long[] jArr = f10.f41778a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i13 = 0;
            while (true) {
                long j13 = jArr[i13];
                if ((((~j13) << c12) & j13 & j12) != j12) {
                    int i14 = 8 - ((~(i13 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j13 & 255) < 128) {
                            c11 = c12;
                            C0815e0 c0815e0 = (C0815e0) objArr[(i13 << 3) + i15];
                            j11 = j12;
                            int iB = c0815e0.b();
                            if (i10 <= iB && iB < i10 + i12) {
                                c0815e0.e((iB - i10) + i11);
                            } else if (i11 <= iB && iB < i10) {
                                c0815e0.e(iB + i12);
                            }
                        } else {
                            c11 = c12;
                            j11 = j12;
                        }
                        j13 >>= 8;
                        i15++;
                        c12 = c11;
                        j12 = j11;
                    }
                    c10 = c12;
                    j10 = j12;
                    if (i14 != 8) {
                        return;
                    }
                } else {
                    c10 = c12;
                    j10 = j12;
                }
                if (i13 == length) {
                    return;
                }
                i13++;
                c12 = c10;
                j12 = j10;
            }
        } else {
            if (i11 <= i10) {
                return;
            }
            p225q.F f11 = this.f5723e;
            Object[] objArr2 = f11.f41780c;
            long[] jArr2 = f11.f41778a;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i16 = 0;
            while (true) {
                long j14 = jArr2[i16];
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i17 = 8 - ((~(i16 - length2)) >>> 31);
                    for (int i18 = 0; i18 < i17; i18++) {
                        if ((j14 & 255) < 128) {
                            C0815e0 c0815e1 = (C0815e0) objArr2[(i16 << 3) + i18];
                            int iB2 = c0815e1.b();
                            if (i10 <= iB2 && iB2 < i10 + i12) {
                                c0815e1.e((iB2 - i10) + i11);
                            } else if (i10 + 1 <= iB2 && iB2 < i11) {
                                c0815e1.e(iB2 - i12);
                            }
                        }
                        j14 >>= 8;
                    }
                    if (i17 != 8) {
                        return;
                    }
                }
                if (i16 == length2) {
                    return;
                } else {
                    i16++;
                }
            }
        }
    }

    public final void k(int i10, int i11) {
        char c10;
        long j10;
        char c11;
        long j11;
        char c12 = 7;
        long j12 = -9187201950435737472L;
        if (i10 > i11) {
            p225q.F f10 = this.f5723e;
            Object[] objArr = f10.f41780c;
            long[] jArr = f10.f41778a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i12 = 0;
            while (true) {
                long j13 = jArr[i12];
                if ((((~j13) << c12) & j13 & j12) != j12) {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    int i14 = 0;
                    while (i14 < i13) {
                        if ((j13 & 255) < 128) {
                            c11 = c12;
                            C0815e0 c0815e0 = (C0815e0) objArr[(i12 << 3) + i14];
                            j11 = j12;
                            int iC = c0815e0.c();
                            if (iC == i10) {
                                c0815e0.f(i11);
                            } else if (i11 <= iC && iC < i10) {
                                c0815e0.f(iC + 1);
                            }
                        } else {
                            c11 = c12;
                            j11 = j12;
                        }
                        j13 >>= 8;
                        i14++;
                        c12 = c11;
                        j12 = j11;
                    }
                    c10 = c12;
                    j10 = j12;
                    if (i13 != 8) {
                        return;
                    }
                } else {
                    c10 = c12;
                    j10 = j12;
                }
                if (i12 == length) {
                    return;
                }
                i12++;
                c12 = c10;
                j12 = j10;
            }
        } else {
            if (i11 <= i10) {
                return;
            }
            p225q.F f11 = this.f5723e;
            Object[] objArr2 = f11.f41780c;
            long[] jArr2 = f11.f41778a;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i15 = 0;
            while (true) {
                long j14 = jArr2[i15];
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i16 = 8 - ((~(i15 - length2)) >>> 31);
                    for (int i17 = 0; i17 < i16; i17++) {
                        if ((j14 & 255) < 128) {
                            C0815e0 c0815e1 = (C0815e0) objArr2[(i15 << 3) + i17];
                            int iC2 = c0815e1.c();
                            if (iC2 == i10) {
                                c0815e1.f(i11);
                            } else if (i10 + 1 <= iC2 && iC2 < i11) {
                                c0815e1.f(iC2 - 1);
                            }
                        }
                        j14 >>= 8;
                    }
                    if (i16 != 8) {
                        return;
                    }
                }
                if (i15 == length2) {
                    return;
                } else {
                    i15++;
                }
            }
        }
    }

    public final void l(int i10) {
        this.f5721c = i10;
    }

    public final int m(C0839m0 c0839m0) {
        C0815e0 c0815e0 = (C0815e0) this.f5723e.b(c0839m0.b());
        if (c0815e0 != null) {
            return c0815e0.c();
        }
        return -1;
    }

    public final boolean n(int i10, int i11) {
        int iB;
        C0815e0 c0815e0 = (C0815e0) this.f5723e.b(i10);
        if (c0815e0 == null) {
            return false;
        }
        int iB2 = c0815e0.b();
        int iA = i11 - c0815e0.a();
        c0815e0.d(i11);
        if (iA == 0) {
            return true;
        }
        p225q.F f10 = this.f5723e;
        Object[] objArr = f10.f41780c;
        long[] jArr = f10.f41778a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i12 = 0;
        while (true) {
            long j10 = jArr[i12];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8 - ((~(i12 - length)) >>> 31);
                for (int i14 = 0; i14 < i13; i14++) {
                    if ((255 & j10) < 128) {
                        C0815e0 c0815e1 = (C0815e0) objArr[(i12 << 3) + i14];
                        if (c0815e1.b() >= iB2 && !p026bb.n.c(c0815e1, c0815e0) && (iB = c0815e1.b() + iA) >= 0) {
                            c0815e1.e(iB);
                        }
                    }
                    j10 >>= 8;
                }
                if (i13 != 8) {
                    return true;
                }
            }
            if (i12 == length) {
                return true;
            }
            i12++;
        }
    }

    public final int o(C0839m0 c0839m0) {
        C0815e0 c0815e0 = (C0815e0) this.f5723e.b(c0839m0.b());
        return c0815e0 != null ? c0815e0.a() : c0839m0.c();
    }
}
