package expo.modules.audio;

import L9.c;
import Ma.D;
import Ma.r;
import Ma.v;
import Na.O;
import Qa.e;
import Sa.m;
import V8.g;
import V8.h;
import V8.o;
import V8.p;
import V8.q;
import V8.s;
import V8.t;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaRecorder;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.audio.service.AudioRecordingService;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.functions.Function2;
import p026bb.AbstractC1945c;
import p026bb.n;
import p336xc.AbstractC3149k;
import p336xc.InterfaceC3173w0;
import p336xc.N;
import p336xc.Y;

/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010!\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00122\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0012¢\u0006\u0004\b)\u0010\u0014J%\u0010,\u001a\u00020\u00122\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u000f¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u000f¢\u0006\u0004\b1\u00100J\r\u00102\u001a\u00020\u0012¢\u0006\u0004\b2\u0010\u0014J\r\u00104\u001a\u000203¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0012H\u0016¢\u0006\u0004\b6\u0010\u0014J\r\u00107\u001a\u000203¢\u0006\u0004\b7\u00105J)\u0010<\u001a\u00020\u00122\b\u00108\u001a\u0004\u0018\u00010\u00152\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u000209H\u0016¢\u0006\u0004\b<\u0010=J)\u0010>\u001a\u00020\u00122\b\u00108\u001a\u0004\u0018\u00010\u00152\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u000209H\u0016¢\u0006\u0004\b>\u0010=J\u0015\u0010?\u001a\u0002032\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b?\u0010@J\u001b\u0010B\u001a\b\u0012\u0004\u0012\u0002030A2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\bB\u0010CJ\u001d\u0010D\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR$\u0010O\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010\u000e\"\u0004\bM\u0010NR\u0016\u0010R\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010U\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\"\u0010Z\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010Q\u001a\u0004\bW\u0010 \"\u0004\bX\u0010YR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0017\u0010_\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b]\u0010K\u001a\u0004\b^\u0010\u000eR\"\u0010d\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010T\u001a\u0004\ba\u0010\u001d\"\u0004\bb\u0010cR\"\u0010h\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010Q\u001a\u0004\bf\u0010 \"\u0004\bg\u0010YR\"\u0010l\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010Q\u001a\u0004\bj\u0010 \"\u0004\bk\u0010YR\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\"\u0010t\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010Q\u001a\u0004\br\u0010 \"\u0004\bs\u0010YR\u0016\u0010v\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010Q¨\u0006w"}, d2 = {"Lexpo/modules/audio/AudioRecorder;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "Landroid/media/MediaRecorder$OnErrorListener;", "Landroid/media/MediaRecorder$OnInfoListener;", "Landroid/content/Context;", "context", "LL9/c;", "appContext", "Lexpo/modules/audio/RecordingOptions;", "options", "<init>", "(Landroid/content/Context;LL9/c;Lexpo/modules/audio/RecordingOptions;)V", "", "U", "()Ljava/lang/String;", "", "Y", "()Ljava/lang/Double;", "LMa/D;", "Z0", "()V", "Landroid/media/MediaRecorder;", "T", "(Lexpo/modules/audio/RecordingOptions;)Landroid/media/MediaRecorder;", "recorder", "b1", "(Landroid/media/MediaRecorder;Lexpo/modules/audio/RecordingOptions;)V", "", "W", "()J", "", "B0", "()Z", "uid", "Landroid/media/AudioManager;", "audioManager", "Landroid/media/AudioDeviceInfo;", "p0", "(Ljava/lang/String;Landroid/media/AudioManager;)Landroid/media/AudioDeviceInfo;", "R0", "(Lexpo/modules/audio/RecordingOptions;)V", "V0", "atTimeSeconds", "forDurationSeconds", "X0", "(Ljava/lang/Double;Ljava/lang/Double;)V", "seconds", "W0", "(D)V", "d1", "Q0", "Landroid/os/Bundle;", "e1", "()Landroid/os/Bundle;", "S", "a0", "mr", "", "what", "extra", "onError", "(Landroid/media/MediaRecorder;II)V", "onInfo", "o0", "(Landroid/media/AudioManager;)Landroid/os/Bundle;", "", "b0", "(Landroid/media/AudioManager;)Ljava/util/List;", "a1", "(Ljava/lang/String;Landroid/media/AudioManager;)V", "s", "Landroid/content/Context;", "t", "Lexpo/modules/audio/RecordingOptions;", "u", "Ljava/lang/String;", "r0", "setFilePath", "(Ljava/lang/String;)V", "filePath", "v", "Z", "meteringEnabled", "w", "J", "durationAlreadyRecorded", "x", "M0", "setPrepared", "(Z)V", "isPrepared", "y", "Landroid/media/MediaRecorder;", "z", "v0", "id", "A", "x0", "setStartTime", "(J)V", "startTime", "B", "N0", "setRecording", "isRecording", "C", "G0", "setPaused", "isPaused", "Lxc/w0;", "D", "Lxc/w0;", "recordingTimerJob", "E", "getUseForegroundService", "c1", "useForegroundService", "F", "isRegisteredWithService", "expo-audio_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class AudioRecorder extends SharedObject implements MediaRecorder.OnErrorListener, MediaRecorder.OnInfoListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private long startTime;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private boolean isRecording;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private boolean isPaused;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3173w0 recordingTimerJob;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private boolean useForegroundService;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private boolean isRegisteredWithService;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final RecordingOptions options;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private String filePath;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean meteringEnabled;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private long durationAlreadyRecorded;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean isPrepared;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private MediaRecorder recorder;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final String id;

    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f34868u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ double f34869v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ AudioRecorder f34870w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(double d10, AudioRecorder audioRecorder, e eVar) {
            super(2, eVar);
            this.f34869v = d10;
            this.f34870w = audioRecorder;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            return new a(this.f34869v, this.f34870w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f34868u;
            if (i10 == 0) {
                r.b(obj);
                long j10 = (long) (this.f34869v * ((double) 1000));
                this.f34868u = 1;
                if (Y.a(j10, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            if (this.f34870w.getIsRecording() || this.f34870w.getIsPaused()) {
                this.f34870w.e1();
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class b extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f34871u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ String f34873w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, e eVar) {
            super(2, eVar);
            this.f34873w = str;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            return AudioRecorder.this.new b(this.f34873w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f34871u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            AudioRecorder audioRecorder = AudioRecorder.this;
            audioRecorder.b("recordingStatusUpdate", O.l(v.a("id", audioRecorder.getId()), v.a("isFinished", Sa.b.a(true)), v.a("hasError", Sa.b.a(false)), v.a("error", null), v.a("url", this.f34873w)));
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((b) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioRecorder(Context context, c cVar, RecordingOptions recordingOptions) {
        super(cVar);
        n.g(context, "context");
        n.g(cVar, "appContext");
        n.g(recordingOptions, "options");
        this.context = context;
        this.options = recordingOptions;
        this.meteringEnabled = recordingOptions.isMeteringEnabled();
        String string = UUID.randomUUID().toString();
        n.f(string, "toString(...)");
        this.id = string;
    }

    private final boolean B0() {
        return V0.b.a(this.context, "android.permission.RECORD_AUDIO") == 0;
    }

    private final MediaRecorder T(RecordingOptions options) {
        MediaRecorder mediaRecorder;
        if (Build.VERSION.SDK_INT >= 31) {
            h.a();
            mediaRecorder = g.a(this.context);
        } else {
            mediaRecorder = new MediaRecorder();
        }
        b1(mediaRecorder, options);
        return mediaRecorder;
    }

    private final String U() {
        Uri uriFromFile;
        String str = this.filePath;
        if (str == null || (uriFromFile = Uri.fromFile(new File(str))) == null) {
            return null;
        }
        return uriFromFile.toString();
    }

    private final long W() {
        long j10 = this.durationAlreadyRecorded;
        return this.isRecording ? j10 + (System.currentTimeMillis() - this.startTime) : j10;
    }

    private final Double Y() {
        MediaRecorder mediaRecorder;
        if (!this.meteringEnabled || (mediaRecorder = this.recorder) == null || !this.isRecording) {
            return null;
        }
        int maxAmplitude = 0;
        if (mediaRecorder != null) {
            try {
                maxAmplitude = mediaRecorder.getMaxAmplitude();
            } catch (Exception unused) {
            }
        }
        return maxAmplitude == 0 ? Double.valueOf(-160.0d) : Double.valueOf(((double) 20) * Math.log10(((double) maxAmplitude) / 32767.0d));
    }

    public static /* synthetic */ void Y0(AudioRecorder audioRecorder, Double d10, Double d11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = null;
        }
        if ((i10 & 2) != 0) {
            d11 = null;
        }
        audioRecorder.X0(d10, d11);
    }

    private final void Z0() {
        InterfaceC3173w0 interfaceC3173w0 = this.recordingTimerJob;
        if (interfaceC3173w0 != null) {
            InterfaceC3173w0.a.a(interfaceC3173w0, null, 1, null);
        }
        this.recordingTimerJob = null;
        MediaRecorder mediaRecorder = this.recorder;
        if (mediaRecorder != null) {
            mediaRecorder.release();
        }
        this.recorder = null;
        this.isRecording = false;
        this.isPaused = false;
        this.durationAlreadyRecorded = 0L;
        this.startTime = 0L;
        this.isPrepared = false;
    }

    private final void b1(MediaRecorder recorder, RecordingOptions options) {
        if (B0()) {
            RecordingSource audioSource = options.getAudioSource();
            recorder.setAudioSource(audioSource != null ? audioSource.toAudioSource() : 1);
            if (options.getOutputFormat() != null) {
                recorder.setOutputFormat(options.getOutputFormat().toMediaOutputFormat());
            } else {
                recorder.setOutputFormat(0);
            }
            if (options.getAudioEncoder() != null) {
                recorder.setAudioEncoder(options.getAudioEncoder().toMediaEncoding());
            } else {
                recorder.setAudioEncoder(0);
            }
            Double sampleRate = options.getSampleRate();
            if (sampleRate != null) {
                recorder.setAudioSamplingRate((int) sampleRate.doubleValue());
            }
            Double numberOfChannels = options.getNumberOfChannels();
            if (numberOfChannels != null) {
                recorder.setAudioChannels((int) numberOfChannels.doubleValue());
            }
            Double bitRate = options.getBitRate();
            if (bitRate != null) {
                recorder.setAudioEncodingBitRate((int) bitRate.doubleValue());
            }
            Integer maxFileSize = options.getMaxFileSize();
            if (maxFileSize != null) {
                recorder.setMaxFileSize(maxFileSize.intValue());
            }
            String str = "recording-" + UUID.randomUUID() + options.getExtension();
            try {
                File file = new File(this.context.getCacheDir(), "Audio");
                p.a(file);
                this.filePath = new File(file, str).getAbsolutePath();
            } catch (IOException unused) {
            }
            recorder.setOnErrorListener(this);
            recorder.setOnInfoListener(this);
            recorder.setOutputFile(this.filePath);
            this.isPrepared = false;
        }
    }

    private final AudioDeviceInfo p0(String uid, AudioManager audioManager) {
        int i10 = Integer.parseInt(uid);
        AudioDeviceInfo[] devices = audioManager.getDevices(1);
        n.f(devices, "getDevices(...)");
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            if (audioDeviceInfo.getId() == i10) {
                return audioDeviceInfo;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: G0, reason: from getter */
    public final boolean getIsPaused() {
        return this.isPaused;
    }

    /* JADX INFO: renamed from: M0, reason: from getter */
    public final boolean getIsPrepared() {
        return this.isPrepared;
    }

    /* JADX INFO: renamed from: N0, reason: from getter */
    public final boolean getIsRecording() {
        return this.isRecording;
    }

    public final void Q0() {
        MediaRecorder mediaRecorder = this.recorder;
        if (mediaRecorder != null) {
            mediaRecorder.pause();
        }
        this.durationAlreadyRecorded = W();
        this.isRecording = false;
        this.isPaused = true;
    }

    public final void R0(RecordingOptions options) throws o, V8.n {
        if (this.recorder != null || this.isPrepared || this.isRecording || this.isPaused) {
            throw new V8.n();
        }
        if (options == null) {
            options = this.options;
        }
        MediaRecorder mediaRecorderT = T(options);
        this.recorder = mediaRecorderT;
        try {
            mediaRecorderT.prepare();
            this.isPrepared = true;
        } catch (Exception e10) {
            mediaRecorderT.release();
            this.recorder = null;
            this.isPrepared = false;
            throw new o(e10);
        }
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public void S() {
        super.S();
        if (this.useForegroundService && this.isRegisteredWithService) {
            AudioRecordingService audioRecordingServiceA = AudioRecordingService.INSTANCE.a();
            if (audioRecordingServiceA != null) {
                audioRecordingServiceA.k(this);
            }
            this.isRegisteredWithService = false;
        }
        Z0();
    }

    public final void V0() {
        if (this.isPaused) {
            MediaRecorder mediaRecorder = this.recorder;
            if (mediaRecorder != null) {
                mediaRecorder.resume();
            }
        } else {
            MediaRecorder mediaRecorder2 = this.recorder;
            if (mediaRecorder2 != null) {
                mediaRecorder2.start();
            }
        }
        this.startTime = System.currentTimeMillis();
        this.isRecording = true;
        this.isPaused = false;
        if (!this.useForegroundService || this.isRegisteredWithService) {
            return;
        }
        AudioRecordingService.INSTANCE.b(this.context, this);
        this.isRegisteredWithService = true;
    }

    public final void W0(double seconds) {
        Y0(this, null, Double.valueOf(seconds), 1, null);
    }

    public final void X0(Double atTimeSeconds, Double forDurationSeconds) {
        N nU;
        InterfaceC3173w0 interfaceC3173w0 = this.recordingTimerJob;
        InterfaceC3173w0 interfaceC3173w0D = null;
        if (interfaceC3173w0 != null) {
            InterfaceC3173w0.a.a(interfaceC3173w0, null, 1, null);
        }
        if (forDurationSeconds == null) {
            V0();
            return;
        }
        double dDoubleValue = forDurationSeconds.doubleValue();
        V0();
        c cVarO = o();
        if (cVarO != null && (nU = cVarO.u()) != null) {
            interfaceC3173w0D = AbstractC3149k.d(nU, null, null, new a(dDoubleValue, this, null), 3, null);
        }
        this.recordingTimerJob = interfaceC3173w0D;
    }

    public final Bundle a0() {
        if (!B0()) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("canRecord", false);
            bundle.putBoolean("isRecording", false);
            bundle.putLong("durationMillis", 0L);
            bundle.putString("url", null);
            return bundle;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("canRecord", this.isPrepared);
        bundle2.putBoolean("isRecording", this.isRecording);
        bundle2.putLong("durationMillis", W());
        Double dY = Y();
        if (dY != null) {
            bundle2.putDouble("metering", dY.doubleValue());
        }
        String strU = U();
        if (strU != null) {
            bundle2.putString("url", strU);
        }
        return bundle2;
    }

    public final void a1(String uid, AudioManager audioManager) throws s, t {
        n.g(uid, "uid");
        n.g(audioManager, "audioManager");
        AudioDeviceInfo audioDeviceInfoP0 = p0(uid, audioManager);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 <= 28) {
            throw new t();
        }
        if (audioDeviceInfoP0 == null || audioDeviceInfoP0.getType() != 7) {
            if (i10 >= 31) {
                audioManager.clearCommunicationDevice();
            } else {
                audioManager.stopBluetoothSco();
            }
        } else if (i10 >= 31) {
            audioManager.setCommunicationDevice(audioDeviceInfoP0);
        } else {
            audioManager.startBluetoothSco();
        }
        MediaRecorder mediaRecorder = this.recorder;
        if (n.c(mediaRecorder != null ? Boolean.valueOf(mediaRecorder.setPreferredDevice(audioDeviceInfoP0)) : null, Boolean.FALSE)) {
            throw new s();
        }
    }

    public final List b0(AudioManager audioManager) {
        Bundle bundleB;
        n.g(audioManager, "audioManager");
        AudioDeviceInfo[] devices = audioManager.getDevices(1);
        n.f(devices, "getDevices(...)");
        ArrayList arrayList = new ArrayList();
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            int type = audioDeviceInfo.getType();
            if (type == 3 || type == 7 || type == 15) {
                n.d(audioDeviceInfo);
                bundleB = p.b(audioDeviceInfo);
            } else {
                bundleB = null;
            }
            if (bundleB != null) {
                arrayList.add(bundleB);
            }
        }
        return arrayList;
    }

    public final void c1(boolean z10) {
        this.useForegroundService = z10;
    }

    public final void d1(double seconds) {
        Y0(this, Double.valueOf(seconds), null, 2, null);
    }

    public final Bundle e1() {
        N nU;
        String strU = U();
        if (this.useForegroundService && this.isRegisteredWithService) {
            AudioRecordingService audioRecordingServiceA = AudioRecordingService.INSTANCE.a();
            if (audioRecordingServiceA != null) {
                audioRecordingServiceA.k(this);
            }
            this.isRegisteredWithService = false;
        }
        try {
            MediaRecorder mediaRecorder = this.recorder;
            if (mediaRecorder != null) {
                mediaRecorder.stop();
            }
            long jW = W();
            Z0();
            Bundle bundle = new Bundle();
            bundle.putBoolean("canRecord", false);
            bundle.putBoolean("isRecording", false);
            bundle.putLong("durationMillis", jW);
            if (strU != null) {
                bundle.putString("url", strU);
            }
            c cVarO = o();
            if (cVarO != null && (nU = cVarO.u()) != null) {
                AbstractC3149k.d(nU, null, null, new b(strU, null), 3, null);
            }
            return bundle;
        } catch (Throwable th) {
            Z0();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    public final Bundle o0(AudioManager audioManager) throws V8.r, q {
        AudioDeviceInfo routedDevice;
        n.g(audioManager, "audioManager");
        if (Build.VERSION.SDK_INT < 28) {
            throw new V8.r();
        }
        if (this.isRecording) {
            try {
                MediaRecorder mediaRecorder = this.recorder;
                if (mediaRecorder != null) {
                    routedDevice = mediaRecorder.getRoutedDevice();
                } else {
                    routedDevice = null;
                }
            } catch (Exception unused) {
            }
        } else {
            routedDevice = null;
        }
        if (routedDevice == null) {
            MediaRecorder mediaRecorder2 = this.recorder;
            routedDevice = mediaRecorder2 != null ? mediaRecorder2.getPreferredDevice() : null;
        }
        if (routedDevice == null) {
            Iterator itA = AbstractC1945c.a(audioManager.getDevices(1));
            while (itA.hasNext()) {
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) itA.next();
                if (audioDeviceInfo.getType() == 15) {
                    MediaRecorder mediaRecorder3 = this.recorder;
                    if (mediaRecorder3 != null) {
                        mediaRecorder3.setPreferredDevice(audioDeviceInfo);
                    }
                    routedDevice = audioDeviceInfo;
                    break;
                }
            }
        }
        if (routedDevice != null) {
            return p.b(routedDevice);
        }
        throw new q();
    }

    @Override // android.media.MediaRecorder.OnErrorListener
    public void onError(MediaRecorder mr, int what, int extra) {
        String str = "An unknown recording error occurred";
        if (what != 1 && what == 100) {
            str = "The media server has crashed";
        }
        Boolean bool = Boolean.TRUE;
        b("recordingStatusUpdate", O.l(v.a("isFinished", bool), v.a("hasError", bool), v.a("error", str), v.a("url", null)));
    }

    @Override // android.media.MediaRecorder.OnInfoListener
    public void onInfo(MediaRecorder mr, int what, int extra) {
        if (what == 801) {
            MediaRecorder mediaRecorder = this.recorder;
            if (mediaRecorder != null) {
                mediaRecorder.stop();
            }
            Boolean bool = Boolean.TRUE;
            b("recordingStatusUpdate", O.l(v.a("isFinished", bool), v.a("hasError", bool), v.a("error", null), v.a("url", U())));
        }
    }

    /* JADX INFO: renamed from: r0, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    /* JADX INFO: renamed from: v0, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: x0, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }
}
