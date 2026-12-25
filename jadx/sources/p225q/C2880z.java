package p225q;

import Ma.D;
import Na.AbstractC1199u;
import java.util.Map;
import p026bb.n;
import p239r.b;
import p239r.c;
import p239r.d;

/* JADX INFO: renamed from: q.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2880z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f41820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f41821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f41822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f41823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f41824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f41825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f41826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f41827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f41828i;

    public C2880z(int i10) {
        this.f41820a = i10;
        if (!(i10 > 0)) {
            d.a("maxSize <= 0");
        }
        this.f41821b = new c(0, 0.75f);
        this.f41822c = new b();
    }

    private final int f(Object obj, Object obj2) {
        int iG = g(obj, obj2);
        if (!(iG >= 0)) {
            d.b("Negative size: " + obj + '=' + obj2);
        }
        return iG;
    }

    protected Object a(Object obj) {
        n.g(obj, "key");
        return null;
    }

    protected void b(boolean z10, Object obj, Object obj2, Object obj3) {
        n.g(obj, "key");
        n.g(obj2, "oldValue");
    }

    public final Object c(Object obj) {
        Object objD;
        n.g(obj, "key");
        synchronized (this.f41822c) {
            Object objA = this.f41821b.a(obj);
            if (objA != null) {
                this.f41827h++;
                return objA;
            }
            this.f41828i++;
            Object objA2 = a(obj);
            if (objA2 == null) {
                return null;
            }
            synchronized (this.f41822c) {
                try {
                    this.f41825f++;
                    objD = this.f41821b.d(obj, objA2);
                    if (objD != null) {
                        this.f41821b.d(obj, objD);
                    } else {
                        this.f41823d += f(obj, objA2);
                        D d10 = D.f10906a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (objD != null) {
                b(false, obj, objA2, objD);
                return objD;
            }
            h(this.f41820a);
            return objA2;
        }
    }

    public final Object d(Object obj, Object obj2) {
        Object objD;
        n.g(obj, "key");
        n.g(obj2, "value");
        synchronized (this.f41822c) {
            try {
                this.f41824e++;
                this.f41823d += f(obj, obj2);
                objD = this.f41821b.d(obj, obj2);
                if (objD != null) {
                    this.f41823d -= f(obj, objD);
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objD != null) {
            b(false, obj, objD, obj2);
        }
        h(this.f41820a);
        return objD;
    }

    public final Object e(Object obj) {
        Object objE;
        n.g(obj, "key");
        synchronized (this.f41822c) {
            try {
                objE = this.f41821b.e(obj);
                if (objE != null) {
                    this.f41823d -= f(obj, objE);
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objE != null) {
            b(false, obj, objE, null);
        }
        return objE;
    }

    protected int g(Object obj, Object obj2) {
        n.g(obj, "key");
        n.g(obj2, "value");
        return 1;
    }

    public void h(int i10) {
        Object key;
        Object value;
        while (true) {
            synchronized (this.f41822c) {
                try {
                    if (!(this.f41823d >= 0 && (!this.f41821b.c() || this.f41823d == 0))) {
                        d.b("LruCache.sizeOf() is reporting inconsistent results!");
                    }
                    if (this.f41823d <= i10 || this.f41821b.c()) {
                        break;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) AbstractC1199u.k0(this.f41821b.b());
                    if (entry == null) {
                        return;
                    }
                    key = entry.getKey();
                    value = entry.getValue();
                    this.f41821b.e(key);
                    this.f41823d -= f(key, value);
                    this.f41826g++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            b(true, key, value, null);
        }
    }

    public String toString() {
        String str;
        synchronized (this.f41822c) {
            try {
                int i10 = this.f41827h;
                int i11 = this.f41828i + i10;
                str = "LruCache[maxSize=" + this.f41820a + ",hits=" + this.f41827h + ",misses=" + this.f41828i + ",hitRate=" + (i11 != 0 ? (i10 * 100) / i11 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
