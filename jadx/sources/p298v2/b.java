package p298v2;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f44560b;

    public b(String str, byte[] bArr) {
        super(str);
        this.f44560b = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f44584a.equals(bVar.f44584a) && Arrays.equals(this.f44560b, bVar.f44560b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f44584a.hashCode()) * 31) + Arrays.hashCode(this.f44560b);
    }
}
