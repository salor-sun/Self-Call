package p335xb;

import Ma.v;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Na.O;
import Za.a;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p012ab.b;
import p012ab.c;
import p012ab.e;
import p012ab.f;
import p012ab.g;
import p012ab.h;
import p012ab.i;
import p012ab.j;
import p012ab.k;
import p012ab.l;
import p012ab.m;
import p012ab.n;
import p012ab.o;
import p012ab.p;
import p012ab.q;
import p012ab.r;
import p012ab.s;
import p012ab.t;
import p012ab.u;
import p026bb.E;
import p125ib.d;

/* JADX INFO: renamed from: xb.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3126f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f45236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f45237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f45238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f45239d;

    static {
        int i10 = 0;
        List<d> listO = AbstractC1199u.o(E.b(Boolean.TYPE), E.b(Byte.TYPE), E.b(Character.TYPE), E.b(Double.TYPE), E.b(Float.TYPE), E.b(Integer.TYPE), E.b(Long.TYPE), E.b(Short.TYPE));
        f45236a = listO;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listO, 10));
        for (d dVar : listO) {
            arrayList.add(v.a(a.c(dVar), a.d(dVar)));
        }
        f45237b = O.r(arrayList);
        List<d> list = f45236a;
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(list, 10));
        for (d dVar2 : list) {
            arrayList2.add(v.a(a.d(dVar2), a.c(dVar2)));
        }
        f45238c = O.r(arrayList2);
        List listO2 = AbstractC1199u.o(p012ab.a.class, Function1.class, Function2.class, o.class, p.class, q.class, r.class, s.class, t.class, u.class, b.class, c.class, p012ab.d.class, e.class, f.class, g.class, h.class, i.class, j.class, k.class, l.class, m.class, n.class);
        ArrayList arrayList3 = new ArrayList(AbstractC1199u.w(listO2, 10));
        for (Object obj : listO2) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC1199u.v();
            }
            arrayList3.add(v.a((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        f45239d = O.r(arrayList3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParameterizedType a(ParameterizedType parameterizedType) {
        p026bb.n.g(parameterizedType, "it");
        Type ownerType = parameterizedType.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            return (ParameterizedType) ownerType;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p294uc.i b(ParameterizedType parameterizedType) {
        p026bb.n.g(parameterizedType, "it");
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        p026bb.n.f(actualTypeArguments, "getActualTypeArguments(...)");
        return AbstractC1193n.J(actualTypeArguments);
    }

    public static final Qb.b e(Class cls) {
        Qb.b bVarE;
        p026bb.n.g(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException("Can't compute ClassId for primitive type: " + cls);
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException("Can't compute ClassId for array type: " + cls);
        }
        if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null) {
            String simpleName = cls.getSimpleName();
            p026bb.n.f(simpleName, "getSimpleName(...)");
            if (simpleName.length() != 0) {
                Class<?> declaringClass = cls.getDeclaringClass();
                if (declaringClass != null && (bVarE = e(declaringClass)) != null) {
                    Qb.f fVarL = Qb.f.l(cls.getSimpleName());
                    p026bb.n.f(fVarL, "identifier(...)");
                    Qb.b bVarD = bVarE.d(fVarL);
                    if (bVarD != null) {
                        return bVarD;
                    }
                }
                Qb.b.a aVar = Qb.b.f13822d;
                String name = cls.getName();
                p026bb.n.f(name, "getName(...)");
                return aVar.c(new Qb.c(name));
            }
        }
        String name2 = cls.getName();
        p026bb.n.f(name2, "getName(...)");
        Qb.c cVar = new Qb.c(name2);
        return new Qb.b(cVar.d(), Qb.c.f13826c.a(cVar.f()), true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String f(Class cls) {
        p026bb.n.g(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                String name = cls.getName();
                p026bb.n.f(name, "getName(...)");
                return p308vc.q.G(name, '.', '/', false, 4, null);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append('L');
            String name2 = cls.getName();
            p026bb.n.f(name2, "getName(...)");
            sb2.append(p308vc.q.G(name2, '.', '/', false, 4, null));
            sb2.append(';');
            return sb2.toString();
        }
        String name3 = cls.getName();
        switch (name3.hashCode()) {
            case -1325958191:
                if (name3.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name3.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name3.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name3.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name3.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name3.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name3.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name3.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name3.equals("short")) {
                    return "S";
                }
                break;
        }
        throw new IllegalArgumentException("Unsupported primitive type: " + cls);
    }

    public static final Integer g(Class cls) {
        p026bb.n.g(cls, "<this>");
        return (Integer) f45239d.get(cls);
    }

    public static final List h(Type type) {
        p026bb.n.g(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return AbstractC1199u.l();
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return p294uc.l.R(p294uc.l.D(p294uc.l.o(type, C3124d.f45234q), C3125e.f45235q));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        p026bb.n.f(actualTypeArguments, "getActualTypeArguments(...)");
        return AbstractC1193n.I0(actualTypeArguments);
    }

    public static final Class i(Class cls) {
        p026bb.n.g(cls, "<this>");
        return (Class) f45237b.get(cls);
    }

    public static final ClassLoader j(Class cls) {
        p026bb.n.g(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        p026bb.n.f(systemClassLoader, "getSystemClassLoader(...)");
        return systemClassLoader;
    }

    public static final Class k(Class cls) {
        p026bb.n.g(cls, "<this>");
        return (Class) f45238c.get(cls);
    }

    public static final boolean l(Class cls) {
        p026bb.n.g(cls, "<this>");
        return Enum.class.isAssignableFrom(cls);
    }
}
