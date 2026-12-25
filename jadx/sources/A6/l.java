package A6;

import android.text.TextPaint;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final TextPaint f171q;

    public l(TextPaint textPaint) {
        p026bb.n.g(textPaint, "textPaint");
        this.f171q = textPaint;
    }

    public final TextPaint a() {
        return this.f171q;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && p026bb.n.c(this.f171q, ((l) obj).f171q);
    }

    public int hashCode() {
        return this.f171q.hashCode();
    }

    public String toString() {
        return "ReactTextPaintHolderSpan(textPaint=" + this.f171q + ")";
    }
}
