package p298v2;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class k extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f44587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f44588d;

    public k(String str, String str2, String str3) {
        super("----");
        this.f44586b = str;
        this.f44587c = str2;
        this.f44588d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (Objects.equals(this.f44587c, kVar.f44587c) && Objects.equals(this.f44586b, kVar.f44586b) && Objects.equals(this.f44588d, kVar.f44588d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f44586b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44587c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f44588d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p298v2.i
    public String toString() {
        return this.f44584a + ": domain=" + this.f44586b + ", description=" + this.f44587c;
    }
}
