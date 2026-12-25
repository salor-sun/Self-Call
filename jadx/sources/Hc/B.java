package Hc;

import Na.AbstractC1199u;
import Na.O;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f6784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f6786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C f6787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f6788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C0920d f6789f;

    public B(u uVar, String str, t tVar, C c10, Map map) {
        p026bb.n.g(uVar, "url");
        p026bb.n.g(str, "method");
        p026bb.n.g(tVar, "headers");
        p026bb.n.g(map, "tags");
        this.f6784a = uVar;
        this.f6785b = str;
        this.f6786c = tVar;
        this.f6787d = c10;
        this.f6788e = map;
    }

    public final String a() {
        return this.f6785b;
    }

    public final u b() {
        return this.f6784a;
    }

    public final C c() {
        return this.f6787d;
    }

    public final C0920d d() {
        C0920d c0920d = this.f6789f;
        if (c0920d != null) {
            return c0920d;
        }
        C0920d c0920dB = C0920d.f6893n.b(this.f6786c);
        this.f6789f = c0920dB;
        return c0920dB;
    }

    public final Map e() {
        return this.f6788e;
    }

    public final String f(String str) {
        p026bb.n.g(str, "name");
        return this.f6786c.b(str);
    }

    public final t g() {
        return this.f6786c;
    }

    public final List h(String str) {
        p026bb.n.g(str, "name");
        return this.f6786c.s(str);
    }

    public final boolean i() {
        return this.f6784a.i();
    }

    public final String j() {
        return this.f6785b;
    }

    public final a k() {
        return new a(this);
    }

    public final Object l() {
        return m(Object.class);
    }

    public final Object m(Class cls) {
        p026bb.n.g(cls, "type");
        return cls.cast(this.f6788e.get(cls));
    }

    public final u n() {
        return this.f6784a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Request{method=");
        sb2.append(this.f6785b);
        sb2.append(", url=");
        sb2.append(this.f6784a);
        if (this.f6786c.size() != 0) {
            sb2.append(", headers=[");
            int i10 = 0;
            for (Object obj : this.f6786c) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    AbstractC1199u.v();
                }
                Pair pair = (Pair) obj;
                String str = (String) pair.getFirst();
                String str2 = (String) pair.getSecond();
                if (i10 > 0) {
                    sb2.append(", ");
                }
                sb2.append(str);
                sb2.append(':');
                sb2.append(str2);
                i10 = i11;
            }
            sb2.append(']');
        }
        if (!this.f6788e.isEmpty()) {
            sb2.append(", tags=");
            sb2.append(this.f6788e);
        }
        sb2.append('}');
        String string = sb2.toString();
        p026bb.n.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private u f6790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f6791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private t.a f6792c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private C f6793d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map f6794e;

        public a() {
            this.f6794e = new LinkedHashMap();
            this.f6791b = "GET";
            this.f6792c = new t.a();
        }

        public a a(String str, String str2) {
            p026bb.n.g(str, "name");
            p026bb.n.g(str2, "value");
            this.f6792c.a(str, str2);
            return this;
        }

        public B b() {
            u uVar = this.f6790a;
            if (uVar != null) {
                return new B(uVar, this.f6791b, this.f6792c.e(), this.f6793d, Ic.e.W(this.f6794e));
            }
            throw new IllegalStateException("url == null");
        }

        public a c(C0920d c0920d) {
            p026bb.n.g(c0920d, "cacheControl");
            String string = c0920d.toString();
            return string.length() == 0 ? i("Cache-Control") : e("Cache-Control", string);
        }

        public a d() {
            return g("GET", null);
        }

        public a e(String str, String str2) {
            p026bb.n.g(str, "name");
            p026bb.n.g(str2, "value");
            this.f6792c.i(str, str2);
            return this;
        }

        public a f(t tVar) {
            p026bb.n.g(tVar, "headers");
            this.f6792c = tVar.p();
            return this;
        }

        public a g(String str, C c10) {
            p026bb.n.g(str, "method");
            if (str.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (c10 == null) {
                if (Nc.f.e(str)) {
                    throw new IllegalArgumentException(("method " + str + " must have a request body.").toString());
                }
            } else if (!Nc.f.b(str)) {
                throw new IllegalArgumentException(("method " + str + " must not have a request body.").toString());
            }
            this.f6791b = str;
            this.f6793d = c10;
            return this;
        }

        public a h(C c10) {
            p026bb.n.g(c10, "body");
            return g("POST", c10);
        }

        public a i(String str) {
            p026bb.n.g(str, "name");
            this.f6792c.h(str);
            return this;
        }

        public a j(Class cls, Object obj) {
            p026bb.n.g(cls, "type");
            if (obj == null) {
                this.f6794e.remove(cls);
                return this;
            }
            if (this.f6794e.isEmpty()) {
                this.f6794e = new LinkedHashMap();
            }
            Map map = this.f6794e;
            Object objCast = cls.cast(obj);
            p026bb.n.d(objCast);
            map.put(cls, objCast);
            return this;
        }

        public a k(Object obj) {
            return j(Object.class, obj);
        }

        public a l(u uVar) {
            p026bb.n.g(uVar, "url");
            this.f6790a = uVar;
            return this;
        }

        public a m(String str) {
            p026bb.n.g(str, "url");
            if (p308vc.q.L(str, "ws:", true)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("http:");
                String strSubstring = str.substring(3);
                p026bb.n.f(strSubstring, "this as java.lang.String).substring(startIndex)");
                sb2.append(strSubstring);
                str = sb2.toString();
            } else if (p308vc.q.L(str, "wss:", true)) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("https:");
                String strSubstring2 = str.substring(4);
                p026bb.n.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                sb3.append(strSubstring2);
                str = sb3.toString();
            }
            return l(u.f7116k.d(str));
        }

        public a n(URL url) {
            p026bb.n.g(url, "url");
            u.b bVar = u.f7116k;
            String string = url.toString();
            p026bb.n.f(string, "url.toString()");
            return l(bVar.d(string));
        }

        public a(B b10) {
            Map mapW;
            p026bb.n.g(b10, "request");
            this.f6794e = new LinkedHashMap();
            this.f6790a = b10.n();
            this.f6791b = b10.j();
            this.f6793d = b10.c();
            if (b10.e().isEmpty()) {
                mapW = new LinkedHashMap();
            } else {
                mapW = O.w(b10.e());
            }
            this.f6794e = mapW;
            this.f6792c = b10.g().p();
        }
    }
}
