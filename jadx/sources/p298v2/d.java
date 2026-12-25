package p298v2;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f44568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f44569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f44570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i[] f44571f;

    public d(String str, boolean z10, boolean z11, String[] strArr, i[] iVarArr) {
        super("CTOC");
        this.f44567b = str;
        this.f44568c = z10;
        this.f44569d = z11;
        this.f44570e = strArr;
        this.f44571f = iVarArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f44568c == dVar.f44568c && this.f44569d == dVar.f44569d && Objects.equals(this.f44567b, dVar.f44567b) && Arrays.equals(this.f44570e, dVar.f44570e) && Arrays.equals(this.f44571f, dVar.f44571f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (((527 + (this.f44568c ? 1 : 0)) * 31) + (this.f44569d ? 1 : 0)) * 31;
        String str = this.f44567b;
        return i10 + (str != null ? str.hashCode() : 0);
    }
}
