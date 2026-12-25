package p305v9;

import android.net.Uri;
import p026bb.n;
import p319w9.f;

/* JADX INFO: renamed from: v9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3053a implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f44632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44634c;

    public C3053a(Uri uri, int i10, int i11) {
        n.g(uri, "uri");
        this.f44632a = uri;
        this.f44633b = i10;
        this.f44634c = i11;
    }

    @Override // p305v9.k
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f a() {
        return new f(this.f44632a, this.f44633b, this.f44634c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3053a)) {
            return false;
        }
        C3053a c3053a = (C3053a) obj;
        return n.c(this.f44632a, c3053a.f44632a) && this.f44633b == c3053a.f44633b && this.f44634c == c3053a.f44634c;
    }

    public int hashCode() {
        return (((this.f44632a.hashCode() * 31) + Integer.hashCode(this.f44633b)) * 31) + Integer.hashCode(this.f44634c);
    }

    public String toString() {
        return "BlurhashModelProvider(uri=" + this.f44632a + ", width=" + this.f44633b + ", height=" + this.f44634c + ")";
    }
}
