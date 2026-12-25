package M8;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1114n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f10693c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10695b;

    /* JADX INFO: renamed from: M8.n$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1114n(String str, String str2) {
        this.f10694a = str;
        this.f10695b = str2;
    }

    public final String a() {
        return this.f10694a;
    }

    public final String b() {
        return this.f10695b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1114n)) {
            return false;
        }
        C1114n c1114n = (C1114n) obj;
        return p026bb.n.c(this.f10694a, c1114n.f10694a) && p026bb.n.c(this.f10695b, c1114n.f10695b);
    }

    public int hashCode() {
        String str = this.f10694a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f10695b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "DeepLinkOptions(packageNameAndroid=" + this.f10694a + ", skuAndroid=" + this.f10695b + ")";
    }
}
