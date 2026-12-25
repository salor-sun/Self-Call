package p335xb;

import Hb.InterfaceC0913a;
import Qb.b;
import Qb.f;
import Za.a;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import p026bb.n;

/* JADX INFO: renamed from: xb.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3127g extends u implements InterfaceC0913a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Annotation f45240a;

    public C3127g(Annotation annotation) {
        n.g(annotation, "annotation");
        this.f45240a = annotation;
    }

    @Override // Hb.InterfaceC0913a
    public boolean K() {
        return false;
    }

    public final Annotation U() {
        return this.f45240a;
    }

    @Override // Hb.InterfaceC0913a
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public q b() {
        return new q(a.b(a.a(this.f45240a)));
    }

    @Override // Hb.InterfaceC0913a
    public boolean c() {
        return false;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C3127g) && this.f45240a == ((C3127g) obj).f45240a;
    }

    public int hashCode() {
        return System.identityHashCode(this.f45240a);
    }

    @Override // Hb.InterfaceC0913a
    public Collection n() throws IllegalAccessException, InvocationTargetException {
        Method[] declaredMethods = a.b(a.a(this.f45240a)).getDeclaredMethods();
        n.f(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            AbstractC3128h.a aVar = AbstractC3128h.f45241b;
            Object objInvoke = method.invoke(this.f45240a, null);
            n.f(objInvoke, "invoke(...)");
            arrayList.add(aVar.a(objInvoke, f.l(method.getName())));
        }
        return arrayList;
    }

    @Override // Hb.InterfaceC0913a
    public b o() {
        return AbstractC3126f.e(a.b(a.a(this.f45240a)));
    }

    public String toString() {
        return C3127g.class.getName() + ": " + this.f45240a;
    }
}
