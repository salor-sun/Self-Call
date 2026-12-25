package p126ic;

import Na.AbstractC1199u;
import Na.O;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p251rb.InterfaceC2934h;
import p251rb.l0;
import p251rb.m0;

/* JADX INFO: renamed from: ic.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2550n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f37892e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2550n0 f37893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l0 f37894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f37895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f37896d;

    /* JADX INFO: renamed from: ic.n0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C2550n0 a(C2550n0 c2550n0, l0 l0Var, List list) {
            n.g(l0Var, "typeAliasDescriptor");
            n.g(list, "arguments");
            List listB = l0Var.n().b();
            n.f(listB, "getParameters(...)");
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(listB, 10));
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                arrayList.add(((m0) it.next()).a());
            }
            return new C2550n0(c2550n0, l0Var, list, O.r(AbstractC1199u.c1(arrayList, list)), null);
        }

        private a() {
        }
    }

    public /* synthetic */ C2550n0(C2550n0 c2550n0, l0 l0Var, List list, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2550n0, l0Var, list, map);
    }

    public final List a() {
        return this.f37895c;
    }

    public final l0 b() {
        return this.f37894b;
    }

    public final B0 c(v0 v0Var) {
        n.g(v0Var, "constructor");
        InterfaceC2934h interfaceC2934hR = v0Var.r();
        if (interfaceC2934hR instanceof m0) {
            return (B0) this.f37896d.get(interfaceC2934hR);
        }
        return null;
    }

    public final boolean d(l0 l0Var) {
        n.g(l0Var, "descriptor");
        if (n.c(this.f37894b, l0Var)) {
            return true;
        }
        C2550n0 c2550n0 = this.f37893a;
        return c2550n0 != null ? c2550n0.d(l0Var) : false;
    }

    private C2550n0(C2550n0 c2550n0, l0 l0Var, List list, Map map) {
        this.f37893a = c2550n0;
        this.f37894b = l0Var;
        this.f37895c = list;
        this.f37896d = map;
    }
}
