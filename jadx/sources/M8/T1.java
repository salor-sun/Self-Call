package M8;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class T1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f10094b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R1 f10095a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public T1(Q1 q10, R1 r10, S1 s10) {
        this.f10095a = r10;
    }

    public final R1 a() {
        return this.f10095a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T1)) {
            return false;
        }
        T1 t10 = (T1) obj;
        t10.getClass();
        return p026bb.n.c(null, null) && p026bb.n.c(this.f10095a, t10.f10095a) && p026bb.n.c(null, null);
    }

    public int hashCode() {
        R1 r10 = this.f10095a;
        return (r10 == null ? 0 : r10.hashCode()) * 31;
    }

    public String toString() {
        return "VerifyPurchaseProps(apple=" + ((Object) null) + ", google=" + this.f10095a + ", horizon=" + ((Object) null) + ")";
    }

    public /* synthetic */ T1(Q1 q10, R1 r10, S1 s10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : q10, (i10 & 2) != 0 ? null : r10, (i10 & 4) != 0 ? null : s10);
    }
}
