package p305v9;

import android.net.Uri;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class C implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f44630a;

    public C(Uri uri) {
        n.g(uri, "uri");
        this.f44630a = uri;
    }

    @Override // p305v9.k
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Uri a() {
        return this.f44630a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C) && n.c(this.f44630a, ((C) obj).f44630a);
    }

    public int hashCode() {
        return this.f44630a.hashCode();
    }

    public String toString() {
        return "UriModelProvider(uri=" + this.f44630a + ")";
    }
}
