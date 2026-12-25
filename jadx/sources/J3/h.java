package J3;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h implements D3.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f7816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final URL f7817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f7818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f7819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private URL f7820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile byte[] f7821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f7822h;

    public h(URL url) {
        this(url, i.f7824b);
    }

    private byte[] d() {
        if (this.f7821g == null) {
            this.f7821g = c().getBytes(D3.f.f3440a);
        }
        return this.f7821g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f7819e)) {
            String string = this.f7818d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) Z3.k.d(this.f7817c)).toString();
            }
            this.f7819e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f7819e;
    }

    private URL g() {
        if (this.f7820f == null) {
            this.f7820f = new URL(f());
        }
        return this.f7820f;
    }

    @Override // D3.f
    public void b(MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.f7818d;
        return str != null ? str : ((URL) Z3.k.d(this.f7817c)).toString();
    }

    public Map e() {
        return this.f7816b.a();
    }

    @Override // D3.f
    public boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (c().equals(hVar.c()) && this.f7816b.equals(hVar.f7816b)) {
                return true;
            }
        }
        return false;
    }

    public String h() {
        return f();
    }

    @Override // D3.f
    public int hashCode() {
        if (this.f7822h == 0) {
            int iHashCode = c().hashCode();
            this.f7822h = iHashCode;
            this.f7822h = (iHashCode * 31) + this.f7816b.hashCode();
        }
        return this.f7822h;
    }

    public URL i() {
        return g();
    }

    public String toString() {
        return c();
    }

    public h(String str) {
        this(str, i.f7824b);
    }

    public h(URL url, i iVar) {
        this.f7817c = (URL) Z3.k.d(url);
        this.f7818d = null;
        this.f7816b = (i) Z3.k.d(iVar);
    }

    public h(String str, i iVar) {
        this.f7817c = null;
        this.f7818d = Z3.k.b(str);
        this.f7816b = (i) Z3.k.d(iVar);
    }
}
