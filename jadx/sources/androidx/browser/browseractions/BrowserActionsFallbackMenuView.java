package androidx.browser.browseractions;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import p211p.a;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class BrowserActionsFallbackMenuView extends LinearLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f21365q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f21366r;

    public BrowserActionsFallbackMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21365q = getResources().getDimensionPixelOffset(a.f41016b);
        this.f21366r = getResources().getDimensionPixelOffset(a.f41015a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(getResources().getDisplayMetrics().widthPixels - (this.f21365q * 2), this.f21366r), 1073741824), i11);
    }
}
