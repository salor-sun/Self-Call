package p335xb;

import Hb.InterfaceC0913a;
import Hb.y;
import Na.AbstractC1199u;
import Qb.c;
import Qb.f;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class F extends u implements j, y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TypeVariable f45212a;

    public F(TypeVariable typeVariable) {
        n.g(typeVariable, "typeVariable");
        this.f45212a = typeVariable;
    }

    @Override // Hb.InterfaceC0916d
    public boolean G() {
        return false;
    }

    @Override // Hb.y
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public List getUpperBounds() {
        Type[] bounds = this.f45212a.getBounds();
        n.f(bounds, "getBounds(...)");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new s(type));
        }
        s sVar = (s) AbstractC1199u.K0(arrayList);
        return n.c(sVar != null ? sVar.U() : null, Object.class) ? AbstractC1199u.l() : arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof F) && n.c(this.f45212a, ((F) obj).f45212a);
    }

    @Override // Hb.InterfaceC0916d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // Hb.t
    public f getName() {
        f fVarL = f.l(this.f45212a.getName());
        n.f(fVarL, "identifier(...)");
        return fVarL;
    }

    @Override // Hb.InterfaceC0916d
    public /* bridge */ /* synthetic */ InterfaceC0913a h(c cVar) {
        return h(cVar);
    }

    public int hashCode() {
        return this.f45212a.hashCode();
    }

    public String toString() {
        return F.class.getName() + ": " + this.f45212a;
    }

    @Override // p335xb.j
    public AnnotatedElement u() {
        TypeVariable typeVariable = this.f45212a;
        if (typeVariable instanceof AnnotatedElement) {
            return (AnnotatedElement) typeVariable;
        }
        return null;
    }

    @Override // p335xb.j, Hb.InterfaceC0916d
    public List getAnnotations() {
        Annotation[] declaredAnnotations;
        List listB;
        AnnotatedElement annotatedElementU = u();
        return (annotatedElementU == null || (declaredAnnotations = annotatedElementU.getDeclaredAnnotations()) == null || (listB = k.b(declaredAnnotations)) == null) ? AbstractC1199u.l() : listB;
    }

    @Override // p335xb.j, Hb.InterfaceC0916d
    public C3127g h(c cVar) {
        Annotation[] declaredAnnotations;
        n.g(cVar, "fqName");
        AnnotatedElement annotatedElementU = u();
        if (annotatedElementU == null || (declaredAnnotations = annotatedElementU.getDeclaredAnnotations()) == null) {
            return null;
        }
        return k.a(declaredAnnotations, cVar);
    }
}
