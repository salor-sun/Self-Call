package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1795c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static C1795c f24228c = new C1795c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f24229a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f24230b = new HashMap();

    /* JADX INFO: renamed from: androidx.lifecycle.c$a */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map f24231a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map f24232b;

        a(Map map) {
            this.f24232b = map;
            for (Map.Entry entry : map.entrySet()) {
                AbstractC1803k.a aVar = (AbstractC1803k.a) entry.getValue();
                List arrayList = (List) this.f24231a.get(aVar);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f24231a.put(aVar, arrayList);
                }
                arrayList.add((b) entry.getKey());
            }
        }

        private static void b(List list, r rVar, AbstractC1803k.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((b) list.get(size)).a(rVar, aVar, obj);
                }
            }
        }

        void a(r rVar, AbstractC1803k.a aVar, Object obj) {
            b((List) this.f24231a.get(aVar), rVar, aVar, obj);
            b((List) this.f24231a.get(AbstractC1803k.a.ON_ANY), rVar, aVar, obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.c$b */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f24233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Method f24234b;

        b(int i10, Method method) {
            this.f24233a = i10;
            this.f24234b = method;
            method.setAccessible(true);
        }

        void a(r rVar, AbstractC1803k.a aVar, Object obj) {
            try {
                int i10 = this.f24233a;
                if (i10 == 0) {
                    this.f24234b.invoke(obj, null);
                } else if (i10 == 1) {
                    this.f24234b.invoke(obj, rVar);
                } else {
                    if (i10 != 2) {
                        return;
                    }
                    this.f24234b.invoke(obj, rVar, aVar);
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException("Failed to call observer method", e11.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f24233a == bVar.f24233a && this.f24234b.getName().equals(bVar.f24234b.getName());
        }

        public int hashCode() {
            return (this.f24233a * 31) + this.f24234b.getName().hashCode();
        }
    }

    C1795c() {
    }

    private a a(Class cls, Method[] methodArr) {
        int i10;
        a aVarC;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarC = c(superclass)) != null) {
            map.putAll(aVarC.f24232b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : c(cls2).f24232b.entrySet()) {
                e(map, (b) entry.getKey(), (AbstractC1803k.a) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z10 = false;
        for (Method method : methodArr) {
            B b10 = (B) method.getAnnotation(B.class);
            if (b10 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i10 = 0;
                } else {
                    if (!r.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i10 = 1;
                }
                AbstractC1803k.a aVarValue = b10.value();
                if (parameterTypes.length > 1) {
                    if (!AbstractC1803k.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != AbstractC1803k.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i10 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                e(map, new b(i10, method), aVarValue, cls);
                z10 = true;
            }
        }
        a aVar = new a(map);
        this.f24229a.put(cls, aVar);
        this.f24230b.put(cls, Boolean.valueOf(z10));
        return aVar;
    }

    private Method[] b(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e10) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
        }
    }

    private void e(Map map, b bVar, AbstractC1803k.a aVar, Class cls) {
        AbstractC1803k.a aVar2 = (AbstractC1803k.a) map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f24234b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    a c(Class cls) {
        a aVar = (a) this.f24229a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    boolean d(Class cls) {
        Boolean bool = (Boolean) this.f24230b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrB = b(cls);
        for (Method method : methodArrB) {
            if (((B) method.getAnnotation(B.class)) != null) {
                a(cls, methodArrB);
                return true;
            }
        }
        this.f24230b.put(cls, Boolean.FALSE);
        return false;
    }
}
