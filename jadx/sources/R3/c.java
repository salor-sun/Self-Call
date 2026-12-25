package R3;

import D3.h;
import F3.v;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G3.d f15400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f15401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f15402c;

    public c(G3.d dVar, e eVar, e eVar2) {
        this.f15400a = dVar;
        this.f15401b = eVar;
        this.f15402c = eVar2;
    }

    @Override // R3.e
    public v a(v vVar, h hVar) {
        Drawable drawable = (Drawable) vVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f15401b.a(M3.f.d(((BitmapDrawable) drawable).getBitmap(), this.f15400a), hVar);
        }
        if (drawable instanceof Q3.c) {
            return this.f15402c.a(b(vVar), hVar);
        }
        return null;
    }

    private static v b(v vVar) {
        return vVar;
    }
}
