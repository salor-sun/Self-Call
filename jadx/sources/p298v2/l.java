package p298v2;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class l extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f44589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f44590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f44591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f44592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f44593f;

    public l(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f44589b = i10;
        this.f44590c = i11;
        this.f44591d = i12;
        this.f44592e = iArr;
        this.f44593f = iArr2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (this.f44589b == lVar.f44589b && this.f44590c == lVar.f44590c && this.f44591d == lVar.f44591d && Arrays.equals(this.f44592e, lVar.f44592e) && Arrays.equals(this.f44593f, lVar.f44593f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f44589b) * 31) + this.f44590c) * 31) + this.f44591d) * 31) + Arrays.hashCode(this.f44592e)) * 31) + Arrays.hashCode(this.f44593f);
    }
}
