package com.swmansion.gesturehandler.react;

import A8.D;
import A8.v;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.uimanager.K;
import com.facebook.react.uimanager.U;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements D {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33392a;

        static {
            int[] iArr = new int[K.values().length];
            try {
                iArr[K.BOX_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[K.BOX_NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[K.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[K.AUTO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f33392a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // A8.D
    public v a(View view) {
        p026bb.n.g(view, "view");
        K pointerEvents = view instanceof U ? ((U) view).getPointerEvents() : K.AUTO;
        if (!view.isEnabled()) {
            if (pointerEvents == K.AUTO) {
                return v.BOX_NONE;
            }
            if (pointerEvents == K.BOX_ONLY) {
                return v.NONE;
            }
        }
        int i10 = a.f33392a[pointerEvents.ordinal()];
        if (i10 == 1) {
            return v.BOX_ONLY;
        }
        if (i10 == 2) {
            return v.BOX_NONE;
        }
        if (i10 == 3) {
            return v.NONE;
        }
        if (i10 == 4) {
            return v.AUTO;
        }
        throw new Ma.n();
    }

    @Override // A8.D
    public boolean b(ViewGroup viewGroup) {
        p026bb.n.g(viewGroup, "view");
        if (viewGroup.getClipChildren()) {
            return true;
        }
        if (viewGroup instanceof com.facebook.react.views.scroll.h) {
            return !p026bb.n.c(((com.facebook.react.views.scroll.h) viewGroup).getOverflow(), "visible");
        }
        if (viewGroup instanceof com.facebook.react.views.scroll.g) {
            return !p026bb.n.c(((com.facebook.react.views.scroll.g) viewGroup).getOverflow(), "visible");
        }
        if (viewGroup instanceof com.facebook.react.views.view.g) {
            return p026bb.n.c(((com.facebook.react.views.view.g) viewGroup).getOverflow(), "hidden");
        }
        return false;
    }

    @Override // A8.D
    public View c(ViewGroup viewGroup, int i10) {
        p026bb.n.g(viewGroup, "parent");
        if (viewGroup instanceof com.facebook.react.views.view.g) {
            View childAt = viewGroup.getChildAt(((com.facebook.react.views.view.g) viewGroup).a(i10));
            p026bb.n.d(childAt);
            return childAt;
        }
        View childAt2 = viewGroup.getChildAt(i10);
        p026bb.n.d(childAt2);
        return childAt2;
    }
}
