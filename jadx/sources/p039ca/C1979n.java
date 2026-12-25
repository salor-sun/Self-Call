package p039ca;

import p026bb.n;

/* JADX INFO: renamed from: ca.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1979n extends AbstractC1986v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f27909a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1979n(Object obj) {
        super(null);
        n.g(obj, "convertedValue");
        this.f27909a = obj;
    }

    public final Object a() {
        return this.f27909a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1979n) && n.c(this.f27909a, ((C1979n) obj).f27909a);
    }

    public int hashCode() {
        return this.f27909a.hashCode();
    }

    public String toString() {
        return "ConvertedValue(convertedValue=" + this.f27909a + ")";
    }
}
