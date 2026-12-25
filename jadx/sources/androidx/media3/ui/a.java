package androidx.media3.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class a extends View implements SubtitleView.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f25353q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List f25354r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f25355s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f25356t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private T2.a f25357u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f25358v;

    public a(Context context) {
        this(context, null);
    }

    private static F1.a b(F1.a aVar) {
        F1.a.b bVarP = aVar.a().k(-3.4028235E38f).l(Integer.MIN_VALUE).p(null);
        if (aVar.f5016f == 0) {
            bVarP.h(1.0f - aVar.f5015e, 0);
        } else {
            bVarP.h((-aVar.f5015e) - 1.0f, 1);
        }
        int i10 = aVar.f5017g;
        if (i10 == 0) {
            bVarP.i(2);
        } else if (i10 == 2) {
            bVarP.i(0);
        }
        return bVarP.a();
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public void a(List list, T2.a aVar, float f10, int i10, float f11) {
        this.f25354r = list;
        this.f25357u = aVar;
        this.f25356t = f10;
        this.f25355s = i10;
        this.f25358v = f11;
        while (this.f25353q.size() < list.size()) {
            this.f25353q.add(new f(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List list = this.f25354r;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i10 = paddingBottom - paddingTop;
        float f10 = i.f(this.f25355s, this.f25356t, height, i10);
        if (f10 <= 0.0f) {
            return;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            F1.a aVarB = (F1.a) list.get(i11);
            if (aVarB.f5026p != Integer.MIN_VALUE) {
                aVarB = b(aVarB);
            }
            ((f) this.f25353q.get(i11)).b(aVarB, this.f25357u, f10, i.f(aVarB.f5024n, aVarB.f5025o, height, i10), this.f25358v, canvas, paddingLeft, paddingTop, width, paddingBottom);
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25353q = new ArrayList();
        this.f25354r = Collections.EMPTY_LIST;
        this.f25355s = 0;
        this.f25356t = 0.0533f;
        this.f25357u = T2.a.f16660g;
        this.f25358v = 0.08f;
    }
}
