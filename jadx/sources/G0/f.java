package G0;

import Ma.n;
import android.text.style.TtsSpan;
import p338y0.T0;
import p338y0.V0;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final TtsSpan a(T0 t10) {
        if (t10 instanceof V0) {
            return b((V0) t10);
        }
        throw new n();
    }

    public static final TtsSpan b(V0 v10) {
        return new TtsSpan.VerbatimBuilder(v10.a()).build();
    }
}
