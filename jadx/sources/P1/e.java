package P1;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12677c;

    public e(String str, String str2, String str3) {
        this.f12675a = str;
        this.f12676b = str2;
        this.f12677c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (Objects.equals(this.f12675a, eVar.f12675a) && Objects.equals(this.f12676b, eVar.f12676b) && Objects.equals(this.f12677c, eVar.f12677c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f12675a.hashCode() * 31;
        String str = this.f12676b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f12677c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
