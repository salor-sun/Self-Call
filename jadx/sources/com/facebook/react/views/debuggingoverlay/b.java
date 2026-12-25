package com.facebook.react.views.debuggingoverlay;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends View {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Paint f30358q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final HashMap f30359r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final HashMap f30360s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Paint f30361t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List f30362u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context);
        n.g(context, "context");
        Paint paint = new Paint();
        this.f30358q = paint;
        this.f30359r = new HashMap();
        this.f30360s = new HashMap();
        Paint paint2 = new Paint();
        this.f30361t = paint2;
        this.f30362u = new ArrayList();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(6.0f);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-859248897);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(b bVar, int i10) {
        bVar.f30359r.remove(Integer.valueOf(i10));
        bVar.f30360s.remove(Integer.valueOf(i10));
        bVar.invalidate();
    }

    public final void b() {
        this.f30362u.clear();
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        n.g(canvas, "canvas");
        super.onDraw(canvas);
        for (Object obj : this.f30359r.values()) {
            n.f(obj, "next(...)");
            c cVar = (c) obj;
            this.f30358q.setColor(cVar.a());
            canvas.drawRect(cVar.c(), this.f30358q);
            final int iB = cVar.b();
            Runnable runnable = new Runnable() { // from class: com.facebook.react.views.debuggingoverlay.a
                @Override // java.lang.Runnable
                public final void run() {
                    b.c(this.f30356q, iB);
                }
            };
            if (!this.f30360s.containsKey(Integer.valueOf(iB))) {
                this.f30360s.put(Integer.valueOf(iB), runnable);
                UiThreadUtil.runOnUiThread(runnable, 2000L);
            }
        }
        Iterator it = this.f30362u.iterator();
        while (it.hasNext()) {
            canvas.drawRect((RectF) it.next(), this.f30361t);
        }
    }

    public final void setHighlightedElementsRectangles(List<RectF> list) {
        n.g(list, "elementsRectangles");
        this.f30362u = list;
        invalidate();
    }

    public final void setTraceUpdates(List<c> list) {
        n.g(list, "traceUpdates");
        for (c cVar : list) {
            int iB = cVar.b();
            if (this.f30360s.containsKey(Integer.valueOf(iB))) {
                Runnable runnable = (Runnable) this.f30360s.get(Integer.valueOf(iB));
                if (runnable != null) {
                    UiThreadUtil.removeOnUiThread(runnable);
                }
                this.f30360s.remove(Integer.valueOf(iB));
            }
            this.f30359r.put(Integer.valueOf(iB), cVar);
        }
        invalidate();
    }
}
