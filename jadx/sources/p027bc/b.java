package p027bc;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Na.X;
import Qb.f;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p251rb.D;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2935i;
import p266sc.j;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f27360d = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k[] f27362c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k a(String str, Iterable iterable) {
            n.g(str, "debugName");
            n.g(iterable, "scopes");
            j jVar = new j();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                k kVar = (k) it.next();
                if (kVar != k.b.f27407b) {
                    if (kVar instanceof b) {
                        AbstractC1199u.D(jVar, ((b) kVar).f27362c);
                    } else {
                        jVar.add(kVar);
                    }
                }
            }
            return b(str, jVar);
        }

        public final k b(String str, List list) {
            n.g(str, "debugName");
            n.g(list, "scopes");
            int size = list.size();
            if (size != 0) {
                return size != 1 ? new b(str, (k[]) list.toArray(new k[0]), null) : (k) list.get(0);
            }
            return k.b.f27407b;
        }

        private a() {
        }
    }

    public /* synthetic */ b(String str, k[] kVarArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, kVarArr);
    }

    @Override // p027bc.k
    public Collection a(f fVar, p363zb.b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        k[] kVarArr = this.f27362c;
        int length = kVarArr.length;
        if (length == 0) {
            return AbstractC1199u.l();
        }
        if (length == 1) {
            return kVarArr[0].a(fVar, bVar);
        }
        Collection collectionA = null;
        for (k kVar : kVarArr) {
            collectionA = p252rc.a.a(collectionA, kVar.a(fVar, bVar));
        }
        return collectionA == null ? X.d() : collectionA;
    }

    @Override // p027bc.k
    public Set b() {
        k[] kVarArr = this.f27362c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (k kVar : kVarArr) {
            AbstractC1199u.B(linkedHashSet, kVar.b());
        }
        return linkedHashSet;
    }

    @Override // p027bc.k
    public Collection c(f fVar, p363zb.b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        k[] kVarArr = this.f27362c;
        int length = kVarArr.length;
        if (length == 0) {
            return AbstractC1199u.l();
        }
        if (length == 1) {
            return kVarArr[0].c(fVar, bVar);
        }
        Collection collectionA = null;
        for (k kVar : kVarArr) {
            collectionA = p252rc.a.a(collectionA, kVar.c(fVar, bVar));
        }
        return collectionA == null ? X.d() : collectionA;
    }

    @Override // p027bc.k
    public Set d() {
        k[] kVarArr = this.f27362c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (k kVar : kVarArr) {
            AbstractC1199u.B(linkedHashSet, kVar.d());
        }
        return linkedHashSet;
    }

    @Override // p027bc.n
    public Collection e(d dVar, Function1 function1) {
        n.g(dVar, "kindFilter");
        n.g(function1, "nameFilter");
        k[] kVarArr = this.f27362c;
        int length = kVarArr.length;
        if (length == 0) {
            return AbstractC1199u.l();
        }
        if (length == 1) {
            return kVarArr[0].e(dVar, function1);
        }
        Collection collectionA = null;
        for (k kVar : kVarArr) {
            collectionA = p252rc.a.a(collectionA, kVar.e(dVar, function1));
        }
        return collectionA == null ? X.d() : collectionA;
    }

    @Override // p027bc.n
    public InterfaceC2934h f(f fVar, p363zb.b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        InterfaceC2934h interfaceC2934h = null;
        for (k kVar : this.f27362c) {
            InterfaceC2934h interfaceC2934hF = kVar.f(fVar, bVar);
            if (interfaceC2934hF != null) {
                if (!(interfaceC2934hF instanceof InterfaceC2935i) || !((D) interfaceC2934hF).o0()) {
                    return interfaceC2934hF;
                }
                if (interfaceC2934h == null) {
                    interfaceC2934h = interfaceC2934hF;
                }
            }
        }
        return interfaceC2934h;
    }

    @Override // p027bc.k
    public Set g() {
        return m.a(AbstractC1193n.I(this.f27362c));
    }

    public String toString() {
        return this.f27361b;
    }

    private b(String str, k[] kVarArr) {
        this.f27361b = str;
        this.f27362c = kVarArr;
    }
}
