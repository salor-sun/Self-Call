package p337y;

import K0.b;
import K0.c;
import Ma.D;
import T.d;
import androidx.compose.ui.layout.j;
import androidx.compose.ui.layout.m;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p026bb.B;
import p026bb.n;
import p170m0.r;
import p170m0.s;
import p170m0.t;

/* JADX INFO: renamed from: y.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C3189j implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f45463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f45464b;

    public C3189j(d dVar, boolean z10) {
        this.f45463a = dVar;
        this.f45464b = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D e(m.a aVar) {
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D f(m mVar, r rVar, j jVar, int i10, int i11, C3189j c3189j, m.a aVar) {
        AbstractC3185f.j(aVar, mVar, rVar, jVar.getLayoutDirection(), i10, i11, c3189j.f45463a);
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D g(m[] mVarArr, List list, j jVar, B b10, B b11, C3189j c3189j, m.a aVar) {
        int length = mVarArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            m mVar = mVarArr[i10];
            n.e(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
            AbstractC3185f.j(aVar, mVar, (r) list.get(i11), jVar.getLayoutDirection(), b10.f27315q, b11.f27315q, c3189j.f45463a);
            i10++;
            i11++;
        }
        return D.f10906a;
    }

    @Override // p170m0.s
    public t d(final j jVar, final List list, long j10) {
        int iM;
        final int i10;
        final m mVarU;
        if (list.isEmpty()) {
            return j.k0(jVar, b.n(j10), b.m(j10), null, new Function1() { // from class: y.g
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return C3189j.e((m.a) obj);
                }
            }, 4, null);
        }
        long jB = this.f45464b ? j10 : b.b((-8589934589L) & j10);
        if (list.size() == 1) {
            final r rVar = (r) list.get(0);
            if (AbstractC3185f.h(rVar)) {
                int iN = b.n(j10);
                iM = b.m(j10);
                i10 = iN;
                mVarU = rVar.U(b.f8068b.c(b.n(j10), b.m(j10)));
            } else {
                m mVarU2 = rVar.U(jB);
                int iMax = Math.max(b.n(j10), mVarU2.C0());
                iM = Math.max(b.m(j10), mVarU2.t0());
                i10 = iMax;
                mVarU = mVarU2;
            }
            final int i11 = iM;
            return j.k0(jVar, i10, i11, null, new Function1() { // from class: y.h
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return C3189j.f(mVarU, rVar, jVar, i10, i11, this, (m.a) obj);
                }
            }, 4, null);
        }
        final m[] mVarArr = new m[list.size()];
        final B b10 = new B();
        b10.f27315q = b.n(j10);
        final B b11 = new B();
        b11.f27315q = b.m(j10);
        int size = list.size();
        boolean z10 = false;
        for (int i12 = 0; i12 < size; i12++) {
            r rVar2 = (r) list.get(i12);
            if (AbstractC3185f.h(rVar2)) {
                z10 = true;
            } else {
                m mVarU3 = rVar2.U(jB);
                mVarArr[i12] = mVarU3;
                b10.f27315q = Math.max(b10.f27315q, mVarU3.C0());
                b11.f27315q = Math.max(b11.f27315q, mVarU3.t0());
            }
        }
        if (z10) {
            int i13 = b10.f27315q;
            int i14 = i13 != Integer.MAX_VALUE ? i13 : 0;
            int i15 = b11.f27315q;
            long jA = c.a(i14, i13, i15 != Integer.MAX_VALUE ? i15 : 0, i15);
            int size2 = list.size();
            for (int i16 = 0; i16 < size2; i16++) {
                r rVar3 = (r) list.get(i16);
                if (AbstractC3185f.h(rVar3)) {
                    mVarArr[i16] = rVar3.U(jA);
                }
            }
        }
        return j.k0(jVar, b10.f27315q, b11.f27315q, null, new Function1() { // from class: y.i
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return C3189j.g(mVarArr, list, jVar, b10, b11, this, (m.a) obj);
            }
        }, 4, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3189j)) {
            return false;
        }
        C3189j c3189j = (C3189j) obj;
        return n.c(this.f45463a, c3189j.f45463a) && this.f45464b == c3189j.f45464b;
    }

    public int hashCode() {
        return (this.f45463a.hashCode() * 31) + Boolean.hashCode(this.f45464b);
    }

    public String toString() {
        return "BoxMeasurePolicy(alignment=" + this.f45463a + ", propagateMinConstraints=" + this.f45464b + ')';
    }
}
