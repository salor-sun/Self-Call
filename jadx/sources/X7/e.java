package X7;

import android.app.PendingIntent;

/* JADX INFO: loaded from: classes2.dex */
final class e extends b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final PendingIntent f18604q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f18605r;

    e(PendingIntent pendingIntent, boolean z10) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f18604q = pendingIntent;
        this.f18605r = z10;
    }

    @Override // X7.b
    final PendingIntent a() {
        return this.f18604q;
    }

    @Override // X7.b
    final boolean b() {
        return this.f18605r;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f18604q.equals(bVar.a()) && this.f18605r == bVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f18604q.hashCode() ^ 1000003) * 1000003) ^ (true != this.f18605r ? 1237 : 1231);
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f18604q.toString() + ", isNoOp=" + this.f18605r + "}";
    }
}
