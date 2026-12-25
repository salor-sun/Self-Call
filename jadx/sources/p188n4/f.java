package p188n4;

import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    SoftReference f39693a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    SoftReference f39694b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    SoftReference f39695c = null;

    public void a() {
        SoftReference softReference = this.f39693a;
        if (softReference != null) {
            softReference.clear();
            this.f39693a = null;
        }
        SoftReference softReference2 = this.f39694b;
        if (softReference2 != null) {
            softReference2.clear();
            this.f39694b = null;
        }
        SoftReference softReference3 = this.f39695c;
        if (softReference3 != null) {
            softReference3.clear();
            this.f39695c = null;
        }
    }

    public Object b() {
        SoftReference softReference = this.f39693a;
        if (softReference == null) {
            return null;
        }
        return softReference.get();
    }

    public void c(Object obj) {
        this.f39693a = new SoftReference(obj);
        this.f39694b = new SoftReference(obj);
        this.f39695c = new SoftReference(obj);
    }
}
