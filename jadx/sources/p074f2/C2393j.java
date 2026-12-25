package p074f2;

import U1.s;
import U1.t;
import android.view.Surface;

/* JADX INFO: renamed from: f2.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2393j extends s {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f35220t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f35221u;

    public C2393j(Throwable th, t tVar, Surface surface) {
        super(th, tVar);
        this.f35220t = System.identityHashCode(surface);
        this.f35221u = surface == null || surface.isValid();
    }
}
