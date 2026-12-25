package p337y;

import K0.b;
import K0.t;
import Ma.D;
import T.d;
import androidx.compose.ui.layout.j;
import androidx.compose.ui.layout.m;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p170m0.s;

/* JADX INFO: loaded from: classes.dex */
public final class L implements s, G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3181b.d f45417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.c f45418b;

    public L(C3181b.d dVar, d.c cVar) {
        this.f45417a = dVar;
        this.f45418b = cVar;
    }

    private final int i(m mVar, I i10, int i11, int i12) {
        v vVarA = i10 != null ? i10.a() : null;
        return vVarA != null ? vVarA.a(i11 - mVar.t0(), t.Ltr, mVar, i12) : this.f45418b.a(0, i11 - mVar.t0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D j(m[] mVarArr, L l10, int i10, int i11, int[] iArr, m.a aVar) {
        int length = mVarArr.length;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            m mVar = mVarArr[i12];
            n.d(mVar);
            m.a.L(aVar, mVar, iArr[i13], l10.i(mVar, F.c(mVar), i10, i11), 0.0f, 4, null);
            i12++;
            i13++;
        }
        return D.f10906a;
    }

    @Override // p337y.G
    public long b(int i10, int i11, int i12, int i13, boolean z10) {
        return J.a(z10, i10, i11, i12, i13);
    }

    @Override // p337y.G
    public void c(int i10, int[] iArr, int[] iArr2, j jVar) {
        this.f45417a.c(jVar, i10, iArr, jVar.getLayoutDirection(), iArr2);
    }

    @Override // p170m0.s
    public p170m0.t d(j jVar, List list, long j10) {
        return H.a(this, b.n(j10), b.m(j10), b.l(j10), b.k(j10), jVar.i0(this.f45417a.a()), jVar, list, new m[list.size()], 0, list.size(), (3072 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? null : null, (3072 & 2048) != 0 ? 0 : 0);
    }

    @Override // p337y.G
    public p170m0.t e(final m[] mVarArr, j jVar, final int i10, final int[] iArr, int i11, final int i12, int[] iArr2, int i13, int i14, int i15) {
        return j.k0(jVar, i11, i12, null, new Function1() { // from class: y.K
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return L.j(mVarArr, this, i12, i10, iArr, (m.a) obj);
            }
        }, 4, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l10 = (L) obj;
        return n.c(this.f45417a, l10.f45417a) && n.c(this.f45418b, l10.f45418b);
    }

    @Override // p337y.G
    public int f(m mVar) {
        return mVar.C0();
    }

    @Override // p337y.G
    public int g(m mVar) {
        return mVar.t0();
    }

    public int hashCode() {
        return (this.f45417a.hashCode() * 31) + this.f45418b.hashCode();
    }

    public String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.f45417a + ", verticalAlignment=" + this.f45418b + ')';
    }
}
