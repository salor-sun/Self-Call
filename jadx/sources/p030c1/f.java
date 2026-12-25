package p030c1;

import android.util.Base64;
import java.util.List;
import p073f1.g;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f27583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f27584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f27585e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f27586f;

    public f(String str, String str2, String str3, List list) {
        this.f27581a = (String) g.g(str);
        this.f27582b = (String) g.g(str2);
        this.f27583c = (String) g.g(str3);
        this.f27584d = (List) g.g(list);
        this.f27586f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public List b() {
        return this.f27584d;
    }

    public int c() {
        return this.f27585e;
    }

    String d() {
        return this.f27586f;
    }

    public String e() {
        return this.f27581a;
    }

    public String f() {
        return this.f27582b;
    }

    public String g() {
        return this.f27583c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f27581a + ", mProviderPackage: " + this.f27582b + ", mQuery: " + this.f27583c + ", mCertificates:");
        for (int i10 = 0; i10 < this.f27584d.size(); i10++) {
            sb2.append(" [");
            List list = (List) this.f27584d.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString((byte[]) list.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
        }
        sb2.append("}");
        sb2.append("mCertificatesArray: " + this.f27585e);
        return sb2.toString();
    }
}
