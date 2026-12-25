package p178m8;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f39395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f39396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f39397c;

    class a implements p178m8.i {
        a() {
        }

        @Override // p178m8.i
        public Object a() {
            return new TreeSet();
        }
    }

    class b implements p178m8.i {
        b() {
        }

        @Override // p178m8.i
        public Object a() {
            return new LinkedHashSet();
        }
    }

    /* JADX INFO: renamed from: m8.c$c, reason: collision with other inner class name */
    class C0519c implements p178m8.i {
        C0519c() {
        }

        @Override // p178m8.i
        public Object a() {
            return new ArrayDeque();
        }
    }

    class d implements p178m8.i {
        d() {
        }

        @Override // p178m8.i
        public Object a() {
            return new ArrayList();
        }
    }

    class e implements p178m8.i {
        e() {
        }

        @Override // p178m8.i
        public Object a() {
            return new ConcurrentSkipListMap();
        }
    }

    class f implements p178m8.i {
        f() {
        }

        @Override // p178m8.i
        public Object a() {
            return new ConcurrentHashMap();
        }
    }

    class g implements p178m8.i {
        g() {
        }

        @Override // p178m8.i
        public Object a() {
            return new TreeMap();
        }
    }

    class h implements p178m8.i {
        h() {
        }

        @Override // p178m8.i
        public Object a() {
            return new LinkedHashMap();
        }
    }

    class i implements p178m8.i {
        i() {
        }

        @Override // p178m8.i
        public Object a() {
            return new p178m8.h();
        }
    }

    class j implements p178m8.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f39398a;

        j(Class cls) {
            this.f39398a = cls;
        }

        @Override // p178m8.i
        public Object a() {
            try {
                return p178m8.n.f39459a.d(this.f39398a);
            } catch (Exception e10) {
                throw new RuntimeException("Unable to create instance of " + this.f39398a + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e10);
            }
        }
    }

    class k implements p178m8.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f39400a;

        k(String str) {
            this.f39400a = str;
        }

        @Override // p178m8.i
        public Object a() {
            throw new p150k8.g(this.f39400a);
        }
    }

    class l implements p178m8.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f39402a;

        l(String str) {
            this.f39402a = str;
        }

        @Override // p178m8.i
        public Object a() {
            throw new p150k8.g(this.f39402a);
        }
    }

    class m implements p178m8.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f39404a;

        m(String str) {
            this.f39404a = str;
        }

        @Override // p178m8.i
        public Object a() {
            throw new p150k8.g(this.f39404a);
        }
    }

    class n implements p178m8.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f39406a;

        n(Type type) {
            this.f39406a = type;
        }

        @Override // p178m8.i
        public Object a() {
            Type type = this.f39406a;
            if (!(type instanceof ParameterizedType)) {
                throw new p150k8.g("Invalid EnumSet type: " + this.f39406a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return EnumSet.noneOf((Class) type2);
            }
            throw new p150k8.g("Invalid EnumSet type: " + this.f39406a.toString());
        }
    }

    class o implements p178m8.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f39407a;

        o(Type type) {
            this.f39407a = type;
        }

        @Override // p178m8.i
        public Object a() {
            Type type = this.f39407a;
            if (!(type instanceof ParameterizedType)) {
                throw new p150k8.g("Invalid EnumMap type: " + this.f39407a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return new EnumMap((Class) type2);
            }
            throw new p150k8.g("Invalid EnumMap type: " + this.f39407a.toString());
        }
    }

    class p implements p178m8.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f39408a;

        p(String str) {
            this.f39408a = str;
        }

        @Override // p178m8.i
        public Object a() {
            throw new p150k8.g(this.f39408a);
        }
    }

    class q implements p178m8.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f39409a;

        q(String str) {
            this.f39409a = str;
        }

        @Override // p178m8.i
        public Object a() {
            throw new p150k8.g(this.f39409a);
        }
    }

    class r implements p178m8.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Constructor f39410a;

        r(Constructor constructor) {
            this.f39410a = constructor;
        }

        @Override // p178m8.i
        public Object a() {
            try {
                return this.f39410a.newInstance(null);
            } catch (IllegalAccessException e10) {
                throw p220p8.a.e(e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Failed to invoke constructor '" + p220p8.a.c(this.f39410a) + "' with no args", e11);
            } catch (InvocationTargetException e12) {
                throw new RuntimeException("Failed to invoke constructor '" + p220p8.a.c(this.f39410a) + "' with no args", e12.getCause());
            }
        }
    }

    public c(Map map, boolean z10, List list) {
        this.f39395a = map;
        this.f39396b = z10;
        this.f39397c = list;
    }

    static String a(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + cls.getName();
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName();
    }

    private static p178m8.i c(Class cls, p150k8.n nVar) {
        String strM;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            p150k8.n nVar2 = p150k8.n.ALLOW;
            if (nVar == nVar2 || (p178m8.l.a(declaredConstructor, null) && (nVar != p150k8.n.BLOCK_ALL || Modifier.isPublic(declaredConstructor.getModifiers())))) {
                return (nVar != nVar2 || (strM = p220p8.a.m(declaredConstructor)) == null) ? new r(declaredConstructor) : new q(strM);
            }
            return new p("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private static p178m8.i d(Type type, Class cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new a();
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new b();
            }
            return Queue.class.isAssignableFrom(cls) ? new C0519c() : new d();
        }
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
            return new e();
        }
        if (ConcurrentMap.class.isAssignableFrom(cls)) {
            return new f();
        }
        if (SortedMap.class.isAssignableFrom(cls)) {
            return new g();
        }
        return (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(p248r8.a.b(((ParameterizedType) type).getActualTypeArguments()[0]).c())) ? new i() : new h();
    }

    private static p178m8.i e(Type type, Class cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new n(type);
        }
        if (cls == EnumMap.class) {
            return new o(type);
        }
        return null;
    }

    private p178m8.i f(Class cls) {
        if (this.f39396b) {
            return new j(cls);
        }
        return new k("Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
    }

    public p178m8.i b(p248r8.a aVar) {
        Type typeD = aVar.d();
        Class clsC = aVar.c();
        android.support.v4.media.session.b.a(this.f39395a.get(typeD));
        android.support.v4.media.session.b.a(this.f39395a.get(clsC));
        p178m8.i iVarE = e(typeD, clsC);
        if (iVarE != null) {
            return iVarE;
        }
        p150k8.n nVarB = p178m8.l.b(this.f39397c, clsC);
        p178m8.i iVarC = c(clsC, nVarB);
        if (iVarC != null) {
            return iVarC;
        }
        p178m8.i iVarD = d(typeD, clsC);
        if (iVarD != null) {
            return iVarD;
        }
        String strA = a(clsC);
        if (strA != null) {
            return new l(strA);
        }
        if (nVarB == p150k8.n.ALLOW) {
            return f(clsC);
        }
        return new m("Unable to create instance of " + clsC + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
    }

    public String toString() {
        return this.f39395a.toString();
    }
}
