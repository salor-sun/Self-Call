package p305v9;

import android.graphics.drawable.Drawable;
import p026bb.n;
import p347y9.b;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f44641a;

    public e(Drawable drawable) {
        n.g(drawable, "drawable");
        this.f44641a = drawable;
    }

    @Override // p305v9.k
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b a() {
        return new b(this.f44641a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && n.c(this.f44641a, ((e) obj).f44641a);
    }

    public int hashCode() {
        return this.f44641a.hashCode();
    }

    public String toString() {
        return "DecodedModelProvider(drawable=" + this.f44641a + ")";
    }
}
