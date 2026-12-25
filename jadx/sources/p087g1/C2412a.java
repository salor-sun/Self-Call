package p087g1;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: g1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2412a extends ClickableSpan {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f35659q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final B f35660r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f35661s;

    public C2412a(int i10, B b10, int i11) {
        this.f35659q = i10;
        this.f35660r = b10;
        this.f35661s = i11;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f35659q);
        this.f35660r.i0(this.f35661s, bundle);
    }
}
