package p061e3;

import Gc.l;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import p026bb.E;
import p075f3.C2400g;
import p075f3.I;
import p075f3.InterfaceC2411s;
import p103h3.b;
import p103h3.g;
import p103h3.h;
import p103h3.n;
import p145k3.a;
import p145k3.e;
import p229q3.d;
import p229q3.f;
import p336xc.V;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {
    public static final h.a a(h.a aVar, v.a aVar2) {
        aVar.k(new a(), E.b(Uri.class));
        aVar.k(new e(), E.b(Integer.class));
        aVar.j(new p131j3.a(), E.b(C.class));
        aVar.h(new p103h3.a.C0483a(), E.b(C.class));
        aVar.h(new g.a(), E.b(C.class));
        aVar.h(new n.a(), E.b(C.class));
        aVar.h(new h.a(), E.b(Drawable.class));
        aVar.h(new b.a(), E.b(Bitmap.class));
        Gc.h hVarB = l.b(t.b(aVar2), 0, 2, null);
        if (b(aVar2)) {
            aVar.g(new I.a(hVarB));
        }
        aVar.g(new C2400g.c(hVarB, t.a(aVar2)));
        return aVar;
    }

    private static final boolean b(v.a aVar) {
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        InterfaceC2411s interfaceC2411sA = t.a(aVar);
        return p026bb.n.c(interfaceC2411sA, InterfaceC2411s.f35471c) || p026bb.n.c(interfaceC2411sA, InterfaceC2411s.f35472d);
    }

    public static final d c(f fVar, V v10) {
        fVar.y();
        return new p229q3.n(v10);
    }
}
