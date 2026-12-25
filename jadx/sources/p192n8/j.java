package p192n8;

import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p150k8.g;
import p150k8.l;
import p150k8.n;
import p150k8.q;
import p150k8.r;
import p178m8.i;
import p178m8.k;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements r {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p178m8.c f39752q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p150k8.c f39753r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p178m8.d f39754s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p192n8.e f39755t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final List f39756u;

    class a extends c {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f39757f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Method f39758g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f39759h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ q f39760i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ p150k8.d f39761j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ p248r8.a f39762k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f39763l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f39764m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Field field, boolean z10, boolean z11, boolean z12, Method method, boolean z13, q qVar, p150k8.d dVar, p248r8.a aVar, boolean z14, boolean z15) {
            super(str, field, z10, z11);
            this.f39757f = z12;
            this.f39758g = method;
            this.f39759h = z13;
            this.f39760i = qVar;
            this.f39761j = dVar;
            this.f39762k = aVar;
            this.f39763l = z14;
            this.f39764m = z15;
        }

        @Override // n8.j.c
        void a(p262s8.a aVar, int i10, Object[] objArr) {
            Object objB = this.f39760i.b(aVar);
            if (objB != null || !this.f39763l) {
                objArr[i10] = objB;
                return;
            }
            throw new p150k8.j("null is not allowed as value for record component '" + this.f39769c + "' of primitive type; at path " + aVar.z());
        }

        @Override // n8.j.c
        void b(p262s8.a aVar, Object obj) throws IllegalAccessException {
            Object objB = this.f39760i.b(aVar);
            if (objB == null && this.f39763l) {
                return;
            }
            if (this.f39757f) {
                j.b(obj, this.f39768b);
            } else if (this.f39764m) {
                throw new g("Cannot set value of 'static final' " + p220p8.a.g(this.f39768b, false));
            }
            this.f39768b.set(obj, objB);
        }

        @Override // n8.j.c
        void c(p262s8.c cVar, Object obj) throws IllegalAccessException {
            Object objInvoke;
            if (this.f39770d) {
                if (this.f39757f) {
                    Method method = this.f39758g;
                    if (method == null) {
                        j.b(obj, this.f39768b);
                    } else {
                        j.b(obj, method);
                    }
                }
                Method method2 = this.f39758g;
                if (method2 != null) {
                    try {
                        objInvoke = method2.invoke(obj, null);
                    } catch (InvocationTargetException e10) {
                        throw new g("Accessor " + p220p8.a.g(this.f39758g, false) + " threw exception", e10.getCause());
                    }
                } else {
                    objInvoke = this.f39768b.get(obj);
                }
                if (objInvoke == obj) {
                    return;
                }
                cVar.J(this.f39767a);
                (this.f39759h ? this.f39760i : new l(this.f39761j, this.f39760i, this.f39762k.d())).d(cVar, objInvoke);
            }
        }
    }

    public static abstract class b extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map f39766a;

        b(Map map) {
            this.f39766a = map;
        }

        @Override // p150k8.q
        public Object b(p262s8.a aVar) throws IOException {
            if (aVar.x0() == p262s8.b.NULL) {
                aVar.o0();
                return null;
            }
            Object objE = e();
            try {
                aVar.b();
                while (aVar.J()) {
                    c cVar = (c) this.f39766a.get(aVar.a0());
                    if (cVar == null || !cVar.f39771e) {
                        aVar.Y0();
                    } else {
                        g(objE, aVar, cVar);
                    }
                }
                aVar.s();
                return f(objE);
            } catch (IllegalAccessException e10) {
                throw p220p8.a.e(e10);
            } catch (IllegalStateException e11) {
                throw new l(e11);
            }
        }

        @Override // p150k8.q
        public void d(p262s8.c cVar, Object obj) throws IOException {
            if (obj == null) {
                cVar.P();
                return;
            }
            cVar.j();
            try {
                Iterator it = this.f39766a.values().iterator();
                while (it.hasNext()) {
                    ((c) it.next()).c(cVar, obj);
                }
                cVar.s();
            } catch (IllegalAccessException e10) {
                throw p220p8.a.e(e10);
            }
        }

        abstract Object e();

        abstract Object f(Object obj);

        abstract void g(Object obj, p262s8.a aVar, c cVar);
    }

    static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f39767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Field f39768b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f39769c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f39770d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f39771e;

        protected c(String str, Field field, boolean z10, boolean z11) {
            this.f39767a = str;
            this.f39768b = field;
            this.f39769c = field.getName();
            this.f39770d = z10;
            this.f39771e = z11;
        }

        abstract void a(p262s8.a aVar, int i10, Object[] objArr);

        abstract void b(p262s8.a aVar, Object obj);

        abstract void c(p262s8.c cVar, Object obj);
    }

    private static final class e extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final Map f39773e = j();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Constructor f39774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object[] f39775c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map f39776d;

        e(Class cls, Map map, boolean z10) {
            super(map);
            this.f39776d = new HashMap();
            Constructor constructorI = p220p8.a.i(cls);
            this.f39774b = constructorI;
            if (z10) {
                j.b(null, constructorI);
            } else {
                p220p8.a.l(constructorI);
            }
            String[] strArrJ = p220p8.a.j(cls);
            for (int i10 = 0; i10 < strArrJ.length; i10++) {
                this.f39776d.put(strArrJ[i10], Integer.valueOf(i10));
            }
            Class<?>[] parameterTypes = this.f39774b.getParameterTypes();
            this.f39775c = new Object[parameterTypes.length];
            for (int i11 = 0; i11 < parameterTypes.length; i11++) {
                this.f39775c[i11] = f39773e.get(parameterTypes[i11]);
            }
        }

        private static Map j() {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(0.0d));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            return map;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // n8.j.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Object[] e() {
            return (Object[]) this.f39775c.clone();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // n8.j.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object f(Object[] objArr) {
            try {
                return this.f39774b.newInstance(objArr);
            } catch (IllegalAccessException e10) {
                throw p220p8.a.e(e10);
            } catch (IllegalArgumentException e11) {
                e = e11;
                throw new RuntimeException("Failed to invoke constructor '" + p220p8.a.c(this.f39774b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InstantiationException e12) {
                e = e12;
                throw new RuntimeException("Failed to invoke constructor '" + p220p8.a.c(this.f39774b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Failed to invoke constructor '" + p220p8.a.c(this.f39774b) + "' with args " + Arrays.toString(objArr), e13.getCause());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // n8.j.b
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void g(Object[] objArr, p262s8.a aVar, c cVar) {
            Integer num = (Integer) this.f39776d.get(cVar.f39769c);
            if (num != null) {
                cVar.a(aVar, num.intValue(), objArr);
                return;
            }
            throw new IllegalStateException("Could not find the index in the constructor '" + p220p8.a.c(this.f39774b) + "' for field with name '" + cVar.f39769c + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
    }

    public j(p178m8.c cVar, p150k8.c cVar2, p178m8.d dVar, p192n8.e eVar, List list) {
        this.f39752q = cVar;
        this.f39753r = cVar2;
        this.f39754s = dVar;
        this.f39755t = eVar;
        this.f39756u = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static void b(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (p178m8.l.a(accessibleObject, obj)) {
            return;
        }
        throw new g(p220p8.a.g(accessibleObject, true) + " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
    }

    private c d(p150k8.d dVar, Field field, Method method, String str, p248r8.a aVar, boolean z10, boolean z11, boolean z12) {
        boolean zA = k.a(aVar.c());
        int modifiers = field.getModifiers();
        boolean z13 = Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers);
        p164l8.b bVar = (p164l8.b) field.getAnnotation(p164l8.b.class);
        q qVarA = bVar != null ? this.f39755t.a(this.f39752q, dVar, aVar, bVar) : null;
        boolean z14 = qVarA != null;
        if (qVarA == null) {
            qVarA = dVar.m(aVar);
        }
        return new a(str, field, z10, z11, z12, method, z14, qVarA, dVar, aVar, zA, z13);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:54:0x010e  */
    /* JADX WARN: Code duplicated, block: B:66:0x012f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x010f A[SYNTHETIC] */
    private Map e(p150k8.d dVar, p248r8.a aVar, Class cls, boolean z10, boolean z11) {
        boolean z12;
        Method method;
        Type typeO;
        List listF;
        int size;
        c cVar;
        int i10;
        int i11;
        int i12;
        c cVar2;
        Class cls2 = cls;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls2.isInterface()) {
            p248r8.a aVarB = aVar;
            boolean z13 = z10;
            Class clsC = cls2;
            while (clsC != Object.class) {
                Field[] declaredFields = clsC.getDeclaredFields();
                boolean z14 = true;
                boolean z15 = false;
                if (clsC != cls2 && declaredFields.length > 0) {
                    n nVarB = p178m8.l.b(this.f39756u, clsC);
                    if (nVarB == n.BLOCK_ALL) {
                        throw new g("ReflectionAccessFilter does not permit using reflection for " + clsC + " (supertype of " + cls2 + "). Register a TypeAdapter for this type or adjust the access filter.");
                    }
                    z13 = nVarB == n.BLOCK_INACCESSIBLE;
                }
                boolean z16 = z13;
                int length = declaredFields.length;
                int i13 = 0;
                while (i13 < length) {
                    int i14 = i13;
                    Field field = declaredFields[i14];
                    boolean zG = this.g(field, z14);
                    boolean zG2 = this.g(field, z15);
                    if (zG || zG2) {
                        if (z11) {
                            if (Modifier.isStatic(field.getModifiers())) {
                                z12 = z15;
                            } else {
                                Method methodH = p220p8.a.h(clsC, field);
                                if (!z16) {
                                    p220p8.a.l(methodH);
                                }
                                if (methodH.getAnnotation(p164l8.c.class) != null && field.getAnnotation(p164l8.c.class) == null) {
                                    throw new g("@SerializedName on " + p220p8.a.g(methodH, z15) + " is not supported");
                                }
                                i14 = i14;
                                method = methodH;
                                z12 = zG2;
                            }
                            if (!z16 && method == null) {
                                p220p8.a.l(field);
                            }
                            typeO = p178m8.b.o(aVarB.d(), clsC, field.getGenericType());
                            listF = this.f(field);
                            size = listF.size();
                            cVar = null;
                            i10 = 0;
                            while (i10 < size) {
                                String str = (String) listF.get(i10);
                                if (i10 != 0) {
                                    zG = false;
                                }
                                int i15 = i14;
                                List list = listF;
                                boolean z17 = zG;
                                int i16 = length;
                                cVar2 = (c) linkedHashMap.put(str, this.d(dVar, field, method, str, p248r8.a.b(typeO), z17, z12, z16));
                                if (cVar == null) {
                                    cVar = cVar2;
                                }
                                i10++;
                                this = this;
                                zG = z17;
                                length = i16;
                                i14 = i15;
                                listF = list;
                            }
                            i11 = length;
                            i12 = i14;
                            if (cVar == null) {
                                throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + cVar.f39767a + "'; conflict is caused by fields " + p220p8.a.f(cVar.f39768b) + " and " + p220p8.a.f(field));
                            }
                        } else {
                            z12 = zG2;
                        }
                        method = null;
                        if (!z16) {
                            p220p8.a.l(field);
                        }
                        typeO = p178m8.b.o(aVarB.d(), clsC, field.getGenericType());
                        listF = this.f(field);
                        size = listF.size();
                        cVar = null;
                        i10 = 0;
                        while (i10 < size) {
                            String str2 = (String) listF.get(i10);
                            if (i10 != 0) {
                                zG = false;
                            }
                            int i17 = i14;
                            List list2 = listF;
                            boolean z18 = zG;
                            int i18 = length;
                            cVar2 = (c) linkedHashMap.put(str2, this.d(dVar, field, method, str2, p248r8.a.b(typeO), z18, z12, z16));
                            if (cVar == null) {
                                cVar = cVar2;
                            }
                            i10++;
                            this = this;
                            zG = z18;
                            length = i18;
                            i14 = i17;
                            listF = list2;
                        }
                        i11 = length;
                        i12 = i14;
                        if (cVar == null) {
                            throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + cVar.f39767a + "'; conflict is caused by fields " + p220p8.a.f(cVar.f39768b) + " and " + p220p8.a.f(field));
                        }
                    } else {
                        i11 = length;
                        i12 = i14;
                    }
                    i13 = i12 + 1;
                    this = this;
                    aVarB = aVarB;
                    length = i11;
                    z14 = true;
                    z15 = false;
                }
                aVarB = p248r8.a.b(p178m8.b.o(aVarB.d(), clsC, clsC.getGenericSuperclass()));
                clsC = aVarB.c();
                cls2 = cls;
                z13 = z16;
            }
        }
        return linkedHashMap;
    }

    private List f(Field field) {
        p164l8.c cVar = (p164l8.c) field.getAnnotation(p164l8.c.class);
        if (cVar == null) {
            return Collections.singletonList(this.f39753r.a(field));
        }
        String strValue = cVar.value();
        String[] strArrAlternate = cVar.alternate();
        if (strArrAlternate.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
        arrayList.add(strValue);
        Collections.addAll(arrayList, strArrAlternate);
        return arrayList;
    }

    private boolean g(Field field, boolean z10) {
        return (this.f39754s.e(field.getType(), z10) || this.f39754s.h(field, z10)) ? false : true;
    }

    @Override // p150k8.r
    public q c(p150k8.d dVar, p248r8.a aVar) {
        Class clsC = aVar.c();
        if (!Object.class.isAssignableFrom(clsC)) {
            return null;
        }
        n nVarB = p178m8.l.b(this.f39756u, clsC);
        if (nVarB != n.BLOCK_ALL) {
            boolean z10 = nVarB == n.BLOCK_INACCESSIBLE;
            return p220p8.a.k(clsC) ? new e(clsC, e(dVar, aVar, clsC, z10, true), z10) : new d(this.f39752q.b(aVar), e(dVar, aVar, clsC, z10, false));
        }
        throw new g("ReflectionAccessFilter does not permit using reflection for " + clsC + ". Register a TypeAdapter for this type or adjust the access filter.");
    }

    private static final class d extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i f39772b;

        d(i iVar, Map map) {
            super(map);
            this.f39772b = iVar;
        }

        @Override // n8.j.b
        Object e() {
            return this.f39772b.a();
        }

        @Override // n8.j.b
        void g(Object obj, p262s8.a aVar, c cVar) {
            cVar.b(aVar, obj);
        }

        @Override // n8.j.b
        Object f(Object obj) {
            return obj;
        }
    }
}
