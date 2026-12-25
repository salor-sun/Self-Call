package p298v2;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f44562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f44563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f44564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f44565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i[] f44566g;

    public c(String str, int i10, int i11, long j10, long j11, i[] iVarArr) {
        super("CHAP");
        this.f44561b = str;
        this.f44562c = i10;
        this.f44563d = i11;
        this.f44564e = j10;
        this.f44565f = j11;
        this.f44566g = iVarArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f44562c == cVar.f44562c && this.f44563d == cVar.f44563d && this.f44564e == cVar.f44564e && this.f44565f == cVar.f44565f && Objects.equals(this.f44561b, cVar.f44561b) && Arrays.equals(this.f44566g, cVar.f44566g)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (((((((527 + this.f44562c) * 31) + this.f44563d) * 31) + ((int) this.f44564e)) * 31) + ((int) this.f44565f)) * 31;
        String str = this.f44561b;
        return i10 + (str != null ? str.hashCode() : 0);
    }
}
