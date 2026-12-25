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

/* JADX INFO: renamed from: y.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3197s implements s, G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3181b.k f45486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.b f45487b;

    public C3197s(C3181b.k kVar, d.b bVar) {
        this.f45486a = kVar;
        this.f45487b = bVar;
    }

    private final int i(m mVar, I i10, int i11, int i12, t tVar) {
        v vVarA = i10 != null ? i10.a() : null;
        return vVarA != null ? vVarA.a(i11 - mVar.C0(), tVar, mVar, i12) : this.f45487b.a(0, i11 - mVar.C0(), tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D j(m[] mVarArr, C3197s c3197s, int i10, int i11, j jVar, int[] iArr, m.a aVar) {
        int length = mVarArr.length;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            m mVar = mVarArr[i12];
            n.d(mVar);
            m.a.L(aVar, mVar, c3197s.i(mVar, F.c(mVar), i10, i11, jVar.getLayoutDirection()), iArr[i13], 0.0f, 4, null);
            i12++;
            i13++;
        }
        return D.f10906a;
    }

    @Override // p337y.G
    public long b(int i10, int i11, int i12, int i13, boolean z10) {
        return AbstractC3196q.b(z10, i10, i11, i12, i13);
    }

    @Override // p337y.G
    public void c(int i10, int[] iArr, int[] iArr2, j jVar) {
        this.f45486a.b(jVar, i10, iArr, iArr2);
    }

    @Override // p170m0.s
    public p170m0.t d(j jVar, List list, long j10) {
        return H.a(this, b.m(j10), b.n(j10), b.k(j10), b.l(j10), jVar.i0(this.f45486a.a()), jVar, list, new m[list.size()], 0, list.size(), (3072 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? null : null, (3072 & 2048) != 0 ? 0 : 0);
    }

    @Override // p337y.G
    public p170m0.t e(final m[] mVarArr, final j jVar, final int i10, final int[] iArr, int i11, final int i12, int[] iArr2, int i13, int i14, int i15) {
        return j.k0(jVar, i12, i11, null, new Function1() { // from class: y.r
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return C3197s.j(mVarArr, this, i12, i10, jVar, iArr, (m.a) obj);
            }
        }, 4, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3197s)) {
            return false;
        }
        C3197s c3197s = (C3197s) obj;
        return n.c(this.f45486a, c3197s.f45486a) && n.c(this.f45487b, c3197s.f45487b);
    }

    @Override // p337y.G
    public int f(m mVar) {
        return mVar.t0();
    }

    @Override // p337y.G
    public int g(m mVar) {
        return mVar.C0();
    }

    public int hashCode() {
        return (this.f45486a.hashCode() * 31) + this.f45487b.hashCode();
    }

    public String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.f45486a + ", horizontalAlignment=" + this.f45487b + ')';
    }
}
