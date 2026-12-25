package androidx.media3.exoplayer.smoothstreaming;

import D1.C0739v;
import D1.X;
import G1.AbstractC0879a;
import I1.B;
import L1.M;
import Q1.t;
import Q1.u;
import Z1.C;
import Z1.InterfaceC1600j;
import Z1.L;
import Z1.c0;
import Z1.d0;
import Z1.n0;
import androidx.media3.exoplayer.C1849q0;
import java.util.ArrayList;
import p003a2.h;
import p023b8.AbstractC1937u;
import p031c2.A;
import p046d2.e;
import p046d2.k;
import p046d2.n;

/* JADX INFO: loaded from: classes.dex */
final class d implements C, d0.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private C.a f25269A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Y1.a f25270B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private h[] f25271C = s(0);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private d0 f25272D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final b.a f25273q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final B f25274r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final n f25275s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final u f25276t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final t.a f25277u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final k f25278v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final L.a f25279w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final p046d2.b f25280x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final n0 f25281y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final InterfaceC1600j f25282z;

    public d(Y1.a aVar, b.a aVar2, B b10, InterfaceC1600j interfaceC1600j, e eVar, u uVar, t.a aVar3, k kVar, L.a aVar4, n nVar, p046d2.b bVar) {
        this.f25270B = aVar;
        this.f25273q = aVar2;
        this.f25274r = b10;
        this.f25275s = nVar;
        this.f25276t = uVar;
        this.f25277u = aVar3;
        this.f25278v = kVar;
        this.f25279w = aVar4;
        this.f25280x = bVar;
        this.f25282z = interfaceC1600j;
        this.f25281y = r(aVar, uVar, aVar2);
        this.f25272D = interfaceC1600j.empty();
    }

    private h p(A a10, long j10) {
        int iD = this.f25281y.d(a10.l());
        return new h(this.f25270B.f18799f[iD].f18805a, null, null, this.f25273q.c(this.f25275s, this.f25270B, iD, a10, this.f25274r, null), this, this.f25280x, j10, this.f25276t, this.f25277u, this.f25278v, this.f25279w, false, null);
    }

    private static n0 r(Y1.a aVar, u uVar, b.a aVar2) {
        X[] xArr = new X[aVar.f18799f.length];
        int i10 = 0;
        while (true) {
            Y1.a.b[] bVarArr = aVar.f18799f;
            if (i10 >= bVarArr.length) {
                return new n0(xArr);
            }
            C0739v[] c0739vArr = bVarArr[i10].f18814j;
            C0739v[] c0739vArr2 = new C0739v[c0739vArr.length];
            for (int i11 = 0; i11 < c0739vArr.length; i11++) {
                C0739v c0739v = c0739vArr[i11];
                c0739vArr2[i11] = aVar2.d(c0739v.b().X(uVar.b(c0739v)).P());
            }
            xArr[i10] = new X(Integer.toString(i10), c0739vArr2);
            i10++;
        }
    }

    private static h[] s(int i10) {
        return new h[i10];
    }

    @Override // Z1.C, Z1.d0
    public boolean a(C1849q0 c1849q0) {
        return this.f25272D.a(c1849q0);
    }

    @Override // Z1.C, Z1.d0
    public long c() {
        return this.f25272D.c();
    }

    @Override // Z1.C, Z1.d0
    public boolean d() {
        return this.f25272D.d();
    }

    @Override // Z1.C
    public long e(long j10, M m10) {
        for (h hVar : this.f25271C) {
            if (hVar.f19856q == 2) {
                return hVar.e(j10, m10);
            }
        }
        return j10;
    }

    @Override // Z1.C, Z1.d0
    public long h() {
        return this.f25272D.h();
    }

    @Override // Z1.C, Z1.d0
    public void i(long j10) {
        this.f25272D.i(j10);
    }

    @Override // Z1.C
    public long j(A[] aArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j10) {
        A a10;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < aArr.length; i10++) {
            c0 c0Var = c0VarArr[i10];
            if (c0Var != null) {
                h hVar = (h) c0Var;
                if (aArr[i10] == null || !zArr[i10]) {
                    hVar.T();
                    c0VarArr[i10] = null;
                } else {
                    ((b) hVar.H()).c((A) AbstractC0879a.e(aArr[i10]));
                    arrayList.add(hVar);
                }
            }
            if (c0VarArr[i10] == null && (a10 = aArr[i10]) != null) {
                h hVarP = p(a10, j10);
                arrayList.add(hVarP);
                c0VarArr[i10] = hVarP;
                zArr2[i10] = true;
            }
        }
        h[] hVarArrS = s(arrayList.size());
        this.f25271C = hVarArrS;
        arrayList.toArray(hVarArrS);
        this.f25272D = this.f25282z.a(arrayList, p023b8.A.k(arrayList, new p009a8.e() { // from class: androidx.media3.exoplayer.smoothstreaming.c
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return AbstractC1937u.G(Integer.valueOf(((h) obj).f19856q));
            }
        }));
        return j10;
    }

    @Override // Z1.C
    public long k(long j10) throws Throwable {
        for (h hVar : this.f25271C) {
            hVar.W(j10);
        }
        return j10;
    }

    @Override // Z1.C
    public long l() {
        return -9223372036854775807L;
    }

    @Override // Z1.C
    public void m(C.a aVar, long j10) {
        this.f25269A = aVar;
        aVar.n(this);
    }

    @Override // Z1.C
    public void q() {
        this.f25275s.b();
    }

    @Override // Z1.d0.a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void g(h hVar) {
        ((C.a) AbstractC0879a.e(this.f25269A)).g(this);
    }

    @Override // Z1.C
    public n0 u() {
        return this.f25281y;
    }

    @Override // Z1.C
    public void v(long j10, boolean z10) {
        for (h hVar : this.f25271C) {
            hVar.v(j10, z10);
        }
    }

    public void w() {
        for (h hVar : this.f25271C) {
            hVar.T();
        }
        this.f25269A = null;
    }

    public void x(Y1.a aVar) {
        this.f25270B = aVar;
        for (h hVar : this.f25271C) {
            ((b) hVar.H()).d(aVar);
        }
        ((C.a) AbstractC0879a.e(this.f25269A)).g(this);
    }
}
