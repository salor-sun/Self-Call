package Sc;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f16437j = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Class f16438h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Class f16439i;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ m b(a aVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = "com.android.org.conscrypt";
            }
            return aVar.a(str);
        }

        public final m a(String str) {
            p026bb.n.g(str, "packageName");
            try {
                Class<?> cls = Class.forName(str + ".OpenSSLSocketImpl");
                p026bb.n.e(cls, "null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocket>");
                Class<?> cls2 = Class.forName(str + ".OpenSSLSocketFactoryImpl");
                p026bb.n.e(cls2, "null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocketFactory>");
                Class<?> cls3 = Class.forName(str + ".SSLParametersImpl");
                p026bb.n.f(cls3, "paramsClass");
                return new n(cls, cls2, cls3);
            } catch (Exception e10) {
                Rc.j.f15613a.g().k("unable to load android socket classes", 5, e10);
                return null;
            }
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Class cls, Class cls2, Class cls3) {
        super(cls);
        p026bb.n.g(cls, "sslSocketClass");
        p026bb.n.g(cls2, "sslSocketFactoryClass");
        p026bb.n.g(cls3, "paramClass");
        this.f16438h = cls2;
        this.f16439i = cls3;
    }
}
