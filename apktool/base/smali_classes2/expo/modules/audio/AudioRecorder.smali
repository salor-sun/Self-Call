.class public final Lexpo/modules/audio/AudioRecorder;
.super Lexpo/modules/kotlin/sharedobjects/SharedObject;
.source "SourceFile"

# interfaces
.implements Landroid/media/MediaRecorder$OnErrorListener;
.implements Landroid/media/MediaRecorder$OnInfoListener;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0010 \n\u0002\u0008+\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u000cH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J!\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010!\u001a\u00020\u000c2\u0006\u0010#\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008%\u0010&J\u0017\u0010\'\u001a\u00020\u00122\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\'\u0010(J\r\u0010)\u001a\u00020\u0012\u00a2\u0006\u0004\u0008)\u0010\u0014J%\u0010,\u001a\u00020\u00122\n\u0008\u0002\u0010*\u001a\u0004\u0018\u00010\u000f2\n\u0008\u0002\u0010+\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008,\u0010-J\u0015\u0010/\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u000f\u00a2\u0006\u0004\u0008/\u00100J\u0015\u00101\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u000f\u00a2\u0006\u0004\u00081\u00100J\r\u00102\u001a\u00020\u0012\u00a2\u0006\u0004\u00082\u0010\u0014J\r\u00104\u001a\u000203\u00a2\u0006\u0004\u00084\u00105J\u000f\u00106\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u00086\u0010\u0014J\r\u00107\u001a\u000203\u00a2\u0006\u0004\u00087\u00105J)\u0010<\u001a\u00020\u00122\u0008\u00108\u001a\u0004\u0018\u00010\u00152\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u000209H\u0016\u00a2\u0006\u0004\u0008<\u0010=J)\u0010>\u001a\u00020\u00122\u0008\u00108\u001a\u0004\u0018\u00010\u00152\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u000209H\u0016\u00a2\u0006\u0004\u0008>\u0010=J\u0015\u0010?\u001a\u0002032\u0006\u0010#\u001a\u00020\"\u00a2\u0006\u0004\u0008?\u0010@J\u001b\u0010B\u001a\u0008\u0012\u0004\u0012\u0002030A2\u0006\u0010#\u001a\u00020\"\u00a2\u0006\u0004\u0008B\u0010CJ\u001d\u0010D\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u000c2\u0006\u0010#\u001a\u00020\"\u00a2\u0006\u0004\u0008D\u0010ER\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR$\u0010O\u001a\u0004\u0018\u00010\u000c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008J\u0010K\u001a\u0004\u0008L\u0010\u000e\"\u0004\u0008M\u0010NR\u0016\u0010R\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\u0016\u0010U\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008S\u0010TR\"\u0010Z\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008V\u0010Q\u001a\u0004\u0008W\u0010 \"\u0004\u0008X\u0010YR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008[\u0010\\R\u0017\u0010_\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008]\u0010K\u001a\u0004\u0008^\u0010\u000eR\"\u0010d\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008`\u0010T\u001a\u0004\u0008a\u0010\u001d\"\u0004\u0008b\u0010cR\"\u0010h\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008e\u0010Q\u001a\u0004\u0008f\u0010 \"\u0004\u0008g\u0010YR\"\u0010l\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008i\u0010Q\u001a\u0004\u0008j\u0010 \"\u0004\u0008k\u0010YR\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008n\u0010oR\"\u0010t\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008q\u0010Q\u001a\u0004\u0008r\u0010 \"\u0004\u0008s\u0010YR\u0016\u0010v\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008u\u0010Q\u00a8\u0006w"
    }
    d2 = {
        "Lexpo/modules/audio/AudioRecorder;",
        "Lexpo/modules/kotlin/sharedobjects/SharedObject;",
        "Landroid/media/MediaRecorder$OnErrorListener;",
        "Landroid/media/MediaRecorder$OnInfoListener;",
        "Landroid/content/Context;",
        "context",
        "LL9/c;",
        "appContext",
        "Lexpo/modules/audio/RecordingOptions;",
        "options",
        "<init>",
        "(Landroid/content/Context;LL9/c;Lexpo/modules/audio/RecordingOptions;)V",
        "",
        "U",
        "()Ljava/lang/String;",
        "",
        "Y",
        "()Ljava/lang/Double;",
        "LMa/D;",
        "Z0",
        "()V",
        "Landroid/media/MediaRecorder;",
        "T",
        "(Lexpo/modules/audio/RecordingOptions;)Landroid/media/MediaRecorder;",
        "recorder",
        "b1",
        "(Landroid/media/MediaRecorder;Lexpo/modules/audio/RecordingOptions;)V",
        "",
        "W",
        "()J",
        "",
        "B0",
        "()Z",
        "uid",
        "Landroid/media/AudioManager;",
        "audioManager",
        "Landroid/media/AudioDeviceInfo;",
        "p0",
        "(Ljava/lang/String;Landroid/media/AudioManager;)Landroid/media/AudioDeviceInfo;",
        "R0",
        "(Lexpo/modules/audio/RecordingOptions;)V",
        "V0",
        "atTimeSeconds",
        "forDurationSeconds",
        "X0",
        "(Ljava/lang/Double;Ljava/lang/Double;)V",
        "seconds",
        "W0",
        "(D)V",
        "d1",
        "Q0",
        "Landroid/os/Bundle;",
        "e1",
        "()Landroid/os/Bundle;",
        "S",
        "a0",
        "mr",
        "",
        "what",
        "extra",
        "onError",
        "(Landroid/media/MediaRecorder;II)V",
        "onInfo",
        "o0",
        "(Landroid/media/AudioManager;)Landroid/os/Bundle;",
        "",
        "b0",
        "(Landroid/media/AudioManager;)Ljava/util/List;",
        "a1",
        "(Ljava/lang/String;Landroid/media/AudioManager;)V",
        "s",
        "Landroid/content/Context;",
        "t",
        "Lexpo/modules/audio/RecordingOptions;",
        "u",
        "Ljava/lang/String;",
        "r0",
        "setFilePath",
        "(Ljava/lang/String;)V",
        "filePath",
        "v",
        "Z",
        "meteringEnabled",
        "w",
        "J",
        "durationAlreadyRecorded",
        "x",
        "M0",
        "setPrepared",
        "(Z)V",
        "isPrepared",
        "y",
        "Landroid/media/MediaRecorder;",
        "z",
        "v0",
        "id",
        "A",
        "x0",
        "setStartTime",
        "(J)V",
        "startTime",
        "B",
        "N0",
        "setRecording",
        "isRecording",
        "C",
        "G0",
        "setPaused",
        "isPaused",
        "Lxc/w0;",
        "D",
        "Lxc/w0;",
        "recordingTimerJob",
        "E",
        "getUseForegroundService",
        "c1",
        "useForegroundService",
        "F",
        "isRegisteredWithService",
        "expo-audio_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private A:J

.field private B:Z

.field private C:Z

.field private D:Lxc/w0;

.field private E:Z

.field private F:Z

.field private final s:Landroid/content/Context;

.field private final t:Lexpo/modules/audio/RecordingOptions;

.field private u:Ljava/lang/String;

.field private v:Z

.field private w:J

.field private x:Z

.field private y:Landroid/media/MediaRecorder;

.field private final z:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;LL9/c;Lexpo/modules/audio/RecordingOptions;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "appContext"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "options"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p2}, Lexpo/modules/kotlin/sharedobjects/SharedObject;-><init>(LL9/c;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lexpo/modules/audio/AudioRecorder;->s:Landroid/content/Context;

    .line 20
    .line 21
    iput-object p3, p0, Lexpo/modules/audio/AudioRecorder;->t:Lexpo/modules/audio/RecordingOptions;

    .line 22
    .line 23
    invoke-virtual {p3}, Lexpo/modules/audio/RecordingOptions;->isMeteringEnabled()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iput-boolean p1, p0, Lexpo/modules/audio/AudioRecorder;->v:Z

    .line 28
    .line 29
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const-string p2, "toString(...)"

    .line 38
    .line 39
    invoke-static {p1, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Lexpo/modules/audio/AudioRecorder;->z:Ljava/lang/String;

    .line 43
    .line 44
    return-void
.end method

.method private final B0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/AudioRecorder;->s:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "android.permission.RECORD_AUDIO"

    .line 4
    .line 5
    invoke-static {v0, v1}, LV0/b;->a(Landroid/content/Context;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method private final T(Lexpo/modules/audio/RecordingOptions;)Landroid/media/MediaRecorder;
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {}, LV8/h;->a()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lexpo/modules/audio/AudioRecorder;->s:Landroid/content/Context;

    .line 11
    .line 12
    invoke-static {v0}, LV8/g;->a(Landroid/content/Context;)Landroid/media/MediaRecorder;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v0, Landroid/media/MediaRecorder;

    .line 18
    .line 19
    invoke-direct {v0}, Landroid/media/MediaRecorder;-><init>()V

    .line 20
    .line 21
    .line 22
    :goto_0
    invoke-direct {p0, v0, p1}, Lexpo/modules/audio/AudioRecorder;->b1(Landroid/media/MediaRecorder;Lexpo/modules/audio/RecordingOptions;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method private final U()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/AudioRecorder;->u:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Ljava/io/File;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v1}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    return-object v0
.end method

.method private final W()J
    .locals 6

    .line 1
    iget-wide v0, p0, Lexpo/modules/audio/AudioRecorder;->w:J

    .line 2
    .line 3
    iget-boolean v2, p0, Lexpo/modules/audio/AudioRecorder;->B:Z

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    iget-wide v4, p0, Lexpo/modules/audio/AudioRecorder;->A:J

    .line 12
    .line 13
    sub-long/2addr v2, v4

    .line 14
    add-long/2addr v0, v2

    .line 15
    :cond_0
    return-wide v0
.end method

.method private final Y()Ljava/lang/Double;
    .locals 6

    .line 1
    iget-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->v:Z

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lexpo/modules/audio/AudioRecorder;->y:Landroid/media/MediaRecorder;

    .line 6
    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    iget-boolean v1, p0, Lexpo/modules/audio/AudioRecorder;->B:Z

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    :try_start_0
    invoke-virtual {v0}, Landroid/media/MediaRecorder;->getMaxAmplitude()I

    .line 18
    .line 19
    .line 20
    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    :catch_0
    :cond_1
    if-nez v1, :cond_2

    .line 22
    .line 23
    const-wide/high16 v0, -0x3f9c000000000000L    # -160.0

    .line 24
    .line 25
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    goto :goto_0

    .line 30
    :cond_2
    const/16 v0, 0x14

    .line 31
    .line 32
    int-to-double v2, v0

    .line 33
    int-to-double v0, v1

    .line 34
    const-wide v4, 0x40dfffc000000000L    # 32767.0

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    div-double/2addr v0, v4

    .line 40
    invoke-static {v0, v1}, Ljava/lang/Math;->log10(D)D

    .line 41
    .line 42
    .line 43
    move-result-wide v0

    .line 44
    mul-double/2addr v2, v0

    .line 45
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :goto_0
    return-object v0

    .line 50
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 51
    return-object v0
.end method

.method public static synthetic Y0(Lexpo/modules/audio/AudioRecorder;Ljava/lang/Double;Ljava/lang/Double;ILjava/lang/Object;)V
    .locals 1

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p4, :cond_0

    .line 5
    .line 6
    move-object p1, v0

    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    move-object p2, v0

    .line 12
    :cond_1
    invoke-virtual {p0, p1, p2}, Lexpo/modules/audio/AudioRecorder;->X0(Ljava/lang/Double;Ljava/lang/Double;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private final Z0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/AudioRecorder;->D:Lxc/w0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-static {v0, v1, v2, v1}, Lxc/w0$a;->a(Lxc/w0;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iput-object v1, p0, Lexpo/modules/audio/AudioRecorder;->D:Lxc/w0;

    .line 11
    .line 12
    iget-object v0, p0, Lexpo/modules/audio/AudioRecorder;->y:Landroid/media/MediaRecorder;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/media/MediaRecorder;->release()V

    .line 17
    .line 18
    .line 19
    :cond_1
    iput-object v1, p0, Lexpo/modules/audio/AudioRecorder;->y:Landroid/media/MediaRecorder;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->B:Z

    .line 23
    .line 24
    iput-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->C:Z

    .line 25
    .line 26
    const-wide/16 v1, 0x0

    .line 27
    .line 28
    iput-wide v1, p0, Lexpo/modules/audio/AudioRecorder;->w:J

    .line 29
    .line 30
    iput-wide v1, p0, Lexpo/modules/audio/AudioRecorder;->A:J

    .line 31
    .line 32
    iput-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->x:Z

    .line 33
    .line 34
    return-void
.end method

.method private final b1(Landroid/media/MediaRecorder;Lexpo/modules/audio/RecordingOptions;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lexpo/modules/audio/AudioRecorder;->B0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p2}, Lexpo/modules/audio/RecordingOptions;->getAudioSource()Lexpo/modules/audio/RecordingSource;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0}, Lexpo/modules/audio/RecordingSource;->toAudioSource()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v0, 0x1

    .line 20
    :goto_0
    invoke-virtual {p1, v0}, Landroid/media/MediaRecorder;->setAudioSource(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2}, Lexpo/modules/audio/RecordingOptions;->getOutputFormat()Lexpo/modules/audio/AndroidOutputFormat;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const/4 v1, 0x0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-virtual {p2}, Lexpo/modules/audio/RecordingOptions;->getOutputFormat()Lexpo/modules/audio/AndroidOutputFormat;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Lexpo/modules/audio/AndroidOutputFormat;->toMediaOutputFormat()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-virtual {p1, v0}, Landroid/media/MediaRecorder;->setOutputFormat(I)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    invoke-virtual {p1, v1}, Landroid/media/MediaRecorder;->setOutputFormat(I)V

    .line 43
    .line 44
    .line 45
    :goto_1
    invoke-virtual {p2}, Lexpo/modules/audio/RecordingOptions;->getAudioEncoder()Lexpo/modules/audio/AndroidAudioEncoder;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    invoke-virtual {p2}, Lexpo/modules/audio/RecordingOptions;->getAudioEncoder()Lexpo/modules/audio/AndroidAudioEncoder;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Lexpo/modules/audio/AndroidAudioEncoder;->toMediaEncoding()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    invoke-virtual {p1, v0}, Landroid/media/MediaRecorder;->setAudioEncoder(I)V

    .line 60
    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_3
    invoke-virtual {p1, v1}, Landroid/media/MediaRecorder;->setAudioEncoder(I)V

    .line 64
    .line 65
    .line 66
    :goto_2
    invoke-virtual {p2}, Lexpo/modules/audio/RecordingOptions;->getSampleRate()Ljava/lang/Double;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eqz v0, :cond_4

    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    .line 73
    .line 74
    .line 75
    move-result-wide v2

    .line 76
    double-to-int v0, v2

    .line 77
    invoke-virtual {p1, v0}, Landroid/media/MediaRecorder;->setAudioSamplingRate(I)V

    .line 78
    .line 79
    .line 80
    :cond_4
    invoke-virtual {p2}, Lexpo/modules/audio/RecordingOptions;->getNumberOfChannels()Ljava/lang/Double;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    if-eqz v0, :cond_5

    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    .line 87
    .line 88
    .line 89
    move-result-wide v2

    .line 90
    double-to-int v0, v2

    .line 91
    invoke-virtual {p1, v0}, Landroid/media/MediaRecorder;->setAudioChannels(I)V

    .line 92
    .line 93
    .line 94
    :cond_5
    invoke-virtual {p2}, Lexpo/modules/audio/RecordingOptions;->getBitRate()Ljava/lang/Double;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    if-eqz v0, :cond_6

    .line 99
    .line 100
    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    .line 101
    .line 102
    .line 103
    move-result-wide v2

    .line 104
    double-to-int v0, v2

    .line 105
    invoke-virtual {p1, v0}, Landroid/media/MediaRecorder;->setAudioEncodingBitRate(I)V

    .line 106
    .line 107
    .line 108
    :cond_6
    invoke-virtual {p2}, Lexpo/modules/audio/RecordingOptions;->getMaxFileSize()Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    if-eqz v0, :cond_7

    .line 113
    .line 114
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    int-to-long v2, v0

    .line 119
    invoke-virtual {p1, v2, v3}, Landroid/media/MediaRecorder;->setMaxFileSize(J)V

    .line 120
    .line 121
    .line 122
    :cond_7
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-virtual {p2}, Lexpo/modules/audio/RecordingOptions;->getExtension()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    new-instance v2, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 133
    .line 134
    .line 135
    const-string v3, "recording-"

    .line 136
    .line 137
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    :try_start_0
    new-instance v0, Ljava/io/File;

    .line 151
    .line 152
    iget-object v2, p0, Lexpo/modules/audio/AudioRecorder;->s:Landroid/content/Context;

    .line 153
    .line 154
    invoke-virtual {v2}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    const-string v3, "Audio"

    .line 159
    .line 160
    invoke-direct {v0, v2, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-static {v0}, LV8/p;->a(Ljava/io/File;)Ljava/io/File;

    .line 164
    .line 165
    .line 166
    new-instance v2, Ljava/io/File;

    .line 167
    .line 168
    invoke-direct {v2, v0, p2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p2

    .line 175
    iput-object p2, p0, Lexpo/modules/audio/AudioRecorder;->u:Ljava/lang/String;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 176
    .line 177
    :catch_0
    invoke-virtual {p1, p0}, Landroid/media/MediaRecorder;->setOnErrorListener(Landroid/media/MediaRecorder$OnErrorListener;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p1, p0}, Landroid/media/MediaRecorder;->setOnInfoListener(Landroid/media/MediaRecorder$OnInfoListener;)V

    .line 181
    .line 182
    .line 183
    iget-object p2, p0, Lexpo/modules/audio/AudioRecorder;->u:Ljava/lang/String;

    .line 184
    .line 185
    invoke-virtual {p1, p2}, Landroid/media/MediaRecorder;->setOutputFile(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    iput-boolean v1, p0, Lexpo/modules/audio/AudioRecorder;->x:Z

    .line 189
    .line 190
    return-void
.end method

.method private final p0(Ljava/lang/String;Landroid/media/AudioManager;)Landroid/media/AudioDeviceInfo;
    .locals 4

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p2, v0}, Landroid/media/AudioManager;->getDevices(I)[Landroid/media/AudioDeviceInfo;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    const-string v0, "getDevices(...)"

    .line 11
    .line 12
    invoke-static {p2, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    array-length v0, p2

    .line 16
    const/4 v1, 0x0

    .line 17
    :goto_0
    if-ge v1, v0, :cond_1

    .line 18
    .line 19
    aget-object v2, p2, v1

    .line 20
    .line 21
    invoke-virtual {v2}, Landroid/media/AudioDeviceInfo;->getId()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-ne v3, p1, :cond_0

    .line 26
    .line 27
    return-object v2

    .line 28
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 p1, 0x0

    .line 32
    return-object p1
.end method


# virtual methods
.method public final G0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->C:Z

    .line 2
    .line 3
    return v0
.end method

.method public final M0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->x:Z

    .line 2
    .line 3
    return v0
.end method

.method public final N0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->B:Z

    .line 2
    .line 3
    return v0
.end method

.method public final Q0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/AudioRecorder;->y:Landroid/media/MediaRecorder;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/media/MediaRecorder;->pause()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-direct {p0}, Lexpo/modules/audio/AudioRecorder;->W()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    iput-wide v0, p0, Lexpo/modules/audio/AudioRecorder;->w:J

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->B:Z

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    iput-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->C:Z

    .line 19
    .line 20
    return-void
.end method

.method public final R0(Lexpo/modules/audio/RecordingOptions;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/AudioRecorder;->y:Landroid/media/MediaRecorder;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->x:Z

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->B:Z

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    iget-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->C:Z

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, Lexpo/modules/audio/AudioRecorder;->t:Lexpo/modules/audio/RecordingOptions;

    .line 20
    .line 21
    :cond_0
    invoke-direct {p0, p1}, Lexpo/modules/audio/AudioRecorder;->T(Lexpo/modules/audio/RecordingOptions;)Landroid/media/MediaRecorder;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lexpo/modules/audio/AudioRecorder;->y:Landroid/media/MediaRecorder;

    .line 26
    .line 27
    :try_start_0
    invoke-virtual {p1}, Landroid/media/MediaRecorder;->prepare()V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    iput-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->x:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    return-void

    .line 34
    :catch_0
    move-exception v0

    .line 35
    invoke-virtual {p1}, Landroid/media/MediaRecorder;->release()V

    .line 36
    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    iput-object p1, p0, Lexpo/modules/audio/AudioRecorder;->y:Landroid/media/MediaRecorder;

    .line 40
    .line 41
    const/4 p1, 0x0

    .line 42
    iput-boolean p1, p0, Lexpo/modules/audio/AudioRecorder;->x:Z

    .line 43
    .line 44
    new-instance p1, LV8/o;

    .line 45
    .line 46
    invoke-direct {p1, v0}, LV8/o;-><init>(Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_1
    new-instance p1, LV8/n;

    .line 51
    .line 52
    invoke-direct {p1}, LV8/n;-><init>()V

    .line 53
    .line 54
    .line 55
    throw p1
.end method

.method public S()V
    .locals 1

    .line 1
    invoke-super {p0}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->S()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->E:Z

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->F:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    sget-object v0, Lexpo/modules/audio/service/AudioRecordingService;->t:Lexpo/modules/audio/service/AudioRecordingService$b;

    .line 13
    .line 14
    invoke-virtual {v0}, Lexpo/modules/audio/service/AudioRecordingService$b;->a()Lexpo/modules/audio/service/AudioRecordingService;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lexpo/modules/audio/service/AudioRecordingService;->k(Lexpo/modules/audio/AudioRecorder;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    iput-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->F:Z

    .line 25
    .line 26
    :cond_1
    invoke-direct {p0}, Lexpo/modules/audio/AudioRecorder;->Z0()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final V0()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->C:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lexpo/modules/audio/AudioRecorder;->y:Landroid/media/MediaRecorder;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/media/MediaRecorder;->resume()V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lexpo/modules/audio/AudioRecorder;->y:Landroid/media/MediaRecorder;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/media/MediaRecorder;->start()V

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    iput-wide v0, p0, Lexpo/modules/audio/AudioRecorder;->A:J

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->B:Z

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    iput-boolean v1, p0, Lexpo/modules/audio/AudioRecorder;->C:Z

    .line 31
    .line 32
    iget-boolean v1, p0, Lexpo/modules/audio/AudioRecorder;->E:Z

    .line 33
    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    iget-boolean v1, p0, Lexpo/modules/audio/AudioRecorder;->F:Z

    .line 37
    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    sget-object v1, Lexpo/modules/audio/service/AudioRecordingService;->t:Lexpo/modules/audio/service/AudioRecordingService$b;

    .line 41
    .line 42
    iget-object v2, p0, Lexpo/modules/audio/AudioRecorder;->s:Landroid/content/Context;

    .line 43
    .line 44
    invoke-virtual {v1, v2, p0}, Lexpo/modules/audio/service/AudioRecordingService$b;->b(Landroid/content/Context;Lexpo/modules/audio/AudioRecorder;)V

    .line 45
    .line 46
    .line 47
    iput-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->F:Z

    .line 48
    .line 49
    :cond_2
    return-void
.end method

.method public final W0(D)V
    .locals 1

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 p2, 0x1

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-static {p0, v0, p1, p2, v0}, Lexpo/modules/audio/AudioRecorder;->Y0(Lexpo/modules/audio/AudioRecorder;Ljava/lang/Double;Ljava/lang/Double;ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final X0(Ljava/lang/Double;Ljava/lang/Double;)V
    .locals 8

    .line 1
    iget-object p1, p0, Lexpo/modules/audio/AudioRecorder;->D:Lxc/w0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-static {p1, v0, v1, v0}, Lxc/w0$a;->a(Lxc/w0;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    if-eqz p2, :cond_2

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/lang/Number;->doubleValue()D

    .line 13
    .line 14
    .line 15
    move-result-wide p1

    .line 16
    invoke-virtual {p0}, Lexpo/modules/audio/AudioRecorder;->V0()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->o()LL9/c;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1}, LL9/c;->u()Lxc/N;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    new-instance v5, Lexpo/modules/audio/AudioRecorder$a;

    .line 32
    .line 33
    invoke-direct {v5, p1, p2, p0, v0}, Lexpo/modules/audio/AudioRecorder$a;-><init>(DLexpo/modules/audio/AudioRecorder;LQa/e;)V

    .line 34
    .line 35
    .line 36
    const/4 v6, 0x3

    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v3, 0x0

    .line 39
    const/4 v4, 0x0

    .line 40
    invoke-static/range {v2 .. v7}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    :cond_1
    iput-object v0, p0, Lexpo/modules/audio/AudioRecorder;->D:Lxc/w0;

    .line 45
    .line 46
    return-void

    .line 47
    :cond_2
    invoke-virtual {p0}, Lexpo/modules/audio/AudioRecorder;->V0()V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final a0()Landroid/os/Bundle;
    .locals 6

    .line 1
    invoke-direct {p0}, Lexpo/modules/audio/AudioRecorder;->B0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "url"

    .line 6
    .line 7
    const-string v2, "durationMillis"

    .line 8
    .line 9
    const-string v3, "isRecording"

    .line 10
    .line 11
    const-string v4, "canRecord"

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    new-instance v0, Landroid/os/Bundle;

    .line 16
    .line 17
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 18
    .line 19
    .line 20
    iget-boolean v5, p0, Lexpo/modules/audio/AudioRecorder;->x:Z

    .line 21
    .line 22
    invoke-virtual {v0, v4, v5}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 23
    .line 24
    .line 25
    iget-boolean v4, p0, Lexpo/modules/audio/AudioRecorder;->B:Z

    .line 26
    .line 27
    invoke-virtual {v0, v3, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 28
    .line 29
    .line 30
    invoke-direct {p0}, Lexpo/modules/audio/AudioRecorder;->W()J

    .line 31
    .line 32
    .line 33
    move-result-wide v3

    .line 34
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 35
    .line 36
    .line 37
    invoke-direct {p0}, Lexpo/modules/audio/AudioRecorder;->Y()Ljava/lang/Double;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/Number;->doubleValue()D

    .line 44
    .line 45
    .line 46
    move-result-wide v2

    .line 47
    const-string v4, "metering"

    .line 48
    .line 49
    invoke-virtual {v0, v4, v2, v3}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 50
    .line 51
    .line 52
    :cond_0
    invoke-direct {p0}, Lexpo/modules/audio/AudioRecorder;->U()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    if-eqz v2, :cond_1

    .line 57
    .line 58
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    return-object v0

    .line 62
    :cond_2
    new-instance v0, Landroid/os/Bundle;

    .line 63
    .line 64
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 65
    .line 66
    .line 67
    const/4 v5, 0x0

    .line 68
    invoke-virtual {v0, v4, v5}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v3, v5}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 72
    .line 73
    .line 74
    const-wide/16 v3, 0x0

    .line 75
    .line 76
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 77
    .line 78
    .line 79
    const/4 v2, 0x0

    .line 80
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    return-object v0
.end method

.method public final a1(Ljava/lang/String;Landroid/media/AudioManager;)V
    .locals 4

    .line 1
    const-string v0, "uid"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "audioManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Lexpo/modules/audio/AudioRecorder;->p0(Ljava/lang/String;Landroid/media/AudioManager;)Landroid/media/AudioDeviceInfo;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    .line 17
    const/16 v1, 0x1c

    .line 18
    .line 19
    if-le v0, v1, :cond_5

    .line 20
    .line 21
    const/16 v1, 0x1f

    .line 22
    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/4 v3, 0x7

    .line 30
    if-ne v2, v3, :cond_1

    .line 31
    .line 32
    if-lt v0, v1, :cond_0

    .line 33
    .line 34
    invoke-static {p2, p1}, LV8/i;->a(Landroid/media/AudioManager;Landroid/media/AudioDeviceInfo;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p2}, Landroid/media/AudioManager;->startBluetoothSco()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    if-lt v0, v1, :cond_2

    .line 43
    .line 44
    invoke-static {p2}, LV8/j;->a(Landroid/media/AudioManager;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    invoke-virtual {p2}, Landroid/media/AudioManager;->stopBluetoothSco()V

    .line 49
    .line 50
    .line 51
    :goto_0
    iget-object p2, p0, Lexpo/modules/audio/AudioRecorder;->y:Landroid/media/MediaRecorder;

    .line 52
    .line 53
    if-eqz p2, :cond_3

    .line 54
    .line 55
    invoke-static {p2, p1}, LV8/k;->a(Landroid/media/MediaRecorder;Landroid/media/AudioDeviceInfo;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    const/4 p1, 0x0

    .line 65
    :goto_1
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 66
    .line 67
    invoke-static {p1, p2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-nez p1, :cond_4

    .line 72
    .line 73
    return-void

    .line 74
    :cond_4
    new-instance p1, LV8/s;

    .line 75
    .line 76
    invoke-direct {p1}, LV8/s;-><init>()V

    .line 77
    .line 78
    .line 79
    throw p1

    .line 80
    :cond_5
    new-instance p1, LV8/t;

    .line 81
    .line 82
    invoke-direct {p1}, LV8/t;-><init>()V

    .line 83
    .line 84
    .line 85
    throw p1
.end method

.method public final b0(Landroid/media/AudioManager;)Ljava/util/List;
    .locals 6

    .line 1
    const-string v0, "audioManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p1, v0}, Landroid/media/AudioManager;->getDevices(I)[Landroid/media/AudioDeviceInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v0, "getDevices(...)"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    array-length v1, p1

    .line 22
    const/4 v2, 0x0

    .line 23
    :goto_0
    if-ge v2, v1, :cond_2

    .line 24
    .line 25
    aget-object v3, p1, v2

    .line 26
    .line 27
    invoke-virtual {v3}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    const/4 v5, 0x3

    .line 32
    if-eq v4, v5, :cond_0

    .line 33
    .line 34
    const/4 v5, 0x7

    .line 35
    if-eq v4, v5, :cond_0

    .line 36
    .line 37
    const/16 v5, 0xf

    .line 38
    .line 39
    if-eq v4, v5, :cond_0

    .line 40
    .line 41
    const/4 v3, 0x0

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    invoke-static {v3}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-static {v3}, LV8/p;->b(Landroid/media/AudioDeviceInfo;)Landroid/os/Bundle;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    :goto_1
    if-eqz v3, :cond_1

    .line 51
    .line 52
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    return-object v0
.end method

.method public final c1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lexpo/modules/audio/AudioRecorder;->E:Z

    .line 2
    .line 3
    return-void
.end method

.method public final d1(D)V
    .locals 1

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 p2, 0x0

    .line 6
    const/4 v0, 0x2

    .line 7
    invoke-static {p0, p1, p2, v0, p2}, Lexpo/modules/audio/AudioRecorder;->Y0(Lexpo/modules/audio/AudioRecorder;Ljava/lang/Double;Ljava/lang/Double;ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final e1()Landroid/os/Bundle;
    .locals 9

    .line 1
    invoke-direct {p0}, Lexpo/modules/audio/AudioRecorder;->U()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v1, p0, Lexpo/modules/audio/AudioRecorder;->E:Z

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    iget-boolean v1, p0, Lexpo/modules/audio/AudioRecorder;->F:Z

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    sget-object v1, Lexpo/modules/audio/service/AudioRecordingService;->t:Lexpo/modules/audio/service/AudioRecordingService$b;

    .line 15
    .line 16
    invoke-virtual {v1}, Lexpo/modules/audio/service/AudioRecordingService$b;->a()Lexpo/modules/audio/service/AudioRecordingService;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1, p0}, Lexpo/modules/audio/service/AudioRecordingService;->k(Lexpo/modules/audio/AudioRecorder;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iput-boolean v2, p0, Lexpo/modules/audio/AudioRecorder;->F:Z

    .line 26
    .line 27
    :cond_1
    :try_start_0
    iget-object v1, p0, Lexpo/modules/audio/AudioRecorder;->y:Landroid/media/MediaRecorder;

    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    invoke-virtual {v1}, Landroid/media/MediaRecorder;->stop()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    :goto_0
    invoke-direct {p0}, Lexpo/modules/audio/AudioRecorder;->W()J

    .line 38
    .line 39
    .line 40
    move-result-wide v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    invoke-direct {p0}, Lexpo/modules/audio/AudioRecorder;->Z0()V

    .line 42
    .line 43
    .line 44
    new-instance v1, Landroid/os/Bundle;

    .line 45
    .line 46
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v5, "canRecord"

    .line 50
    .line 51
    invoke-virtual {v1, v5, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 52
    .line 53
    .line 54
    const-string v5, "isRecording"

    .line 55
    .line 56
    invoke-virtual {v1, v5, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 57
    .line 58
    .line 59
    const-string v2, "durationMillis"

    .line 60
    .line 61
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 62
    .line 63
    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    const-string v2, "url"

    .line 67
    .line 68
    invoke-virtual {v1, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    :cond_3
    invoke-virtual {p0}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->o()LL9/c;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    if-eqz v2, :cond_4

    .line 76
    .line 77
    invoke-virtual {v2}, LL9/c;->u()Lxc/N;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    if-eqz v3, :cond_4

    .line 82
    .line 83
    new-instance v6, Lexpo/modules/audio/AudioRecorder$b;

    .line 84
    .line 85
    const/4 v2, 0x0

    .line 86
    invoke-direct {v6, p0, v0, v2}, Lexpo/modules/audio/AudioRecorder$b;-><init>(Lexpo/modules/audio/AudioRecorder;Ljava/lang/String;LQa/e;)V

    .line 87
    .line 88
    .line 89
    const/4 v7, 0x3

    .line 90
    const/4 v8, 0x0

    .line 91
    const/4 v4, 0x0

    .line 92
    const/4 v5, 0x0

    .line 93
    invoke-static/range {v3 .. v8}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 94
    .line 95
    .line 96
    :cond_4
    return-object v1

    .line 97
    :goto_1
    invoke-direct {p0}, Lexpo/modules/audio/AudioRecorder;->Z0()V

    .line 98
    .line 99
    .line 100
    throw v0
.end method

.method public final o0(Landroid/media/AudioManager;)Landroid/os/Bundle;
    .locals 4

    .line 1
    const-string v0, "audioManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    const/16 v1, 0x1c

    .line 9
    .line 10
    if-lt v0, v1, :cond_7

    .line 11
    .line 12
    iget-boolean v0, p0, Lexpo/modules/audio/AudioRecorder;->B:Z

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    :try_start_0
    iget-object v0, p0, Lexpo/modules/audio/AudioRecorder;->y:Landroid/media/MediaRecorder;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-static {v0}, LV8/l;->a(Landroid/media/MediaRecorder;)Landroid/media/AudioDeviceInfo;

    .line 22
    .line 23
    .line 24
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    goto :goto_0

    .line 26
    :catch_0
    :cond_0
    move-object v0, v1

    .line 27
    :goto_0
    if-nez v0, :cond_2

    .line 28
    .line 29
    iget-object v0, p0, Lexpo/modules/audio/AudioRecorder;->y:Landroid/media/MediaRecorder;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-static {v0}, LV8/m;->a(Landroid/media/MediaRecorder;)Landroid/media/AudioDeviceInfo;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    :cond_1
    move-object v0, v1

    .line 38
    :cond_2
    if-nez v0, :cond_5

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    invoke-virtual {p1, v1}, Landroid/media/AudioManager;->getDevices(I)[Landroid/media/AudioDeviceInfo;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-static {p1}, Lbb/c;->a([Ljava/lang/Object;)Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    :cond_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_5

    .line 54
    .line 55
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Landroid/media/AudioDeviceInfo;

    .line 60
    .line 61
    invoke-virtual {v1}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    const/16 v3, 0xf

    .line 66
    .line 67
    if-ne v2, v3, :cond_3

    .line 68
    .line 69
    iget-object p1, p0, Lexpo/modules/audio/AudioRecorder;->y:Landroid/media/MediaRecorder;

    .line 70
    .line 71
    if-eqz p1, :cond_4

    .line 72
    .line 73
    invoke-static {p1, v1}, LV8/k;->a(Landroid/media/MediaRecorder;Landroid/media/AudioDeviceInfo;)Z

    .line 74
    .line 75
    .line 76
    :cond_4
    move-object v0, v1

    .line 77
    :cond_5
    if-eqz v0, :cond_6

    .line 78
    .line 79
    invoke-static {v0}, LV8/p;->b(Landroid/media/AudioDeviceInfo;)Landroid/os/Bundle;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    return-object p1

    .line 84
    :cond_6
    new-instance p1, LV8/q;

    .line 85
    .line 86
    invoke-direct {p1}, LV8/q;-><init>()V

    .line 87
    .line 88
    .line 89
    throw p1

    .line 90
    :cond_7
    new-instance p1, LV8/r;

    .line 91
    .line 92
    invoke-direct {p1}, LV8/r;-><init>()V

    .line 93
    .line 94
    .line 95
    throw p1
.end method

.method public onError(Landroid/media/MediaRecorder;II)V
    .locals 2

    .line 1
    const/4 p1, 0x1

    .line 2
    const-string p3, "An unknown recording error occurred"

    .line 3
    .line 4
    if-eq p2, p1, :cond_1

    .line 5
    .line 6
    const/16 p1, 0x64

    .line 7
    .line 8
    if-eq p2, p1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const-string p3, "The media server has crashed"

    .line 12
    .line 13
    :cond_1
    :goto_0
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 14
    .line 15
    const-string p2, "isFinished"

    .line 16
    .line 17
    invoke-static {p2, p1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    const-string v0, "hasError"

    .line 22
    .line 23
    invoke-static {v0, p1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string v0, "error"

    .line 28
    .line 29
    invoke-static {v0, p3}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    const-string v0, "url"

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    filled-new-array {p2, p1, p3, v0}, [Lkotlin/Pair;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {p1}, LNa/O;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    const-string p2, "recordingStatusUpdate"

    .line 53
    .line 54
    invoke-virtual {p0, p2, p1}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public onInfo(Landroid/media/MediaRecorder;II)V
    .locals 2

    .line 1
    const/16 p1, 0x321

    .line 2
    .line 3
    if-ne p2, p1, :cond_1

    .line 4
    .line 5
    iget-object p1, p0, Lexpo/modules/audio/AudioRecorder;->y:Landroid/media/MediaRecorder;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/media/MediaRecorder;->stop()V

    .line 10
    .line 11
    .line 12
    :cond_0
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 13
    .line 14
    const-string p2, "isFinished"

    .line 15
    .line 16
    invoke-static {p2, p1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    const-string p3, "hasError"

    .line 21
    .line 22
    invoke-static {p3, p1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const-string p3, "error"

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-static {p3, v0}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    const-string v0, "url"

    .line 34
    .line 35
    invoke-direct {p0}, Lexpo/modules/audio/AudioRecorder;->U()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    filled-new-array {p2, p1, p3, v0}, [Lkotlin/Pair;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {p1}, LNa/O;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const-string p2, "recordingStatusUpdate"

    .line 56
    .line 57
    invoke-virtual {p0, p2, p1}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    return-void
.end method

.method public final r0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/AudioRecorder;->u:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final v0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/AudioRecorder;->z:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final x0()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lexpo/modules/audio/AudioRecorder;->A:J

    .line 2
    .line 3
    return-wide v0
.end method
