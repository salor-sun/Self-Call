package androidx.media3.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SubtitleView extends FrameLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List f25327q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private T2.a f25328r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f25329s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f25330t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f25331u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f25332v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f25333w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f25334x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private a f25335y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View f25336z;

    interface a {
        void a(List list, T2.a aVar, float f10, int i10, float f11);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25327q = Collections.EMPTY_LIST;
        this.f25328r = T2.a.f16660g;
        this.f25329s = 0;
        this.f25330t = 0.0533f;
        this.f25331u = 0.08f;
        this.f25332v = true;
        this.f25333w = true;
        androidx.media3.ui.a aVar = new androidx.media3.ui.a(context);
        this.f25335y = aVar;
        this.f25336z = aVar;
        addView(aVar);
        this.f25334x = 1;
    }

    private F1.a a(F1.a aVar) {
        F1.a.b bVarA = aVar.a();
        if (!this.f25332v) {
            i.c(bVarA);
        } else if (!this.f25333w) {
            i.d(bVarA);
        }
        return bVarA.a();
    }

    private void c(int i10, float f10) {
        this.f25329s = i10;
        this.f25330t = f10;
        d();
    }

    private void d() {
        this.f25335y.a(getCuesWithStylingPreferencesApplied(), this.f25328r, this.f25330t, this.f25329s, this.f25331u);
    }

    private List<F1.a> getCuesWithStylingPreferencesApplied() {
        if (this.f25332v && this.f25333w) {
            return this.f25327q;
        }
        ArrayList arrayList = new ArrayList(this.f25327q.size());
        for (int i10 = 0; i10 < this.f25327q.size(); i10++) {
            arrayList.add(a((F1.a) this.f25327q.get(i10)));
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private T2.a getUserCaptionStyle() {
        if (isInEditMode()) {
            return T2.a.f16660g;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? T2.a.f16660g : T2.a.a(captioningManager.getUserStyle());
    }

    private <T extends View & a> void setView(T t10) {
        removeView(this.f25336z);
        View view = this.f25336z;
        if (view instanceof j) {
            ((j) view).g();
        }
        this.f25336z = t10;
        this.f25335y = t10;
        addView(t10);
    }

    public void b(float f10, boolean z10) {
        c(z10 ? 1 : 0, f10);
    }

    public void setApplyEmbeddedFontSizes(boolean z10) {
        this.f25333w = z10;
        d();
    }

    public void setApplyEmbeddedStyles(boolean z10) {
        this.f25332v = z10;
        d();
    }

    public void setBottomPaddingFraction(float f10) {
        this.f25331u = f10;
        d();
    }

    public void setCues(List<F1.a> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.f25327q = list;
        d();
    }

    public void setFractionalTextSize(float f10) {
        b(f10, false);
    }

    public void setStyle(T2.a aVar) {
        this.f25328r = aVar;
        d();
    }

    public void setViewType(int i10) {
        if (this.f25334x == i10) {
            return;
        }
        if (i10 == 1) {
            setView(new androidx.media3.ui.a(getContext()));
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException();
            }
            setView(new j(getContext()));
        }
        this.f25334x = i10;
    }
}
