package p167lb;

import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a1 {

    public static class a extends b implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final p012ab.a f39025r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private volatile SoftReference f39026s;

        public a(Object obj, p012ab.a aVar) {
            if (aVar == null) {
                e(0);
            }
            this.f39026s = null;
            this.f39025r = aVar;
            if (obj != null) {
                this.f39026s = new SoftReference(a(obj));
            }
        }

        private static /* synthetic */ void e(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"));
        }

        @Override // lb.a1.b, p012ab.a
        public Object invoke() {
            Object obj;
            SoftReference softReference = this.f39026s;
            if (softReference != null && (obj = softReference.get()) != null) {
                return d(obj);
            }
            Object objInvoke = this.f39025r.invoke();
            this.f39026s = new SoftReference(a(objInvoke));
            return objInvoke;
        }
    }

    public static abstract class b {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final Object f39027q = new a();

        static class a {
            a() {
            }
        }

        protected Object a(Object obj) {
            return obj == null ? f39027q : obj;
        }

        public final Object b(Object obj, Object obj2) {
            return invoke();
        }

        protected Object d(Object obj) {
            if (obj == f39027q) {
                return null;
            }
            return obj;
        }

        public abstract Object invoke();
    }

    private static /* synthetic */ void a(int i10) {
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties", "lazySoft"));
    }

    public static a b(p012ab.a aVar) {
        if (aVar == null) {
            a(1);
        }
        return c(null, aVar);
    }

    public static a c(Object obj, p012ab.a aVar) {
        if (aVar == null) {
            a(0);
        }
        return new a(obj, aVar);
    }
}
