package J8;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7907a;

    public b(boolean z10) {
        this.f7907a = z10;
    }

    public boolean b() {
        return this.f7907a;
    }

    @Override // J8.a
    public void disable() {
        this.f7907a = false;
    }

    @Override // J8.a
    public void enable() {
        this.f7907a = true;
    }

    public /* synthetic */ b(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }
}
