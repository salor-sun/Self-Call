package Y3;

import D3.f;
import Z3.k;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f18865b;

    public c(Object obj) {
        this.f18865b = k.d(obj);
    }

    @Override // D3.f
    public void b(MessageDigest messageDigest) {
        messageDigest.update(this.f18865b.toString().getBytes(f.f3440a));
    }

    @Override // D3.f
    public boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f18865b.equals(((c) obj).f18865b);
        }
        return false;
    }

    @Override // D3.f
    public int hashCode() {
        return this.f18865b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f18865b + '}';
    }
}
