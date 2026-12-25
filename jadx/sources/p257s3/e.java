package p257s3;

import android.graphics.Canvas;
import p019b4.f;
import p019b4.g;
import p061e3.n;

/* JADX INFO: loaded from: classes.dex */
public final class e implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f42827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f42828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f42829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f42830d;

    public e(g gVar, f fVar, int i10, int i11) {
        this.f42827a = gVar;
        this.f42828b = fVar;
        this.f42829c = i10;
        this.f42830d = i11;
    }

    @Override // p061e3.n
    public long a() {
        return 2048L;
    }

    @Override // p061e3.n
    public boolean b() {
        return true;
    }

    @Override // p061e3.n
    public void c(Canvas canvas) {
        this.f42827a.o(canvas, this.f42828b);
    }

    @Override // p061e3.n
    public int getHeight() {
        return this.f42830d;
    }

    @Override // p061e3.n
    public int getWidth() {
        return this.f42829c;
    }
}
