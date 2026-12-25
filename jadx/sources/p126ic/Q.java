package p126ic;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p027bc.k;
import p027bc.x;
import p140jc.g;
import p182mc.h;
import p209ob.i;
import p251rb.InterfaceC2934h;

/* JADX INFO: loaded from: classes2.dex */
public final class Q implements v0, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private S f37828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashSet f37829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f37830c;

    public static final class a implements Comparator {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1 f37831q;

        public a(Function1 function1) {
            this.f37831q = function1;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            S s10 = (S) obj;
            Function1 function1 = this.f37831q;
            n.d(s10);
            String string = function1.c(s10).toString();
            S s11 = (S) obj2;
            Function1 function2 = this.f37831q;
            n.d(s11);
            return Pa.a.d(string, function2.c(s11).toString());
        }
    }

    public Q(Collection collection) {
        n.g(collection, "typesToIntersect");
        collection.isEmpty();
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        this.f37829b = linkedHashSet;
        this.f37830c = linkedHashSet.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2530d0 h(Q q10, g gVar) {
        n.g(gVar, "kotlinTypeRefiner");
        return q10.q(gVar).g();
    }

    public static /* synthetic */ String k(Q q10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = O.f37826q;
        }
        return q10.j(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String l(S s10) {
        n.g(s10, "it");
        return s10.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence n(Function1 function1, S s10) {
        n.d(s10);
        return function1.c(s10).toString();
    }

    @Override // p126ic.v0
    public List b() {
        return AbstractC1199u.l();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Q) {
            return n.c(this.f37829b, ((Q) obj).f37829b);
        }
        return false;
    }

    public final k f() {
        return x.f27425d.a("member scope for intersection type", this.f37829b);
    }

    public final AbstractC2530d0 g() {
        return V.n(r0.f37907r.k(), this, AbstractC1199u.l(), false, f(), new P(this));
    }

    public int hashCode() {
        return this.f37830c;
    }

    public final S i() {
        return this.f37828a;
    }

    public final String j(Function1 function1) {
        n.g(function1, "getProperTypeRelatedToStringify");
        return AbstractC1199u.t0(AbstractC1199u.N0(this.f37829b, new a(function1)), " & ", "{", "}", 0, null, new N(function1), 24, null);
    }

    @Override // p126ic.v0
    public Collection m() {
        return this.f37829b;
    }

    @Override // p126ic.v0
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Q q(g gVar) {
        n.g(gVar, "kotlinTypeRefiner");
        Collection collectionM = m();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(collectionM, 10));
        Iterator it = collectionM.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            arrayList.add(((S) it.next()).e1(gVar));
            z10 = true;
        }
        Q qT = null;
        if (z10) {
            S sI = i();
            qT = new Q(arrayList).t(sI != null ? sI.e1(gVar) : null);
        }
        return qT == null ? this : qT;
    }

    @Override // p126ic.v0
    public i p() {
        i iVarP = ((S) this.f37829b.iterator().next()).U0().p();
        n.f(iVarP, "getBuiltIns(...)");
        return iVarP;
    }

    @Override // p126ic.v0
    public InterfaceC2934h r() {
        return null;
    }

    @Override // p126ic.v0
    public boolean s() {
        return false;
    }

    public final Q t(S s10) {
        return new Q(this.f37829b, s10);
    }

    public String toString() {
        return k(this, null, 1, null);
    }

    private Q(Collection collection, S s10) {
        this(collection);
        this.f37828a = s10;
    }
}
