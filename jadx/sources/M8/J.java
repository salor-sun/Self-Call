package M8;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class J {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f9774b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f9775c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9776a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public J(List list) {
        this.f9776a = list;
    }

    public final List a() {
        return this.f9776a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof J) && p026bb.n.c(this.f9776a, ((J) obj).f9776a);
    }

    public int hashCode() {
        List list = this.f9776a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "InAppMessageParamsAndroid(categories=" + this.f9776a + ")";
    }
}
