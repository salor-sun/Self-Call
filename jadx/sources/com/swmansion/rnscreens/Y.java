package com.swmansion.rnscreens;

import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
public final class Y extends AbstractC2309f {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f33494w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f33495x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f33496y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private a f33497z;

    public enum a {
        LEFT,
        CENTER,
        RIGHT,
        BACK,
        SEARCH_BAR;


        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f33504w = Ta.a.a(a());
    }

    public Y(ReactContext reactContext) {
        super(reactContext);
        this.f33497z = a.RIGHT;
    }

    public final W getConfig() {
        ViewParent parent = getParent();
        C2307d c2307d = parent instanceof C2307d ? (C2307d) parent : null;
        if (c2307d != null) {
            return c2307d.getConfig();
        }
        return null;
    }

    public final a getType() {
        return this.f33497z;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (z10) {
            int i14 = i12 - i10;
            int i15 = i13 - i11;
            if (this.f33496y) {
                b(i14, i15, i10, i11);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) == 1073741824 && View.MeasureSpec.getMode(i11) == 1073741824) {
            this.f33494w = View.MeasureSpec.getSize(i10);
            this.f33495x = View.MeasureSpec.getSize(i11);
            this.f33496y = true;
            Object parent = getParent();
            if (parent != null) {
                forceLayout();
                ((View) parent).requestLayout();
            }
        }
        setMeasuredDimension(this.f33494w, this.f33495x);
    }

    public final void setType(a aVar) {
        p026bb.n.g(aVar, "<set-?>");
        this.f33497z = aVar;
    }
}
