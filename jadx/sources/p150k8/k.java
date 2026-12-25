package p150k8;

import java.math.BigInteger;
import java.util.Objects;
import p178m8.g;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f38528q;

    public k(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f38528q = bool;
    }

    private static boolean y(k kVar) {
        Object obj = kVar.f38528q;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public boolean B() {
        return this.f38528q instanceof String;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f38528q == null) {
            return kVar.f38528q == null;
        }
        if (y(this) && y(kVar)) {
            return r().longValue() == kVar.r().longValue();
        }
        Object obj2 = this.f38528q;
        if (!(obj2 instanceof Number) || !(kVar.f38528q instanceof Number)) {
            return obj2.equals(kVar.f38528q);
        }
        double dDoubleValue = r().doubleValue();
        double dDoubleValue2 = kVar.r().doubleValue();
        return dDoubleValue == dDoubleValue2 || (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2));
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f38528q == null) {
            return 31;
        }
        if (y(this)) {
            jDoubleToLongBits = r().longValue();
        } else {
            Object obj = this.f38528q;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(r().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    public boolean q() {
        return x() ? ((Boolean) this.f38528q).booleanValue() : Boolean.parseBoolean(s());
    }

    public Number r() {
        Object obj = this.f38528q;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new g((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public String s() {
        Object obj = this.f38528q;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (z()) {
            return r().toString();
        }
        if (x()) {
            return ((Boolean) this.f38528q).toString();
        }
        throw new AssertionError("Unexpected value type: " + this.f38528q.getClass());
    }

    public boolean x() {
        return this.f38528q instanceof Boolean;
    }

    public boolean z() {
        return this.f38528q instanceof Number;
    }

    public k(Number number) {
        Objects.requireNonNull(number);
        this.f38528q = number;
    }

    public k(String str) {
        Objects.requireNonNull(str);
        this.f38528q = str;
    }
}
