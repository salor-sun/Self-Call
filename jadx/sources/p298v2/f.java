package p298v2;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f44576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f44577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f44578e;

    public f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f44575b = str;
        this.f44576c = str2;
        this.f44577d = str3;
        this.f44578e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (Objects.equals(this.f44575b, fVar.f44575b) && Objects.equals(this.f44576c, fVar.f44576c) && Objects.equals(this.f44577d, fVar.f44577d) && Arrays.equals(this.f44578e, fVar.f44578e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f44575b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44576c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f44577d;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f44578e);
    }

    @Override // p298v2.i
    public String toString() {
        return this.f44584a + ": mimeType=" + this.f44575b + ", filename=" + this.f44576c + ", description=" + this.f44577d;
    }
}
