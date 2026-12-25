package com.bumptech.glide;

/* JADX INFO: loaded from: classes.dex */
public abstract class m implements Cloneable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private X3.c f28450q = X3.a.a();

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final m clone() {
        try {
            return (m) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    final X3.c d() {
        return this.f28450q;
    }

    public boolean equals(Object obj) {
        if (obj instanceof m) {
            return Z3.l.e(this.f28450q, ((m) obj).f28450q);
        }
        return false;
    }

    public int hashCode() {
        X3.c cVar = this.f28450q;
        if (cVar != null) {
            return cVar.hashCode();
        }
        return 0;
    }
}
