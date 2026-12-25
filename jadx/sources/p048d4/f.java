package p048d4;

import android.net.Uri;
import java.util.List;
import p132j4.k;

/* JADX INFO: loaded from: classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f34256a;

    public f(List list) {
        this.f34256a = (List) k.g(list);
    }

    @Override // p048d4.d
    public String a() {
        return ((d) this.f34256a.get(0)).a();
    }

    @Override // p048d4.d
    public boolean b(Uri uri) {
        for (int i10 = 0; i10 < this.f34256a.size(); i10++) {
            if (((d) this.f34256a.get(i10)).b(uri)) {
                return true;
            }
        }
        return false;
    }

    @Override // p048d4.d
    public boolean c() {
        return false;
    }

    public List d() {
        return this.f34256a;
    }

    @Override // p048d4.d
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            return this.f34256a.equals(((f) obj).f34256a);
        }
        return false;
    }

    @Override // p048d4.d
    public int hashCode() {
        return this.f34256a.hashCode();
    }

    public String toString() {
        return "MultiCacheKey:" + this.f34256a.toString();
    }
}
