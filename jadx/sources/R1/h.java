package R1;

import D1.H;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h implements H.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f14059c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f14061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f14062c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f14063d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f14064e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f14065f;

        public a(int i10, int i11, String str, String str2, String str3, String str4) {
            this.f14060a = i10;
            this.f14061b = i11;
            this.f14062c = str;
            this.f14063d = str2;
            this.f14064e = str3;
            this.f14065f = str4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f14060a == aVar.f14060a && this.f14061b == aVar.f14061b && TextUtils.equals(this.f14062c, aVar.f14062c) && TextUtils.equals(this.f14063d, aVar.f14063d) && TextUtils.equals(this.f14064e, aVar.f14064e) && TextUtils.equals(this.f14065f, aVar.f14065f)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = ((this.f14060a * 31) + this.f14061b) * 31;
            String str = this.f14062c;
            int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f14063d;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f14064e;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f14065f;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }
    }

    public h(String str, String str2, List list) {
        this.f14057a = str;
        this.f14058b = str2;
        this.f14059c = Collections.unmodifiableList(new ArrayList(list));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h.class == obj.getClass()) {
            h hVar = (h) obj;
            if (TextUtils.equals(this.f14057a, hVar.f14057a) && TextUtils.equals(this.f14058b, hVar.f14058b) && this.f14059c.equals(hVar.f14059c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f14057a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f14058b;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f14059c.hashCode();
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("HlsTrackMetadataEntry");
        if (this.f14057a != null) {
            str = " [" + this.f14057a + ", " + this.f14058b + "]";
        } else {
            str = "";
        }
        sb2.append(str);
        return sb2.toString();
    }
}
