package com.facebook.react.views.image;

import F4.p;
import F4.q;
import android.graphics.Matrix;
import android.graphics.Rect;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f30417l = new a(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final q f30418m = new i();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final q a() {
            return i.f30418m;
        }

        private a() {
        }
    }

    @Override // F4.p
    public void b(Matrix matrix, Rect rect, int i10, int i11, float f10, float f11, float f12, float f13) {
        n.g(matrix, "outTransform");
        n.g(rect, "parentRect");
        float fH = p111hb.g.h(Math.min(f12, f13), 1.0f);
        float f14 = rect.left;
        float f15 = rect.top;
        matrix.setScale(fH, fH);
        matrix.postTranslate(Math.round(f14), Math.round(f15));
    }

    public String toString() {
        return "start_inside";
    }
}
