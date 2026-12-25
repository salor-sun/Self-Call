package p193n9;

import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f39885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f39886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f39887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f39888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f39889e;

    public m(List list, int i10, String str, String str2, boolean z10) {
        n.g(list, "headers");
        n.g(str, "statusText");
        n.g(str2, "url");
        this.f39885a = list;
        this.f39886b = i10;
        this.f39887c = str;
        this.f39888d = str2;
        this.f39889e = z10;
    }

    public final List a() {
        return this.f39885a;
    }

    public final boolean b() {
        return this.f39889e;
    }

    public final int c() {
        return this.f39886b;
    }

    public final String d() {
        return this.f39887c;
    }

    public final String e() {
        return this.f39888d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return n.c(this.f39885a, mVar.f39885a) && this.f39886b == mVar.f39886b && n.c(this.f39887c, mVar.f39887c) && n.c(this.f39888d, mVar.f39888d) && this.f39889e == mVar.f39889e;
    }

    public int hashCode() {
        return (((((((this.f39885a.hashCode() * 31) + Integer.hashCode(this.f39886b)) * 31) + this.f39887c.hashCode()) * 31) + this.f39888d.hashCode()) * 31) + Boolean.hashCode(this.f39889e);
    }

    public String toString() {
        return "NativeResponseInit(headers=" + this.f39885a + ", status=" + this.f39886b + ", statusText=" + this.f39887c + ", url=" + this.f39888d + ", redirected=" + this.f39889e + ")";
    }
}
