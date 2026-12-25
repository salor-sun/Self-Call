package C0;

import p338y0.C3206d;

/* JADX INFO: loaded from: classes.dex */
public final class C implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3206d f2292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2293b;

    public C(C3206d c3206d, int i10) {
        this.f2292a = c3206d;
        this.f2293b = i10;
    }

    public final String a() {
        return this.f2292a.i();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c10 = (C) obj;
        return p026bb.n.c(a(), c10.a()) && this.f2293b == c10.f2293b;
    }

    public int hashCode() {
        return (a().hashCode() * 31) + this.f2293b;
    }

    public String toString() {
        return "SetComposingTextCommand(text='" + a() + "', newCursorPosition=" + this.f2293b + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C(String str, int i10) {
        this(new C3206d(str, null, 2, 0 == true ? 1 : 0), i10);
    }
}
