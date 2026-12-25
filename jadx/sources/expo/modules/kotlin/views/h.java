package expo.modules.kotlin.views;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.react.uimanager.C2088a;
import com.facebook.react.uimanager.InterfaceC2111l0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h extends LinearLayout {
    private final L9.c appContext;
    private final n shadowNodeProxy;
    private final boolean shouldUseAndroidLayout;
    private InterfaceC2111l0 stateWrapper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, L9.c cVar) {
        super(context);
        p026bb.n.g(context, "context");
        p026bb.n.g(cVar, "appContext");
        this.appContext = cVar;
        this.shadowNodeProxy = new n(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(h hVar) {
        hVar.measureAndLayout();
    }

    public void clipToPaddingBox(Canvas canvas) {
        p026bb.n.g(canvas, "canvas");
        if (getClipToPadding()) {
            C2088a.a(this, canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        p026bb.n.g(canvas, "canvas");
        clipToPaddingBox(canvas);
        super.dispatchDraw(canvas);
    }

    public final L9.c getAppContext() {
        return this.appContext;
    }

    public final n getShadowNodeProxy() {
        return this.shadowNodeProxy;
    }

    public boolean getShouldUseAndroidLayout() {
        return this.shouldUseAndroidLayout;
    }

    public final InterfaceC2111l0 getStateWrapper() {
        return this.stateWrapper;
    }

    public final void measureAndLayout() {
        measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
        layout(getLeft(), getTop(), getRight(), getBottom());
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        if (getShouldUseAndroidLayout()) {
            post(new Runnable() { // from class: expo.modules.kotlin.views.g
                @Override // java.lang.Runnable
                public final void run() {
                    h.b(this.f35029q);
                }
            });
        }
    }

    public final void setStateWrapper(InterfaceC2111l0 interfaceC2111l0) {
        this.stateWrapper = interfaceC2111l0;
    }
}
