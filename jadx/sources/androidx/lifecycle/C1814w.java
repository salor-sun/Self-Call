package androidx.lifecycle;

import Na.AbstractC1199u;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p026bb.AbstractC1945c;

/* JADX INFO: renamed from: androidx.lifecycle.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1814w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1814w f24271a = new C1814w();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f24272b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f24273c = new HashMap();

    private C1814w() {
    }

    private final InterfaceC1800h a(Constructor constructor, Object obj) {
        try {
            Object objNewInstance = constructor.newInstance(obj);
            p026bb.n.d(objNewInstance);
            android.support.v4.media.session.b.a(objNewInstance);
            return null;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    private final Constructor b(Class cls) {
        try {
            Package r10 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r10 != null ? r10.getName() : "";
            p026bb.n.d(name);
            if (name.length() != 0) {
                p026bb.n.d(canonicalName);
                canonicalName = canonicalName.substring(name.length() + 1);
                p026bb.n.f(canonicalName, "substring(...)");
            }
            p026bb.n.d(canonicalName);
            String strC = c(canonicalName);
            if (name.length() != 0) {
                strC = name + '.' + strC;
            }
            Class<?> cls2 = Class.forName(strC);
            p026bb.n.e(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor<?> declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static final String c(String str) {
        p026bb.n.g(str, "className");
        return p308vc.q.H(str, ".", "_", false, 4, null) + "_LifecycleAdapter";
    }

    private final int d(Class cls) {
        Map map = f24272b;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iG = g(cls);
        map.put(cls, Integer.valueOf(iG));
        return iG;
    }

    private final boolean e(Class cls) {
        return cls != null && InterfaceC1809q.class.isAssignableFrom(cls);
    }

    public static final InterfaceC1807o f(Object obj) {
        p026bb.n.g(obj, "object");
        boolean z10 = obj instanceof InterfaceC1807o;
        boolean z11 = obj instanceof InterfaceC1797e;
        if (z10 && z11) {
            return new C1798f((InterfaceC1797e) obj, (InterfaceC1807o) obj);
        }
        if (z11) {
            return new C1798f((InterfaceC1797e) obj, null);
        }
        if (z10) {
            return (InterfaceC1807o) obj;
        }
        Class<?> cls = obj.getClass();
        C1814w c1814w = f24271a;
        if (c1814w.d(cls) != 2) {
            return new E(obj);
        }
        Object obj2 = f24273c.get(cls);
        p026bb.n.d(obj2);
        List list = (List) obj2;
        if (list.size() == 1) {
            c1814w.a((Constructor) list.get(0), obj);
            return new Q(null);
        }
        int size = list.size();
        InterfaceC1800h[] interfaceC1800hArr = new InterfaceC1800h[size];
        for (int i10 = 0; i10 < size; i10++) {
            f24271a.a((Constructor) list.get(i10), obj);
            interfaceC1800hArr[i10] = null;
        }
        return new C1796d(interfaceC1800hArr);
    }

    private final int g(Class cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor constructorB = b(cls);
        if (constructorB != null) {
            f24273c.put(cls, AbstractC1199u.e(constructorB));
            return 2;
        }
        if (C1795c.f24228c.d(cls)) {
            return 1;
        }
        Class superclass = cls.getSuperclass();
        if (e(superclass)) {
            p026bb.n.d(superclass);
            if (d(superclass) == 1) {
                return 1;
            }
            Object obj = f24273c.get(superclass);
            p026bb.n.d(obj);
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Iterator itA = AbstractC1945c.a(cls.getInterfaces());
        while (itA.hasNext()) {
            Class cls2 = (Class) itA.next();
            if (e(cls2)) {
                p026bb.n.d(cls2);
                if (d(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = f24273c.get(cls2);
                p026bb.n.d(obj2);
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f24273c.put(cls, arrayList);
        return 2;
    }
}
