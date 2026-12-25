package com.facebook.react.uimanager;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
abstract class N0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f30106a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f30107b = new HashMap();

    class a extends ThreadLocal {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f30108a;

        a(int i10) {
            this.f30108a = i10;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object[] initialValue() {
            return new Object[this.f30108a];
        }
    }

    private static class b extends m {
        public b(p162l6.a aVar, Method method) {
            super(aVar, "Array", method);
        }

        @Override // com.facebook.react.uimanager.N0.m
        protected Object c(Object obj, Context context) {
            return (ReadableArray) obj;
        }
    }

    private static class c extends m {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f30109i;

        public c(p162l6.a aVar, Method method, boolean z10) {
            super(aVar, "boolean", method);
            this.f30109i = z10;
        }

        @Override // com.facebook.react.uimanager.N0.m
        protected Object c(Object obj, Context context) {
            return obj == null ? this.f30109i : ((Boolean) obj).booleanValue() ? Boolean.TRUE : Boolean.FALSE;
        }
    }

    private static class d extends m {
        public d(p162l6.a aVar, Method method) {
            super(aVar, "boolean", method);
        }

        @Override // com.facebook.react.uimanager.N0.m
        protected Object c(Object obj, Context context) {
            if (obj != null) {
                return ((Boolean) obj).booleanValue() ? Boolean.TRUE : Boolean.FALSE;
            }
            return null;
        }
    }

    private static class e extends m {
        public e(p162l6.a aVar, Method method) {
            super(aVar, "mixed", method);
        }

        @Override // com.facebook.react.uimanager.N0.m
        protected Object c(Object obj, Context context) {
            if (obj != null) {
                return ColorPropConverter.getColor(obj, context);
            }
            return null;
        }

        public e(p162l6.b bVar, Method method, int i10) {
            super(bVar, "mixed", method, i10);
        }
    }

    private static class f extends m {
        public f(p162l6.a aVar, Method method) {
            super(aVar, "number", method);
        }

        @Override // com.facebook.react.uimanager.N0.m
        protected Object c(Object obj, Context context) {
            if (obj != null) {
                return obj instanceof Double ? Integer.valueOf(((Double) obj).intValue()) : (Integer) obj;
            }
            return null;
        }

        public f(p162l6.b bVar, Method method, int i10) {
            super(bVar, "number", method, i10);
        }
    }

    private static class i extends m {
        public i(p162l6.a aVar, Method method) {
            super(aVar, "mixed", method);
        }

        @Override // com.facebook.react.uimanager.N0.m
        protected Object c(Object obj, Context context) {
            return obj instanceof Dynamic ? obj : new DynamicFromObject(obj);
        }

        public i(p162l6.b bVar, Method method, int i10) {
            super(bVar, "mixed", method, i10);
        }
    }

    private static class l extends m {
        public l(p162l6.a aVar, Method method) {
            super(aVar, "Map", method);
        }

        @Override // com.facebook.react.uimanager.N0.m
        protected Object c(Object obj, Context context) {
            return (ReadableMap) obj;
        }
    }

    private static class n extends m {
        public n(p162l6.a aVar, Method method) {
            super(aVar, "String", method);
        }

        @Override // com.facebook.react.uimanager.N0.m
        protected Object c(Object obj, Context context) {
            return (String) obj;
        }
    }

    public static void b() {
        f30106a.clear();
        f30107b.clear();
    }

    private static m c(p162l6.a aVar, Method method, Class cls) {
        if (cls == Dynamic.class) {
            return new i(aVar, method);
        }
        if (cls == Boolean.TYPE) {
            return new c(aVar, method, aVar.defaultBoolean());
        }
        if (cls == Integer.TYPE) {
            return "Color".equals(aVar.customType()) ? new g(aVar, method, aVar.defaultInt()) : new k(aVar, method, aVar.defaultInt());
        }
        if (cls == Float.TYPE) {
            return new j(aVar, method, aVar.defaultFloat());
        }
        if (cls == Double.TYPE) {
            return new h(aVar, method, aVar.defaultDouble());
        }
        if (cls == String.class) {
            return new n(aVar, method);
        }
        if (cls == Boolean.class) {
            return new d(aVar, method);
        }
        if (cls == Integer.class) {
            return "Color".equals(aVar.customType()) ? new e(aVar, method) : new f(aVar, method);
        }
        if (cls == ReadableArray.class) {
            return new b(aVar, method);
        }
        if (cls == ReadableMap.class) {
            return new l(aVar, method);
        }
        throw new RuntimeException("Unrecognized type: " + cls + " for method: " + method.getDeclaringClass().getName() + "#" + method.getName());
    }

    private static void d(p162l6.b bVar, Method method, Class cls, Map map) {
        String[] strArrNames = bVar.names();
        int i10 = 0;
        if (cls == Dynamic.class) {
            while (i10 < strArrNames.length) {
                map.put(strArrNames[i10], new i(bVar, method, i10));
                i10++;
            }
            return;
        }
        if (cls == Integer.TYPE) {
            while (i10 < strArrNames.length) {
                if ("Color".equals(bVar.customType())) {
                    map.put(strArrNames[i10], new g(bVar, method, i10, bVar.defaultInt()));
                } else {
                    map.put(strArrNames[i10], new k(bVar, method, i10, bVar.defaultInt()));
                }
                i10++;
            }
            return;
        }
        if (cls == Float.TYPE) {
            while (i10 < strArrNames.length) {
                map.put(strArrNames[i10], new j(bVar, method, i10, bVar.defaultFloat()));
                i10++;
            }
            return;
        }
        if (cls == Double.TYPE) {
            for (int i11 = 0; i11 < strArrNames.length; i11++) {
                map.put(strArrNames[i11], new h(bVar, method, i11, bVar.defaultDouble()));
            }
            return;
        }
        if (cls == Integer.class) {
            while (i10 < strArrNames.length) {
                if ("Color".equals(bVar.customType())) {
                    map.put(strArrNames[i10], new e(bVar, method, i10));
                } else {
                    map.put(strArrNames[i10], new f(bVar, method, i10));
                }
                i10++;
            }
            return;
        }
        throw new RuntimeException("Unrecognized type: " + cls + " for method: " + method.getDeclaringClass().getName() + "#" + method.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ThreadLocal e(int i10) {
        if (i10 <= 0) {
            return null;
        }
        return new a(i10);
    }

    private static void f(Class cls, Map map) {
        for (Method method : cls.getDeclaredMethods()) {
            p162l6.a aVar = (p162l6.a) method.getAnnotation(p162l6.a.class);
            if (aVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length != 1) {
                    throw new RuntimeException("Wrong number of args for prop setter: " + cls.getName() + "#" + method.getName());
                }
                map.put(aVar.name(), c(aVar, method, parameterTypes[0]));
            }
            p162l6.b bVar = (p162l6.b) method.getAnnotation(p162l6.b.class);
            if (bVar != null) {
                Class<?>[] parameterTypes2 = method.getParameterTypes();
                if (parameterTypes2.length != 2) {
                    throw new RuntimeException("Wrong number of args for group prop setter: " + cls.getName() + "#" + method.getName());
                }
                if (parameterTypes2[0] != Integer.TYPE) {
                    throw new RuntimeException("Second argument should be property index: " + cls.getName() + "#" + method.getName());
                }
                d(bVar, method, parameterTypes2[1], map);
            }
        }
    }

    private static void g(Class cls, Map map) {
        for (Method method : cls.getDeclaredMethods()) {
            p162l6.a aVar = (p162l6.a) method.getAnnotation(p162l6.a.class);
            if (aVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length != 2) {
                    throw new RuntimeException("Wrong number of args for prop setter: " + cls.getName() + "#" + method.getName());
                }
                if (!View.class.isAssignableFrom(parameterTypes[0])) {
                    throw new RuntimeException("First param should be a view subclass to be updated: " + cls.getName() + "#" + method.getName());
                }
                map.put(aVar.name(), c(aVar, method, parameterTypes[1]));
            }
            p162l6.b bVar = (p162l6.b) method.getAnnotation(p162l6.b.class);
            if (bVar != null) {
                Class<?>[] parameterTypes2 = method.getParameterTypes();
                if (parameterTypes2.length != 3) {
                    throw new RuntimeException("Wrong number of args for group prop setter: " + cls.getName() + "#" + method.getName());
                }
                if (!View.class.isAssignableFrom(parameterTypes2[0])) {
                    throw new RuntimeException("First param should be a view subclass to be updated: " + cls.getName() + "#" + method.getName());
                }
                if (parameterTypes2[1] != Integer.TYPE) {
                    throw new RuntimeException("Second argument should be property index: " + cls.getName() + "#" + method.getName());
                }
                d(bVar, method, parameterTypes2[2], map);
            }
        }
    }

    static Map h(Class cls) {
        if (cls == null) {
            return f30107b;
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            if (cls2 == X.class) {
                return f30107b;
            }
        }
        Map map = f30106a;
        Map map2 = (Map) map.get(cls);
        if (map2 != null) {
            return map2;
        }
        HashMap map3 = new HashMap(h(cls.getSuperclass()));
        f(cls, map3);
        map.put(cls, map3);
        return map3;
    }

    static Map i(Class cls) {
        if (cls == ViewManager.class) {
            return f30107b;
        }
        Map map = f30106a;
        Map map2 = (Map) map.get(cls);
        if (map2 != null) {
            return map2;
        }
        HashMap map3 = new HashMap(i(cls.getSuperclass()));
        g(cls, map3);
        map.put(cls, map3);
        return map3;
    }

    private static class g extends m {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f30110i;

        public g(p162l6.a aVar, Method method, int i10) {
            super(aVar, "mixed", method);
            this.f30110i = i10;
        }

        @Override // com.facebook.react.uimanager.N0.m
        protected Object c(Object obj, Context context) {
            return obj == null ? Integer.valueOf(this.f30110i) : ColorPropConverter.getColor(obj, context);
        }

        public g(p162l6.b bVar, Method method, int i10, int i11) {
            super(bVar, "mixed", method, i10);
            this.f30110i = i11;
        }
    }

    private static class h extends m {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final double f30111i;

        public h(p162l6.a aVar, Method method, double d10) {
            super(aVar, "number", method);
            this.f30111i = d10;
        }

        @Override // com.facebook.react.uimanager.N0.m
        protected Object c(Object obj, Context context) {
            return Double.valueOf(obj == null ? this.f30111i : ((Double) obj).doubleValue());
        }

        public h(p162l6.b bVar, Method method, int i10, double d10) {
            super(bVar, "number", method, i10);
            this.f30111i = d10;
        }
    }

    private static class j extends m {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final float f30112i;

        public j(p162l6.a aVar, Method method, float f10) {
            super(aVar, "number", method);
            this.f30112i = f10;
        }

        @Override // com.facebook.react.uimanager.N0.m
        protected Object c(Object obj, Context context) {
            return Float.valueOf(obj == null ? this.f30112i : ((Double) obj).floatValue());
        }

        public j(p162l6.b bVar, Method method, int i10, float f10) {
            super(bVar, "number", method, i10);
            this.f30112i = f10;
        }
    }

    private static class k extends m {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f30113i;

        public k(p162l6.a aVar, Method method, int i10) {
            super(aVar, "number", method);
            this.f30113i = i10;
        }

        @Override // com.facebook.react.uimanager.N0.m
        protected Object c(Object obj, Context context) {
            return Integer.valueOf(obj == null ? this.f30113i : ((Double) obj).intValue());
        }

        public k(p162l6.b bVar, Method method, int i10, int i11) {
            super(bVar, "number", method, i10);
            this.f30113i = i11;
        }
    }

    static abstract class m {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ThreadLocal f30114e = N0.e(2);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final ThreadLocal f30115f = N0.e(3);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final ThreadLocal f30116g = N0.e(1);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final ThreadLocal f30117h = N0.e(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final String f30118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final String f30119b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final Method f30120c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final Integer f30121d;

        public String a() {
            return this.f30118a;
        }

        public String b() {
            return this.f30119b;
        }

        protected abstract Object c(Object obj, Context context);

        public void d(X x10, Object obj) {
            Object[] objArr;
            try {
                if (this.f30121d == null) {
                    objArr = (Object[]) f30116g.get();
                    objArr[0] = c(obj, x10.T());
                } else {
                    objArr = (Object[]) f30117h.get();
                    objArr[0] = this.f30121d;
                    objArr[1] = c(obj, x10.T());
                }
                this.f30120c.invoke(x10, objArr);
                Arrays.fill(objArr, (Object) null);
            } catch (Throwable th) {
                p146k4.a.j(ViewManager.class, "Error while updating prop " + this.f30118a, th);
                throw new JSApplicationIllegalArgumentException("Error while updating property '" + this.f30118a + "' in shadow node of type: " + x10.w(), th);
            }
        }

        public void e(ViewManager viewManager, View view, Object obj) {
            Object[] objArr;
            try {
                if (this.f30121d == null) {
                    objArr = (Object[]) f30114e.get();
                    objArr[0] = view;
                    objArr[1] = c(obj, view.getContext());
                } else {
                    objArr = (Object[]) f30115f.get();
                    objArr[0] = view;
                    objArr[1] = this.f30121d;
                    objArr[2] = c(obj, view.getContext());
                }
                this.f30120c.invoke(viewManager, objArr);
                Arrays.fill(objArr, (Object) null);
            } catch (Throwable th) {
                p146k4.a.j(ViewManager.class, "Error while updating prop " + this.f30118a, th);
                throw new JSApplicationIllegalArgumentException("Error while updating property '" + this.f30118a + "' of a view managed by: " + viewManager.getName(), th);
            }
        }

        private m(p162l6.a aVar, String str, Method method) {
            this.f30118a = aVar.name();
            this.f30119b = "__default_type__".equals(aVar.customType()) ? str : aVar.customType();
            this.f30120c = method;
            this.f30121d = null;
        }

        private m(p162l6.b bVar, String str, Method method, int i10) {
            this.f30118a = bVar.names()[i10];
            this.f30119b = "__default_type__".equals(bVar.customType()) ? str : bVar.customType();
            this.f30120c = method;
            this.f30121d = Integer.valueOf(i10);
        }
    }
}
