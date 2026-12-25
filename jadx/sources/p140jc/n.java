package p140jc;

import Ma.j;
import Ma.m;
import Na.AbstractC1199u;
import Vb.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p012ab.a;
import p126ic.B0;
import p126ic.M0;
import p126ic.S;
import p196nc.d;
import p209ob.i;
import p251rb.InterfaceC2934h;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B0 f38422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f38423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f38424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m0 f38425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Lazy f38426e;

    public n(B0 b10, a aVar, n nVar, m0 m0Var) {
        p026bb.n.g(b10, "projection");
        this.f38422a = b10;
        this.f38423b = aVar;
        this.f38424c = nVar;
        this.f38425d = m0Var;
        this.f38426e = j.a(m.PUBLICATION, new j(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d(n nVar) {
        a aVar = nVar.f38423b;
        if (aVar != null) {
            return (List) aVar.invoke();
        }
        return null;
    }

    private final List j() {
        return (List) this.f38426e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List o(n nVar, g gVar) {
        List listM = nVar.m();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listM, 10));
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(((M0) it.next()).e1(gVar));
        }
        return arrayList;
    }

    @Override // Vb.b
    public B0 a() {
        return this.f38422a;
    }

    @Override // p126ic.v0
    public List b() {
        return AbstractC1199u.l();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!p026bb.n.c(n.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        p026bb.n.e(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        n nVar = (n) obj;
        n nVar2 = this.f38424c;
        if (nVar2 == null) {
            nVar2 = this;
        }
        n nVar3 = nVar.f38424c;
        if (nVar3 != null) {
            obj = nVar3;
        }
        return nVar2 == obj;
    }

    public int hashCode() {
        n nVar = this.f38424c;
        return nVar != null ? nVar.hashCode() : super.hashCode();
    }

    @Override // p126ic.v0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public List m() {
        List listJ = j();
        return listJ == null ? AbstractC1199u.l() : listJ;
    }

    public final void k(List list) {
        p026bb.n.g(list, "supertypes");
        this.f38423b = new l(list);
    }

    @Override // p126ic.v0
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public n q(g gVar) {
        p026bb.n.g(gVar, "kotlinTypeRefiner");
        B0 b0Q = a().q(gVar);
        p026bb.n.f(b0Q, "refine(...)");
        m mVar = this.f38423b != null ? new m(this, gVar) : null;
        n nVar = this.f38424c;
        if (nVar == null) {
            nVar = this;
        }
        return new n(b0Q, mVar, nVar, this.f38425d);
    }

    @Override // p126ic.v0
    public i p() {
        S type = a().getType();
        p026bb.n.f(type, "getType(...)");
        return d.n(type);
    }

    @Override // p126ic.v0
    public InterfaceC2934h r() {
        return null;
    }

    @Override // p126ic.v0
    public boolean s() {
        return false;
    }

    public String toString() {
        return "CapturedType(" + a() + ')';
    }

    public /* synthetic */ n(B0 b10, a aVar, n nVar, m0 m0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(b10, (i10 & 2) != 0 ? null : aVar, (i10 & 4) != 0 ? null : nVar, (i10 & 8) != 0 ? null : m0Var);
    }

    public /* synthetic */ n(B0 b10, List list, n nVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(b10, list, (i10 & 4) != 0 ? null : nVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(B0 b10, List list, n nVar) {
        this(b10, new k(list), nVar, null, 8, null);
        p026bb.n.g(b10, "projection");
        p026bb.n.g(list, "supertypes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(List list) {
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List l(List list) {
        return list;
    }
}
