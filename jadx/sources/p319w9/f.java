package p319w9;

import android.net.Uri;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f44987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44989c;

    public f(Uri uri, int i10, int i11) {
        n.g(uri, "uri");
        this.f44987a = uri;
        this.f44988b = i10;
        this.f44989c = i11;
    }

    public final int a() {
        return this.f44989c;
    }

    public final Uri b() {
        return this.f44987a;
    }

    public final int c() {
        return this.f44988b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return n.c(this.f44987a, fVar.f44987a) && this.f44988b == fVar.f44988b && this.f44989c == fVar.f44989c;
    }

    public int hashCode() {
        return (((this.f44987a.hashCode() * 31) + Integer.hashCode(this.f44988b)) * 31) + Integer.hashCode(this.f44989c);
    }

    public String toString() {
        return "BlurhashModel(uri=" + this.f44987a + ", width=" + this.f44988b + ", height=" + this.f44989c + ")";
    }
}
