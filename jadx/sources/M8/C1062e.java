package M8;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1062e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f10220c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10222b;

    /* JADX INFO: renamed from: M8.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1062e(String str, String str2) {
        p026bb.n.g(str, "offerToken");
        p026bb.n.g(str2, "sku");
        this.f10221a = str;
        this.f10222b = str2;
    }

    public final String a() {
        return this.f10221a;
    }

    public final String b() {
        return this.f10222b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1062e)) {
            return false;
        }
        C1062e c1062e = (C1062e) obj;
        return p026bb.n.c(this.f10221a, c1062e.f10221a) && p026bb.n.c(this.f10222b, c1062e.f10222b);
    }

    public int hashCode() {
        return (this.f10221a.hashCode() * 31) + this.f10222b.hashCode();
    }

    public String toString() {
        return "AndroidSubscriptionOfferInput(offerToken=" + this.f10221a + ", sku=" + this.f10222b + ")";
    }
}
