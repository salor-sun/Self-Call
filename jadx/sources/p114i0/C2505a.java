package p114i0;

import p026bb.n;

/* JADX INFO: renamed from: i0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2505a implements x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f37446b;

    public C2505a(int i10) {
        this.f37446b = i10;
    }

    public final int a() {
        return this.f37446b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!n.c(C2505a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        n.e(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        return this.f37446b == ((C2505a) obj).f37446b;
    }

    public int hashCode() {
        return this.f37446b;
    }

    public String toString() {
        return "AndroidPointerIcon(type=" + this.f37446b + ')';
    }
}
