package com.facebook.react.views.unimplementedview;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.appcompat.widget.D;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends LinearLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final D f30924q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        n.g(context, "context");
        D d10 = new D(context);
        this.f30924q = d10;
        d10.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        d10.setGravity(17);
        d10.setTextColor(-1);
        d10.setText("");
        if (I5.a.f7553b) {
            setBackgroundColor(1442775040);
        }
        setGravity(1);
        setOrientation(1);
        addView(d10);
    }

    public final void setName$ReactAndroid_release(String str) {
        n.g(str, "name");
        if (I5.a.f7553b) {
            this.f30924q.setText("'" + str + "' is not registered.");
        }
    }
}
