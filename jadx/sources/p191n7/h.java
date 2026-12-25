package p191n7;

import p177m7.C2663c;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends UnsupportedOperationException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C2663c f39720q;

    public h(C2663c c2663c) {
        this.f39720q = c2663c;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Missing ".concat(String.valueOf(this.f39720q));
    }
}
