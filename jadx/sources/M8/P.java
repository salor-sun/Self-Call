package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class P {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f9864c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9866b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public P(int i10, int i11) {
        this.f9865a = i10;
        this.f9866b = i11;
    }

    public final Map a() {
        return Na.O.l(Ma.v.a("__typename", "LimitedQuantityInfoAndroid"), Ma.v.a("maximumQuantity", Integer.valueOf(this.f9865a)), Ma.v.a("remainingQuantity", Integer.valueOf(this.f9866b)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p10 = (P) obj;
        return this.f9865a == p10.f9865a && this.f9866b == p10.f9866b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f9865a) * 31) + Integer.hashCode(this.f9866b);
    }

    public String toString() {
        return "LimitedQuantityInfoAndroid(maximumQuantity=" + this.f9865a + ", remainingQuantity=" + this.f9866b + ")";
    }
}
