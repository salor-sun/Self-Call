package Q7;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Typeface f13756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0198a f13757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13758c;

    /* JADX INFO: renamed from: Q7.a$a, reason: collision with other inner class name */
    public interface InterfaceC0198a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0198a interfaceC0198a, Typeface typeface) {
        this.f13756a = typeface;
        this.f13757b = interfaceC0198a;
    }

    private void d(Typeface typeface) {
        if (this.f13758c) {
            return;
        }
        this.f13757b.a(typeface);
    }

    @Override // Q7.f
    public void a(int i10) {
        d(this.f13756a);
    }

    @Override // Q7.f
    public void b(Typeface typeface, boolean z10) {
        d(typeface);
    }

    public void c() {
        this.f13758c = true;
    }
}
