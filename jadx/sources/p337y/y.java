package p337y;

import T.d;
import androidx.compose.ui.e;
import p198o0.q0;

/* JADX INFO: loaded from: classes.dex */
public final class y extends e.c implements q0 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private d.b f45502E;

    public y(d.b bVar) {
        this.f45502E = bVar;
    }

    @Override // p198o0.q0
    /* JADX INFO: renamed from: M1, reason: merged with bridge method [inline-methods] */
    public I y(K0.d dVar, Object obj) {
        I i10 = obj instanceof I ? (I) obj : null;
        if (i10 == null) {
            i10 = new I(0.0f, false, null, null, 15, null);
        }
        i10.e(v.f45489a.a(this.f45502E));
        return i10;
    }

    public final void N1(d.b bVar) {
        this.f45502E = bVar;
    }
}
