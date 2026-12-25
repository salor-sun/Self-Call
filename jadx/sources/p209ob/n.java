package p209ob;

import Ma.j;
import Ma.m;
import Na.AbstractC1199u;
import Qb.f;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.E;
import p026bb.x;
import p125ib.k;
import p126ic.C2544k0;
import p126ic.S;
import p126ic.V;
import p126ic.r0;
import p251rb.AbstractC2950y;
import p251rb.H;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.M;
import p251rb.m0;
import p363zb.d;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M f40828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f40829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f40830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f40831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f40832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f40833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f40834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f40835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f40836i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a f40837j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final /* synthetic */ k[] f40827l = {E.j(new x(n.class, "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), E.j(new x(n.class, "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), E.j(new x(n.class, "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), E.j(new x(n.class, "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), E.j(new x(n.class, "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), E.j(new x(n.class, "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), E.j(new x(n.class, "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), E.j(new x(n.class, "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0))};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f40826k = new b(null);

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f40838a;

        public a(int i10) {
            this.f40838a = i10;
        }

        public final InterfaceC2931e a(n nVar, k kVar) {
            p026bb.n.g(nVar, "types");
            p026bb.n.g(kVar, "property");
            return nVar.c(p238qc.a.a(kVar.getName()), this.f40838a);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final S a(H h10) {
            p026bb.n.g(h10, "module");
            InterfaceC2931e interfaceC2931eB = AbstractC2950y.b(h10, o.a.f40968w0);
            if (interfaceC2931eB == null) {
                return null;
            }
            r0 r0VarK = r0.f37907r.k();
            List listB = interfaceC2931eB.n().b();
            p026bb.n.f(listB, "getParameters(...)");
            Object objI0 = AbstractC1199u.I0(listB);
            p026bb.n.f(objI0, "single(...)");
            return V.h(r0VarK, interfaceC2931eB, AbstractC1199u.e(new C2544k0((m0) objI0)));
        }

        private b() {
        }
    }

    public n(H h10, M m10) {
        p026bb.n.g(h10, "module");
        p026bb.n.g(m10, "notFoundClasses");
        this.f40828a = m10;
        this.f40829b = j.a(m.PUBLICATION, new m(h10));
        this.f40830c = new a(1);
        this.f40831d = new a(1);
        this.f40832e = new a(1);
        this.f40833f = new a(2);
        this.f40834g = new a(3);
        this.f40835h = new a(1);
        this.f40836i = new a(2);
        this.f40837j = new a(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC2931e c(String str, int i10) {
        f fVarL = f.l(str);
        p026bb.n.f(fVarL, "identifier(...)");
        InterfaceC2934h interfaceC2934hF = e().f(fVarL, d.FROM_REFLECTION);
        InterfaceC2931e interfaceC2931e = interfaceC2934hF instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hF : null;
        return interfaceC2931e == null ? this.f40828a.d(new Qb.b(o.f40872x, fVarL), AbstractC1199u.e(Integer.valueOf(i10))) : interfaceC2931e;
    }

    private final p027bc.k e() {
        return (p027bc.k) this.f40829b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p027bc.k f(H h10) {
        return h10.G(o.f40872x).q();
    }

    public final InterfaceC2931e d() {
        return this.f40830c.a(this, f40827l[0]);
    }
}
