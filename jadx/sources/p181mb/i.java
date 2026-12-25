package p181mb;

import Ma.D;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.H;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i implements p181mb.h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f39540e = new d(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Member f39541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f39542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f39543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f39544d;

    public static final class a extends i implements p181mb.g {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Object f39545f;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(Constructor constructor, Object obj) {
            n.g(constructor, "constructor");
            Class declaringClass = constructor.getDeclaringClass();
            n.f(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            n.f(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 2 ? new Type[0] : AbstractC1193n.s(genericParameterTypes, 1, genericParameterTypes.length - 1)), null);
            this.f39545f = obj;
        }

        @Override // p181mb.h
        public Object t(Object[] objArr) {
            n.g(objArr, "args");
            d(objArr);
            Constructor constructor = (Constructor) b();
            H h10 = new H(3);
            h10.a(this.f39545f);
            h10.b(objArr);
            h10.a(null);
            return constructor.newInstance(h10.d(new Object[h10.c()]));
        }
    }

    public static final class b extends i {
        /* JADX WARN: Illegal instructions before constructor call */
        public b(Constructor constructor) {
            n.g(constructor, "constructor");
            Class declaringClass = constructor.getDeclaringClass();
            n.f(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            n.f(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : AbstractC1193n.s(genericParameterTypes, 0, genericParameterTypes.length - 1)), null);
        }

        @Override // p181mb.h
        public Object t(Object[] objArr) {
            n.g(objArr, "args");
            d(objArr);
            Constructor constructor = (Constructor) b();
            H h10 = new H(2);
            h10.b(objArr);
            h10.a(null);
            return constructor.newInstance(h10.d(new Object[h10.c()]));
        }
    }

    public static final class c extends i implements p181mb.g {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Object f39546f;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(Constructor constructor, Object obj) {
            n.g(constructor, "constructor");
            Class declaringClass = constructor.getDeclaringClass();
            n.f(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            n.f(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, genericParameterTypes, null);
            this.f39546f = obj;
        }

        @Override // p181mb.h
        public Object t(Object[] objArr) {
            n.g(objArr, "args");
            d(objArr);
            Constructor constructor = (Constructor) b();
            H h10 = new H(2);
            h10.a(this.f39546f);
            h10.b(objArr);
            return constructor.newInstance(h10.d(new Object[h10.c()]));
        }
    }

    public static final class d {
        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private d() {
        }
    }

    public static final class e extends i {
        /* JADX WARN: Illegal instructions before constructor call */
        public e(Constructor constructor) {
            n.g(constructor, "constructor");
            Class declaringClass = constructor.getDeclaringClass();
            n.f(declaringClass, "getDeclaringClass(...)");
            Class declaringClass2 = constructor.getDeclaringClass();
            Class<?> declaringClass3 = declaringClass2.getDeclaringClass();
            Class<?> cls = (declaringClass3 == null || Modifier.isStatic(declaringClass2.getModifiers())) ? null : declaringClass3;
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            n.f(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, cls, genericParameterTypes, null);
        }

        @Override // p181mb.h
        public Object t(Object[] objArr) {
            n.g(objArr, "args");
            d(objArr);
            return ((Constructor) b()).newInstance(Arrays.copyOf(objArr, objArr.length));
        }
    }

    public static abstract class f extends i {

        public static final class a extends f implements p181mb.g {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final Object f39547f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Field field, Object obj) {
                super(field, false, null);
                n.g(field, "field");
                this.f39547f = obj;
            }

            @Override // mb.i.f, p181mb.h
            public Object t(Object[] objArr) {
                n.g(objArr, "args");
                d(objArr);
                return ((Field) b()).get(this.f39547f);
            }
        }

        public static final class b extends f implements p181mb.g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Field field) {
                super(field, false, null);
                n.g(field, "field");
            }
        }

        public static final class c extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Field field) {
                super(field, true, null);
                n.g(field, "field");
            }
        }

        public static final class d extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Field field) {
                super(field, true, null);
                n.g(field, "field");
            }

            @Override // p181mb.i
            public void d(Object[] objArr) {
                n.g(objArr, "args");
                super.d(objArr);
                f(AbstractC1193n.S(objArr));
            }
        }

        public static final class e extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Field field) {
                super(field, false, null);
                n.g(field, "field");
            }
        }

        public /* synthetic */ f(Field field, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(field, z10);
        }

        @Override // p181mb.h
        public Object t(Object[] objArr) {
            n.g(objArr, "args");
            d(objArr);
            return ((Field) b()).get(g() != null ? AbstractC1193n.R(objArr) : null);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private f(Field field, boolean z10) {
            Type genericType = field.getGenericType();
            n.f(genericType, "getGenericType(...)");
            super(field, genericType, z10 ? field.getDeclaringClass() : null, new Type[0], null);
        }
    }

    public static abstract class g extends i {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f39548f;

        public static final class a extends g implements p181mb.g {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private final Object f39549g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Field field, boolean z10, Object obj) {
                super(field, z10, false, null);
                n.g(field, "field");
                this.f39549g = obj;
            }

            @Override // mb.i.g, p181mb.h
            public Object t(Object[] objArr) throws IllegalAccessException {
                n.g(objArr, "args");
                d(objArr);
                ((Field) b()).set(this.f39549g, AbstractC1193n.R(objArr));
                return D.f10906a;
            }
        }

        public static final class b extends g implements p181mb.g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Field field, boolean z10) {
                super(field, z10, false, null);
                n.g(field, "field");
            }

            @Override // mb.i.g, p181mb.h
            public Object t(Object[] objArr) throws IllegalAccessException {
                n.g(objArr, "args");
                d(objArr);
                ((Field) b()).set(null, AbstractC1193n.o0(objArr));
                return D.f10906a;
            }
        }

        public static final class c extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Field field, boolean z10) {
                super(field, z10, true, null);
                n.g(field, "field");
            }
        }

        public static final class d extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Field field, boolean z10) {
                super(field, z10, true, null);
                n.g(field, "field");
            }

            @Override // mb.i.g, p181mb.i
            public void d(Object[] objArr) {
                n.g(objArr, "args");
                super.d(objArr);
                f(AbstractC1193n.S(objArr));
            }
        }

        public static final class e extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Field field, boolean z10) {
                super(field, z10, false, null);
                n.g(field, "field");
            }
        }

        public /* synthetic */ g(Field field, boolean z10, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
            this(field, z10, z11);
        }

        @Override // p181mb.i
        public void d(Object[] objArr) {
            n.g(objArr, "args");
            super.d(objArr);
            if (this.f39548f && AbstractC1193n.o0(objArr) == null) {
                throw new IllegalArgumentException("null is not allowed as a value for this property.");
            }
        }

        @Override // p181mb.h
        public Object t(Object[] objArr) throws IllegalAccessException {
            n.g(objArr, "args");
            d(objArr);
            ((Field) b()).set(g() != null ? AbstractC1193n.R(objArr) : null, AbstractC1193n.o0(objArr));
            return D.f10906a;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private g(Field field, boolean z10, boolean z11) {
            Class cls = Void.TYPE;
            n.f(cls, "TYPE");
            super(field, cls, z11 ? field.getDeclaringClass() : null, new Type[]{field.getGenericType()}, null);
            this.f39548f = z10;
        }
    }

    public static abstract class h extends i {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f39550f;

        public static final class a extends h implements p181mb.g {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private final Object f39551g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Method method, Object obj) {
                super(method, false, null, 4, null);
                n.g(method, "method");
                this.f39551g = obj;
            }

            @Override // p181mb.h
            public Object t(Object[] objArr) {
                n.g(objArr, "args");
                d(objArr);
                return h(this.f39551g, objArr);
            }
        }

        public static final class b extends h implements p181mb.g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Method method) {
                super(method, false, null, 4, null);
                n.g(method, "method");
            }

            @Override // p181mb.h
            public Object t(Object[] objArr) {
                n.g(objArr, "args");
                d(objArr);
                return h(null, objArr);
            }
        }

        public static final class c extends h implements p181mb.g {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private final boolean f39552g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private final Object f39553h;

            /* JADX WARN: Illegal instructions before constructor call */
            public c(Method method, boolean z10, Object obj) {
                n.g(method, "method");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                n.f(genericParameterTypes, "getGenericParameterTypes(...)");
                super(method, false, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : AbstractC1193n.s(genericParameterTypes, 1, genericParameterTypes.length)), null);
                this.f39552g = z10;
                this.f39553h = obj;
            }

            public final Object i() {
                return this.f39553h;
            }

            public final boolean j() {
                return this.f39552g;
            }

            @Override // p181mb.h
            public Object t(Object[] objArr) {
                n.g(objArr, "args");
                d(objArr);
                H h10 = new H(2);
                h10.a(this.f39553h);
                h10.b(objArr);
                return h(null, h10.d(new Object[h10.c()]));
            }
        }

        public static final class d extends h implements p181mb.g {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private final Object[] f39554g;

            /* JADX WARN: Illegal instructions before constructor call */
            public d(Method method, Object[] objArr) {
                n.g(method, "method");
                n.g(objArr, "boundReceiverComponents");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                n.f(genericParameterTypes, "getGenericParameterTypes(...)");
                super(method, false, (Type[]) AbstractC1193n.N(genericParameterTypes, objArr.length).toArray(new Type[0]), null);
                this.f39554g = objArr;
            }

            public final Object[] i() {
                return this.f39554g;
            }

            public final int j() {
                return this.f39554g.length;
            }

            @Override // p181mb.h
            public Object t(Object[] objArr) {
                n.g(objArr, "args");
                d(objArr);
                H h10 = new H(2);
                h10.b(this.f39554g);
                h10.b(objArr);
                return h(null, h10.d(new Object[h10.c()]));
            }
        }

        public static final class e extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Method method) {
                super(method, false, null, 6, null);
                n.g(method, "method");
            }

            @Override // p181mb.h
            public Object t(Object[] objArr) {
                n.g(objArr, "args");
                d(objArr);
                return h(objArr[0], objArr.length <= 1 ? new Object[0] : AbstractC1193n.s(objArr, 1, objArr.length));
            }
        }

        public static final class f extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(Method method) {
                super(method, true, null, 4, null);
                n.g(method, "method");
            }

            @Override // p181mb.h
            public Object t(Object[] objArr) {
                n.g(objArr, "args");
                d(objArr);
                f(AbstractC1193n.S(objArr));
                return h(null, objArr.length <= 1 ? new Object[0] : AbstractC1193n.s(objArr, 1, objArr.length));
            }
        }

        public static final class g extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(Method method) {
                super(method, false, null, 6, null);
                n.g(method, "method");
            }

            @Override // p181mb.h
            public Object t(Object[] objArr) {
                n.g(objArr, "args");
                d(objArr);
                return h(null, objArr);
            }
        }

        public /* synthetic */ h(Method method, boolean z10, Type[] typeArr, DefaultConstructorMarker defaultConstructorMarker) {
            this(method, z10, typeArr);
        }

        protected final Object h(Object obj, Object[] objArr) {
            n.g(objArr, "args");
            return this.f39550f ? D.f10906a : ((Method) b()).invoke(obj, Arrays.copyOf(objArr, objArr.length));
        }

        public /* synthetic */ h(Method method, boolean z10, Type[] typeArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(method, (i10 & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z10, (i10 & 4) != 0 ? method.getGenericParameterTypes() : typeArr, null);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private h(Method method, boolean z10, Type[] typeArr) {
            Type genericReturnType = method.getGenericReturnType();
            n.f(genericReturnType, "getGenericReturnType(...)");
            super(method, genericReturnType, z10 ? method.getDeclaringClass() : null, typeArr, null);
            this.f39550f = n.c(e(), Void.TYPE);
        }
    }

    public /* synthetic */ i(Member member, Type type, Class cls, Type[] typeArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(member, type, cls, typeArr);
    }

    @Override // p181mb.h
    public List a() {
        return this.f39544d;
    }

    @Override // p181mb.h
    public final Member b() {
        return this.f39541a;
    }

    @Override // p181mb.h
    public boolean c() {
        return mb.h.a.b(this);
    }

    public void d(Object[] objArr) {
        mb.h.a.a(this, objArr);
    }

    @Override // p181mb.h
    public final Type e() {
        return this.f39542b;
    }

    protected final void f(Object obj) {
        if (obj == null || !this.f39541a.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    public final Class g() {
        return this.f39543c;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0027  */
    private i(Member member, Type type, Class cls, Type[] typeArr) {
        List listI0;
        this.f39541a = member;
        this.f39542b = type;
        this.f39543c = cls;
        if (cls != null) {
            H h10 = new H(2);
            h10.a(cls);
            h10.b(typeArr);
            listI0 = AbstractC1199u.o(h10.d(new Type[h10.c()]));
            listI0 = listI0 == null ? AbstractC1193n.I0(typeArr) : listI0;
        }
        this.f39544d = listI0;
    }
}
