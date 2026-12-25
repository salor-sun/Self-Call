package p298v2;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class m extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f44595c;

    public m(String str, byte[] bArr) {
        super("PRIV");
        this.f44594b = str;
        this.f44595c = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            if (Objects.equals(this.f44594b, mVar.f44594b) && Arrays.equals(this.f44595c, mVar.f44595c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f44594b;
        return ((527 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f44595c);
    }

    @Override // p298v2.i
    public String toString() {
        return this.f44584a + ": owner=" + this.f44594b;
    }
}
