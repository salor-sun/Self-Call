package Ib;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C0936h f7664a = new C0936h(EnumC0939k.NULLABLE, null, false, false, 8, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C0936h f7665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C0936h f7666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f7667d;

    static {
        EnumC0939k enumC0939k = EnumC0939k.NOT_NULL;
        f7665b = new C0936h(enumC0939k, null, false, false, 8, null);
        f7666c = new C0936h(enumC0939k, null, true, false, 8, null);
        Jb.F f10 = Jb.F.f7918a;
        String strH = f10.h("Object");
        String strG = f10.g("Predicate");
        String strG2 = f10.g("Function");
        String strG3 = f10.g("Consumer");
        String strG4 = f10.g("BiFunction");
        String strG5 = f10.g("BiConsumer");
        String strG6 = f10.g("UnaryOperator");
        String strI = f10.i("stream/Stream");
        String strI2 = f10.i("Optional");
        n0 n0Var = new n0();
        n0.a.b(new n0.a(n0Var, f10.i("Iterator")), "forEachRemaining", null, new C0941m(strG3), 2, null);
        n0.a.b(new n0.a(n0Var, f10.h("Iterable")), "spliterator", null, new C0951x(f10), 2, null);
        n0.a aVar = new n0.a(n0Var, f10.i("Collection"));
        n0.a.b(aVar, "removeIf", null, new I(strG), 2, null);
        n0.a.b(aVar, "stream", null, new U(strI), 2, null);
        n0.a.b(aVar, "parallelStream", null, new Z(strI), 2, null);
        n0.a aVar2 = new n0.a(n0Var, f10.i("List"));
        n0.a.b(aVar2, "replaceAll", null, new a0(strG6), 2, null);
        aVar2.a("addFirst", "2.1", new b0(strH));
        aVar2.a("addLast", "2.1", new c0(strH));
        aVar2.a("removeFirst", "2.1", new d0(strH));
        aVar2.a("removeLast", "2.1", new e0(strH));
        n0.a aVar3 = new n0.a(n0Var, f10.i("LinkedList"));
        aVar3.a("addFirst", "2.1", new C0942n(strH));
        aVar3.a("addLast", "2.1", new C0943o(strH));
        aVar3.a("removeFirst", "2.1", new C0944p(strH));
        aVar3.a("removeLast", "2.1", new C0945q(strH));
        n0.a aVar4 = new n0.a(n0Var, f10.i("LinkedHashSet"));
        aVar4.a("addFirst", "2.2", new r(strH));
        aVar4.a("addLast", "2.2", new C0946s(strH));
        aVar4.a("removeFirst", "2.2", new C0947t(strH));
        aVar4.a("removeLast", "2.2", new C0948u(strH));
        aVar4.a("getFirst", "2.2", new C0949v(strH));
        aVar4.a("getLast", "2.2", new C0950w(strH));
        n0.a aVar5 = new n0.a(n0Var, f10.i("Map"));
        n0.a.b(aVar5, "forEach", null, new C0952y(strG5), 2, null);
        n0.a.b(aVar5, "putIfAbsent", null, new C0953z(strH), 2, null);
        n0.a.b(aVar5, "replace", null, new A(strH), 2, null);
        n0.a.b(aVar5, "replace", null, new B(strH), 2, null);
        n0.a.b(aVar5, "replaceAll", null, new C(strG4), 2, null);
        n0.a.b(aVar5, "compute", null, new D(strH, strG4), 2, null);
        n0.a.b(aVar5, "computeIfAbsent", null, new E(strH, strG2), 2, null);
        n0.a.b(aVar5, "computeIfPresent", null, new F(strH, strG4), 2, null);
        n0.a.b(aVar5, "merge", null, new G(strH, strG4), 2, null);
        n0.a aVar6 = new n0.a(n0Var, f10.i("LinkedHashMap"));
        aVar6.a("putFirst", "2.2", new H(strH));
        aVar6.a("putLast", "2.2", new J(strH));
        n0.a aVar7 = new n0.a(n0Var, strI2);
        n0.a.b(aVar7, "empty", null, new K(strI2), 2, null);
        n0.a.b(aVar7, "of", null, new L(strH, strI2), 2, null);
        n0.a.b(aVar7, "ofNullable", null, new M(strH, strI2), 2, null);
        n0.a.b(aVar7, "get", null, new N(strH), 2, null);
        n0.a.b(aVar7, "ifPresent", null, new O(strG3), 2, null);
        n0.a.b(new n0.a(n0Var, f10.h("ref/Reference")), "get", null, new P(strH), 2, null);
        n0.a.b(new n0.a(n0Var, strG), "test", null, new Q(strH), 2, null);
        n0.a.b(new n0.a(n0Var, f10.g("BiPredicate")), "test", null, new S(strH), 2, null);
        n0.a.b(new n0.a(n0Var, strG3), "accept", null, new T(strH), 2, null);
        n0.a.b(new n0.a(n0Var, strG5), "accept", null, new V(strH), 2, null);
        n0.a.b(new n0.a(n0Var, strG2), "apply", null, new W(strH), 2, null);
        n0.a.b(new n0.a(n0Var, strG4), "apply", null, new X(strH), 2, null);
        n0.a.b(new n0.a(n0Var, f10.g("Supplier")), "get", null, new Y(strH), 2, null);
        f7667d = n0Var.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D A(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.b(str, c0936h);
        c0112a.b(str, c0936h);
        c0112a.d(str, f7664a);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D B(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.b(str, c0936h);
        c0112a.b(str, c0936h);
        c0112a.d(str, f7664a);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D C(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.d(str, f7665b, f7666c);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D D(String str, String str2, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7666c;
        c0112a.b(str, c0936h);
        c0112a.d(str2, f7665b, c0936h);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D E(String str, String str2, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.b(str, f7664a);
        c0112a.d(str2, f7665b, f7666c);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D F(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.d(str, f7666c);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D G(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.b(str, f7665b, f7666c);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D H(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.d(str, f7664a);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D I(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.b(str, f7665b);
        c0112a.c(Zb.e.BOOLEAN);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D J(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.b(str, c0936h);
        c0112a.b(str, c0936h);
        c0112a.c(Zb.e.BOOLEAN);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D K(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.b(str, f7665b);
        return Ma.D.f10906a;
    }

    public static final Map K0() {
        return f7667d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D L(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.b(str, c0936h);
        c0112a.b(str, c0936h);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D M(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.b(str, c0936h);
        c0112a.d(str, c0936h);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D N(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.b(str, c0936h);
        c0112a.b(str, c0936h);
        c0112a.d(str, c0936h);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D O(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.d(str, f7665b);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D P(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.b(str, c0936h, c0936h);
        c0112a.c(Zb.e.BOOLEAN);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D Q(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.d(str, c0936h, c0936h);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D R(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.d(str, c0936h, c0936h);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D a(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.b(str, c0936h, c0936h);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D b(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.b(str, f7665b);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D c(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.d(str, f7665b);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D d(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.d(str, f7665b);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D e(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.b(str, c0936h, c0936h);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D f(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.b(str, f7665b);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D g(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.b(str, f7665b);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D h(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.b(str, f7665b);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D i(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.d(str, f7665b);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D j(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.d(str, f7665b);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D k(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.b(str, f7665b);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D l(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.b(str, f7665b);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D m(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.d(str, f7665b);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D n(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.d(str, f7665b);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D o(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.d(str, f7665b);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D p(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        c0112a.d(str, f7665b);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D q(Jb.F f10, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        String strI = f10.i("Spliterator");
        C0936h c0936h = f7665b;
        c0112a.d(strI, c0936h, c0936h);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D r(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.b(str, c0936h, c0936h, c0936h);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D s(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.b(str, c0936h);
        c0112a.b(str, c0936h);
        c0112a.d(str, f7664a);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D t(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.b(str, c0936h);
        c0112a.b(str, c0936h);
        c0112a.d(str, f7664a);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D u(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.b(str, c0936h);
        c0112a.b(str, c0936h);
        c0112a.b(str, c0936h);
        c0112a.c(Zb.e.BOOLEAN);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D v(String str, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.b(str, c0936h, c0936h, c0936h, c0936h);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D w(String str, String str2, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.b(str, c0936h);
        C0936h c0936h2 = f7664a;
        c0112a.b(str2, c0936h, c0936h, c0936h2, c0936h2);
        c0112a.d(str, c0936h2);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D x(String str, String str2, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.b(str, c0936h);
        c0112a.b(str2, c0936h, c0936h, c0936h);
        c0112a.d(str, c0936h);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D y(String str, String str2, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.b(str, c0936h);
        C0936h c0936h2 = f7666c;
        C0936h c0936h3 = f7664a;
        c0112a.b(str2, c0936h, c0936h, c0936h2, c0936h3);
        c0112a.d(str, c0936h3);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D z(String str, String str2, n0.a.C0112a c0112a) {
        p026bb.n.g(c0112a, "$this$function");
        C0936h c0936h = f7665b;
        c0112a.b(str, c0936h);
        C0936h c0936h2 = f7666c;
        c0112a.b(str, c0936h2);
        C0936h c0936h3 = f7664a;
        c0112a.b(str2, c0936h, c0936h2, c0936h2, c0936h3);
        c0112a.d(str, c0936h3);
        return Ma.D.f10906a;
    }
}
