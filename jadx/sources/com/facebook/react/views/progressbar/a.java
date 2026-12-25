package com.facebook.react.views.progressbar;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.facebook.react.AbstractC2079l;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends FrameLayout {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final C0413a f30451v = new C0413a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Integer f30452q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f30453r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f30454s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private double f30455t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ProgressBar f30456u;

    /* JADX INFO: renamed from: com.facebook.react.views.progressbar.a$a, reason: collision with other inner class name */
    private static final class C0413a {
        public /* synthetic */ C0413a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0413a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        n.g(context, "context");
        this.f30453r = true;
        this.f30454s = true;
    }

    private final void setColor(ProgressBar progressBar) {
        Drawable indeterminateDrawable = progressBar.isIndeterminate() ? progressBar.getIndeterminateDrawable() : progressBar.getProgressDrawable();
        if (indeterminateDrawable == null) {
            return;
        }
        Integer num = this.f30452q;
        if (num != null) {
            indeterminateDrawable.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN);
        } else {
            indeterminateDrawable.clearColorFilter();
        }
    }

    public final void a() {
        ProgressBar progressBar = this.f30456u;
        if (progressBar == null) {
            throw new JSApplicationIllegalArgumentException("setStyle() not called");
        }
        progressBar.setIndeterminate(this.f30453r);
        setColor(progressBar);
        progressBar.setProgress((int) (this.f30455t * ((double) 1000)));
        progressBar.setVisibility(this.f30454s ? 0 : 4);
    }

    public final boolean getAnimating$ReactAndroid_release() {
        return this.f30454s;
    }

    public final Integer getColor$ReactAndroid_release() {
        return this.f30452q;
    }

    public final boolean getIndeterminate$ReactAndroid_release() {
        return this.f30453r;
    }

    public final double getProgress$ReactAndroid_release() {
        return this.f30455t;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        n.g(accessibilityNodeInfo, "info");
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String str = (String) getTag(AbstractC2079l.f29612v);
        if (str != null) {
            accessibilityNodeInfo.setViewIdResourceName(str);
        }
    }

    public final void setAnimating$ReactAndroid_release(boolean z10) {
        this.f30454s = z10;
    }

    public final void setColor$ReactAndroid_release(Integer num) {
        this.f30452q = num;
    }

    public final void setIndeterminate$ReactAndroid_release(boolean z10) {
        this.f30453r = z10;
    }

    public final void setProgress$ReactAndroid_release(double d10) {
        this.f30455t = d10;
    }

    public final void setStyle$ReactAndroid_release(String str) {
        ReactProgressBarViewManager.Companion aVar = ReactProgressBarViewManager.INSTANCE;
        ProgressBar progressBarA = aVar.a(getContext(), aVar.b(str));
        progressBarA.setMax(1000);
        this.f30456u = progressBarA;
        removeAllViews();
        addView(this.f30456u, new ViewGroup.LayoutParams(-1, -1));
    }
}
