package Sc;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p308vc.C3086d;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public class h implements m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f16419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final l.a f16420g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f16421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f16422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Method f16423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Method f16424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Method f16425e;

    public static final class a {

        /* JADX INFO: renamed from: Sc.h$a$a, reason: collision with other inner class name */
        public static final class C0240a implements l.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f16426a;

            C0240a(String str) {
                this.f16426a = str;
            }

            @Override // Sc.l.a
            public boolean a(SSLSocket sSLSocket) {
                p026bb.n.g(sSLSocket, "sslSocket");
                String name = sSLSocket.getClass().getName();
                p026bb.n.f(name, "sslSocket.javaClass.name");
                return q.N(name, this.f16426a + '.', false, 2, null);
            }

            @Override // Sc.l.a
            public m b(SSLSocket sSLSocket) {
                p026bb.n.g(sSLSocket, "sslSocket");
                return h.f16419f.b(sSLSocket.getClass());
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final h b(Class cls) {
            Class superclass = cls;
            while (superclass != null && !p026bb.n.c(superclass.getSimpleName(), "OpenSSLSocketImpl")) {
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
                }
            }
            p026bb.n.d(superclass);
            return new h(superclass);
        }

        public final l.a c(String str) {
            p026bb.n.g(str, "packageName");
            return new C0240a(str);
        }

        public final l.a d() {
            return h.f16420g;
        }

        private a() {
        }
    }

    static {
        a aVar = new a(null);
        f16419f = aVar;
        f16420g = aVar.c("com.google.android.gms.org.conscrypt");
    }

    public h(Class cls) throws NoSuchMethodException {
        p026bb.n.g(cls, "sslSocketClass");
        this.f16421a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        p026bb.n.f(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f16422b = declaredMethod;
        this.f16423c = cls.getMethod("setHostname", String.class);
        this.f16424d = cls.getMethod("getAlpnSelectedProtocol", null);
        this.f16425e = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // Sc.m
    public boolean a(SSLSocket sSLSocket) {
        p026bb.n.g(sSLSocket, "sslSocket");
        return this.f16421a.isInstance(sSLSocket);
    }

    @Override // Sc.m
    public boolean b() {
        return Rc.b.f15586f.b();
    }

    @Override // Sc.m
    public String c(SSLSocket sSLSocket) {
        p026bb.n.g(sSLSocket, "sslSocket");
        if (!a(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f16424d.invoke(sSLSocket, null);
            if (bArr != null) {
                return new String(bArr, C3086d.f44783b);
            }
            return null;
        } catch (IllegalAccessException e10) {
            throw new AssertionError(e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if ((cause instanceof NullPointerException) && p026bb.n.c(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new AssertionError(e11);
        }
    }

    @Override // Sc.m
    public void d(SSLSocket sSLSocket, String str, List list) {
        p026bb.n.g(sSLSocket, "sslSocket");
        p026bb.n.g(list, "protocols");
        if (a(sSLSocket)) {
            try {
                this.f16422b.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f16423c.invoke(sSLSocket, str);
                }
                this.f16425e.invoke(sSLSocket, Rc.j.f15613a.c(list));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            } catch (InvocationTargetException e11) {
                throw new AssertionError(e11);
            }
        }
    }
}
