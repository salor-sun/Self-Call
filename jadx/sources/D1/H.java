package D1;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a[] f2920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2921b;

    public H(a... aVarArr) {
        this(-9223372036854775807L, aVarArr);
    }

    public H a(a... aVarArr) {
        return aVarArr.length == 0 ? this : new H(this.f2921b, (a[]) G1.Y.Z0(this.f2920a, aVarArr));
    }

    public H b(H h10) {
        return h10 == null ? this : a(h10.f2920a);
    }

    public H c(long j10) {
        return this.f2921b == j10 ? this : new H(j10, this.f2920a);
    }

    public a d(int i10) {
        return this.f2920a[i10];
    }

    public int e() {
        return this.f2920a.length;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && H.class == obj.getClass()) {
            H h10 = (H) obj;
            if (Arrays.equals(this.f2920a, h10.f2920a) && this.f2921b == h10.f2921b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f2920a) * 31) + p066e8.h.c(this.f2921b);
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("entries=");
        sb2.append(Arrays.toString(this.f2920a));
        if (this.f2921b == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.f2921b;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public H(long j10, a... aVarArr) {
        this.f2921b = j10;
        this.f2920a = aVarArr;
    }

    public H(List list) {
        this((a[]) list.toArray(new a[0]));
    }

    public H(long j10, List list) {
        this(j10, (a[]) list.toArray(new a[0]));
    }

    public interface a {
        default C0739v a() {
            return null;
        }

        default byte[] c() {
            return null;
        }

        default void b(G.b bVar) {
        }
    }
}
