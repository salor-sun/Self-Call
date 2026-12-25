package X0;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f18408e = new b(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18412d;

    static class a {
        static Insets a(int i10, int i11, int i12, int i13) {
            return Insets.of(i10, i11, i12, i13);
        }
    }

    private b(int i10, int i11, int i12, int i13) {
        this.f18409a = i10;
        this.f18410b = i11;
        this.f18411c = i12;
        this.f18412d = i13;
    }

    public static b a(b bVar, b bVar2) {
        return c(bVar.f18409a + bVar2.f18409a, bVar.f18410b + bVar2.f18410b, bVar.f18411c + bVar2.f18411c, bVar.f18412d + bVar2.f18412d);
    }

    public static b b(b bVar, b bVar2) {
        return c(Math.max(bVar.f18409a, bVar2.f18409a), Math.max(bVar.f18410b, bVar2.f18410b), Math.max(bVar.f18411c, bVar2.f18411c), Math.max(bVar.f18412d, bVar2.f18412d));
    }

    public static b c(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f18408e : new b(i10, i11, i12, i13);
    }

    public static b d(Rect rect) {
        return c(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static b e(Insets insets) {
        return c(insets.left, insets.top, insets.right, insets.bottom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f18412d == bVar.f18412d && this.f18409a == bVar.f18409a && this.f18411c == bVar.f18411c && this.f18410b == bVar.f18410b;
    }

    public Insets f() {
        return a.a(this.f18409a, this.f18410b, this.f18411c, this.f18412d);
    }

    public int hashCode() {
        return (((((this.f18409a * 31) + this.f18410b) * 31) + this.f18411c) * 31) + this.f18412d;
    }

    public String toString() {
        return "Insets{left=" + this.f18409a + ", top=" + this.f18410b + ", right=" + this.f18411c + ", bottom=" + this.f18412d + '}';
    }
}
