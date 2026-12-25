package p338y0;

import p026bb.n;

/* JADX INFO: renamed from: y0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3243w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC3244x f45652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f45653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f45654c;

    public C3243w(InterfaceC3244x interfaceC3244x, int i10, int i11) {
        this.f45652a = interfaceC3244x;
        this.f45653b = i10;
        this.f45654c = i11;
    }

    public final int a() {
        return this.f45654c;
    }

    public final InterfaceC3244x b() {
        return this.f45652a;
    }

    public final int c() {
        return this.f45653b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3243w)) {
            return false;
        }
        C3243w c3243w = (C3243w) obj;
        return n.c(this.f45652a, c3243w.f45652a) && this.f45653b == c3243w.f45653b && this.f45654c == c3243w.f45654c;
    }

    public int hashCode() {
        return (((this.f45652a.hashCode() * 31) + Integer.hashCode(this.f45653b)) * 31) + Integer.hashCode(this.f45654c);
    }

    public String toString() {
        return "ParagraphIntrinsicInfo(intrinsics=" + this.f45652a + ", startIndex=" + this.f45653b + ", endIndex=" + this.f45654c + ')';
    }
}
