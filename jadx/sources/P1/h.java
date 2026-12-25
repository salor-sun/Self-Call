package P1;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f12691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f12692e;

    public h(String str, String str2, String str3, String str4, String str5) {
        this.f12688a = str;
        this.f12689b = str2;
        this.f12690c = str3;
        this.f12691d = str4;
        this.f12692e = str5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Objects.equals(this.f12688a, hVar.f12688a) && Objects.equals(this.f12689b, hVar.f12689b) && Objects.equals(this.f12690c, hVar.f12690c) && Objects.equals(this.f12691d, hVar.f12691d) && Objects.equals(this.f12692e, hVar.f12692e);
    }

    public int hashCode() {
        String str = this.f12688a;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f12689b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f12690c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f12691d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f12692e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
