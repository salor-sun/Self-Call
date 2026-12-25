package p284u2;

import D1.G;
import D1.H;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c implements H.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f43434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f43436c;

    public c(byte[] bArr, String str, String str2) {
        this.f43434a = bArr;
        this.f43435b = str;
        this.f43436c = str2;
    }

    @Override // D1.H.a
    public void b(G.b bVar) {
        String str = this.f43435b;
        if (str != null) {
            bVar.q0(str);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f43434a, ((c) obj).f43434a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f43434a);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f43435b, this.f43436c, Integer.valueOf(this.f43434a.length));
    }
}
