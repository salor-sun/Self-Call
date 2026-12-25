package F;

import G.InterfaceC0838m;
import G.c2;
import Ma.D;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.platform.N;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e {
    public /* synthetic */ d(boolean z10, float f10, c2 c2Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, f10, c2Var);
    }

    private final ViewGroup d(InterfaceC0838m interfaceC0838m, int i10) {
        interfaceC0838m.B(601470064);
        Object objR = interfaceC0838m.R(N.h());
        while (!(objR instanceof ViewGroup)) {
            ViewParent parent = ((View) objR).getParent();
            if (!(parent instanceof View)) {
                throw new IllegalArgumentException(("Couldn't find a valid parent for " + objR + ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?").toString());
            }
            p026bb.n.f(parent, "parent");
            objR = parent;
        }
        ViewGroup viewGroup = (ViewGroup) objR;
        interfaceC0838m.V();
        return viewGroup;
    }

    @Override // F.e
    public l c(p309w.i iVar, boolean z10, float f10, c2 c2Var, c2 c2Var2, InterfaceC0838m interfaceC0838m, int i10) {
        View iVar2;
        p026bb.n.g(iVar, "interactionSource");
        p026bb.n.g(c2Var, "color");
        p026bb.n.g(c2Var2, "rippleAlpha");
        interfaceC0838m.B(1643266907);
        ViewGroup viewGroupD = d(interfaceC0838m, (i10 >> 15) & 14);
        if (viewGroupD.isInEditMode()) {
            interfaceC0838m.B(1643267309);
            interfaceC0838m.B(-3686552);
            boolean zW = interfaceC0838m.W(iVar) | interfaceC0838m.W(this);
            Object objC = interfaceC0838m.C();
            if (zW || objC == InterfaceC0838m.f5942a.a()) {
                b bVar = new b(z10, f10, c2Var, c2Var2, null);
                interfaceC0838m.u(bVar);
                objC = bVar;
            }
            interfaceC0838m.V();
            b bVar2 = (b) objC;
            interfaceC0838m.V();
            interfaceC0838m.V();
            return bVar2;
        }
        interfaceC0838m.B(1643267473);
        interfaceC0838m.V();
        int childCount = viewGroupD.getChildCount();
        if (childCount <= 0) {
            iVar2 = null;
            break;
        }
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            iVar2 = viewGroupD.getChildAt(i11);
            if (iVar2 instanceof i) {
                break;
            }
            if (i12 >= childCount) {
                iVar2 = null;
                break;
            }
            i11 = i12;
        }
        if (iVar2 == null) {
            Context context = viewGroupD.getContext();
            p026bb.n.f(context, "view.context");
            iVar2 = new i(context);
            viewGroupD.addView(iVar2);
            D d10 = D.f10906a;
        }
        interfaceC0838m.B(-3686095);
        boolean zW2 = interfaceC0838m.W(iVar) | interfaceC0838m.W(this) | interfaceC0838m.W(iVar2);
        Object objC2 = interfaceC0838m.C();
        if (zW2 || objC2 == InterfaceC0838m.f5942a.a()) {
            a aVar = new a(z10, f10, c2Var, c2Var2, (i) iVar2, null);
            interfaceC0838m.u(aVar);
            objC2 = aVar;
        }
        interfaceC0838m.V();
        a aVar2 = (a) objC2;
        interfaceC0838m.V();
        return aVar2;
    }

    private d(boolean z10, float f10, c2 c2Var) {
        super(z10, f10, c2Var, null);
    }
}
