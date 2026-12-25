package p357z5;

import android.graphics.ColorSpace;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ColorSpace f46056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Pair f46057b;

    public e(int i10, int i11, ColorSpace colorSpace) {
        this.f46056a = colorSpace;
        this.f46057b = (i10 == -1 || i11 == -1) ? null : new Pair(Integer.valueOf(i10), Integer.valueOf(i11));
    }

    public final ColorSpace a() {
        return this.f46056a;
    }

    public final Pair b() {
        return this.f46057b;
    }
}
