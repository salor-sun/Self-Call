package Q;

import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Q.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1225f extends AbstractC1231l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Function1 f13222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AbstractC1231l f13223h;

    public C1225f(long j10, C1236q c1236q, Function1 function1, AbstractC1231l abstractC1231l) {
        super(j10, c1236q, null);
        this.f13222g = function1;
        this.f13223h = abstractC1231l;
        abstractC1231l.m(this);
    }

    public final AbstractC1231l A() {
        return this.f13223h;
    }

    @Override // Q.AbstractC1231l
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Function1 g() {
        return this.f13222g;
    }

    @Override // Q.AbstractC1231l
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public Void m(AbstractC1231l abstractC1231l) {
        I.b();
        throw new Ma.g();
    }

    @Override // Q.AbstractC1231l
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public Void n(AbstractC1231l abstractC1231l) {
        I.b();
        throw new Ma.g();
    }

    @Override // Q.AbstractC1231l
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public Void p(V v10) {
        AbstractC1241w.g0();
        throw new Ma.g();
    }

    @Override // Q.AbstractC1231l
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public C1225f x(Function1 function1) {
        Map map;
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
        C1225f c1225f = new C1225f(i(), f(), AbstractC1241w.Q(function1, g(), false, 4, null), A());
        if (eVar != null) {
            R.b.b(eVar, this, c1225f, map);
        }
        return c1225f;
    }

    @Override // Q.AbstractC1231l
    public void d() {
        if (e()) {
            return;
        }
        if (i() != this.f13223h.i()) {
            b();
        }
        this.f13223h.n(this);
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
    public void o() {
    }
}
