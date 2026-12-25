package Rc;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f15599i = new b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Method f15600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Method f15601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Method f15602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class f15603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Class f15604h;

    private static final class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f15605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f15606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f15607c;

        public a(List list) {
            n.g(list, "protocols");
            this.f15605a = list;
        }

        public final String a() {
            return this.f15607c;
        }

        public final boolean b() {
            return this.f15606b;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            n.g(obj, "proxy");
            n.g(method, "method");
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (n.c(name, "supports") && n.c(Boolean.TYPE, returnType)) {
                return Boolean.TRUE;
            }
            if (n.c(name, "unsupported") && n.c(Void.TYPE, returnType)) {
                this.f15606b = true;
                return null;
            }
            if (n.c(name, "protocols") && objArr.length == 0) {
                return this.f15605a;
            }
            if ((n.c(name, "selectProtocol") || n.c(name, "select")) && n.c(String.class, returnType) && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof List) {
                    n.e(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    List list = (List) obj2;
                    int size = list.size();
                    if (size >= 0) {
                        int i10 = 0;
                        while (true) {
                            Object obj3 = list.get(i10);
                            n.e(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            if (this.f15605a.contains(str)) {
                                this.f15607c = str;
                                return str;
                            }
                            if (i10 != size) {
                                i10++;
                            }
                        }
                    }
                    String str2 = (String) this.f15605a.get(0);
                    this.f15607c = str2;
                    return str2;
                }
            }
            if ((!n.c(name, "protocolSelected") && !n.c(name, "selected")) || objArr.length != 1) {
                return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
            }
            Object obj4 = objArr[0];
            n.e(obj4, "null cannot be cast to non-null type kotlin.String");
            this.f15607c = (String) obj4;
            return null;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j a() {
            String property = System.getProperty("java.specification.version", "unknown");
            try {
                n.f(property, "jvmVersion");
                if (Integer.parseInt(property) >= 9) {
                    return null;
                }
            } catch (NumberFormatException unused) {
            }
            try {
                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                Method method = cls.getMethod("put", SSLSocket.class, cls2);
                Method method2 = cls.getMethod("get", SSLSocket.class);
                Method method3 = cls.getMethod("remove", SSLSocket.class);
                n.f(method, "putMethod");
                n.f(method2, "getMethod");
                n.f(method3, "removeMethod");
                n.f(cls3, "clientProviderClass");
                n.f(cls4, "serverProviderClass");
                return new e(method, method2, method3, cls3, cls4);
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                return null;
            }
        }

        private b() {
        }
    }

    public e(Method method, Method method2, Method method3, Class cls, Class cls2) {
        n.g(method, "putMethod");
        n.g(method2, "getMethod");
        n.g(method3, "removeMethod");
        n.g(cls, "clientProviderClass");
        n.g(cls2, "serverProviderClass");
        this.f15600d = method;
        this.f15601e = method2;
        this.f15602f = method3;
        this.f15603g = cls;
        this.f15604h = cls2;
    }

    @Override // Rc.j
    public void b(SSLSocket sSLSocket) {
        n.g(sSLSocket, "sslSocket");
        try {
            this.f15602f.invoke(null, sSLSocket);
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to remove ALPN", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to remove ALPN", e11);
        }
    }

    @Override // Rc.j
    public void e(SSLSocket sSLSocket, String str, List list) {
        n.g(sSLSocket, "sslSocket");
        n.g(list, "protocols");
        try {
            this.f15600d.invoke(null, sSLSocket, Proxy.newProxyInstance(j.class.getClassLoader(), new Class[]{this.f15603g, this.f15604h}, new a(j.f15613a.b(list))));
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to set ALPN", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to set ALPN", e11);
        }
    }

    @Override // Rc.j
    public String h(SSLSocket sSLSocket) {
        n.g(sSLSocket, "sslSocket");
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f15601e.invoke(null, sSLSocket));
            n.e(invocationHandler, "null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            a aVar = (a) invocationHandler;
            if (!aVar.b() && aVar.a() == null) {
                j.l(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                return null;
            }
            if (aVar.b()) {
                return null;
            }
            return aVar.a();
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to get ALPN selected protocol", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to get ALPN selected protocol", e11);
        }
    }
}
