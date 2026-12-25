package expo.modules.audio.service;

import Ma.D;
import Na.AbstractC1199u;
import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.audio.AudioRecorder;
import expo.modules.audio.service.AudioRecordingService;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p177m7.h;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 (2\u00020\u0001:\u0002)*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u0011\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003R\u0018\u0010\u001f\u001a\u00060\u001cR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130!0 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006+"}, d2 = {"Lexpo/modules/audio/service/AudioRecordingService;", "Landroid/app/Service;", "<init>", "()V", "LMa/D;", "f", "Landroid/app/Notification;", "e", "()Landroid/app/Notification;", "i", "j", "onCreate", "Landroid/content/Intent;", "intent", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Lexpo/modules/audio/AudioRecorder;", "recorder", "g", "(Lexpo/modules/audio/AudioRecorder;)V", "k", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onDestroy", "Lexpo/modules/audio/service/AudioRecordingService$a;", "q", "Lexpo/modules/audio/service/AudioRecordingService$a;", "binder", "", "Ljava/lang/ref/WeakReference;", "r", "Ljava/util/Set;", "activeRecorders", "s", "I", "notificationId", "t", "a", "b", "expo-audio_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class AudioRecordingService extends Service {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static volatile AudioRecordingService f34895u;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final a binder = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Set activeRecorders = new LinkedHashSet();

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int notificationId = 2001;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Set f34896v = new LinkedHashSet();

    public final class a extends Binder {
        public a() {
        }
    }

    /* JADX INFO: renamed from: expo.modules.audio.service.AudioRecordingService$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AudioRecordingService a() {
            return AudioRecordingService.f34895u;
        }

        public final void b(Context context, AudioRecorder audioRecorder) {
            n.g(context, "context");
            n.g(audioRecorder, "recorder");
            Intent intent = new Intent(context, (Class<?>) AudioRecordingService.class);
            intent.setAction("expo.modules.audio.action.START_RECORDING");
            AudioRecordingService audioRecordingServiceA = a();
            if (audioRecordingServiceA != null) {
                audioRecordingServiceA.g(audioRecorder);
                D d10 = D.f10906a;
                return;
            }
            synchronized (AudioRecordingService.f34896v) {
                AudioRecordingService.f34896v.add(audioRecorder);
            }
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(intent);
            } else {
                context.startService(intent);
            }
        }

        private Companion() {
        }
    }

    private final Notification e() {
        Intent intent = new Intent(this, (Class<?>) AudioRecordingService.class);
        intent.setAction("expo.modules.audio.action.STOP_RECORDING");
        PendingIntent service = PendingIntent.getService(this, 0, intent, 201326592);
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        Notification notificationB = new U0.n.d(this, "expo_audio_recording_channel").j("Recording audio").i("Tap to return to app").p(R.drawable.ic_btn_speak_now).n(true).h(launchIntentForPackage != null ? PendingIntent.getActivity(this, 0, launchIntentForPackage, 201326592) : null).a(R.drawable.ic_delete, "Stop", service).f("service").b();
        n.f(notificationB, "build(...)");
        return notificationB;
    }

    private final void f() {
        if (Build.VERSION.SDK_INT >= 26) {
            Object systemService = getSystemService("notification");
            n.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            if (notificationManager.getNotificationChannel("expo_audio_recording_channel") == null) {
                p290u8.a.a();
                NotificationChannel notificationChannelA = h.a("expo_audio_recording_channel", "Audio Recording", 2);
                notificationChannelA.setDescription("Shows when audio is being recorded in the background");
                notificationManager.createNotificationChannel(notificationChannelA);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(WeakReference weakReference) {
        n.g(weakReference, "it");
        return weakReference.get() == null;
    }

    private final void i() {
        Notification notificationE = e();
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                startForeground(this.notificationId, notificationE, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            } else {
                startForeground(this.notificationId, notificationE);
            }
        } catch (Exception unused) {
        }
    }

    private final void j() {
        Iterator it = this.activeRecorders.iterator();
        while (it.hasNext()) {
            AudioRecorder audioRecorder = (AudioRecorder) ((WeakReference) it.next()).get();
            if (audioRecorder != null) {
                audioRecorder.e1();
            }
        }
        this.activeRecorders.clear();
        stopSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(AudioRecorder audioRecorder, WeakReference weakReference) {
        n.g(weakReference, "it");
        return n.c(weakReference.get(), audioRecorder) || weakReference.get() == null;
    }

    public final void g(AudioRecorder recorder) {
        n.g(recorder, "recorder");
        AbstractC1199u.H(this.activeRecorders, new Function1() { // from class: W8.n
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Boolean.valueOf(AudioRecordingService.h((WeakReference) obj));
            }
        });
        this.activeRecorders.add(new WeakReference(recorder));
        if (this.activeRecorders.size() == 1) {
            i();
        }
    }

    public final void k(final AudioRecorder recorder) {
        n.g(recorder, "recorder");
        AbstractC1199u.H(this.activeRecorders, new Function1() { // from class: W8.o
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Boolean.valueOf(AudioRecordingService.l(recorder, (WeakReference) obj));
            }
        });
        if (this.activeRecorders.isEmpty()) {
            stopSelf();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.binder;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.d("AudioRecordingService", "Service onCreate()");
        f34895u = this;
        f();
        Set set = f34896v;
        synchronized (set) {
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    g((AudioRecorder) it.next());
                }
                f34896v.clear();
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        f34895u = null;
        this.activeRecorders.clear();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action = intent != null ? intent.getAction() : null;
        if (action == null) {
            return 2;
        }
        int iHashCode = action.hashCode();
        if (iHashCode != 509630199) {
            if (iHashCode != 1004558481 || !action.equals("expo.modules.audio.action.STOP_RECORDING")) {
                return 2;
            }
            j();
            return 2;
        }
        if (!action.equals("expo.modules.audio.action.START_RECORDING") || this.activeRecorders.isEmpty()) {
            return 2;
        }
        i();
        return 2;
    }
}
