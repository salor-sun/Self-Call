package p167lb;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p335xb.AbstractC3126f;

/* JADX INFO: renamed from: lb.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2633n {

    /* JADX INFO: renamed from: lb.n$a */
    public static final class a extends AbstractC2633n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f39088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f39089b;

        /* JADX INFO: renamed from: lb.n$a$a, reason: collision with other inner class name */
        public static final class C0510a implements Comparator {
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Pa.a.d(((Method) obj).getName(), ((Method) obj2).getName());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls) {
            super(null);
            n.g(cls, "jClass");
            this.f39088a = cls;
            Method[] declaredMethods = cls.getDeclaredMethods();
            n.f(declaredMethods, "getDeclaredMethods(...)");
            this.f39089b = AbstractC1193n.y0(declaredMethods, new C0510a());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence c(Method method) {
            Class<?> returnType = method.getReturnType();
            n.f(returnType, "getReturnType(...)");
            return AbstractC3126f.f(returnType);
        }

        @Override // p167lb.AbstractC2633n
        public String a() {
            return AbstractC1199u.t0(this.f39089b, "", "<init>(", ")V", 0, null, C2631m.f39085q, 24, null);
        }

        public final List d() {
            return this.f39089b;
        }
    }

    /* JADX INFO: renamed from: lb.n$b */
    public static final class b extends AbstractC2633n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Constructor f39090a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Constructor constructor) {
            super(null);
            n.g(constructor, "constructor");
            this.f39090a = constructor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence c(Class cls) {
            n.d(cls);
            return AbstractC3126f.f(cls);
        }

        @Override // p167lb.AbstractC2633n
        public String a() {
            Class<?>[] parameterTypes = this.f39090a.getParameterTypes();
            n.f(parameterTypes, "getParameterTypes(...)");
            return AbstractC1193n.n0(parameterTypes, "", "<init>(", ")V", 0, null, C2635o.f39097q, 24, null);
        }

        public final Constructor d() {
            return this.f39090a;
        }
    }

    /* JADX INFO: renamed from: lb.n$c */
    public static final class c extends AbstractC2633n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f39091a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Method method) {
            super(null);
            n.g(method, "method");
            this.f39091a = method;
        }

        @Override // p167lb.AbstractC2633n
        public String a() {
            return h1.d(this.f39091a);
        }

        public final Method b() {
            return this.f39091a;
        }
    }

    /* JADX INFO: renamed from: lb.n$d */
    public static final class d extends AbstractC2633n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Pb.d.b f39092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f39093b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Pb.d.b bVar) {
            super(null);
            n.g(bVar, "signature");
            this.f39092a = bVar;
            this.f39093b = bVar.a();
        }

        @Override // p167lb.AbstractC2633n
        public String a() {
            return this.f39093b;
        }

        public final String b() {
            return this.f39092a.d();
        }
    }

    /* JADX INFO: renamed from: lb.n$e */
    public static final class e extends AbstractC2633n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Pb.d.b f39094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f39095b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Pb.d.b bVar) {
            super(null);
            n.g(bVar, "signature");
            this.f39094a = bVar;
            this.f39095b = bVar.a();
        }

        @Override // p167lb.AbstractC2633n
        public String a() {
            return this.f39095b;
        }

        public final String b() {
            return this.f39094a.d();
        }

        public final String c() {
            return this.f39094a.e();
        }
    }

    public /* synthetic */ AbstractC2633n(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String a();

    private AbstractC2633n() {
    }
}
