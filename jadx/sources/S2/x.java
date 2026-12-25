package S2;

import android.media.VolumeProvider;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f16132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VolumeProvider f16134e;

    class a extends VolumeProvider {
        a(int i10, int i11, int i12, String str) {
            super(i10, i11, i12, str);
        }

        @Override // android.media.VolumeProvider
        public void onAdjustVolume(int i10) {
            x.this.b(i10);
        }

        @Override // android.media.VolumeProvider
        public void onSetVolumeTo(int i10) {
            x.this.c(i10);
        }
    }

    class b extends VolumeProvider {
        b(int i10, int i11, int i12) {
            super(i10, i11, i12);
        }

        @Override // android.media.VolumeProvider
        public void onAdjustVolume(int i10) {
            x.this.b(i10);
        }

        @Override // android.media.VolumeProvider
        public void onSetVolumeTo(int i10) {
            x.this.c(i10);
        }
    }

    public x(int i10, int i11, int i12, String str) {
        this.f16130a = i10;
        this.f16131b = i11;
        this.f16133d = i12;
        this.f16132c = str;
    }

    public Object a() {
        x xVar;
        if (this.f16134e != null) {
            xVar = this;
        } else if (Build.VERSION.SDK_INT >= 30) {
            xVar = this;
            xVar.f16134e = xVar.new a(this.f16130a, this.f16131b, this.f16133d, this.f16132c);
        } else {
            xVar = this;
            xVar.f16134e = new b(xVar.f16130a, xVar.f16131b, xVar.f16133d);
        }
        return xVar.f16134e;
    }

    public abstract void b(int i10);

    public abstract void c(int i10);

    public final void d(int i10) {
        this.f16133d = i10;
        ((VolumeProvider) a()).setCurrentVolume(i10);
    }
}
