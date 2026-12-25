package com.facebook.react.uimanager;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.react.uimanager.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2107j0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f30178d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray f30179a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseBooleanArray f30180b = new SparseBooleanArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f30181c = new b();

    /* JADX INFO: renamed from: com.facebook.react.uimanager.j0$a */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.j0$b */
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Thread f30182a;

        public b() {
        }

        public final void a() {
            Thread threadCurrentThread = Thread.currentThread();
            if (this.f30182a == null) {
                this.f30182a = threadCurrentThread;
            }
            A5.a.a(p026bb.n.c(this.f30182a, threadCurrentThread));
        }
    }

    static {
        G5.b.a("ShadowNodeRegistry", G5.a.ERROR);
    }

    public final void a(X x10) {
        p026bb.n.g(x10, "node");
        this.f30181c.a();
        this.f30179a.put(x10.N(), x10);
    }

    public final void b(X x10) {
        p026bb.n.g(x10, "node");
        this.f30181c.a();
        int iN = x10.N();
        this.f30179a.put(iN, x10);
        this.f30180b.put(iN, true);
    }

    public final X c(int i10) {
        this.f30181c.a();
        return (X) this.f30179a.get(i10);
    }

    public final int d() {
        this.f30181c.a();
        return this.f30180b.size();
    }

    public final int e(int i10) {
        this.f30181c.a();
        return this.f30180b.keyAt(i10);
    }

    public final boolean f(int i10) {
        this.f30181c.a();
        return this.f30180b.get(i10);
    }

    public final void g(int i10) {
        this.f30181c.a();
        if (!this.f30180b.get(i10)) {
            this.f30179a.remove(i10);
            return;
        }
        throw new C2125u("Trying to remove root node " + i10 + " without using removeRootNode!");
    }

    public final void h(int i10) {
        this.f30181c.a();
        if (i10 == -1) {
            return;
        }
        if (this.f30180b.get(i10)) {
            this.f30179a.remove(i10);
            this.f30180b.delete(i10);
        } else {
            throw new C2125u("View with tag " + i10 + " is not registered as a root view");
        }
    }
}
