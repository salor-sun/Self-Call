package U1;

import G1.AbstractC0879a;
import android.media.LoudnessCodecController;
import android.media.LoudnessCodecController$OnLoudnessCodecUpdateListener;
import android.media.MediaCodec;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: U1.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1505o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashSet f17310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f17311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LoudnessCodecController f17312c;

    /* JADX INFO: renamed from: U1.o$a */
    class a implements LoudnessCodecController$OnLoudnessCodecUpdateListener {
        a() {
        }

        public Bundle onLoudnessCodecUpdate(MediaCodec mediaCodec, Bundle bundle) {
            return C1505o.this.f17311b.a(bundle);
        }
    }

    /* JADX INFO: renamed from: U1.o$b */
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f17314a = new b() { // from class: U1.p
            @Override // U1.C1505o.b
            public final Bundle a(Bundle bundle) {
                return C1505o.b.b(bundle);
            }
        };

        static /* synthetic */ Bundle b(Bundle bundle) {
            return bundle;
        }

        Bundle a(Bundle bundle);
    }

    public C1505o() {
        this(b.f17314a);
    }

    public void b(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController = this.f17312c;
        if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
            AbstractC0879a.g(this.f17310a.add(mediaCodec));
        }
    }

    public void c() {
        this.f17310a.clear();
        LoudnessCodecController loudnessCodecController = this.f17312c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    public void d(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!this.f17310a.remove(mediaCodec) || (loudnessCodecController = this.f17312c) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    public void e(int i10) {
        LoudnessCodecController loudnessCodecController = this.f17312c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.f17312c = null;
        }
        LoudnessCodecController loudnessCodecControllerCreate = LoudnessCodecController.create(i10, com.google.common.util.concurrent.r.a(), new a());
        this.f17312c = loudnessCodecControllerCreate;
        Iterator it = this.f17310a.iterator();
        while (it.hasNext()) {
            if (!loudnessCodecControllerCreate.addMediaCodec((MediaCodec) it.next())) {
                it.remove();
            }
        }
    }

    public C1505o(b bVar) {
        this.f17310a = new HashSet();
        this.f17311b = bVar;
    }
}
