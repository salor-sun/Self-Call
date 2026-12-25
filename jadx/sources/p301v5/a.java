package p301v5;

import android.os.Trace;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b.c {
    @Override // v5.b.c
    public void a(String str) {
        n.g(str, "name");
        if (c()) {
            Trace.beginSection(str);
        }
    }

    @Override // v5.b.c
    public void b() {
        if (c()) {
            Trace.endSection();
        }
    }

    @Override // v5.b.c
    public boolean c() {
        return false;
    }
}
