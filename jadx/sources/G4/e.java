package G4;

import F4.InterfaceC0798c;
import F4.g;
import F4.i;
import F4.j;
import F4.k;
import F4.l;
import F4.n;
import F4.o;
import F4.q;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Drawable f6377a = new ColorDrawable(0);

    private static Drawable a(Drawable drawable, d dVar, Resources resources) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            j jVar = new j(resources, bitmapDrawable.getBitmap(), bitmapDrawable.getPaint(), dVar.i());
            b(jVar, dVar);
            return jVar;
        }
        if (drawable instanceof NinePatchDrawable) {
            n nVar = new n((NinePatchDrawable) drawable);
            b(nVar, dVar);
            return nVar;
        }
        if (!(drawable instanceof ColorDrawable)) {
            p146k4.a.K("WrappingUtils", "Don't know how to round that drawable: %s", drawable);
            return drawable;
        }
        k kVarA = k.a((ColorDrawable) drawable);
        b(kVarA, dVar);
        return kVarA;
    }

    static void b(i iVar, d dVar) {
        iVar.c(dVar.j());
        iVar.t(dVar.d());
        iVar.b(dVar.b(), dVar.c());
        iVar.i(dVar.g());
        iVar.n(dVar.l());
        iVar.m(dVar.h());
        iVar.k(dVar.i());
    }

    static InterfaceC0798c c(InterfaceC0798c interfaceC0798c) {
        while (true) {
            Object objS = interfaceC0798c.s();
            if (objS == interfaceC0798c || !(objS instanceof InterfaceC0798c)) {
                break;
            }
            interfaceC0798c = (InterfaceC0798c) objS;
        }
        return interfaceC0798c;
    }

    static Drawable d(Drawable drawable, d dVar, Resources resources) {
        try {
            if (p301v5.b.d()) {
                p301v5.b.a("WrappingUtils#maybeApplyLeafRounding");
            }
            if (drawable != null && dVar != null && dVar.k() == d.a.BITMAP_ONLY) {
                if (!(drawable instanceof g)) {
                    return a(drawable, dVar, resources);
                }
                InterfaceC0798c interfaceC0798cC = c((g) drawable);
                interfaceC0798cC.g(a(interfaceC0798cC.g(f6377a), dVar, resources));
                return drawable;
            }
            return drawable;
        } finally {
            if (p301v5.b.d()) {
                p301v5.b.b();
            }
        }
    }

    static Drawable e(Drawable drawable, d dVar) {
        try {
            if (p301v5.b.d()) {
                p301v5.b.a("WrappingUtils#maybeWrapWithRoundedOverlayColor");
            }
            if (drawable != null && dVar != null && dVar.k() == d.a.OVERLAY_COLOR) {
                l lVar = new l(drawable);
                b(lVar, dVar);
                lVar.y(dVar.f());
                return lVar;
            }
            return drawable;
        } finally {
            if (p301v5.b.d()) {
                p301v5.b.b();
            }
        }
    }

    static Drawable f(Drawable drawable, q qVar) {
        return g(drawable, qVar, null);
    }

    static Drawable g(Drawable drawable, q qVar, PointF pointF) {
        if (p301v5.b.d()) {
            p301v5.b.a("WrappingUtils#maybeWrapWithScaleType");
        }
        if (drawable == null || qVar == null) {
            if (p301v5.b.d()) {
                p301v5.b.b();
            }
            return drawable;
        }
        o oVar = new o(drawable, qVar);
        if (pointF != null) {
            oVar.B(pointF);
        }
        if (p301v5.b.d()) {
            p301v5.b.b();
        }
        return oVar;
    }

    static void h(i iVar) {
        iVar.c(false);
        iVar.j(0.0f);
        iVar.b(0, 0.0f);
        iVar.i(0.0f);
        iVar.n(false);
        iVar.m(false);
        iVar.k(j.o());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void i(InterfaceC0798c interfaceC0798c, d dVar, Resources resources) {
        InterfaceC0798c interfaceC0798cC = c(interfaceC0798c);
        Drawable drawableS = interfaceC0798cC.s();
        if (dVar == null || dVar.k() != d.a.BITMAP_ONLY) {
            if (drawableS instanceof i) {
                h((i) drawableS);
            }
        } else if (drawableS instanceof i) {
            b((i) drawableS, dVar);
        } else if (drawableS != 0) {
            interfaceC0798cC.g(f6377a);
            interfaceC0798cC.g(a(drawableS, dVar, resources));
        }
    }

    static void j(InterfaceC0798c interfaceC0798c, d dVar) {
        Drawable drawableS = interfaceC0798c.s();
        if (dVar == null || dVar.k() != d.a.OVERLAY_COLOR) {
            if (drawableS instanceof l) {
                Drawable drawable = f6377a;
                interfaceC0798c.g(((l) drawableS).v(drawable));
                drawable.setCallback(null);
                return;
            }
            return;
        }
        if (!(drawableS instanceof l)) {
            interfaceC0798c.g(e(interfaceC0798c.g(f6377a), dVar));
            return;
        }
        l lVar = (l) drawableS;
        b(lVar, dVar);
        lVar.y(dVar.f());
    }

    static o k(InterfaceC0798c interfaceC0798c, q qVar) {
        Drawable drawableF = f(interfaceC0798c.g(f6377a), qVar);
        interfaceC0798c.g(drawableF);
        p132j4.k.h(drawableF, "Parent has no child drawable!");
        return (o) drawableF;
    }
}
