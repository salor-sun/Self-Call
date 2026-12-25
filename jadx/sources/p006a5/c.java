package p006a5;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f19938c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f19939d = new c("UNKNOWN", null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f19941b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public interface b {
        c a(byte[] bArr, int i10);

        int b();
    }

    public c(String str, String str2) {
        n.g(str, "name");
        this.f19940a = str;
        this.f19941b = str2;
    }

    public final String a() {
        return this.f19940a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return n.c(this.f19940a, cVar.f19940a) && n.c(this.f19941b, cVar.f19941b);
    }

    public int hashCode() {
        int iHashCode = this.f19940a.hashCode() * 31;
        String str = this.f19941b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return this.f19940a;
    }
}
