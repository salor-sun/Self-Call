package p342y4;

import F4.h;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import p203o5.e;
import p203o5.f;
import p301v5.b;

/* JADX INFO: loaded from: classes.dex */
public class a implements p189n5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f45684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p189n5.a f45685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p189n5.a f45686c;

    public a(Resources resources, p189n5.a aVar, p189n5.a aVar2) {
        this.f45684a = resources;
        this.f45685b = aVar;
        this.f45686c = aVar2;
    }

    private static boolean c(f fVar) {
        return (fVar.i0() == 1 || fVar.i0() == 0) ? false : true;
    }

    private static boolean d(f fVar) {
        return (fVar.u0() == 0 || fVar.u0() == -1) ? false : true;
    }

    @Override // p189n5.a
    public Drawable a(e eVar) {
        try {
            if (b.d()) {
                b.a("DefaultDrawableFactory#createDrawable");
            }
            if (eVar instanceof f) {
                f fVar = (f) eVar;
                BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f45684a, fVar.H0());
                if (!d(fVar) && !c(fVar)) {
                    if (b.d()) {
                        b.b();
                    }
                    return bitmapDrawable;
                }
                h hVar = new h(bitmapDrawable, fVar.u0(), fVar.i0());
                if (b.d()) {
                    b.b();
                }
                return hVar;
            }
            p189n5.a aVar = this.f45685b;
            if (aVar != null && aVar.b(eVar)) {
                Drawable drawableA = this.f45685b.a(eVar);
                if (b.d()) {
                    b.b();
                }
                return drawableA;
            }
            p189n5.a aVar2 = this.f45686c;
            if (aVar2 == null || !aVar2.b(eVar)) {
                if (b.d()) {
                    b.b();
                }
                return null;
            }
            Drawable drawableA2 = this.f45686c.a(eVar);
            if (b.d()) {
                b.b();
            }
            return drawableA2;
        } catch (Throwable th) {
            if (b.d()) {
                b.b();
            }
            throw th;
        }
    }

    @Override // p189n5.a
    public boolean b(e eVar) {
        return true;
    }
}
