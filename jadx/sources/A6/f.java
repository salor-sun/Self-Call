package A6;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends ClickableSpan implements i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f166q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f167r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f168s;

    public f(int i10) {
        this.f166q = i10;
    }

    public final void a(int i10) {
        this.f168s = i10;
    }

    public final void b(boolean z10) {
        this.f167r = z10;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        p026bb.n.g(view, "view");
        Context context = view.getContext();
        p026bb.n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        EventDispatcher eventDispatcherC = C2121q0.c(reactContext, this.f166q);
        if (eventDispatcherC != null) {
            eventDispatcherC.d(new com.facebook.react.views.view.i(C2121q0.e(reactContext), this.f166q));
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        p026bb.n.g(textPaint, "ds");
        if (this.f167r) {
            textPaint.bgColor = this.f168s;
        }
    }
}
