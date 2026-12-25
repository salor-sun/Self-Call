package com.facebook.react.uimanager;

import Na.AbstractC1199u;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.react.uimanager.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2088a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2088a f30168a = new C2088a();

    private C2088a() {
    }

    public static final void A(View view, float f10) {
        p026bb.n.g(view, "view");
        if (p176m6.a.c(view) != 2) {
            return;
        }
        f30168a.g(view).i(J.f29976a.b(f10));
    }

    public static final void a(View view, Canvas canvas) {
        RectF rectFA;
        float fB;
        float fB2;
        float fB3;
        p026bb.n.g(view, "view");
        p026bb.n.g(canvas, "canvas");
        if (!Q5.b.l()) {
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            p204o6.d dVarK = f30168a.k(view);
            if (dVarK == null) {
                canvas.clipRect(rect);
                return;
            }
            Path pathP = dVarK.p();
            if (pathP != null) {
                pathP.offset(rect.left, rect.top);
                canvas.clipPath(pathP);
                return;
            } else {
                RectF rectFQ = dVarK.q();
                p026bb.n.f(rectFQ, "getPaddingBoxRect(...)");
                rectFQ.offset(rect.left, rect.top);
                canvas.clipRect(rectFQ);
                return;
            }
        }
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        C2088a c2088a = f30168a;
        p204o6.e eVarL = c2088a.l(view);
        if (eVarL == null) {
            canvas.clipRect(rect2);
            return;
        }
        RectF rectF = new RectF();
        p260s6.c cVarC = eVarL.c();
        if (cVarC != null) {
            int layoutDirection = eVarL.getLayoutDirection();
            Context context = view.getContext();
            p026bb.n.f(context, "getContext(...)");
            rectFA = cVarC.a(layoutDirection, context);
        } else {
            rectFA = null;
        }
        float f10 = eVarL.getBounds().left;
        float fB4 = 0.0f;
        if (rectFA != null) {
            fB = J.f29976a.b(rectFA.left);
        } else {
            fB = 0.0f;
        }
        rectF.left = f10 + fB;
        float f11 = eVarL.getBounds().top;
        if (rectFA != null) {
            fB2 = J.f29976a.b(rectFA.top);
        } else {
            fB2 = 0.0f;
        }
        rectF.top = f11 + fB2;
        float f12 = eVarL.getBounds().right;
        if (rectFA != null) {
            fB3 = J.f29976a.b(rectFA.right);
        } else {
            fB3 = 0.0f;
        }
        rectF.right = f12 - fB3;
        float f13 = eVarL.getBounds().bottom;
        if (rectFA != null) {
            fB4 = J.f29976a.b(rectFA.bottom);
        }
        rectF.bottom = f13 - fB4;
        p260s6.e eVarD = eVarL.d();
        if (eVarD == null || !eVarD.c()) {
            rectF.offset(rect2.left, rect2.top);
            canvas.clipRect(rectF);
        } else {
            Path pathB = c2088a.b(view, eVarL, rectF, rectFA);
            pathB.offset(rect2.left, rect2.top);
            canvas.clipPath(pathB);
        }
    }

    private final Path b(View view, p204o6.e eVar, RectF rectF, RectF rectF2) {
        p260s6.k kVarD;
        p260s6.l lVarA;
        p260s6.l lVarA2;
        p260s6.l lVarB;
        p260s6.l lVarB2;
        p260s6.l lVarD;
        p260s6.l lVarD2;
        p260s6.l lVarC;
        p260s6.l lVarC2;
        p260s6.e eVarD = eVar.d();
        if (eVarD != null) {
            int layoutDirection = eVar.getLayoutDirection();
            Context context = view.getContext();
            p026bb.n.f(context, "getContext(...)");
            kVarD = eVarD.d(layoutDirection, context, J.g(eVar.getBounds().width()), J.g(eVar.getBounds().height()));
        } else {
            kVarD = null;
        }
        Path path = new Path();
        path.addRoundRect(rectF, new float[]{m((kVarD == null || (lVarC2 = kVarD.c()) == null) ? null : Float.valueOf(J.f29976a.b(lVarC2.a())), rectF2 != null ? Float.valueOf(J.f29976a.b(rectF2.left)) : null), m((kVarD == null || (lVarC = kVarD.c()) == null) ? null : Float.valueOf(J.f29976a.b(lVarC.b())), rectF2 != null ? Float.valueOf(J.f29976a.b(rectF2.top)) : null), m((kVarD == null || (lVarD2 = kVarD.d()) == null) ? null : Float.valueOf(J.f29976a.b(lVarD2.a())), rectF2 != null ? Float.valueOf(J.f29976a.b(rectF2.right)) : null), m((kVarD == null || (lVarD = kVarD.d()) == null) ? null : Float.valueOf(J.f29976a.b(lVarD.b())), rectF2 != null ? Float.valueOf(J.f29976a.b(rectF2.top)) : null), m((kVarD == null || (lVarB2 = kVarD.b()) == null) ? null : Float.valueOf(J.f29976a.b(lVarB2.a())), rectF2 != null ? Float.valueOf(J.f29976a.b(rectF2.right)) : null), m((kVarD == null || (lVarB = kVarD.b()) == null) ? null : Float.valueOf(J.f29976a.b(lVarB.b())), rectF2 != null ? Float.valueOf(J.f29976a.b(rectF2.bottom)) : null), m((kVarD == null || (lVarA2 = kVarD.a()) == null) ? null : Float.valueOf(J.f29976a.b(lVarA2.a())), rectF2 != null ? Float.valueOf(J.f29976a.b(rectF2.left)) : null), m((kVarD == null || (lVarA = kVarD.a()) == null) ? null : Float.valueOf(J.f29976a.b(lVarA.b())), rectF2 != null ? Float.valueOf(J.f29976a.b(rectF2.bottom)) : null)}, Path.Direction.CW);
        return path;
    }

    private final p204o6.a c(View view) {
        p204o6.e eVarF = f(view);
        p204o6.a aVarA = eVarF.a();
        if (aVarA != null) {
            return aVarA;
        }
        Context context = view.getContext();
        p026bb.n.f(context, "getContext(...)");
        p204o6.a aVar = new p204o6.a(context, eVarF.d(), eVarF.c());
        view.setBackground(eVarF.l(aVar));
        return aVar;
    }

    private final p204o6.b d(View view) {
        p204o6.e eVarF = f(view);
        p204o6.b bVarB = eVarF.b();
        if (bVarB != null) {
            return bVarB;
        }
        Context context = view.getContext();
        p026bb.n.f(context, "getContext(...)");
        p260s6.e eVarD = eVarF.d();
        p204o6.b bVar = new p204o6.b(context, new C2109k0(0.0f), eVarD, eVarF.c(), p260s6.f.SOLID);
        view.setBackground(eVarF.m(bVar));
        return bVar;
    }

    private final p204o6.d e(View view) {
        p204o6.e eVarF = f(view);
        p204o6.d dVarE = eVarF.e();
        if (dVarE != null) {
            return dVarE;
        }
        p204o6.d dVar = new p204o6.d(view.getContext());
        view.setBackground(eVarF.n(dVar));
        return dVar;
    }

    private final p204o6.e f(View view) {
        if (view.getBackground() instanceof p204o6.e) {
            Drawable background = view.getBackground();
            p026bb.n.e(background, "null cannot be cast to non-null type com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable");
            return (p204o6.e) background;
        }
        Context context = view.getContext();
        p026bb.n.f(context, "getContext(...)");
        p204o6.e eVar = new p204o6.e(context, view.getBackground(), null, null, null, null, null, null, null, null, null, 2044, null);
        view.setBackground(eVar);
        return eVar;
    }

    private final p204o6.h g(View view) {
        p204o6.e eVarF = f(view);
        p204o6.h hVarI = eVarF.i();
        if (hVarI != null) {
            return hVarI;
        }
        p260s6.e eVarD = Q5.b.l() ? eVarF.d() : e(view).h();
        Context context = view.getContext();
        p026bb.n.f(context, "getContext(...)");
        p204o6.h hVar = new p204o6.h(context, eVarD, -16777216, 0.0f, p260s6.p.SOLID, 0.0f);
        view.setBackground(eVarF.p(hVar));
        return hVar;
    }

    private final p204o6.a h(View view) {
        p204o6.e eVarL = l(view);
        if (eVarL != null) {
            return eVarL.a();
        }
        return null;
    }

    public static final Integer i(View view) {
        p026bb.n.g(view, "view");
        if (Q5.b.l()) {
            p204o6.a aVarH = f30168a.h(view);
            if (aVarH != null) {
                return Integer.valueOf(aVarH.b());
            }
            return null;
        }
        p204o6.d dVarK = f30168a.k(view);
        if (dVarK != null) {
            return Integer.valueOf(dVarK.k());
        }
        return null;
    }

    public static final A j(View view, p260s6.d dVar) {
        p260s6.e eVarH;
        p260s6.e eVarD;
        p026bb.n.g(view, "view");
        p026bb.n.g(dVar, "corner");
        if (Q5.b.l()) {
            p204o6.e eVarL = f30168a.l(view);
            if (eVarL == null || (eVarD = eVarL.d()) == null) {
                return null;
            }
            return eVarD.b(dVar);
        }
        p204o6.d dVarK = f30168a.k(view);
        if (dVarK == null || (eVarH = dVarK.h()) == null) {
            return null;
        }
        return eVarH.b(dVar);
    }

    private final p204o6.d k(View view) {
        p204o6.e eVarL = l(view);
        if (eVarL != null) {
            return eVarL.e();
        }
        return null;
    }

    private final p204o6.e l(View view) {
        Drawable background = view.getBackground();
        if (background instanceof p204o6.e) {
            return (p204o6.e) background;
        }
        return null;
    }

    private final float m(Float f10, Float f11) {
        return p111hb.g.d((f10 != null ? f10.floatValue() : 0.0f) - (f11 != null ? f11.floatValue() : 0.0f), 0.0f);
    }

    public static final void n(View view) {
        p026bb.n.g(view, "view");
        if (view.getBackground() instanceof p204o6.e) {
            Drawable background = view.getBackground();
            p026bb.n.e(background, "null cannot be cast to non-null type com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable");
            view.setBackground(((p204o6.e) background).g());
        }
    }

    public static final void o(View view, Integer num) {
        p026bb.n.g(view, "view");
        if ((num == null || num.intValue() == 0) && !(view.getBackground() instanceof p204o6.e)) {
            return;
        }
        if (Q5.b.l()) {
            f30168a.c(view).d(num != null ? num.intValue() : 0);
        } else {
            f30168a.e(view).C(num != null ? num.intValue() : 0);
        }
    }

    public static final void p(View view, List list) {
        p026bb.n.g(view, "view");
        if (Q5.b.l()) {
            f30168a.c(view).e(list);
        } else {
            f30168a.e(view).v(list);
        }
    }

    public static final void q(View view, p260s6.o oVar, Integer num) {
        p026bb.n.g(view, "view");
        p026bb.n.g(oVar, "edge");
        if (Q5.b.l()) {
            f30168a.d(view).o(oVar, num);
        } else {
            f30168a.e(view).x(oVar.g(), num);
        }
    }

    public static final void r(View view, p260s6.d dVar, A a10) {
        p026bb.n.g(view, "view");
        p026bb.n.g(dVar, "corner");
        C2088a c2088a = f30168a;
        p204o6.e eVarF = c2088a.f(view);
        p260s6.e eVarD = eVarF.d();
        if (eVarD == null) {
            eVarD = new p260s6.e(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        }
        eVarF.k(eVarD);
        p260s6.e eVarD2 = eVarF.d();
        if (eVarD2 != null) {
            eVarD2.e(dVar, a10);
        }
        if (Q5.b.l()) {
            if (view instanceof ImageView) {
                c2088a.c(view);
            }
            p204o6.a aVarA = eVarF.a();
            if (aVarA != null) {
                aVarA.g(eVarF.d());
            }
            p204o6.b bVarB = eVarF.b();
            if (bVarB != null) {
                bVarB.q(eVarF.d());
            }
            p204o6.a aVarA2 = eVarF.a();
            if (aVarA2 != null) {
                aVarA2.invalidateSelf();
            }
            p204o6.b bVarB2 = eVarF.b();
            if (bVarB2 != null) {
                bVarB2.invalidateSelf();
            }
        } else {
            c2088a.e(view).z(dVar, a10);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            List listH = eVarF.h();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listH) {
                if (obj instanceof p204o6.i) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((p204o6.i) it.next()).c(eVarF.d());
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            List listF = eVarF.f();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listF) {
                if (obj2 instanceof p204o6.f) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((p204o6.f) it2.next()).e(eVarF.d());
            }
        }
        p204o6.h hVarI = eVarF.i();
        if (hVarI != null) {
            hVarI.e(eVarF.d());
        }
        eVarF.invalidateSelf();
    }

    public static final void s(View view, p260s6.f fVar) {
        p026bb.n.g(view, "view");
        if (Q5.b.l()) {
            f30168a.d(view).r(fVar);
        } else {
            f30168a.e(view).A(fVar);
        }
    }

    public static final void t(View view, p260s6.o oVar, Float f10) {
        p026bb.n.g(view, "view");
        p026bb.n.g(oVar, "edge");
        C2088a c2088a = f30168a;
        p204o6.e eVarF = c2088a.f(view);
        p260s6.c cVarC = eVarF.c();
        if (cVarC == null) {
            cVarC = new p260s6.c();
        }
        eVarF.j(cVarC);
        p260s6.c cVarC2 = eVarF.c();
        if (cVarC2 != null) {
            cVarC2.b(oVar, f10);
        }
        if (Q5.b.l()) {
            c2088a.d(view).s(oVar.g(), f10 != null ? J.f29976a.b(f10.floatValue()) : Float.NaN);
            p204o6.a aVarA = eVarF.a();
            if (aVarA != null) {
                aVarA.f(eVarF.c());
            }
            p204o6.b bVarB = eVarF.b();
            if (bVarB != null) {
                bVarB.p(eVarF.c());
            }
            p204o6.a aVarA2 = eVarF.a();
            if (aVarA2 != null) {
                aVarA2.invalidateSelf();
            }
            p204o6.b bVarB2 = eVarF.b();
            if (bVarB2 != null) {
                bVarB2.invalidateSelf();
            }
        } else {
            c2088a.e(view).B(oVar.g(), f10 != null ? J.f29976a.b(f10.floatValue()) : Float.NaN);
        }
        p260s6.c cVarC3 = eVarF.c();
        if (cVarC3 == null) {
            cVarC3 = new p260s6.c();
        }
        eVarF.j(cVarC3);
        p260s6.c cVarC4 = eVarF.c();
        if (cVarC4 != null) {
            cVarC4.b(oVar, f10);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            List listF = eVarF.f();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listF) {
                if (obj instanceof p204o6.f) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((p204o6.f) it.next()).d(eVarF.c());
            }
        }
    }

    public static final void u(View view, ReadableArray readableArray) {
        p026bb.n.g(view, "view");
        if (readableArray == null) {
            v(view, AbstractC1199u.l());
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = readableArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            s6.g.a aVar = p260s6.g.f42890g;
            ReadableMap map = readableArray.getMap(i10);
            Context context = view.getContext();
            p026bb.n.f(context, "getContext(...)");
            p260s6.g gVarA = aVar.a(map, context);
            if (gVarA == null) {
                throw new IllegalStateException("Required value was null.");
            }
            arrayList.add(gVarA);
        }
        v(view, arrayList);
    }

    public static final void v(View view, List list) {
        p026bb.n.g(view, "view");
        p026bb.n.g(list, "shadows");
        if (p176m6.a.c(view) != 2) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        p204o6.e eVarF = f30168a.f(view);
        p260s6.c cVarC = eVarF.c();
        p260s6.e eVarD = eVarF.d();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p260s6.g gVar = (p260s6.g) it.next();
            float fD = gVar.d();
            float fE = gVar.e();
            Integer numB = gVar.b();
            int iIntValue = numB != null ? numB.intValue() : -16777216;
            Float fA = gVar.a();
            float fFloatValue = fA != null ? fA.floatValue() : 0.0f;
            Float f10 = gVar.f();
            float fFloatValue2 = f10 != null ? f10.floatValue() : 0.0f;
            Boolean boolC = gVar.c();
            boolean zBooleanValue = boolC != null ? boolC.booleanValue() : false;
            if (zBooleanValue && Build.VERSION.SDK_INT >= 29) {
                Context context = view.getContext();
                p026bb.n.f(context, "getContext(...)");
                arrayList.add(new p204o6.f(context, iIntValue, fD, fE, fFloatValue, fFloatValue2, cVarC, eVarD));
            } else if (!zBooleanValue && Build.VERSION.SDK_INT >= 28) {
                Context context2 = view.getContext();
                p026bb.n.f(context2, "getContext(...)");
                arrayList2.add(new p204o6.i(context2, iIntValue, fD, fE, fFloatValue, fFloatValue2, eVarD));
            }
        }
        view.setBackground(f30168a.f(view).q(arrayList2, arrayList));
    }

    public static final void w(View view, Drawable drawable) {
        p026bb.n.g(view, "view");
        if (Q5.b.l()) {
            f30168a.f(view).o(drawable);
        } else {
            view.setBackground(f30168a.f(view).o(drawable));
        }
    }

    public static final void x(View view, Integer num) {
        p026bb.n.g(view, "view");
        if (p176m6.a.c(view) != 2) {
            return;
        }
        p204o6.h hVarG = f30168a.g(view);
        if (num != null) {
            hVarG.f(num.intValue());
        }
    }

    public static final void y(View view, float f10) {
        p026bb.n.g(view, "view");
        if (p176m6.a.c(view) != 2) {
            return;
        }
        f30168a.g(view).g(J.f29976a.b(f10));
    }

    public static final void z(View view, p260s6.p pVar) {
        p026bb.n.g(view, "view");
        if (p176m6.a.c(view) != 2) {
            return;
        }
        p204o6.h hVarG = f30168a.g(view);
        if (pVar != null) {
            hVarG.h(pVar);
        }
    }
}
