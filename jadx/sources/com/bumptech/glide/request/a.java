package com.bumptech.glide.request;

import V3.c;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f28451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f28452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile c f28453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile c f28454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.a f28455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b.a f28456f;

    public a(Object obj, b bVar) {
        b.a aVar = b.a.CLEARED;
        this.f28455e = aVar;
        this.f28456f = aVar;
        this.f28451a = obj;
        this.f28452b = bVar;
    }

    private boolean a(c cVar) {
        b.a aVar = this.f28455e;
        b.a aVar2 = b.a.FAILED;
        if (aVar != aVar2) {
            return cVar.equals(this.f28453c);
        }
        if (!cVar.equals(this.f28454d)) {
            return false;
        }
        b.a aVar3 = this.f28456f;
        return aVar3 == b.a.SUCCESS || aVar3 == aVar2;
    }

    private boolean b() {
        b bVar = this.f28452b;
        return bVar == null || bVar.canNotifyCleared(this);
    }

    private boolean c() {
        b bVar = this.f28452b;
        return bVar == null || bVar.canNotifyStatusChanged(this);
    }

    private boolean d() {
        b bVar = this.f28452b;
        return bVar == null || bVar.canSetImage(this);
    }

    @Override // V3.c
    public void begin() {
        synchronized (this.f28451a) {
            try {
                b.a aVar = this.f28455e;
                b.a aVar2 = b.a.RUNNING;
                if (aVar != aVar2) {
                    this.f28455e = aVar2;
                    this.f28453c.begin();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.b
    public boolean canNotifyCleared(c cVar) {
        boolean z10;
        synchronized (this.f28451a) {
            try {
                z10 = b() && cVar.equals(this.f28453c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.b
    public boolean canNotifyStatusChanged(c cVar) {
        boolean z10;
        synchronized (this.f28451a) {
            try {
                z10 = c() && a(cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.b
    public boolean canSetImage(c cVar) {
        boolean zD;
        synchronized (this.f28451a) {
            zD = d();
        }
        return zD;
    }

    @Override // V3.c
    public void clear() {
        synchronized (this.f28451a) {
            try {
                b.a aVar = b.a.CLEARED;
                this.f28455e = aVar;
                this.f28453c.clear();
                if (this.f28456f != aVar) {
                    this.f28456f = aVar;
                    this.f28454d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(c cVar, c cVar2) {
        this.f28453c = cVar;
        this.f28454d = cVar2;
    }

    @Override // com.bumptech.glide.request.b
    public b getRoot() {
        b root;
        synchronized (this.f28451a) {
            try {
                b bVar = this.f28452b;
                root = bVar != null ? bVar.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // com.bumptech.glide.request.b, V3.c
    public boolean isAnyResourceSet() {
        boolean z10;
        synchronized (this.f28451a) {
            try {
                z10 = this.f28453c.isAnyResourceSet() || this.f28454d.isAnyResourceSet();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // V3.c
    public boolean isCleared() {
        boolean z10;
        synchronized (this.f28451a) {
            try {
                b.a aVar = this.f28455e;
                b.a aVar2 = b.a.CLEARED;
                z10 = aVar == aVar2 && this.f28456f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // V3.c
    public boolean isComplete() {
        boolean z10;
        synchronized (this.f28451a) {
            try {
                b.a aVar = this.f28455e;
                b.a aVar2 = b.a.SUCCESS;
                z10 = aVar == aVar2 || this.f28456f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // V3.c
    public boolean isEquivalentTo(c cVar) {
        if (cVar instanceof a) {
            a aVar = (a) cVar;
            if (this.f28453c.isEquivalentTo(aVar.f28453c) && this.f28454d.isEquivalentTo(aVar.f28454d)) {
                return true;
            }
        }
        return false;
    }

    @Override // V3.c
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f28451a) {
            try {
                b.a aVar = this.f28455e;
                b.a aVar2 = b.a.RUNNING;
                z10 = aVar == aVar2 || this.f28456f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.b
    public void onRequestFailed(c cVar) {
        synchronized (this.f28451a) {
            try {
                if (cVar.equals(this.f28454d)) {
                    this.f28456f = b.a.FAILED;
                    b bVar = this.f28452b;
                    if (bVar != null) {
                        bVar.onRequestFailed(this);
                    }
                    return;
                }
                this.f28455e = b.a.FAILED;
                b.a aVar = this.f28456f;
                b.a aVar2 = b.a.RUNNING;
                if (aVar != aVar2) {
                    this.f28456f = aVar2;
                    this.f28454d.begin();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.b
    public void onRequestSuccess(c cVar) {
        synchronized (this.f28451a) {
            try {
                if (cVar.equals(this.f28453c)) {
                    this.f28455e = b.a.SUCCESS;
                } else if (cVar.equals(this.f28454d)) {
                    this.f28456f = b.a.SUCCESS;
                }
                b bVar = this.f28452b;
                if (bVar != null) {
                    bVar.onRequestSuccess(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // V3.c
    public void pause() {
        synchronized (this.f28451a) {
            try {
                b.a aVar = this.f28455e;
                b.a aVar2 = b.a.RUNNING;
                if (aVar == aVar2) {
                    this.f28455e = b.a.PAUSED;
                    this.f28453c.pause();
                }
                if (this.f28456f == aVar2) {
                    this.f28456f = b.a.PAUSED;
                    this.f28454d.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
