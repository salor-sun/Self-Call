package G0;

import android.text.Spannable;
import androidx.emoji2.text.j;
import java.util.List;
import p338y0.C;
import p338y0.C3206d;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    private static final void a(Spannable spannable, C c10, int i10, int i11, K0.d dVar) {
        Object[] spans = spannable.getSpans(i10, i11, j.class);
        for (Object obj : spans) {
            spannable.removeSpan((j) obj);
        }
        throw null;
    }

    public static final void b(Spannable spannable, List list, K0.d dVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            C3206d.C0618d c0618d = (C3206d.C0618d) list.get(i10);
            android.support.v4.media.session.b.a(c0618d.a());
            a(spannable, null, c0618d.b(), c0618d.c(), dVar);
        }
    }
}
