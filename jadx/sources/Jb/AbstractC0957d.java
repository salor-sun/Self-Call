package Jb;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import p070ec.EnumC2362d;
import p070ec.InterfaceC2363e;
import p070ec.N;
import p126ic.S;
import p251rb.h0;

/* JADX INFO: renamed from: Jb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0957d extends AbstractC0958e implements InterfaceC2363e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p112hc.g f7944c;

    /* JADX INFO: renamed from: Jb.d$a */
    public static final class a implements x.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HashMap f7946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ x f7947c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ HashMap f7948d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ HashMap f7949e;

        /* JADX INFO: renamed from: Jb.d$a$a, reason: collision with other inner class name */
        public final class C0119a extends b implements x.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a f7950d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0119a(a aVar, A a10) {
                super(aVar, a10);
                p026bb.n.g(a10, "signature");
                this.f7950d = aVar;
            }

            @Override // Jb.x.e
            public x.a b(int i10, Qb.b bVar, h0 h0Var) {
                p026bb.n.g(bVar, "classId");
                p026bb.n.g(h0Var, "source");
                A aE = A.f7914b.e(d(), i10);
                List arrayList = (List) this.f7950d.f7946b.get(aE);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f7950d.f7946b.put(aE, arrayList);
                }
                return AbstractC0957d.this.y(bVar, h0Var, arrayList);
            }
        }

        /* JADX INFO: renamed from: Jb.d$a$b */
        public class b implements x.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final A f7951a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ArrayList f7952b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a f7953c;

            public b(a aVar, A a10) {
                p026bb.n.g(a10, "signature");
                this.f7953c = aVar;
                this.f7951a = a10;
                this.f7952b = new ArrayList();
            }

            @Override // Jb.x.c
            public void a() {
                if (this.f7952b.isEmpty()) {
                    return;
                }
                this.f7953c.f7946b.put(this.f7951a, this.f7952b);
            }

            @Override // Jb.x.c
            public x.a c(Qb.b bVar, h0 h0Var) {
                p026bb.n.g(bVar, "classId");
                p026bb.n.g(h0Var, "source");
                return AbstractC0957d.this.y(bVar, h0Var, this.f7952b);
            }

            protected final A d() {
                return this.f7951a;
            }
        }

        a(HashMap map, x xVar, HashMap map2, HashMap map3) {
            this.f7946b = map;
            this.f7947c = xVar;
            this.f7948d = map2;
            this.f7949e = map3;
        }

        @Override // Jb.x.d
        public x.e a(Qb.f fVar, String str) {
            p026bb.n.g(fVar, "name");
            p026bb.n.g(str, "desc");
            A.a aVar = A.f7914b;
            String strF = fVar.f();
            p026bb.n.f(strF, "asString(...)");
            return new C0119a(this, aVar.d(strF, str));
        }

        @Override // Jb.x.d
        public x.c b(Qb.f fVar, String str, Object obj) {
            Object objI;
            p026bb.n.g(fVar, "name");
            p026bb.n.g(str, "desc");
            A.a aVar = A.f7914b;
            String strF = fVar.f();
            p026bb.n.f(strF, "asString(...)");
            A a10 = aVar.a(strF, str);
            if (obj != null && (objI = AbstractC0957d.this.I(str, obj)) != null) {
                this.f7949e.put(a10, objI);
            }
            return new b(this, a10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0957d(p112hc.n nVar, v vVar) {
        super(vVar);
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(vVar, "kotlinClassFinder");
        this.f7944c = nVar.i(new C0954a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object G(C0960g c0960g, A a10) {
        p026bb.n.g(c0960g, "$this$loadConstantFromProperty");
        p026bb.n.g(a10, "it");
        return c0960g.b().get(a10);
    }

    private final C0960g H(x xVar) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        xVar.c(new a(map, xVar, map3, map2), r(xVar));
        return new C0960g(map, map2, map3);
    }

    private final Object J(N n10, Lb.o oVar, EnumC2362d enumC2362d, S s10, Function2 function2) {
        Object objW;
        x xVarP = p(n10, AbstractC0958e.f7954b.a(n10, true, true, Nb.b.f11691B.d(oVar.e0()), Pb.h.f(oVar), u(), v()));
        if (xVarP == null) {
            return null;
        }
        A aS = s(oVar, n10.b(), n10.d(), enumC2362d, xVarP.d().d().d(n.f7996b.a()));
        if (aS == null || (objW = function2.w(this.f7944c.c(xVarP), aS)) == null) {
            return null;
        }
        return p209ob.s.d(s10) ? M(objW) : objW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object K(C0960g c0960g, A a10) {
        p026bb.n.g(c0960g, "$this$loadConstantFromProperty");
        p026bb.n.g(a10, "it");
        return c0960g.c().get(a10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0960g L(AbstractC0957d abstractC0957d, x xVar) {
        p026bb.n.g(xVar, "kotlinClass");
        return abstractC0957d.H(xVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Jb.AbstractC0958e
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public C0960g q(x xVar) {
        p026bb.n.g(xVar, "binaryClass");
        return (C0960g) this.f7944c.c(xVar);
    }

    protected final boolean F(Qb.b bVar, Map map) {
        p026bb.n.g(bVar, "annotationClassId");
        p026bb.n.g(map, "arguments");
        if (!p026bb.n.c(bVar, p195nb.a.f39913a.a())) {
            return false;
        }
        Object obj = map.get(Qb.f.l("value"));
        Wb.s sVar = obj instanceof Wb.s ? (Wb.s) obj : null;
        if (sVar == null) {
            return false;
        }
        Object objB = sVar.b();
        Wb.s.b.C0267b c0267b = objB instanceof Wb.s.b.C0267b ? (Wb.s.b.C0267b) objB : null;
        if (c0267b == null) {
            return false;
        }
        return w(c0267b.b());
    }

    protected abstract Object I(String str, Object obj);

    protected abstract Object M(Object obj);

    @Override // p070ec.InterfaceC2363e
    public Object d(N n10, Lb.o oVar, S s10) {
        p026bb.n.g(n10, "container");
        p026bb.n.g(oVar, "proto");
        p026bb.n.g(s10, "expectedType");
        return J(n10, oVar, EnumC2362d.PROPERTY_GETTER, s10, C0955b.f7942q);
    }

    @Override // p070ec.InterfaceC2363e
    public Object i(N n10, Lb.o oVar, S s10) {
        p026bb.n.g(n10, "container");
        p026bb.n.g(oVar, "proto");
        p026bb.n.g(s10, "expectedType");
        return J(n10, oVar, EnumC2362d.PROPERTY, s10, C0956c.f7943q);
    }
}
