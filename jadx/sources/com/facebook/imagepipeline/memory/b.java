package com.facebook.imagepipeline.memory;

import java.util.LinkedList;
import java.util.Queue;
import p132j4.k;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Queue f28708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f28709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f28710e;

    public b(int i10, int i11, int i12, boolean z10) {
        k.i(i10 > 0);
        k.i(i11 >= 0);
        k.i(i12 >= 0);
        this.f28706a = i10;
        this.f28707b = i11;
        this.f28708c = new LinkedList();
        this.f28710e = i12;
        this.f28709d = z10;
    }

    void a(Object obj) {
        this.f28708c.add(obj);
    }

    public void b() {
        k.i(this.f28710e > 0);
        this.f28710e--;
    }

    public Object c() {
        Object objG = g();
        if (objG != null) {
            this.f28710e++;
        }
        return objG;
    }

    int d() {
        return this.f28708c.size();
    }

    public void e() {
        this.f28710e++;
    }

    public boolean f() {
        return this.f28710e + d() > this.f28707b;
    }

    public Object g() {
        return this.f28708c.poll();
    }

    public void h(Object obj) {
        k.g(obj);
        if (this.f28709d) {
            k.i(this.f28710e > 0);
            this.f28710e--;
            a(obj);
        } else {
            int i10 = this.f28710e;
            if (i10 <= 0) {
                p146k4.a.o("BUCKET", "Tried to release value %s from an empty bucket!", obj);
            } else {
                this.f28710e = i10 - 1;
                a(obj);
            }
        }
    }
}
