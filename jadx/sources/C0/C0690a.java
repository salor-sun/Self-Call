package C0;

import p338y0.C3206d;

/* JADX INFO: renamed from: C0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0690a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3206d f2327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2328b;

    public C0690a(C3206d c3206d, int i10) {
        this.f2327a = c3206d;
        this.f2328b = i10;
    }

    public final String a() {
        return this.f2327a.i();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0690a)) {
            return false;
        }
        C0690a c0690a = (C0690a) obj;
        return p026bb.n.c(a(), c0690a.a()) && this.f2328b == c0690a.f2328b;
    }

    public int hashCode() {
        return (a().hashCode() * 31) + this.f2328b;
    }

    public String toString() {
        return "CommitTextCommand(text='" + a() + "', newCursorPosition=" + this.f2328b + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0690a(String str, int i10) {
        this(new C3206d(str, null, 2, 0 == true ? 1 : 0), i10);
    }
}
