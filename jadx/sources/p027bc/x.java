package p027bc;

import Na.AbstractC1199u;
import Qb.f;
import Ub.r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p126ic.S;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2939m;
import p251rb.Z;
import p251rb.g0;
import p266sc.j;
import p363zb.b;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends p027bc.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f27425d = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f27427c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k a(String str, Collection collection) {
            n.g(str, "message");
            n.g(collection, "types");
            Collection collection2 = collection;
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(collection2, 10));
            Iterator it = collection2.iterator();
            while (it.hasNext()) {
                arrayList.add(((S) it.next()).q());
            }
            j jVarB = p252rc.a.b(arrayList);
            k kVarB = b.f27360d.b(str, jVarB);
            return jVarB.size() <= 1 ? kVarB : new x(str, kVarB, null);
        }

        private a() {
        }
    }

    public /* synthetic */ x(String str, k kVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, kVar);
    }

    public static final k m(String str, Collection collection) {
        return f27425d.a(str, collection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2927a n(InterfaceC2927a interfaceC2927a) {
        n.g(interfaceC2927a, "$this$selectMostSpecificInEachOverridableGroup");
        return interfaceC2927a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2927a o(g0 g0Var) {
        n.g(g0Var, "$this$selectMostSpecificInEachOverridableGroup");
        return g0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2927a p(Z z10) {
        n.g(z10, "$this$selectMostSpecificInEachOverridableGroup");
        return z10;
    }

    @Override // p027bc.a, p027bc.k
    public Collection a(f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        return r.b(super.a(fVar, bVar), u.f27422q);
    }

    @Override // p027bc.a, p027bc.k
    public Collection c(f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        return r.b(super.c(fVar, bVar), v.f27423q);
    }

    @Override // p027bc.a, p027bc.n
    public Collection e(d dVar, Function1 function1) {
        n.g(dVar, "kindFilter");
        n.g(function1, "nameFilter");
        Collection collectionE = super.e(dVar, function1);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionE) {
            if (((InterfaceC2939m) obj) instanceof InterfaceC2927a) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.getFirst();
        List list2 = (List) pair.getSecond();
        n.e(list, "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>");
        return AbstractC1199u.F0(r.b(list, w.f27424q), list2);
    }

    @Override // p027bc.a
    protected k i() {
        return this.f27427c;
    }

    private x(String str, k kVar) {
        this.f27426b = str;
        this.f27427c = kVar;
    }
}
