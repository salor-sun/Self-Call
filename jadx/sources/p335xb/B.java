package p335xb;

import Hb.InterfaceC0913a;
import Hb.u;
import Na.AbstractC1199u;
import Qb.c;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends u implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f45206a;

    public B(c cVar) {
        n.g(cVar, "fqName");
        this.f45206a = cVar;
    }

    @Override // Hb.InterfaceC0916d
    public boolean G() {
        return false;
    }

    @Override // Hb.u
    public Collection J(Function1 function1) {
        n.g(function1, "nameFilter");
        return AbstractC1199u.l();
    }

    public boolean equals(Object obj) {
        return (obj instanceof B) && n.c(f(), ((B) obj).f());
    }

    @Override // Hb.u
    public c f() {
        return this.f45206a;
    }

    @Override // Hb.InterfaceC0916d
    public InterfaceC0913a h(c cVar) {
        n.g(cVar, "fqName");
        return null;
    }

    public int hashCode() {
        return f().hashCode();
    }

    public String toString() {
        return B.class.getName() + ": " + f();
    }

    @Override // Hb.u
    public Collection w() {
        return AbstractC1199u.l();
    }

    @Override // Hb.InterfaceC0916d
    public List getAnnotations() {
        return AbstractC1199u.l();
    }
}
