package p298v2;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f44573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f44574d;

    public e(String str, String str2, String str3) {
        super("COMM");
        this.f44572b = str;
        this.f44573c = str2;
        this.f44574d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (Objects.equals(this.f44573c, eVar.f44573c) && Objects.equals(this.f44572b, eVar.f44572b) && Objects.equals(this.f44574d, eVar.f44574d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f44572b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44573c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f44574d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p298v2.i
    public String toString() {
        return this.f44584a + ": language=" + this.f44572b + ", description=" + this.f44573c + ", text=" + this.f44574d;
    }
}
