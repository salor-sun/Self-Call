package L1;

import G1.AbstractC0899v;
import N1.InterfaceC1178y;
import N1.InterfaceC1179z;
import N1.P;
import N1.a0;
import U1.C1500j;
import U1.InterfaceC1507q;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.N0;
import java.util.ArrayList;

/* JADX INFO: renamed from: L1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0967d implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1500j f8523b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f8526e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f8528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f8529h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f8530i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f8531j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f8533l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8524c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f8525d = 5000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private U1.E f8527f = U1.E.f17242a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f8532k = -9223372036854775807L;

    public C0967d(Context context) {
        this.f8522a = context;
        this.f8523b = new C1500j(context);
    }

    @Override // L1.K
    public N0[] a(Handler handler, p074f2.I i10, InterfaceC1178y interfaceC1178y, p017b2.h hVar, V1.b bVar) {
        Handler handler2;
        ArrayList arrayList = new ArrayList();
        l(this.f8522a, this.f8524c, this.f8527f, this.f8526e, handler, i10, this.f8525d, arrayList);
        InterfaceC1179z interfaceC1179zD = d(this.f8522a, this.f8528g, this.f8529h);
        if (interfaceC1179zD != null) {
            handler2 = handler;
            c(this.f8522a, this.f8524c, this.f8527f, this.f8526e, interfaceC1179zD, handler2, interfaceC1178y, arrayList);
        } else {
            handler2 = handler;
        }
        k(this.f8522a, hVar, handler2.getLooper(), this.f8524c, arrayList);
        h(this.f8522a, bVar, handler2.getLooper(), this.f8524c, arrayList);
        e(this.f8522a, this.f8524c, arrayList);
        f(this.f8522a, arrayList);
        i(this.f8522a, handler2, this.f8524c, arrayList);
        return (N0[]) arrayList.toArray(new N0[0]);
    }

    @Override // L1.K
    public N0 b(N0 n10, Handler handler, p074f2.I i10, InterfaceC1178y interfaceC1178y, p017b2.h hVar, V1.b bVar) {
        if (n10.d() == 2) {
            return j(n10, this.f8522a, this.f8524c, this.f8527f, this.f8526e, handler, i10, this.f8525d);
        }
        return null;
    }

    protected void c(Context context, int i10, U1.E e10, boolean z10, InterfaceC1179z interfaceC1179z, Handler handler, InterfaceC1178y interfaceC1178y, ArrayList arrayList) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        arrayList.add(new a0(context, m(), e10, z10, handler, interfaceC1178y, interfaceC1179z));
        if (i10 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i10 == 2) {
            size--;
        }
        try {
            try {
                i11 = size + 1;
                try {
                    arrayList.add(size, (N0) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class, Handler.class, InterfaceC1178y.class, InterfaceC1179z.class).newInstance(context, handler, interfaceC1178y, interfaceC1179z));
                    AbstractC0899v.g("DefaultRenderersFactory", "Loaded MidiRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i11;
                    i11 = size;
                }
            } catch (ClassNotFoundException unused2) {
            }
            try {
                try {
                    i12 = i11 + 1;
                    try {
                        arrayList.add(i11, (N0) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, InterfaceC1178y.class, InterfaceC1179z.class).newInstance(handler, interfaceC1178y, interfaceC1179z));
                        AbstractC0899v.g("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                    } catch (ClassNotFoundException unused3) {
                        i11 = i12;
                        i12 = i11;
                    }
                } catch (ClassNotFoundException unused4) {
                }
                try {
                    try {
                        i13 = i12 + 1;
                        try {
                            arrayList.add(i12, (N0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, InterfaceC1178y.class, InterfaceC1179z.class).newInstance(handler, interfaceC1178y, interfaceC1179z));
                            AbstractC0899v.g("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                        } catch (ClassNotFoundException unused5) {
                            i12 = i13;
                            i13 = i12;
                        }
                    } catch (ClassNotFoundException unused6) {
                    }
                    try {
                        try {
                            i14 = i13 + 1;
                            try {
                                arrayList.add(i13, (N0) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, InterfaceC1178y.class, InterfaceC1179z.class).newInstance(handler, interfaceC1178y, interfaceC1179z));
                                AbstractC0899v.g("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                            } catch (ClassNotFoundException unused7) {
                                i13 = i14;
                                i14 = i13;
                            }
                        } catch (ClassNotFoundException unused8) {
                        }
                        try {
                            try {
                                i15 = i14 + 1;
                                try {
                                    arrayList.add(i14, (N0) Class.forName("androidx.media3.decoder.iamf.LibiamfAudioRenderer").getConstructor(Context.class, Handler.class, InterfaceC1178y.class, InterfaceC1179z.class).newInstance(context, handler, interfaceC1178y, interfaceC1179z));
                                    AbstractC0899v.g("DefaultRenderersFactory", "Loaded LibiamfAudioRenderer.");
                                } catch (ClassNotFoundException unused9) {
                                    i14 = i15;
                                    i15 = i14;
                                }
                            } catch (ClassNotFoundException unused10) {
                            }
                            try {
                                arrayList.add(i15, (N0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, InterfaceC1178y.class, InterfaceC1179z.class).newInstance(handler, interfaceC1178y, interfaceC1179z));
                                AbstractC0899v.g("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                            } catch (ClassNotFoundException unused11) {
                            } catch (Exception e11) {
                                throw new IllegalStateException("Error instantiating MPEG-H extension", e11);
                            }
                        } catch (Exception e12) {
                            throw new IllegalStateException("Error instantiating IAMF extension", e12);
                        }
                    } catch (Exception e13) {
                        throw new IllegalStateException("Error instantiating FFmpeg extension", e13);
                    }
                } catch (Exception e14) {
                    throw new IllegalStateException("Error instantiating FLAC extension", e14);
                }
            } catch (Exception e15) {
                throw new IllegalStateException("Error instantiating Opus extension", e15);
            }
        } catch (Exception e16) {
            throw new IllegalStateException("Error instantiating MIDI extension", e16);
        }
    }

    protected InterfaceC1179z d(Context context, boolean z10, boolean z11) {
        return new P.g(context).m(z10).l(z11).k();
    }

    protected void e(Context context, int i10, ArrayList arrayList) {
        arrayList.add(new p088g2.b());
    }

    protected void f(Context context, ArrayList arrayList) {
        g(arrayList);
    }

    protected void g(ArrayList arrayList) {
        arrayList.add(new T1.e(n(this.f8522a), null));
    }

    protected void h(Context context, V1.b bVar, Looper looper, int i10, ArrayList arrayList) {
        arrayList.add(new V1.c(bVar, looper));
        arrayList.add(new V1.c(bVar, looper));
    }

    protected N0 j(N0 n10, Context context, int i10, U1.E e10, boolean z10, Handler handler, p074f2.I i11, long j10) {
        if (!this.f8530i || n10.getClass() != p074f2.k.class) {
            return null;
        }
        f2.k.d dVarP = new f2.k.d(context).s(m()).x(e10).r(j10).t(z10).u(handler).v(i11).w(50).q(this.f8531j).p(this.f8532k);
        if (Build.VERSION.SDK_INT >= 34) {
            dVarP = dVarP.o(this.f8533l);
        }
        return dVarP.n();
    }

    protected void k(Context context, p017b2.h hVar, Looper looper, int i10, ArrayList arrayList) {
        arrayList.add(new p017b2.i(hVar, looper));
    }

    protected void l(Context context, int i10, U1.E e10, boolean z10, Handler handler, p074f2.I i11, long j10, ArrayList arrayList) {
        int i12;
        int i13;
        Class cls = Integer.TYPE;
        Class cls2 = Long.TYPE;
        f2.k.d dVarP = new f2.k.d(context).s(m()).x(e10).r(j10).t(z10).u(handler).v(i11).w(50).q(this.f8531j).p(this.f8532k);
        if (Build.VERSION.SDK_INT >= 34) {
            dVarP = dVarP.o(this.f8533l);
        }
        arrayList.add(dVarP.n());
        if (i10 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i10 == 2) {
            size--;
        }
        try {
            try {
                i12 = size + 1;
                try {
                    arrayList.add(size, (N0) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, p074f2.I.class, cls).newInstance(Long.valueOf(j10), handler, i11, 50));
                    AbstractC0899v.g("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i12;
                    i12 = size;
                }
            } catch (ClassNotFoundException unused2) {
            }
            try {
                try {
                    i13 = i12 + 1;
                    try {
                        arrayList.add(i12, (N0) Class.forName("androidx.media3.decoder.av1.Libgav1VideoRenderer").getConstructor(cls2, Handler.class, p074f2.I.class, cls).newInstance(Long.valueOf(j10), handler, i11, 50));
                        AbstractC0899v.g("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
                    } catch (ClassNotFoundException unused3) {
                        i12 = i13;
                        i13 = i12;
                    }
                } catch (ClassNotFoundException unused4) {
                }
                try {
                    arrayList.add(i13, (N0) Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer").getConstructor(cls2, Handler.class, p074f2.I.class, cls).newInstance(Long.valueOf(j10), handler, i11, 50));
                    AbstractC0899v.g("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                } catch (ClassNotFoundException unused5) {
                } catch (Exception e11) {
                    throw new IllegalStateException("Error instantiating FFmpeg extension", e11);
                }
            } catch (Exception e12) {
                throw new IllegalStateException("Error instantiating AV1 extension", e12);
            }
        } catch (Exception e13) {
            throw new IllegalStateException("Error instantiating VP9 extension", e13);
        }
    }

    protected InterfaceC1507q.b m() {
        return this.f8523b;
    }

    protected T1.b.a n(Context context) {
        return new T1.a.c(context);
    }

    protected void i(Context context, Handler handler, int i10, ArrayList arrayList) {
    }
}
