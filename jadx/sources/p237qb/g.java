package p237qb;

import Na.AbstractC1199u;
import Na.X;
import Qb.c;
import Qb.d;
import Qb.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.E;
import p026bb.x;
import p112hc.i;
import p112hc.m;
import p112hc.n;
import p125ib.k;
import p209ob.o;
import p251rb.EnumC2932f;
import p251rb.H;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2939m;
import p251rb.h0;
import p279tb.b;
import p293ub.C3020k;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final f f42223g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Qb.b f42224h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f42225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f42226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f42227c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final /* synthetic */ k[] f42221e = {E.j(new x(g.class, "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;", 0))};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f42220d = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c f42222f = o.f40839A;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Qb.b a() {
            return g.f42224h;
        }

        private a() {
        }
    }

    static {
        d dVar = o.a.f40929d;
        f42223g = dVar.j();
        f42224h = Qb.b.f13822d.c(dVar.m());
    }

    public g(n nVar, H h10, Function1 function1) {
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(h10, "moduleDescriptor");
        p026bb.n.g(function1, "computeContainingDeclaration");
        this.f42225a = h10;
        this.f42226b = function1;
        this.f42227c = nVar.c(new e(this, nVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p209ob.c d(H h10) {
        p026bb.n.g(h10, "module");
        List listN0 = h10.G(f42222f).n0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN0) {
            if (obj instanceof p209ob.c) {
                arrayList.add(obj);
            }
        }
        return (p209ob.c) AbstractC1199u.j0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3020k h(g gVar, n nVar) {
        C3020k c3020k = new C3020k((InterfaceC2939m) gVar.f42226b.c(gVar.f42225a), f42223g, p251rb.E.ABSTRACT, EnumC2932f.INTERFACE, AbstractC1199u.e(gVar.f42225a.p().i()), h0.f42540a, false, nVar);
        c3020k.R0(new p237qb.a(nVar, c3020k), X.d(), null);
        return c3020k;
    }

    private final C3020k i() {
        return (C3020k) m.a(this.f42227c, this, f42221e[0]);
    }

    @Override // p279tb.b
    public boolean a(c cVar, f fVar) {
        p026bb.n.g(cVar, "packageFqName");
        p026bb.n.g(fVar, "name");
        return p026bb.n.c(fVar, f42223g) && p026bb.n.c(cVar, f42222f);
    }

    @Override // p279tb.b
    public InterfaceC2931e b(Qb.b bVar) {
        p026bb.n.g(bVar, "classId");
        if (p026bb.n.c(bVar, f42224h)) {
            return i();
        }
        return null;
    }

    @Override // p279tb.b
    public Collection c(c cVar) {
        p026bb.n.g(cVar, "packageFqName");
        return p026bb.n.c(cVar, f42222f) ? X.c(i()) : X.d();
    }

    public /* synthetic */ g(n nVar, H h10, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, h10, (i10 & 4) != 0 ? f.f42219q : function1);
    }
}
