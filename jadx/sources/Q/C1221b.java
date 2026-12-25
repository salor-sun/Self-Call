package Q;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Q.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1221b extends C1223d {

    /* JADX INFO: renamed from: Q.b$a */
    static final class a implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1 f13205q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function1 f13206r;

        a(Function1 function1, Function1 function2) {
            this.f13205q = function1;
            this.f13206r = function2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C1223d c(C1236q c1236q) {
            long j10;
            synchronized (AbstractC1241w.O()) {
                j10 = AbstractC1241w.f13266f;
                AbstractC1241w.f13266f += (long) 1;
            }
            return new C1223d(j10, c1236q, this.f13205q, this.f13206r);
        }
    }

    /* JADX INFO: renamed from: Q.b$b, reason: collision with other inner class name */
    static final class C0193b implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1 f13207q;

        C0193b(Function1 function1) {
            this.f13207q = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C1228i c(C1236q c1236q) {
            long j10;
            synchronized (AbstractC1241w.O()) {
                j10 = AbstractC1241w.f13266f;
                AbstractC1241w.f13266f += (long) 1;
            }
            return new C1228i(j10, c1236q, this.f13207q);
        }
    }

    public C1221b(long j10, C1236q c1236q) {
        super(j10, c1236q, null, new Function1() { // from class: Q.a
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return C1221b.V(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D V(Object obj) {
        synchronized (AbstractC1241w.O()) {
            List list = AbstractC1241w.f13270j;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((Function1) list.get(i10)).c(obj);
            }
        }
        return Ma.D.f10906a;
    }

    @Override // Q.C1223d
    public AbstractC1233n C() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }

    @Override // Q.C1223d
    public C1223d R(Function1 function1, Function1 function2) {
        Function1 function3;
        Map map;
        J.e eVar = R.b.f13967a;
        if (eVar != null) {
            Pair pairE = R.b.e(eVar, null, false, function1, function2);
            R.a aVar = (R.a) pairE.c();
            Function1 function1A = aVar.a();
            Function1 function1B = aVar.b();
            map = (Map) pairE.d();
            function1 = function1A;
            function3 = function1B;
        } else {
            function3 = function2;
            map = null;
        }
        C1223d c1223d = (C1223d) AbstractC1241w.i0(new a(function1, function3));
        if (eVar != null) {
            R.b.b(eVar, null, c1223d, map);
        }
        return c1223d;
    }

    @Override // Q.C1223d, Q.AbstractC1231l
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public Void m(AbstractC1231l abstractC1231l) {
        I.b();
        throw new Ma.g();
    }

    @Override // Q.C1223d, Q.AbstractC1231l
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public Void n(AbstractC1231l abstractC1231l) {
        I.b();
        throw new Ma.g();
    }

    @Override // Q.C1223d, Q.AbstractC1231l
    public void d() {
        synchronized (AbstractC1241w.O()) {
            q();
            Ma.D d10 = Ma.D.f10906a;
        }
    }

    @Override // Q.C1223d, Q.AbstractC1231l
    public void o() {
        AbstractC1241w.G();
    }

    @Override // Q.C1223d, Q.AbstractC1231l
    public AbstractC1231l x(Function1 function1) {
        Map map;
        J.e eVar = R.b.f13967a;
        if (eVar != null) {
            Pair pairE = R.b.e(eVar, null, true, function1, null);
            R.a aVar = (R.a) pairE.c();
            Function1 function1A = aVar.a();
            aVar.b();
            map = (Map) pairE.d();
            function1 = function1A;
        } else {
            map = null;
        }
        C1228i c1228i = (C1228i) AbstractC1241w.i0(new C0193b(function1));
        if (eVar != null) {
            R.b.b(eVar, null, c1228i, map);
        }
        return c1228i;
    }
}
