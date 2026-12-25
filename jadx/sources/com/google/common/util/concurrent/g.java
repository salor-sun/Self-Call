package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g extends f implements o {

    public static abstract class a extends g {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final o f33178q;

        protected a(o oVar) {
            this.f33178q = (o) p009a8.l.j(oVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.util.concurrent.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final o g() {
            return this.f33178q;
        }
    }

    protected g() {
    }

    /* JADX INFO: renamed from: h */
    protected abstract o a();

    @Override // com.google.common.util.concurrent.o
    public void l(Runnable runnable, Executor executor) {
        a().l(runnable, executor);
    }
}
