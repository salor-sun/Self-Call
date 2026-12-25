package p114i0;

import I.c;
import Ma.D;
import androidx.compose.ui.e;
import java.util.List;
import p026bb.n;
import p026bb.p;
import p170m0.i;
import p225q.I;
import p225q.L;

/* JADX INFO: renamed from: i0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2509e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f37452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f37453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f37454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f37455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f37456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final L f37457f = new L(0, 1, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C2518n f37458g = new C2518n();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final I f37459h = new I(10);

    /* JADX INFO: renamed from: i0.e$a */
    static final class a extends p implements p012ab.a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ e.c f37461s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e.c cVar) {
            super(0);
            this.f37461s = cVar;
        }

        public final void a() {
            C2509e.this.g(this.f37461s);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    public C2509e(i iVar) {
        this.f37452a = iVar;
    }

    private final void f(long j10, L l10) {
        this.f37458g.h(j10, l10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(e.c cVar) {
        if (!this.f37453b) {
            this.f37458g.i(cVar);
        } else {
            this.f37456e = true;
            this.f37457f.k(cVar);
        }
    }

    public final void b(long j10, List list, boolean z10) {
        Object obj;
        C2518n c2518n = this.f37458g;
        this.f37459h.g();
        int size = list.size();
        boolean z11 = true;
        for (int i10 = 0; i10 < size; i10++) {
            e.c cVar = (e.c) list.get(i10);
            if (cVar.t1()) {
                cVar.F1(new a(cVar));
                if (z11) {
                    c cVarG = c2518n.g();
                    Object[] objArr = cVarG.f7230q;
                    int iO = cVarG.o();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= iO) {
                            obj = null;
                            break;
                        }
                        obj = objArr[i11];
                        if (n.c(((C2517m) obj).k(), cVar)) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                    C2517m c2517m = (C2517m) obj;
                    if (c2517m != null) {
                        c2517m.n();
                        c2517m.l().a(j10);
                        I i12 = this.f37459h;
                        Object objB = i12.b(j10);
                        if (objB == null) {
                            objB = new L(0, 1, null);
                            i12.q(j10, objB);
                        }
                        ((L) objB).k(c2517m);
                        c2518n = c2517m;
                    } else {
                        z11 = false;
                    }
                }
                C2517m c2517m2 = new C2517m(cVar);
                c2517m2.l().a(j10);
                I i13 = this.f37459h;
                Object objB2 = i13.b(j10);
                if (objB2 == null) {
                    objB2 = new L(0, 1, null);
                    i13.q(j10, objB2);
                }
                ((L) objB2).k(c2517m2);
                c2518n.g().b(c2517m2);
                c2518n = c2517m2;
            }
        }
        if (!z10) {
            return;
        }
        I i14 = this.f37459h;
        long[] jArr = i14.f41804b;
        Object[] objArr2 = i14.f41805c;
        long[] jArr2 = i14.f41803a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return;
        }
        int i15 = 0;
        while (true) {
            long j11 = jArr2[i15];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i16 = 8 - ((~(i15 - length)) >>> 31);
                for (int i17 = 0; i17 < i16; i17++) {
                    if ((255 & j11) < 128) {
                        int i18 = (i15 << 3) + i17;
                        f(jArr[i18], (L) objArr2[i18]);
                    }
                    j11 >>= 8;
                }
                if (i16 != 8) {
                    return;
                }
            }
            if (i15 == length) {
                return;
            } else {
                i15++;
            }
        }
    }

    public final void c() {
        if (this.f37455d) {
            this.f37455d = true;
        } else {
            this.f37458g.c();
        }
    }

    public final boolean d(C2511g c2511g, boolean z10) {
        if (!this.f37458g.a(c2511g.b(), this.f37452a, c2511g, z10)) {
            return false;
        }
        boolean z11 = true;
        this.f37453b = true;
        boolean zF = this.f37458g.f(c2511g.b(), this.f37452a, c2511g, z10);
        if (!this.f37458g.e(c2511g) && !zF) {
            z11 = false;
        }
        this.f37453b = false;
        if (this.f37456e) {
            this.f37456e = false;
            int iD = this.f37457f.d();
            for (int i10 = 0; i10 < iD; i10++) {
                g((e.c) this.f37457f.c(i10));
            }
            this.f37457f.n();
        }
        if (this.f37454c) {
            this.f37454c = false;
            e();
        }
        if (this.f37455d) {
            this.f37455d = false;
            c();
        }
        return z11;
    }

    public final void e() {
        if (this.f37453b) {
            this.f37454c = true;
        } else {
            this.f37458g.d();
            c();
        }
    }
}
