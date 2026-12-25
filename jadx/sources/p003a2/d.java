package p003a2;

import B2.h;
import D1.C0739v;
import D1.InterfaceC0730l;
import E2.g;
import E2.n;
import G1.AbstractC0879a;
import G1.H;
import G1.Y;
import M1.K1;
import android.util.SparseArray;
import java.util.List;
import java.util.Objects;
import p102h2.C2463g;
import p102h2.C2470n;
import p102h2.I;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;
import p102h2.J;
import p102h2.O;
import p102h2.r;
import p354z2.e;

/* JADX INFO: loaded from: classes.dex */
public final class d implements r, f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC2472p f19811q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f19812r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final C0739v f19813s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final SparseArray f19814t = new SparseArray();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f19815u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private f.b f19816v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f19817w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private J f19818x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private C0739v[] f19819y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final b f19810z = new b();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final I f19809A = new I();

    private static final class a implements O {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f19820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f19821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C0739v f19822c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final C2470n f19823d = new C2470n();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public C0739v f19824e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private O f19825f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f19826g;

        public a(int i10, int i11, C0739v c0739v) {
            this.f19820a = i10;
            this.f19821b = i11;
            this.f19822c = c0739v;
        }

        @Override // p102h2.O
        public void a(long j10, int i10, int i11, int i12, O.a aVar) {
            long j11 = this.f19826g;
            if (j11 != -9223372036854775807L && j10 >= j11) {
                this.f19825f = this.f19823d;
            }
            ((O) Y.l(this.f19825f)).a(j10, i10, i11, i12, aVar);
        }

        @Override // p102h2.O
        public int d(InterfaceC0730l interfaceC0730l, int i10, boolean z10, int i11) {
            return ((O) Y.l(this.f19825f)).b(interfaceC0730l, i10, z10);
        }

        @Override // p102h2.O
        public void e(C0739v c0739v) {
            C0739v c0739v2 = this.f19822c;
            if (c0739v2 != null) {
                c0739v = c0739v.m(c0739v2);
            }
            this.f19824e = c0739v;
            ((O) Y.l(this.f19825f)).e(this.f19824e);
        }

        @Override // p102h2.O
        public void g(H h10, int i10, int i11) {
            ((O) Y.l(this.f19825f)).c(h10, i10);
        }

        public void h(f.b bVar, long j10) {
            if (bVar == null) {
                this.f19825f = this.f19823d;
                return;
            }
            this.f19826g = j10;
            O oF = bVar.f(this.f19820a, this.f19821b);
            this.f19825f = oF;
            C0739v c0739v = this.f19824e;
            if (c0739v != null) {
                oF.e(c0739v);
            }
        }
    }

    public static final class b implements f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private E2.r.a f19827a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f19828b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f19829c;

        @Override // a2.f.a
        public C0739v d(C0739v c0739v) {
            String str;
            if (!this.f19828b || !this.f19827a.b(c0739v)) {
                return c0739v;
            }
            C0739v.b bVarY = c0739v.b().y0("application/x-media3-cues").Y(this.f19827a.d(c0739v));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(c0739v.f3357o);
            if (c0739v.f3353k != null) {
                str = " " + c0739v.f3353k;
            } else {
                str = "";
            }
            sb2.append(str);
            return bVarY.U(sb2.toString()).C0(Long.MAX_VALUE).P();
        }

        @Override // a2.f.a
        public f e(int i10, C0739v c0739v, boolean z10, List list, O o10, K1 k10) {
            InterfaceC2472p hVar;
            String str = c0739v.f3356n;
            if (!D1.I.s(str)) {
                if (D1.I.r(str)) {
                    hVar = new e(this.f19827a, this.f19828b ? 1 : 3);
                } else if (Objects.equals(str, "image/jpeg")) {
                    hVar = new p214p2.a(1);
                } else if (Objects.equals(str, "image/png")) {
                    hVar = new D2.a();
                } else {
                    int i11 = z10 ? 4 : 0;
                    if (!this.f19828b) {
                        i11 |= 32;
                    }
                    hVar = new h(this.f19827a, i11 | h.j(this.f19829c), null, null, list, o10);
                }
            } else {
                if (!this.f19828b) {
                    return null;
                }
                hVar = new n(this.f19827a.c(c0739v), c0739v);
            }
            return new d(hVar, i10, c0739v);
        }

        @Override // a2.f.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b b(boolean z10) {
            this.f19828b = z10;
            return this;
        }

        @Override // a2.f.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public b c(int i10) {
            this.f19829c = i10;
            return this;
        }

        @Override // a2.f.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public b a(E2.r.a aVar) {
            this.f19827a = (E2.r.a) AbstractC0879a.e(aVar);
            return this;
        }
    }

    public d(InterfaceC2472p interfaceC2472p, int i10, C0739v c0739v) {
        this.f19811q = interfaceC2472p;
        this.f19812r = i10;
        this.f19813s = c0739v;
    }

    @Override // p003a2.f
    public void a() {
        this.f19811q.a();
    }

    @Override // p003a2.f
    public boolean b(InterfaceC2473q interfaceC2473q) {
        int iN = this.f19811q.n(interfaceC2473q, f19809A);
        AbstractC0879a.g(iN != 1);
        return iN == 0;
    }

    @Override // p003a2.f
    public C2463g c() {
        J j10 = this.f19818x;
        if (j10 instanceof C2463g) {
            return (C2463g) j10;
        }
        return null;
    }

    @Override // p003a2.f
    public C0739v[] d() {
        return this.f19819y;
    }

    @Override // p003a2.f
    public void e(f.b bVar, long j10, long j11) {
        this.f19816v = bVar;
        this.f19817w = j11;
        if (!this.f19815u) {
            this.f19811q.d(this);
            if (j10 != -9223372036854775807L) {
                this.f19811q.b(0L, j10);
            }
            this.f19815u = true;
            return;
        }
        InterfaceC2472p interfaceC2472p = this.f19811q;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        interfaceC2472p.b(0L, j10);
        for (int i10 = 0; i10 < this.f19814t.size(); i10++) {
            ((a) this.f19814t.valueAt(i10)).h(bVar, j11);
        }
    }

    @Override // p102h2.r
    public O f(int i10, int i11) {
        a aVar = (a) this.f19814t.get(i10);
        if (aVar == null) {
            AbstractC0879a.g(this.f19819y == null);
            aVar = new a(i10, i11, i11 == this.f19812r ? this.f19813s : null);
            aVar.h(this.f19816v, this.f19817w);
            this.f19814t.put(i10, aVar);
        }
        return aVar;
    }

    @Override // p102h2.r
    public void g(J j10) {
        this.f19818x = j10;
    }

    @Override // p102h2.r
    public void r() {
        C0739v[] c0739vArr = new C0739v[this.f19814t.size()];
        for (int i10 = 0; i10 < this.f19814t.size(); i10++) {
            c0739vArr[i10] = (C0739v) AbstractC0879a.i(((a) this.f19814t.valueAt(i10)).f19824e);
        }
        this.f19819y = c0739vArr;
    }
}
