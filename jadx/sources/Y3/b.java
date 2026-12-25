package Y3;

import D3.f;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class b implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f18864b = new b();

    private b() {
    }

    public static b c() {
        return f18864b;
    }

    public String toString() {
        return "EmptySignature";
    }

    @Override // D3.f
    public void b(MessageDigest messageDigest) {
    }
}
