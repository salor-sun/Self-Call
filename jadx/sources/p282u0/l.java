package p282u0;

import K0.p;
import p170m0.i;
import p296v0.s;

/* JADX INFO: loaded from: classes.dex */
final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f43397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f43398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f43399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f43400d;

    public l(s sVar, int i10, p pVar, i iVar) {
        this.f43397a = sVar;
        this.f43398b = i10;
        this.f43399c = pVar;
        this.f43400d = iVar;
    }

    public final i a() {
        return this.f43400d;
    }

    public final int b() {
        return this.f43398b;
    }

    public final s c() {
        return this.f43397a;
    }

    public final p d() {
        return this.f43399c;
    }

    public String toString() {
        return "ScrollCaptureCandidate(node=" + this.f43397a + ", depth=" + this.f43398b + ", viewportBoundsInWindow=" + this.f43399c + ", coordinates=" + this.f43400d + ')';
    }
}
