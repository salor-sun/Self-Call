package p337y;

import androidx.compose.ui.layout.m;
import p170m0.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class F {
    public static final v a(I i10) {
        if (i10 != null) {
            return i10.a();
        }
        return null;
    }

    public static final boolean b(I i10) {
        if (i10 != null) {
            return i10.b();
        }
        return true;
    }

    public static final I c(m mVar) {
        Object objB = mVar.b();
        if (objB instanceof I) {
            return (I) objB;
        }
        return null;
    }

    public static final I d(g gVar) {
        Object objB = gVar.b();
        if (objB instanceof I) {
            return (I) objB;
        }
        return null;
    }

    public static final float e(I i10) {
        if (i10 != null) {
            return i10.d();
        }
        return 0.0f;
    }

    public static final boolean f(I i10) {
        v vVarA = a(i10);
        if (vVarA != null) {
            return vVarA.c();
        }
        return false;
    }
}
