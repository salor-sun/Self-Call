package Q;

import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Q.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1228i extends AbstractC1231l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Function1 f13225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f13226h;

    public C1228i(long j10, C1236q c1236q, Function1 function1) {
        super(j10, c1236q, null);
        this.f13225g = function1;
        this.f13226h = 1;
    }

    @Override // Q.AbstractC1231l
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public Function1 g() {
        return this.f13225g;
    }

    @Override // Q.AbstractC1231l
    public void d() {
        if (e()) {
            return;
        }
        n(this);
        super.d();
        R.b.d(this);
    }

    @Override // Q.AbstractC1231l
    public boolean h() {
        return true;
    }

    @Override // Q.AbstractC1231l
    public Function1 k() {
        return null;
    }

    @Override // Q.AbstractC1231l
    public void m(AbstractC1231l abstractC1231l) {
        this.f13226h++;
    }

    @Override // Q.AbstractC1231l
    public void n(AbstractC1231l abstractC1231l) {
        int i10 = this.f13226h - 1;
        this.f13226h = i10;
        if (i10 == 0) {
            b();
        }
    }

    @Override // Q.AbstractC1231l
    public void p(V v10) {
        AbstractC1241w.g0();
        throw new Ma.g();
    }

    @Override // Q.AbstractC1231l
    public AbstractC1231l x(Function1 function1) {
        Map map;
        AbstractC1241w.o0(this);
        J.e eVar = R.b.f13967a;
        if (eVar != null) {
            Pair pairE = R.b.e(eVar, this, true, function1, null);
            R.a aVar = (R.a) pairE.c();
            Function1 function1A = aVar.a();
            aVar.b();
            map = (Map) pairE.d();
            function1 = function1A;
        } else {
            map = null;
        }
        C1225f c1225f = new C1225f(i(), f(), AbstractC1241w.Q(function1, g(), false, 4, null), this);
        if (eVar != null) {
            R.b.b(eVar, this, c1225f, map);
        }
        return c1225f;
    }

    @Override // Q.AbstractC1231l
    public void o() {
    }
}
