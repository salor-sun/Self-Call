package P1;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12646d;

    public b(String str, String str2, int i10, int i11) {
        this.f12643a = str;
        this.f12644b = str2;
        this.f12645c = i10;
        this.f12646d = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f12645c == bVar.f12645c && this.f12646d == bVar.f12646d && Objects.equals(this.f12643a, bVar.f12643a) && Objects.equals(this.f12644b, bVar.f12644b);
    }

    public int hashCode() {
        return Objects.hash(this.f12643a, this.f12644b, Integer.valueOf(this.f12645c), Integer.valueOf(this.f12646d));
    }
}
