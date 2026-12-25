.class public final Lu8/m;
.super Landroid/telecom/Connection;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lu8/m$a;
    }
.end annotation


# static fields
.field private static final h:Lu8/m$a;


# instance fields
.field private final a:Lcom/lalstef/selfcall/callengine/CallConnectionService;

.field private final b:Ljava/lang/String;

.field private final c:Ljava/lang/String;

.field private d:Z

.field private e:Z

.field private f:Z

.field private g:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lu8/m$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lu8/m$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lu8/m;->h:Lu8/m$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/lalstef/selfcall/callengine/CallConnectionService;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "service"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "uuid"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Landroid/telecom/Connection;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lu8/m;->a:Lcom/lalstef/selfcall/callengine/CallConnectionService;

    .line 15
    .line 16
    iput-object p2, p0, Lu8/m;->b:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p3, p0, Lu8/m;->c:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method

.method public static synthetic a(Lu8/m;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lu8/m;->i(Lu8/m;)V

    return-void
.end method

.method public static synthetic b(Lu8/m;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0}, Lu8/m;->f(Lu8/m;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private final d(I)V
    .locals 4

    .line 1
    const-string v0, "CallEngine"

    .line 2
    .line 3
    iget-boolean v1, p0, Lu8/m;->e:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v1, 0x1

    .line 9
    iput-boolean v1, p0, Lu8/m;->e:Z

    .line 10
    .line 11
    :try_start_0
    new-instance v1, Landroid/telecom/DisconnectCause;

    .line 12
    .line 13
    invoke-direct {v1, p1}, Landroid/telecom/DisconnectCause;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v1}, Landroid/telecom/Connection;->setDisconnected(Landroid/telecom/DisconnectCause;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    const-string v2, "setDisconnected failed"

    .line 22
    .line 23
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 24
    .line 25
    .line 26
    :goto_0
    :try_start_1
    iget-object v1, p0, Lu8/m;->a:Lcom/lalstef/selfcall/callengine/CallConnectionService;

    .line 27
    .line 28
    iget-object v2, p0, Lu8/m;->b:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Lcom/lalstef/selfcall/callengine/CallConnectionService;->c(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :catchall_1
    move-exception v1

    .line 35
    const-string v2, "onConnectionEnded failed"

    .line 36
    .line 37
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 38
    .line 39
    .line 40
    :goto_1
    :try_start_2
    invoke-virtual {p0}, Landroid/telecom/Connection;->destroy()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 41
    .line 42
    .line 43
    goto :goto_2

    .line 44
    :catchall_2
    move-exception v1

    .line 45
    const-string v2, "destroy failed"

    .line 46
    .line 47
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 48
    .line 49
    .line 50
    :goto_2
    iget-object v1, p0, Lu8/m;->b:Ljava/lang/String;

    .line 51
    .line 52
    new-instance v2, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string v3, "call "

    .line 58
    .line 59
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v1, " ended, cause="

    .line 66
    .line 67
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method private final e()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lu8/m;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lu8/m;->d:Z

    .line 8
    .line 9
    :try_start_0
    invoke-virtual {p0}, Landroid/telecom/Connection;->getConnectionCapabilities()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    or-int/2addr v1, v0

    .line 14
    invoke-virtual {p0, v1}, Landroid/telecom/Connection;->setConnectionCapabilities(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, Landroid/telecom/Connection;->setAudioModeIsVoip(Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/telecom/Connection;->setActive()V

    .line 21
    .line 22
    .line 23
    sget-object v0, Lu8/u;->a:Lu8/u;

    .line 24
    .line 25
    iget-object v1, p0, Lu8/m;->a:Lcom/lalstef/selfcall/callengine/CallConnectionService;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lu8/u;->f(Landroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Lu8/m;->a:Lcom/lalstef/selfcall/callengine/CallConnectionService;

    .line 31
    .line 32
    iget-object v2, p0, Lu8/m;->c:Ljava/lang/String;

    .line 33
    .line 34
    new-instance v3, Lu8/k;

    .line 35
    .line 36
    invoke-direct {v3, p0}, Lu8/k;-><init>(Lu8/m;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1, v2, v3}, Lu8/u;->h(Landroid/content/Context;Ljava/lang/String;Lab/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    const-string v1, "CallEngine"

    .line 45
    .line 46
    const-string v2, "onAnswer failed (call kept alive)"

    .line 47
    .line 48
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method private static final f(Lu8/m;)LMa/D;
    .locals 0

    .line 1
    invoke-direct {p0}, Lu8/m;->g()V

    .line 2
    .line 3
    .line 4
    sget-object p0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object p0
.end method

.method private final g()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lu8/m;->g:Z

    .line 3
    .line 4
    iget-boolean v0, p0, Lu8/m;->f:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string v0, "CallEngine"

    .line 9
    .line 10
    const-string v1, "audio message finished while on hold \u2014 hang-up deferred"

    .line 11
    .line 12
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-direct {p0}, Lu8/m;->h()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private final h()V
    .locals 4

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lu8/l;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lu8/l;-><init>(Lu8/m;)V

    .line 13
    .line 14
    .line 15
    const-wide/16 v2, 0x5dc

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private static final i(Lu8/m;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lu8/m;->f:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x3

    .line 6
    invoke-direct {p0, v0}, Lu8/m;->d(I)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 1

    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-direct {p0, v0}, Lu8/m;->d(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public onAbort()V
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    invoke-direct {p0, v0}, Lu8/m;->d(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public onAnswer()V
    .locals 0

    .line 2
    invoke-direct {p0}, Lu8/m;->e()V

    return-void
.end method

.method public onAnswer(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lu8/m;->e()V

    return-void
.end method

.method public onDisconnect()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lu8/m;->d(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public onHold()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lu8/m;->f:Z

    .line 3
    .line 4
    const-string v0, "call put on hold"

    .line 5
    .line 6
    const-string v1, "CallEngine"

    .line 7
    .line 8
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    :try_start_0
    invoke-virtual {p0}, Landroid/telecom/Connection;->setOnHold()V

    .line 12
    .line 13
    .line 14
    sget-object v0, Lu8/u;->a:Lu8/u;

    .line 15
    .line 16
    invoke-virtual {v0}, Lu8/u;->e()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    new-instance v2, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v3, "onHold failed: "

    .line 27
    .line 28
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public onReject()V
    .locals 1

    const/4 v0, 0x6

    .line 1
    invoke-direct {p0, v0}, Lu8/m;->d(I)V

    return-void
.end method

.method public onReject(I)V
    .locals 0

    const/4 p1, 0x6

    .line 2
    invoke-direct {p0, p1}, Lu8/m;->d(I)V

    return-void
.end method

.method public onReject(Ljava/lang/String;)V
    .locals 0

    const/4 p1, 0x6

    .line 3
    invoke-direct {p0, p1}, Lu8/m;->d(I)V

    return-void
.end method

.method public onShowIncomingCallUi()V
    .locals 0

    .line 1
    return-void
.end method

.method public onUnhold()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lu8/m;->f:Z

    .line 3
    .line 4
    iget-boolean v0, p0, Lu8/m;->g:Z

    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, "call taken off hold (message finished="

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v0, ")"

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "CallEngine"

    .line 29
    .line 30
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    :try_start_0
    invoke-virtual {p0}, Landroid/telecom/Connection;->setActive()V

    .line 34
    .line 35
    .line 36
    iget-boolean v0, p0, Lu8/m;->g:Z

    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    invoke-direct {p0}, Lu8/m;->h()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    sget-object v0, Lu8/u;->a:Lu8/u;

    .line 47
    .line 48
    invoke-virtual {v0}, Lu8/u;->g()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string v3, "onUnhold failed: "

    .line 58
    .line 59
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    return-void
.end method
