package com.facebook.react.views.progressbar;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import com.facebook.react.uimanager.C2129y;
import com.facebook.yoga.o;
import com.facebook.yoga.p;
import com.facebook.yoga.q;
import com.facebook.yoga.r;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends C2129y implements o {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final a f30457E = new a(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final SparseIntArray f30458A = new SparseIntArray();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final SparseIntArray f30459B = new SparseIntArray();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Set f30460C = new HashSet();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private String f30461D;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        G5.b.a("ProgressBarShadowNode", G5.a.ERROR);
    }

    public b() {
        Y0(this);
        this.f30461D = ReactProgressBarViewManager.DEFAULT_STYLE;
    }

    @Override // com.facebook.yoga.o
    public long D(r rVar, float f10, p pVar, float f11, p pVar2) {
        n.g(rVar, "node");
        n.g(pVar, "widthMode");
        n.g(pVar2, "heightMode");
        ReactProgressBarViewManager.Companion aVar = ReactProgressBarViewManager.INSTANCE;
        int iB = aVar.b(this.f30461D);
        if (!this.f30460C.contains(Integer.valueOf(iB))) {
            ProgressBar progressBarA = aVar.a(T(), iB);
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(-2, 0);
            progressBarA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            this.f30458A.put(iB, progressBarA.getMeasuredHeight());
            this.f30459B.put(iB, progressBarA.getMeasuredWidth());
            this.f30460C.add(Integer.valueOf(iB));
        }
        return q.b(this.f30459B.get(iB), this.f30458A.get(iB));
    }

    @p162l6.a(name = ReactProgressBarViewManager.PROP_STYLE)
    public final void setStyle(String str) {
        if (str == null) {
            str = ReactProgressBarViewManager.DEFAULT_STYLE;
        }
        this.f30461D = str;
    }
}
