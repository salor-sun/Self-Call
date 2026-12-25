package p298v2;

import D1.G;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f44557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f44558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f44559e;

    public a(String str, String str2, int i10, byte[] bArr) {
        super("APIC");
        this.f44556b = str;
        this.f44557c = str2;
        this.f44558d = i10;
        this.f44559e = bArr;
    }

    @Override // D1.H.a
    public void b(G.b bVar) {
        bVar.K(this.f44559e, this.f44558d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f44558d == aVar.f44558d && Objects.equals(this.f44556b, aVar.f44556b) && Objects.equals(this.f44557c, aVar.f44557c) && Arrays.equals(this.f44559e, aVar.f44559e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (527 + this.f44558d) * 31;
        String str = this.f44556b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44557c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f44559e);
    }

    @Override // p298v2.i
    public String toString() {
        return this.f44584a + ": mimeType=" + this.f44556b + ", description=" + this.f44557c;
    }
}
