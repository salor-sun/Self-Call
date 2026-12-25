package F0;

import android.text.style.ClickableSpan;
import android.view.View;
import p338y0.AbstractC3216i;

/* JADX INFO: loaded from: classes.dex */
final class l extends ClickableSpan {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC3216i f4974q;

    public l(AbstractC3216i abstractC3216i) {
        this.f4974q = abstractC3216i;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        this.f4974q.a();
    }
}
