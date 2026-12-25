package p335xb;

import Hb.InterfaceC0913a;
import Hb.q;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Qb.f;
import Qb.h;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p026bb.n;
import p251rb.w0;
import p251rb.x0;
import p307vb.a;
import p307vb.b;
import p307vb.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class y extends u implements j, A, q {
    @Override // Hb.s
    public boolean C() {
        return Modifier.isAbstract(getModifiers());
    }

    @Override // Hb.InterfaceC0916d
    public boolean G() {
        return false;
    }

    @Override // Hb.s
    public boolean H() {
        return Modifier.isFinal(getModifiers());
    }

    @Override // Hb.s
    public boolean T() {
        return Modifier.isStatic(getModifiers());
    }

    @Override // Hb.q
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public q S() {
        Class<?> declaringClass = V().getDeclaringClass();
        n.f(declaringClass, "getDeclaringClass(...)");
        return new q(declaringClass);
    }

    public abstract Member V();

    protected final List W(Type[] typeArr, Annotation[][] annotationArr, boolean z10) throws IllegalAccessException, InvocationTargetException {
        String str;
        n.g(typeArr, "parameterTypes");
        n.g(annotationArr, "parameterAnnotations");
        ArrayList arrayList = new ArrayList(typeArr.length);
        List listB = C3123c.f45230a.b(V());
        int size = listB != null ? listB.size() - typeArr.length : 0;
        int length = typeArr.length;
        int i10 = 0;
        while (i10 < length) {
            E eA = E.f45211a.a(typeArr[i10]);
            if (listB != null) {
                str = (String) AbstractC1199u.m0(listB, i10 + size);
                if (str == null) {
                    throw new IllegalStateException(("No parameter with index " + i10 + '+' + size + " (name=" + getName() + " type=" + eA + ") in " + this).toString());
                }
            } else {
                str = null;
            }
            arrayList.add(new G(eA, annotationArr[i10], str, z10 && i10 == AbstractC1193n.X(typeArr)));
            i10++;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof y) && n.c(V(), ((y) obj).V());
    }

    @Override // Hb.s
    public x0 g() {
        int modifiers = getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return w0.h.f42576c;
        }
        if (Modifier.isPrivate(modifiers)) {
            return w0.e.f42573c;
        }
        if (Modifier.isProtected(modifiers)) {
            return Modifier.isStatic(modifiers) ? c.f44776c : b.f44775c;
        }
        return a.f44774c;
    }

    @Override // Hb.InterfaceC0916d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // p335xb.A
    public int getModifiers() {
        return V().getModifiers();
    }

    @Override // Hb.t
    public f getName() {
        f fVarL;
        String name = V().getName();
        return (name == null || (fVarL = f.l(name)) == null) ? h.f13844b : fVarL;
    }

    @Override // Hb.InterfaceC0916d
    public /* bridge */ /* synthetic */ InterfaceC0913a h(Qb.c cVar) {
        return h(cVar);
    }

    public int hashCode() {
        return V().hashCode();
    }

    public String toString() {
        return getClass().getName() + ": " + V();
    }

    @Override // p335xb.j
    public AnnotatedElement u() {
        Member memberV = V();
        n.e(memberV, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        return (AnnotatedElement) memberV;
    }

    @Override // p335xb.j, Hb.InterfaceC0916d
    public List getAnnotations() {
        Annotation[] declaredAnnotations;
        List listB;
        AnnotatedElement annotatedElementU = u();
        return (annotatedElementU == null || (declaredAnnotations = annotatedElementU.getDeclaredAnnotations()) == null || (listB = k.b(declaredAnnotations)) == null) ? AbstractC1199u.l() : listB;
    }

    @Override // p335xb.j, Hb.InterfaceC0916d
    public C3127g h(Qb.c cVar) {
        Annotation[] declaredAnnotations;
        n.g(cVar, "fqName");
        AnnotatedElement annotatedElementU = u();
        if (annotatedElementU == null || (declaredAnnotations = annotatedElementU.getDeclaredAnnotations()) == null) {
            return null;
        }
        return k.a(declaredAnnotations, cVar);
    }
}
