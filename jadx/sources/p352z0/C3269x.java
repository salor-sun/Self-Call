package p352z0;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: renamed from: z0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C3269x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3269x f45862a = new C3269x();

    private C3269x() {
    }

    public final boolean a(Canvas canvas, float f10, float f11, float f12, float f13) {
        return canvas.quickReject(f10, f11, f12, f13);
    }

    public final boolean b(Canvas canvas, Path path) {
        return canvas.quickReject(path);
    }

    public final boolean c(Canvas canvas, RectF rectF) {
        return canvas.quickReject(rectF);
    }
}
