package p178m8;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends Number {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f39426q;

    public g(String str) {
        this.f39426q = str;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f39426q);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        String str = this.f39426q;
        String str2 = ((g) obj).f39426q;
        return str == str2 || str.equals(str2);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f39426q);
    }

    public int hashCode() {
        return this.f39426q.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f39426q);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f39426q);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f39426q).intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f39426q);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f39426q).longValue();
        }
    }

    public String toString() {
        return this.f39426q;
    }
}
