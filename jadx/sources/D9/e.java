package D9;

import android.net.Uri;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f3737a;

    public e(Uri uri) {
        n.g(uri, "uri");
        this.f3737a = uri;
    }

    public final Uri a() {
        return this.f3737a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && n.c(this.f3737a, ((e) obj).f3737a);
    }

    public int hashCode() {
        return this.f3737a.hashCode();
    }

    public String toString() {
        return "ThumbhashModel(uri=" + this.f3737a + ")";
    }
}
