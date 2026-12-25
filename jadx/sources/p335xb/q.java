package p335xb;

import Hb.D;
import Hb.InterfaceC0913a;
import Hb.g;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Qb.f;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p026bb.AbstractC1954l;
import p026bb.H;
import p026bb.n;
import p251rb.w0;
import p251rb.x0;
import p294uc.i;
import p294uc.l;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends u implements j, A, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f45252a;

    /* synthetic */ class a extends AbstractC1954l implements Function1 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f45253z = new a();

        a() {
            super(1, Member.class, "isSynthetic", "isSynthetic()Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final Boolean c(Member member) {
            n.g(member, "p0");
            return Boolean.valueOf(member.isSynthetic());
        }
    }

    /* synthetic */ class b extends AbstractC1954l implements Function1 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final b f45254z = new b();

        b() {
            super(1, t.class, "<init>", "<init>(Ljava/lang/reflect/Constructor;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final t c(Constructor constructor) {
            n.g(constructor, "p0");
            return new t(constructor);
        }
    }

    /* synthetic */ class c extends AbstractC1954l implements Function1 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final c f45255z = new c();

        c() {
            super(1, Member.class, "isSynthetic", "isSynthetic()Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final Boolean c(Member member) {
            n.g(member, "p0");
            return Boolean.valueOf(member.isSynthetic());
        }
    }

    /* synthetic */ class d extends AbstractC1954l implements Function1 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final d f45256z = new d();

        d() {
            super(1, w.class, "<init>", "<init>(Ljava/lang/reflect/Field;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final w c(Field field) {
            n.g(field, "p0");
            return new w(field);
        }
    }

    /* synthetic */ class e extends AbstractC1954l implements Function1 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final e f45257z = new e();

        e() {
            super(1, z.class, "<init>", "<init>(Ljava/lang/reflect/Method;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final z c(Method method) {
            n.g(method, "p0");
            return new z(method);
        }
    }

    public q(Class cls) {
        n.g(cls, "klass");
        this.f45252a = cls;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean U(Class cls) {
        String simpleName = cls.getSimpleName();
        n.f(simpleName, "getSimpleName(...)");
        return simpleName.length() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f V(Class cls) {
        String simpleName = cls.getSimpleName();
        if (!f.n(simpleName)) {
            simpleName = null;
        }
        if (simpleName != null) {
            return f.l(simpleName);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean W(q qVar, Method method) {
        if (method.isSynthetic()) {
            return false;
        }
        if (!qVar.x()) {
            return true;
        }
        n.d(method);
        return !qVar.g0(method);
    }

    private final boolean g0(Method method) {
        String name = method.getName();
        if (n.c(name, "values")) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            n.f(parameterTypes, "getParameterTypes(...)");
            return parameterTypes.length == 0;
        }
        if (n.c(name, "valueOf")) {
            return Arrays.equals(method.getParameterTypes(), new Class[]{String.class});
        }
        return false;
    }

    @Override // Hb.g
    public boolean A() throws IllegalAccessException, InvocationTargetException {
        Boolean boolF = C3122b.f45224a.f(this.f45252a);
        if (boolF != null) {
            return boolF.booleanValue();
        }
        return false;
    }

    @Override // Hb.s
    public boolean C() {
        return Modifier.isAbstract(getModifiers());
    }

    @Override // Hb.g
    public i F() throws IllegalAccessException, InvocationTargetException {
        Class[] clsArrC = C3122b.f45224a.c(this.f45252a);
        if (clsArrC != null) {
            ArrayList arrayList = new ArrayList(clsArrC.length);
            for (Class cls : clsArrC) {
                arrayList.add(new s(cls));
            }
            i iVarZ = AbstractC1199u.Z(arrayList);
            if (iVarZ != null) {
                return iVarZ;
            }
        }
        return l.i();
    }

    @Override // Hb.InterfaceC0916d
    public boolean G() {
        return false;
    }

    @Override // Hb.s
    public boolean H() {
        return Modifier.isFinal(getModifiers());
    }

    @Override // Hb.g
    public boolean N() {
        return this.f45252a.isInterface();
    }

    @Override // Hb.g
    public D O() {
        return null;
    }

    @Override // Hb.s
    public boolean T() {
        return Modifier.isStatic(getModifiers());
    }

    @Override // Hb.g
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public List i() {
        Constructor<?>[] declaredConstructors = this.f45252a.getDeclaredConstructors();
        n.f(declaredConstructors, "getDeclaredConstructors(...)");
        return l.R(l.J(l.z(AbstractC1193n.J(declaredConstructors), a.f45253z), b.f45254z));
    }

    @Override // p335xb.j
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public Class u() {
        return this.f45252a;
    }

    @Override // Hb.g
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public List z() {
        Field[] declaredFields = this.f45252a.getDeclaredFields();
        n.f(declaredFields, "getDeclaredFields(...)");
        return l.R(l.J(l.z(AbstractC1193n.J(declaredFields), c.f45255z), d.f45256z));
    }

    @Override // Hb.g
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public List D() {
        Class<?>[] declaredClasses = this.f45252a.getDeclaredClasses();
        n.f(declaredClasses, "getDeclaredClasses(...)");
        return l.R(l.K(l.z(AbstractC1193n.J(declaredClasses), n.f45249q), o.f45250q));
    }

    @Override // Hb.g
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public List E() {
        Method[] declaredMethods = this.f45252a.getDeclaredMethods();
        n.f(declaredMethods, "getDeclaredMethods(...)");
        return l.R(l.J(l.y(AbstractC1193n.J(declaredMethods), new p(this)), e.f45257z));
    }

    public boolean equals(Object obj) {
        return (obj instanceof q) && n.c(this.f45252a, ((q) obj).f45252a);
    }

    @Override // Hb.g
    public Qb.c f() {
        return AbstractC3126f.e(this.f45252a).a();
    }

    @Override // Hb.g
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public q p() {
        Class<?> declaringClass = this.f45252a.getDeclaringClass();
        if (declaringClass != null) {
            return new q(declaringClass);
        }
        return null;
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
            return Modifier.isStatic(modifiers) ? p307vb.c.f44776c : p307vb.b.f44775c;
        }
        return p307vb.a.f44774c;
    }

    @Override // Hb.InterfaceC0916d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // p335xb.A
    public int getModifiers() {
        return this.f45252a.getModifiers();
    }

    @Override // Hb.t
    public f getName() {
        if (!this.f45252a.isAnonymousClass()) {
            f fVarL = f.l(this.f45252a.getSimpleName());
            n.d(fVarL);
            return fVarL;
        }
        String name = this.f45252a.getName();
        n.f(name, "getName(...)");
        f fVarL2 = f.l(p308vc.q.W0(name, ".", null, 2, null));
        n.d(fVarL2);
        return fVarL2;
    }

    @Override // Hb.z
    public List getTypeParameters() {
        TypeVariable[] typeParameters = this.f45252a.getTypeParameters();
        n.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new F(typeVariable));
        }
        return arrayList;
    }

    @Override // Hb.InterfaceC0916d
    public /* bridge */ /* synthetic */ InterfaceC0913a h(Qb.c cVar) {
        return h(cVar);
    }

    public int hashCode() {
        return this.f45252a.hashCode();
    }

    @Override // Hb.g
    public Collection m() {
        if (n.c(this.f45252a, Object.class)) {
            return AbstractC1199u.l();
        }
        H h10 = new H(2);
        Type genericSuperclass = this.f45252a.getGenericSuperclass();
        h10.a(genericSuperclass != null ? genericSuperclass : Object.class);
        h10.b(this.f45252a.getGenericInterfaces());
        List listO = AbstractC1199u.o(h10.d(new Type[h10.c()]));
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listO, 10));
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            arrayList.add(new s((Type) it.next()));
        }
        return arrayList;
    }

    @Override // Hb.g
    public Collection q() {
        Object[] objArrD = C3122b.f45224a.d(this.f45252a);
        if (objArrD == null) {
            objArrD = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArrD.length);
        for (Object obj : objArrD) {
            arrayList.add(new D(obj));
        }
        return arrayList;
    }

    @Override // Hb.g
    public boolean r() {
        return this.f45252a.isAnnotation();
    }

    @Override // Hb.g
    public boolean s() throws IllegalAccessException, InvocationTargetException {
        Boolean boolE = C3122b.f45224a.e(this.f45252a);
        if (boolE != null) {
            return boolE.booleanValue();
        }
        return false;
    }

    @Override // Hb.g
    public boolean t() {
        return false;
    }

    public String toString() {
        return q.class.getName() + ": " + this.f45252a;
    }

    @Override // Hb.g
    public boolean x() {
        return this.f45252a.isEnum();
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
