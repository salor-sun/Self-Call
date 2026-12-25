package p315w5;

import p006a5.c;

/* JADX INFO: loaded from: classes.dex */
public class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44952a;

    public h(int i10) {
        this.f44952a = i10;
    }

    @Override // p315w5.d
    public c createImageTranscoder(c cVar, boolean z10) {
        return new g(z10, this.f44952a);
    }
}
