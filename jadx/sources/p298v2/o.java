package p298v2;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class o extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f44600c;

    public o(String str, String str2, String str3) {
        super(str);
        this.f44599b = str2;
        this.f44600c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o.class == obj.getClass()) {
            o oVar = (o) obj;
            if (this.f44584a.equals(oVar.f44584a) && Objects.equals(this.f44599b, oVar.f44599b) && Objects.equals(this.f44600c, oVar.f44600c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.f44584a.hashCode()) * 31;
        String str = this.f44599b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44600c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p298v2.i
    public String toString() {
        return this.f44584a + ": url=" + this.f44600c;
    }
}
