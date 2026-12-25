package p364zc;

import Cc.P;
import Cc.w;
import Ma.AbstractC1151c;
import Ma.D;
import Qa.e;
import kotlin.jvm.functions.Function1;
import p026bb.E;

/* JADX INFO: loaded from: classes2.dex */
public class r extends e {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final int f46190C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final a f46191D;

    public r(int i10, a aVar, Function1 function1) {
        super(i10, function1);
        this.f46190C = i10;
        this.f46191D = aVar;
        if (aVar == a.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + E.b(e.class).A() + " instead").toString());
        }
        if (i10 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i10 + " was specified").toString());
    }

    static /* synthetic */ Object c1(r rVar, Object obj, e eVar) throws Throwable {
        P pC;
        Object objE1 = rVar.e1(obj, true);
        if (!(objE1 instanceof k.a)) {
            return D.f10906a;
        }
        k.e(objE1);
        Function1 function1 = rVar.f46155r;
        if (function1 == null || (pC = w.c(function1, obj, null, 2, null)) == null) {
            throw rVar.a0();
        }
        AbstractC1151c.a(pC, rVar.a0());
        throw pC;
    }

    private final Object d1(Object obj, boolean z10) {
        Function1 function1;
        P pC;
        Object objD = super.d(obj);
        if (k.i(objD) || k.h(objD)) {
            return objD;
        }
        if (!z10 || (function1 = this.f46155r) == null || (pC = w.c(function1, obj, null, 2, null)) == null) {
            return k.f46184b.c(D.f10906a);
        }
        throw pC;
    }

    private final Object e1(Object obj, boolean z10) {
        return this.f46191D == a.DROP_LATEST ? d1(obj, z10) : S0(obj);
    }

    @Override // p364zc.e, p364zc.w
    public Object c(Object obj, e eVar) {
        return c1(this, obj, eVar);
    }

    @Override // p364zc.e, p364zc.w
    public Object d(Object obj) {
        return e1(obj, false);
    }

    @Override // p364zc.e
    protected boolean p0() {
        return this.f46191D == a.DROP_OLDEST;
    }
}
