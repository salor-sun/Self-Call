package M8;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class L1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f9807c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M1 f9809b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public L1(String str, M1 m10) {
        p026bb.n.g(str, "oldProductId");
        p026bb.n.g(m10, "replacementMode");
        this.f9808a = str;
        this.f9809b = m10;
    }

    public final String a() {
        return this.f9808a;
    }

    public final M1 b() {
        return this.f9809b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L1)) {
            return false;
        }
        L1 l10 = (L1) obj;
        return p026bb.n.c(this.f9808a, l10.f9808a) && this.f9809b == l10.f9809b;
    }

    public int hashCode() {
        return (this.f9808a.hashCode() * 31) + this.f9809b.hashCode();
    }

    public String toString() {
        return "SubscriptionProductReplacementParamsAndroid(oldProductId=" + this.f9808a + ", replacementMode=" + this.f9809b + ")";
    }
}
