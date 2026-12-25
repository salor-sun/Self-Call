package p259s5;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.os.Build;
import com.facebook.imagepipeline.platform.PreverificationHelper;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p073f1.e;
import p091g5.f;
import p132j4.k;
import p188n4.h;
import p245r5.i;
import p245r5.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Class f42840f = b.class;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f42841g = {-1, -39};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f42842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f42843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f42844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PreverificationHelper f42845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final e f42846e;

    public b(i iVar, e eVar, f fVar) {
        this.f42845d = Build.VERSION.SDK_INT >= 26 ? new PreverificationHelper() : null;
        this.f42842a = iVar;
        if (iVar instanceof r) {
            this.f42843b = fVar.a();
            this.f42844c = fVar.b();
        }
        this.f42846e = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7 A[Catch: all -> 0x00a3, RuntimeException -> 0x00a6, IllegalArgumentException -> 0x00a8, TRY_LEAVE, TryCatch #8 {IllegalArgumentException -> 0x00a8, RuntimeException -> 0x00a6, blocks: (B:36:0x007d, B:39:0x0087, B:49:0x009f, B:68:0x00c7, B:64:0x00c0, B:65:0x00c3, B:62:0x00ba), top: B:98:0x007d, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private p188n4.a c(InputStream inputStream, BitmapFactory.Options options, Rect rect, ColorSpace colorSpace) {
        Bitmap bitmap;
        ByteBuffer byteBufferAllocate;
        Bitmap bitmapDecodeStream;
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        PreverificationHelper preverificationHelper;
        k.g(inputStream);
        int i10 = options.outWidth;
        int iHeight = options.outHeight;
        ?? r10 = i10;
        if (rect != null) {
            int iWidth = rect.width() / options.inSampleSize;
            iHeight = rect.height() / options.inSampleSize;
            r10 = iWidth;
        }
        int i11 = Build.VERSION.SDK_INT;
        boolean z10 = i11 >= 26 && (preverificationHelper = this.f42845d) != null && preverificationHelper.shouldUseHardwareBitmapConfig(options.inPreferredConfig);
        BitmapRegionDecoder bitmapRegionDecoder = 0;
        try {
            try {
                if (rect != null || !z10) {
                    if (rect != null && z10) {
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    }
                    if (!this.f42843b) {
                        Bitmap bitmap2 = (Bitmap) this.f42842a.get(d(r10, iHeight, options));
                        bitmap = bitmap2;
                        if (bitmap2 == null) {
                            throw new NullPointerException("BitmapPool.get returned null");
                        }
                    }
                    options.inBitmap = bitmap;
                    if (i11 >= 26) {
                        if (colorSpace == null) {
                            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                        }
                        options.inPreferredColorSpace = colorSpace;
                    }
                    byteBufferAllocate = (ByteBuffer) this.f42846e.b();
                    if (byteBufferAllocate == null) {
                        byteBufferAllocate = ByteBuffer.allocate(p174m4.b.e());
                    }
                    options.inTempStorage = byteBufferAllocate.array();
                    if (rect != null || bitmap == 0) {
                        bitmapDecodeStream = null;
                    } else {
                        Bitmap.Config config = options.inPreferredConfig;
                        try {
                            if (config != null) {
                                try {
                                    bitmap.reconfigure(r10, iHeight, config);
                                    bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStream, true);
                                    if (bitmapRegionDecoderNewInstance != null) {
                                        try {
                                            bitmapDecodeStream = bitmapRegionDecoderNewInstance.decodeRegion(rect, options);
                                        } catch (IOException unused) {
                                            p146k4.a.k(f42840f, "Could not decode region %s, decoding full bitmap instead.", rect);
                                            if (bitmapRegionDecoderNewInstance != null) {
                                                bitmapRegionDecoderNewInstance.recycle();
                                            }
                                            bitmapDecodeStream = null;
                                        }
                                    } else {
                                        bitmapDecodeStream = null;
                                    }
                                    if (bitmapRegionDecoderNewInstance != null) {
                                        bitmapRegionDecoderNewInstance.recycle();
                                    }
                                } catch (IOException unused2) {
                                    bitmapRegionDecoderNewInstance = null;
                                } catch (Throwable th) {
                                    th = th;
                                    if (bitmapRegionDecoder != 0) {
                                        bitmapRegionDecoder.recycle();
                                    }
                                    throw th;
                                }
                            } else {
                                bitmapDecodeStream = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            bitmapRegionDecoder = r10;
                        }
                    }
                    if (bitmapDecodeStream == null) {
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                    }
                    this.f42846e.a(byteBufferAllocate);
                    if (bitmap != 0 || bitmap == bitmapDecodeStream) {
                        return this.f42844c ? p188n4.a.a0(bitmapDecodeStream, a.f42847a) : p188n4.a.a0(bitmapDecodeStream, this.f42842a);
                    }
                    this.f42842a.a(bitmap);
                    if (bitmapDecodeStream != null) {
                        bitmapDecodeStream.recycle();
                    }
                    throw new IllegalStateException();
                }
                options.inMutable = false;
                options.inTempStorage = byteBufferAllocate.array();
                if (rect != null) {
                    bitmapDecodeStream = null;
                } else {
                    bitmapDecodeStream = null;
                }
                if (bitmapDecodeStream == null) {
                    bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                }
                this.f42846e.a(byteBufferAllocate);
                if (bitmap != 0) {
                }
                if (this.f42844c) {
                }
            } catch (Throwable th3) {
                this.f42846e.a(byteBufferAllocate);
                throw th3;
            }
        } catch (IllegalArgumentException e10) {
            if (bitmap != 0) {
                this.f42842a.a(bitmap);
            }
            try {
                inputStream.reset();
                Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStream);
                if (bitmapDecodeStream2 == null) {
                    throw e10;
                }
                p188n4.a aVarA0 = p188n4.a.a0(bitmapDecodeStream2, f.b());
                this.f42846e.a(byteBufferAllocate);
                return aVarA0;
            } catch (IOException unused3) {
                throw e10;
            }
        } catch (RuntimeException e11) {
            if (bitmap != 0) {
                this.f42842a.a(bitmap);
            }
            throw e11;
        }
        bitmap = 0;
        options.inBitmap = bitmap;
        if (i11 >= 26) {
            if (colorSpace == null) {
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
            options.inPreferredColorSpace = colorSpace;
        }
        byteBufferAllocate = (ByteBuffer) this.f42846e.b();
        if (byteBufferAllocate == null) {
            byteBufferAllocate = ByteBuffer.allocate(p174m4.b.e());
        }
    }

    private static BitmapFactory.Options e(p203o5.k kVar, Bitmap.Config config, boolean z10) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = kVar.J();
        options.inJustDecodeBounds = true;
        options.inDither = true;
        boolean z11 = Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE;
        if (!z11) {
            options.inPreferredConfig = config;
        }
        options.inMutable = true;
        if (!z10) {
            BitmapFactory.decodeStream(kVar.B(), null, options);
            if (options.outWidth == -1 || options.outHeight == -1) {
                throw new IllegalArgumentException();
            }
        }
        if (z11) {
            options.inPreferredConfig = config;
        }
        options.inJustDecodeBounds = false;
        return options;
    }

    @Override // p259s5.d
    public p188n4.a a(p203o5.k kVar, Bitmap.Config config, Rect rect, int i10, ColorSpace colorSpace) {
        boolean zU = kVar.U(i10);
        BitmapFactory.Options optionsE = e(kVar, config, this.f42843b);
        InputStream inputStreamB = kVar.B();
        k.g(inputStreamB);
        if (kVar.M() > i10) {
            inputStreamB = new p216p4.a(inputStreamB, i10);
        }
        if (!zU) {
            inputStreamB = new p216p4.b(inputStreamB, f42841g);
        }
        boolean z10 = optionsE.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            try {
                p188n4.a aVarC = c(inputStreamB, optionsE, rect, colorSpace);
                try {
                    inputStreamB.close();
                    return aVarC;
                } catch (IOException e10) {
                    e10.printStackTrace();
                    return aVarC;
                }
            } catch (Throwable th) {
                try {
                    inputStreamB.close();
                    throw th;
                } catch (IOException e11) {
                    e11.printStackTrace();
                    throw th;
                }
            }
        } catch (RuntimeException e12) {
            if (!z10) {
                throw e12;
            }
            p188n4.a aVarA = a(kVar, Bitmap.Config.ARGB_8888, rect, i10, colorSpace);
            try {
                inputStreamB.close();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
            return aVarA;
        }
    }

    @Override // p259s5.d
    public p188n4.a b(p203o5.k kVar, Bitmap.Config config, Rect rect, ColorSpace colorSpace) {
        BitmapFactory.Options optionsE = e(kVar, config, this.f42843b);
        boolean z10 = optionsE.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            return c((InputStream) k.g(kVar.B()), optionsE, rect, colorSpace);
        } catch (RuntimeException e10) {
            if (z10) {
                return b(kVar, Bitmap.Config.ARGB_8888, rect, colorSpace);
            }
            throw e10;
        }
    }

    public abstract int d(int i10, int i11, BitmapFactory.Options options);

    private static final class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f42847a = new a();

        private a() {
        }

        @Override // p188n4.h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Bitmap bitmap) {
        }
    }
}
