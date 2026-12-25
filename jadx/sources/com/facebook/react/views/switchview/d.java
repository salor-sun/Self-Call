package com.facebook.react.views.switchview;

import android.view.View;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.C2129y;
import com.facebook.yoga.o;
import com.facebook.yoga.p;
import com.facebook.yoga.q;
import com.facebook.yoga.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends C2129y implements o {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final a f30640D = new a(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f30641A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f30642B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f30643C;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        G5.b.a("ReactSwitchShadowNode", G5.a.ERROR);
    }

    public d() {
        w1();
    }

    private final void w1() {
        Y0(this);
    }

    @Override // com.facebook.yoga.o
    public long D(r rVar, float f10, p pVar, float f11, p pVar2) {
        n.g(rVar, "node");
        n.g(pVar, "widthMode");
        n.g(pVar2, "heightMode");
        if (!this.f30643C) {
            C2113m0 c2113m0T = T();
            n.f(c2113m0T, "getThemedContext(...)");
            com.facebook.react.views.switchview.a aVar = new com.facebook.react.views.switchview.a(c2113m0T);
            aVar.setShowText(false);
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            aVar.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            this.f30641A = aVar.getMeasuredWidth();
            this.f30642B = aVar.getMeasuredHeight();
            this.f30643C = true;
        }
        return q.b(this.f30641A, this.f30642B);
    }
}
