package D3;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b f3441e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f3442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f3443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile byte[] f3445d;

    public interface b {
        void a(byte[] bArr, Object obj, MessageDigest messageDigest);
    }

    private g(String str, Object obj, b bVar) {
        this.f3444c = Z3.k.b(str);
        this.f3442a = obj;
        this.f3443b = (b) Z3.k.d(bVar);
    }

    public static g a(String str, Object obj, b bVar) {
        return new g(str, obj, bVar);
    }

    private static b b() {
        return f3441e;
    }

    private byte[] d() {
        if (this.f3445d == null) {
            this.f3445d = this.f3444c.getBytes(f.f3440a);
        }
        return this.f3445d;
    }

    public static g e(String str) {
        return new g(str, null, b());
    }

    public static g f(String str, Object obj) {
        return new g(str, obj, b());
    }

    public Object c() {
        return this.f3442a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f3444c.equals(((g) obj).f3444c);
        }
        return false;
    }

    public void g(Object obj, MessageDigest messageDigest) {
        this.f3443b.a(d(), obj, messageDigest);
    }

    public int hashCode() {
        return this.f3444c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f3444c + "'}";
    }

    class a implements b {
        a() {
        }

        @Override // D3.g.b
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }
}
