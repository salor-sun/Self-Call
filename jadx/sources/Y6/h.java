package Y6;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W6.b f18962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f18963b;

    public h(W6.b bVar, byte[] bArr) {
        if (bVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f18962a = bVar;
        this.f18963b = bArr;
    }

    public byte[] a() {
        return this.f18963b;
    }

    public W6.b b() {
        return this.f18962a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f18962a.equals(hVar.f18962a)) {
            return Arrays.equals(this.f18963b, hVar.f18963b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f18962a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f18963b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f18962a + ", bytes=[...]}";
    }
}
