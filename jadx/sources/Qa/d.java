package Qa;

import java.io.Serializable;
import kotlin.jvm.functions.Function2;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements i, Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final i f13806q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final i.b f13807r;

    public d(i iVar, i.b bVar) {
        n.g(iVar, "left");
        n.g(bVar, "element");
        this.f13806q = iVar;
        this.f13807r = bVar;
    }

    private final boolean c(i.b bVar) {
        return n.c(m(bVar.getKey()), bVar);
    }

    private final boolean d(d dVar) {
        while (c(dVar.f13807r)) {
            i iVar = dVar.f13806q;
            if (!(iVar instanceof d)) {
                n.e(iVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return c((i.b) iVar);
            }
            dVar = (d) iVar;
        }
        return false;
    }

    private final int f() {
        int i10 = 2;
        d dVar = this;
        while (true) {
            i iVar = dVar.f13806q;
            dVar = iVar instanceof d ? (d) iVar : null;
            if (dVar == null) {
                return i10;
            }
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String g(String str, i.b bVar) {
        n.g(str, "acc");
        n.g(bVar, "element");
        if (str.length() == 0) {
            return bVar.toString();
        }
        return str + ", " + bVar;
    }

    @Override // Qa.i
    public Object M0(Object obj, Function2 function2) {
        n.g(function2, "operation");
        return function2.w(this.f13806q.M0(obj, function2), this.f13807r);
    }

    @Override // Qa.i
    public i R0(i iVar) {
        return i.a.b(this, iVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.f() == f() && dVar.d(this);
    }

    public int hashCode() {
        return this.f13806q.hashCode() + this.f13807r.hashCode();
    }

    @Override // Qa.i
    public i.b m(i.c cVar) {
        n.g(cVar, "key");
        d dVar = this;
        while (true) {
            i.b bVarM = dVar.f13807r.m(cVar);
            if (bVarM != null) {
                return bVarM;
            }
            i iVar = dVar.f13806q;
            if (!(iVar instanceof d)) {
                return iVar.m(cVar);
            }
            dVar = (d) iVar;
        }
    }

    @Override // Qa.i
    public i p0(i.c cVar) {
        n.g(cVar, "key");
        if (this.f13807r.m(cVar) != null) {
            return this.f13806q;
        }
        i iVarP0 = this.f13806q.p0(cVar);
        if (iVarP0 == this.f13806q) {
            return this;
        }
        return iVarP0 == j.f13810q ? this.f13807r : new d(iVarP0, this.f13807r);
    }

    public String toString() {
        return '[' + ((String) M0("", new Function2() { // from class: Qa.c
            @Override // kotlin.jvm.functions.Function2
            public final Object w(Object obj, Object obj2) {
                return d.g((String) obj, (i.b) obj2);
            }
        })) + ']';
    }
}
