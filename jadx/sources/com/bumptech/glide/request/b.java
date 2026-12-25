package com.bumptech.glide.request;

import V3.c;

/* JADX INFO: loaded from: classes.dex */
public interface b {

    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f28463q;

        a(boolean z10) {
            this.f28463q = z10;
        }

        boolean f() {
            return this.f28463q;
        }
    }

    boolean canNotifyCleared(c cVar);

    boolean canNotifyStatusChanged(c cVar);

    boolean canSetImage(c cVar);

    b getRoot();

    boolean isAnyResourceSet();

    void onRequestFailed(c cVar);

    void onRequestSuccess(c cVar);
}
