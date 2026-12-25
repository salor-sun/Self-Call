package p105h5;

import android.net.Uri;
import com.facebook.common.time.RealtimeSinceBootClock;
import p026bb.n;
import p048d4.d;
import p119i5.g;
import p119i5.h;
import p308vc.q;

/* JADX INFO: renamed from: h5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2477b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f37104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f37105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f37106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p119i5.d f37107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f37108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f37109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object f37110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f37111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f37112i;

    public C2477b(String str, g gVar, h hVar, p119i5.d dVar, d dVar2, String str2) {
        n.g(str, "sourceString");
        n.g(hVar, "rotationOptions");
        n.g(dVar, "imageDecodeOptions");
        this.f37104a = str;
        this.f37105b = gVar;
        this.f37106c = hVar;
        this.f37107d = dVar;
        this.f37108e = dVar2;
        this.f37109f = str2;
        this.f37111h = (((((((((str.hashCode() * 31) + (gVar != null ? gVar.hashCode() : 0)) * 31) + hVar.hashCode()) * 31) + dVar.hashCode()) * 31) + (dVar2 != null ? dVar2.hashCode() : 0)) * 31) + (str2 != null ? str2.hashCode() : 0);
        this.f37112i = RealtimeSinceBootClock.get().now();
    }

    @Override // p048d4.d
    public String a() {
        return this.f37104a;
    }

    @Override // p048d4.d
    public boolean b(Uri uri) {
        n.g(uri, "uri");
        String strA = a();
        String string = uri.toString();
        n.f(string, "toString(...)");
        return q.T(strA, string, false, 2, null);
    }

    @Override // p048d4.d
    public boolean c() {
        return false;
    }

    public final void d(Object obj) {
        this.f37110g = obj;
    }

    @Override // p048d4.d
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!n.c(C2477b.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        n.e(obj, "null cannot be cast to non-null type com.facebook.imagepipeline.cache.BitmapMemoryCacheKey");
        C2477b c2477b = (C2477b) obj;
        return n.c(this.f37104a, c2477b.f37104a) && n.c(this.f37105b, c2477b.f37105b) && n.c(this.f37106c, c2477b.f37106c) && n.c(this.f37107d, c2477b.f37107d) && n.c(this.f37108e, c2477b.f37108e) && n.c(this.f37109f, c2477b.f37109f);
    }

    @Override // p048d4.d
    public int hashCode() {
        return this.f37111h;
    }

    public String toString() {
        return "BitmapMemoryCacheKey(sourceString=" + this.f37104a + ", resizeOptions=" + this.f37105b + ", rotationOptions=" + this.f37106c + ", imageDecodeOptions=" + this.f37107d + ", postprocessorCacheKey=" + this.f37108e + ", postprocessorName=" + this.f37109f + ")";
    }
}
