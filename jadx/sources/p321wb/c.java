package p321wb;

import Jb.x;
import Na.AbstractC1193n;
import Qb.b;
import Qb.h;
import Wb.f;
import Za.a;
import Zb.e;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import p026bb.AbstractC1945c;
import p026bb.n;
import p209ob.l;
import p209ob.o;
import p335xb.AbstractC3126f;

/* JADX INFO: loaded from: classes2.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f45075a = new c();

    private c() {
    }

    private final f a(Class cls) {
        int i10 = 0;
        while (cls.isArray()) {
            i10++;
            cls = cls.getComponentType();
            n.f(cls, "getComponentType(...)");
        }
        if (cls.isPrimitive()) {
            if (n.c(cls, Void.TYPE)) {
                return new f(b.f13822d.c(o.a.f40933f.m()), i10);
            }
            l lVarL = e.f(cls.getName()).l();
            n.f(lVarL, "getPrimitiveType(...)");
            return i10 > 0 ? new f(b.f13822d.c(lVarL.j()), i10 - 1) : new f(b.f13822d.c(lVarL.m()), i10);
        }
        b bVarE = AbstractC3126f.e(cls);
        b bVarM = p237qb.c.f42196a.m(bVarE.a());
        if (bVarM != null) {
            bVarE = bVarM;
        }
        return new f(bVarE, i10);
    }

    private final void c(Class cls, x.d dVar) throws InvocationTargetException {
        Iterator itA = AbstractC1945c.a(cls.getDeclaredConstructors());
        while (itA.hasNext()) {
            Constructor constructor = (Constructor) itA.next();
            Qb.f fVar = h.f13852j;
            m mVar = m.f45089a;
            n.d(constructor);
            x.e eVarA = dVar.a(fVar, mVar.a(constructor));
            if (eVarA != null) {
                Iterator itA2 = AbstractC1945c.a(constructor.getDeclaredAnnotations());
                while (itA2.hasNext()) {
                    Annotation annotation = (Annotation) itA2.next();
                    n.d(annotation);
                    f(eVarA, annotation);
                }
                Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                n.d(parameterAnnotations);
                if (!(parameterAnnotations.length == 0)) {
                    int length = constructor.getParameterTypes().length - parameterAnnotations.length;
                    int length2 = parameterAnnotations.length;
                    for (int i10 = 0; i10 < length2; i10++) {
                        Iterator itA3 = AbstractC1945c.a(parameterAnnotations[i10]);
                        while (itA3.hasNext()) {
                            Annotation annotation2 = (Annotation) itA3.next();
                            Class clsB = a.b(a.a(annotation2));
                            b bVarE = AbstractC3126f.e(clsB);
                            n.d(annotation2);
                            x.a aVarB = eVarA.b(i10 + length, bVarE, new b(annotation2));
                            if (aVarB != null) {
                                f45075a.h(aVarB, annotation2, clsB);
                            }
                        }
                    }
                }
                eVarA.a();
            }
        }
    }

    private final void d(Class cls, x.d dVar) throws InvocationTargetException {
        Iterator itA = AbstractC1945c.a(cls.getDeclaredFields());
        while (itA.hasNext()) {
            Field field = (Field) itA.next();
            Qb.f fVarL = Qb.f.l(field.getName());
            n.f(fVarL, "identifier(...)");
            m mVar = m.f45089a;
            n.d(field);
            x.c cVarB = dVar.b(fVarL, mVar.b(field), null);
            if (cVarB != null) {
                Iterator itA2 = AbstractC1945c.a(field.getDeclaredAnnotations());
                while (itA2.hasNext()) {
                    Annotation annotation = (Annotation) itA2.next();
                    n.d(annotation);
                    f(cVarB, annotation);
                }
                cVarB.a();
            }
        }
    }

    private final void e(Class cls, x.d dVar) throws InvocationTargetException {
        Iterator itA = AbstractC1945c.a(cls.getDeclaredMethods());
        while (itA.hasNext()) {
            Method method = (Method) itA.next();
            Qb.f fVarL = Qb.f.l(method.getName());
            n.f(fVarL, "identifier(...)");
            m mVar = m.f45089a;
            n.d(method);
            x.e eVarA = dVar.a(fVarL, mVar.c(method));
            if (eVarA != null) {
                Iterator itA2 = AbstractC1945c.a(method.getDeclaredAnnotations());
                while (itA2.hasNext()) {
                    Annotation annotation = (Annotation) itA2.next();
                    n.d(annotation);
                    f(eVarA, annotation);
                }
                Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                n.f(parameterAnnotations, "getParameterAnnotations(...)");
                Annotation[][] annotationArr = parameterAnnotations;
                int length = annotationArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    Iterator itA3 = AbstractC1945c.a(annotationArr[i10]);
                    while (itA3.hasNext()) {
                        Annotation annotation2 = (Annotation) itA3.next();
                        Class clsB = a.b(a.a(annotation2));
                        b bVarE = AbstractC3126f.e(clsB);
                        n.d(annotation2);
                        x.a aVarB = eVarA.b(i10, bVarE, new b(annotation2));
                        if (aVarB != null) {
                            f45075a.h(aVarB, annotation2, clsB);
                        }
                    }
                }
                eVarA.a();
            }
        }
    }

    private final void f(x.c cVar, Annotation annotation) throws InvocationTargetException {
        Class clsB = a.b(a.a(annotation));
        x.a aVarC = cVar.c(AbstractC3126f.e(clsB), new b(annotation));
        if (aVarC != null) {
            f45075a.h(aVarC, annotation, clsB);
        }
    }

    private final void g(x.a aVar, Qb.f fVar, Object obj) throws InvocationTargetException {
        Class<?> enclosingClass = obj.getClass();
        if (n.c(enclosingClass, Class.class)) {
            n.e(obj, "null cannot be cast to non-null type java.lang.Class<*>");
            aVar.d(fVar, a((Class) obj));
            return;
        }
        if (i.f45082a.contains(enclosingClass)) {
            aVar.f(fVar, obj);
            return;
        }
        if (AbstractC3126f.l(enclosingClass)) {
            if (!enclosingClass.isEnum()) {
                enclosingClass = enclosingClass.getEnclosingClass();
            }
            n.d(enclosingClass);
            b bVarE = AbstractC3126f.e(enclosingClass);
            n.e(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
            Qb.f fVarL = Qb.f.l(((Enum) obj).name());
            n.f(fVarL, "identifier(...)");
            aVar.c(fVar, bVarE, fVarL);
            return;
        }
        if (Annotation.class.isAssignableFrom(enclosingClass)) {
            Class<?>[] interfaces = enclosingClass.getInterfaces();
            n.f(interfaces, "getInterfaces(...)");
            Class cls = (Class) AbstractC1193n.v0(interfaces);
            n.d(cls);
            x.a aVarB = aVar.b(fVar, AbstractC3126f.e(cls));
            if (aVarB == null) {
                return;
            }
            n.e(obj, "null cannot be cast to non-null type kotlin.Annotation");
            h(aVarB, (Annotation) obj, cls);
            return;
        }
        if (!enclosingClass.isArray()) {
            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + obj);
        }
        x.b bVarE2 = aVar.e(fVar);
        if (bVarE2 == null) {
            return;
        }
        Class<?> componentType = enclosingClass.getComponentType();
        int i10 = 0;
        if (componentType.isEnum()) {
            n.d(componentType);
            b bVarE3 = AbstractC3126f.e(componentType);
            n.e(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) obj;
            int length = objArr.length;
            while (i10 < length) {
                Object obj2 = objArr[i10];
                n.e(obj2, "null cannot be cast to non-null type kotlin.Enum<*>");
                Qb.f fVarL2 = Qb.f.l(((Enum) obj2).name());
                n.f(fVarL2, "identifier(...)");
                bVarE2.e(bVarE3, fVarL2);
                i10++;
            }
        } else if (n.c(componentType, Class.class)) {
            n.e(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr2 = (Object[]) obj;
            int length2 = objArr2.length;
            while (i10 < length2) {
                Object obj3 = objArr2[i10];
                n.e(obj3, "null cannot be cast to non-null type java.lang.Class<*>");
                bVarE2.c(a((Class) obj3));
                i10++;
            }
        } else if (Annotation.class.isAssignableFrom(componentType)) {
            n.e(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr3 = (Object[]) obj;
            int length3 = objArr3.length;
            while (i10 < length3) {
                Object obj4 = objArr3[i10];
                n.d(componentType);
                x.a aVarB2 = bVarE2.b(AbstractC3126f.e(componentType));
                if (aVarB2 != null) {
                    n.e(obj4, "null cannot be cast to non-null type kotlin.Annotation");
                    h(aVarB2, (Annotation) obj4, componentType);
                }
                i10++;
            }
        } else {
            n.e(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr4 = (Object[]) obj;
            int length4 = objArr4.length;
            while (i10 < length4) {
                bVarE2.d(objArr4[i10]);
                i10++;
            }
        }
        bVarE2.a();
    }

    private final void h(x.a aVar, Annotation annotation, Class cls) throws InvocationTargetException {
        Iterator itA = AbstractC1945c.a(cls.getDeclaredMethods());
        while (itA.hasNext()) {
            Method method = (Method) itA.next();
            try {
                Object objInvoke = method.invoke(annotation, null);
                n.d(objInvoke);
                Qb.f fVarL = Qb.f.l(method.getName());
                n.f(fVarL, "identifier(...)");
                g(aVar, fVarL, objInvoke);
            } catch (IllegalAccessException unused) {
            }
        }
        aVar.a();
    }

    public final void b(Class cls, x.c cVar) {
        n.g(cls, "klass");
        n.g(cVar, "visitor");
        Iterator itA = AbstractC1945c.a(cls.getDeclaredAnnotations());
        while (itA.hasNext()) {
            Annotation annotation = (Annotation) itA.next();
            n.d(annotation);
            f(cVar, annotation);
        }
        cVar.a();
    }

    public final void i(Class cls, x.d dVar) {
        n.g(cls, "klass");
        n.g(dVar, "memberVisitor");
        e(cls, dVar);
        c(cls, dVar);
        d(cls, dVar);
    }
}
