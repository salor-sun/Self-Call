package p305v9;

import D9.e;
import android.net.Uri;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f44771a;

    public z(Uri uri) {
        n.g(uri, "uri");
        this.f44771a = uri;
    }

    @Override // p305v9.k
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e a() {
        return new e(this.f44771a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && n.c(this.f44771a, ((z) obj).f44771a);
    }

    public int hashCode() {
        return this.f44771a.hashCode();
    }

    public String toString() {
        return "ThumbhashModelProvider(uri=" + this.f44771a + ")";
    }
}
