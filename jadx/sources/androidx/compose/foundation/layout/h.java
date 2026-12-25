package androidx.compose.foundation.layout;

import android.support.v4.media.session.b;
import androidx.compose.foundation.layout.h;
import androidx.compose.ui.platform.J0;
import kotlin.jvm.functions.Function1;
import p337y.D;
import p337y.E;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static final D d(float f10, float f11, float f12, float f13) {
        return new E(f10, f11, f12, f13, null);
    }

    public static /* synthetic */ D e(float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = K0.h.j(0);
        }
        if ((i10 & 2) != 0) {
            f11 = K0.h.j(0);
        }
        if ((i10 & 4) != 0) {
            f12 = K0.h.j(0);
        }
        if ((i10 & 8) != 0) {
            f13 = K0.h.j(0);
        }
        return d(f10, f11, f12, f13);
    }

    public static final androidx.compose.ui.e f(androidx.compose.ui.e eVar, final D d10) {
        return eVar.c(new PaddingValuesElement(d10, new Function1() { // from class: y.B
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                D d11 = d10;
                b.a(obj);
                return h.g(d11, null);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D g(D d10, J0 j10) {
        throw null;
    }

    public static final androidx.compose.ui.e h(androidx.compose.ui.e eVar, final float f10) {
        return eVar.c(new PaddingElement(f10, f10, f10, f10, true, new Function1() { // from class: y.C
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                float f11 = f10;
                b.a(obj);
                return h.k(f11, null);
            }
        }, null));
    }

    public static final androidx.compose.ui.e i(androidx.compose.ui.e eVar, final float f10, final float f11, final float f12, final float f13) {
        return eVar.c(new PaddingElement(f10, f11, f12, f13, true, new Function1() { // from class: y.A
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                float f14 = f10;
                float f15 = f11;
                float f16 = f12;
                float f17 = f13;
                b.a(obj);
                return h.l(f14, f15, f16, f17, null);
            }
        }, null));
    }

    public static /* synthetic */ androidx.compose.ui.e j(androidx.compose.ui.e eVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = K0.h.j(0);
        }
        if ((i10 & 2) != 0) {
            f11 = K0.h.j(0);
        }
        if ((i10 & 4) != 0) {
            f12 = K0.h.j(0);
        }
        if ((i10 & 8) != 0) {
            f13 = K0.h.j(0);
        }
        return i(eVar, f10, f11, f12, f13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D k(float f10, J0 j10) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D l(float f10, float f11, float f12, float f13, J0 j10) {
        throw null;
    }
}
