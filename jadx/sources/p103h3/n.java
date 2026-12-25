package p103h3;

import Ma.g;
import Na.AbstractC1199u;
import Qa.e;
import Wc.K;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import p061e3.C;
import p061e3.D;
import p061e3.r;
import p075f3.EnumC2403j;
import p075f3.x;
import p075f3.y;
import p229q3.i;
import p229q3.o;
import p243r3.c;
import p308vc.q;
import p313w3.AbstractC3093d;
import p313w3.F;
import p313w3.u;

/* JADX INFO: loaded from: classes.dex */
public final class n implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f37081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f37082b;

    public static final class a implements j.a {
        private final boolean c(C c10) {
            return p026bb.n.c(c10.c(), "android.resource");
        }

        @Override // h3.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(C c10, o oVar, r rVar) {
            if (c(c10)) {
                return new n(c10, oVar);
            }
            return null;
        }
    }

    public n(C c10, o oVar) {
        this.f37081a = c10;
        this.f37082b = oVar;
    }

    private final Void b(C c10) {
        throw new IllegalStateException("Invalid android.resource URI: " + c10);
    }

    @Override // p103h3.j
    public Object a(e eVar) {
        Integer numN;
        String strA = this.f37081a.a();
        if (strA != null) {
            if (q.i0(strA)) {
                strA = null;
            }
            if (strA != null) {
                String str = (String) AbstractC1199u.x0(D.f(this.f37081a));
                if (str == null || (numN = q.n(str)) == null) {
                    b(this.f37081a);
                    throw new g();
                }
                int iIntValue = numN.intValue();
                Context contextC = this.f37082b.c();
                Resources resources = p026bb.n.c(strA, contextC.getPackageName()) ? contextC.getResources() : contextC.getPackageManager().getResourcesForApplication(strA);
                TypedValue typedValue = new TypedValue();
                resources.getValue(iIntValue, typedValue, true);
                String strB = u.f44927a.b(typedValue.string.toString());
                if (!p026bb.n.c(strB, "text/xml")) {
                    TypedValue typedValue2 = new TypedValue();
                    return new o(x.a(K.d(K.l(resources.openRawResource(iIntValue, typedValue2))), this.f37082b.g(), new y(strA, iIntValue, typedValue2.density)), strB, EnumC2403j.DISK);
                }
                Drawable drawableC = p026bb.n.c(strA, contextC.getPackageName()) ? AbstractC3093d.c(contextC, iIntValue) : AbstractC3093d.f(contextC, resources, iIntValue);
                boolean zH = F.h(drawableC);
                if (zH) {
                    drawableC = new BitmapDrawable(contextC.getResources(), p313w3.g.f44903a.a(drawableC, i.g(this.f37082b), this.f37082b.k(), this.f37082b.j(), this.f37082b.i() == c.INEXACT));
                }
                return new l(p061e3.u.c(drawableC), zH, EnumC2403j.DISK);
            }
        }
        b(this.f37081a);
        throw new g();
    }
}
