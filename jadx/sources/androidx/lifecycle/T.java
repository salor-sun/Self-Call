package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public class T {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f24214b = new b(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final B1.a.c f24215c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B1.d f24216a;

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ T b(b bVar, V v10, c cVar, B1.a aVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                cVar = C1.e.f2399a.b(v10);
            }
            if ((i10 & 4) != 0) {
                aVar = C1.e.f2399a.a(v10);
            }
            return bVar.a(v10, cVar, aVar);
        }

        public final T a(V v10, c cVar, B1.a aVar) {
            p026bb.n.g(v10, "owner");
            p026bb.n.g(cVar, "factory");
            p026bb.n.g(aVar, "extras");
            return new T(v10.g(), cVar, aVar);
        }

        private b() {
        }
    }

    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24221a = a.f24222a;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ a f24222a = new a();

            private a() {
            }
        }

        default S a(p125ib.d dVar, B1.a aVar) {
            p026bb.n.g(dVar, "modelClass");
            p026bb.n.g(aVar, "extras");
            return b(Za.a.b(dVar), aVar);
        }

        default S b(Class cls, B1.a aVar) {
            p026bb.n.g(cls, "modelClass");
            p026bb.n.g(aVar, "extras");
            return c(cls);
        }

        default S c(Class cls) {
            p026bb.n.g(cls, "modelClass");
            return C1.e.f2399a.d();
        }
    }

    public static class d implements c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static d f24224c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f24223b = new a(null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final B1.a.c f24225d = T.f24215c;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final d a() {
                if (d.f24224c == null) {
                    d.f24224c = new d();
                }
                d dVar = d.f24224c;
                p026bb.n.d(dVar);
                return dVar;
            }

            private a() {
            }
        }

        @Override // androidx.lifecycle.T.c
        public S a(p125ib.d dVar, B1.a aVar) {
            p026bb.n.g(dVar, "modelClass");
            p026bb.n.g(aVar, "extras");
            return b(Za.a.b(dVar), aVar);
        }

        @Override // androidx.lifecycle.T.c
        public S b(Class cls, B1.a aVar) {
            p026bb.n.g(cls, "modelClass");
            p026bb.n.g(aVar, "extras");
            return c(cls);
        }

        @Override // androidx.lifecycle.T.c
        public S c(Class cls) {
            p026bb.n.g(cls, "modelClass");
            return C1.b.f2394a.a(cls);
        }
    }

    public static class e {
        public abstract void d(S s10);
    }

    public static final class f implements B1.a.c {
    }

    static {
        B1.a.C0017a c0017a = B1.a.f1018b;
        f24215c = new f();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public T(U u10, c cVar) {
        this(u10, cVar, null, 4, null);
        p026bb.n.g(u10, "store");
        p026bb.n.g(cVar, "factory");
    }

    public final S a(p125ib.d dVar) {
        p026bb.n.g(dVar, "modelClass");
        return B1.d.e(this.f24216a, dVar, null, 2, null);
    }

    public S b(Class cls) {
        p026bb.n.g(cls, "modelClass");
        return a(Za.a.e(cls));
    }

    public final S c(String str, p125ib.d dVar) {
        p026bb.n.g(str, "key");
        p026bb.n.g(dVar, "modelClass");
        return this.f24216a.d(dVar, str);
    }

    public static class a extends d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final C0333a f24217f = new C0333a(null);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static a f24218g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final B1.a.c f24219h;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Application f24220e;

        /* JADX INFO: renamed from: androidx.lifecycle.T$a$a, reason: collision with other inner class name */
        public static final class C0333a {
            public /* synthetic */ C0333a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(Application application) {
                p026bb.n.g(application, "application");
                if (a.f24218g == null) {
                    a.f24218g = new a(application);
                }
                a aVar = a.f24218g;
                p026bb.n.d(aVar);
                return aVar;
            }

            private C0333a() {
            }
        }

        public static final class b implements B1.a.c {
        }

        static {
            B1.a.C0017a c0017a = B1.a.f1018b;
            f24219h = new b();
        }

        private a(Application application, int i10) {
            this.f24220e = application;
        }

        private final S h(Class cls, Application application) {
            if (!AbstractC1793a.class.isAssignableFrom(cls)) {
                return super.c(cls);
            }
            try {
                S s10 = (S) cls.getConstructor(Application.class).newInstance(application);
                p026bb.n.d(s10);
                return s10;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Cannot create an instance of " + cls, e13);
            }
        }

        @Override // androidx.lifecycle.T.d, androidx.lifecycle.T.c
        public S b(Class cls, B1.a aVar) {
            p026bb.n.g(cls, "modelClass");
            p026bb.n.g(aVar, "extras");
            if (this.f24220e != null) {
                return c(cls);
            }
            Application application = (Application) aVar.a(f24219h);
            if (application != null) {
                return h(cls, application);
            }
            if (AbstractC1793a.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return super.c(cls);
        }

        @Override // androidx.lifecycle.T.d, androidx.lifecycle.T.c
        public S c(Class cls) {
            p026bb.n.g(cls, "modelClass");
            Application application = this.f24220e;
            if (application != null) {
                return h(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            p026bb.n.g(application, "application");
        }
    }

    private T(B1.d dVar) {
        this.f24216a = dVar;
    }

    public /* synthetic */ T(U u10, c cVar, B1.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(u10, cVar, (i10 & 4) != 0 ? B1.a.b.f1020c : aVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public T(U u10, c cVar, B1.a aVar) {
        this(new B1.d(u10, cVar, aVar));
        p026bb.n.g(u10, "store");
        p026bb.n.g(cVar, "factory");
        p026bb.n.g(aVar, "defaultCreationExtras");
    }
}
