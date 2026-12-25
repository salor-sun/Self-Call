package p207o9;

import android.net.Uri;
import java.io.Serializable;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Uri f40662q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f40663r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final r f40664s;

    public e(Uri uri, String str, r rVar) {
        n.g(rVar, "pickerType");
        this.f40662q = uri;
        this.f40663r = str;
        this.f40664s = rVar;
    }

    public final Uri a() {
        return this.f40662q;
    }

    public final String b() {
        return this.f40663r;
    }

    public final r c() {
        return this.f40664s;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return n.c(this.f40662q, eVar.f40662q) && n.c(this.f40663r, eVar.f40663r) && this.f40664s == eVar.f40664s;
    }

    public int hashCode() {
        Uri uri = this.f40662q;
        int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        String str = this.f40663r;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f40664s.hashCode();
    }

    public String toString() {
        return "FilePickerContractOptions(initialUri=" + this.f40662q + ", mimeType=" + this.f40663r + ", pickerType=" + this.f40664s + ")";
    }
}
