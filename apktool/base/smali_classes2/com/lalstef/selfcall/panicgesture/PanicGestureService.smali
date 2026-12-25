.class public final Lcom/lalstef/selfcall/panicgesture/PanicGestureService;
.super Landroid/app/Service;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0008\u0007*\u0001\u001c\u0018\u0000  2\u00020\u0001:\u0001!B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0003J\u001b\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\u0003J)\u0010\u0010\u001a\u00020\r2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0003R\u0016\u0010\u0015\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u0018R\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001e\u00a8\u0006\""
    }
    d2 = {
        "Lcom/lalstef/selfcall/panicgesture/PanicGestureService;",
        "Landroid/app/Service;",
        "<init>",
        "()V",
        "LMa/D;",
        "k",
        "j",
        "Landroid/content/Intent;",
        "intent",
        "Landroid/os/IBinder;",
        "onBind",
        "(Landroid/content/Intent;)Landroid/os/IBinder;",
        "onCreate",
        "",
        "flags",
        "startId",
        "onStartCommand",
        "(Landroid/content/Intent;II)I",
        "onDestroy",
        "q",
        "I",
        "transitionCount",
        "",
        "r",
        "J",
        "lastTransitionAt",
        "s",
        "lastTriggeredAt",
        "com/lalstef/selfcall/panicgesture/PanicGestureService$b",
        "t",
        "Lcom/lalstef/selfcall/panicgesture/PanicGestureService$b;",
        "screenReceiver",
        "u",
        "a",
        "panic-gesture_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final u:Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;

.field private static volatile v:Z

.field private static volatile w:Lkotlin/jvm/functions/Function1;


# instance fields
.field private q:I

.field private r:J

.field private s:J

.field private final t:Lcom/lalstef/selfcall/panicgesture/PanicGestureService$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->u:Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$b;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$b;-><init>(Lcom/lalstef/selfcall/panicgesture/PanicGestureService;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->t:Lcom/lalstef/selfcall/panicgesture/PanicGestureService$b;

    .line 10
    .line 11
    return-void
.end method

.method public static final synthetic a()Lkotlin/jvm/functions/Function1;
    .locals 1

    .line 1
    sget-object v0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->w:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic b(Lcom/lalstef/selfcall/panicgesture/PanicGestureService;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->r:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static final synthetic c(Lcom/lalstef/selfcall/panicgesture/PanicGestureService;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->s:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static final synthetic d(Lcom/lalstef/selfcall/panicgesture/PanicGestureService;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->q:I

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic e()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->v:Z

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic f(Lcom/lalstef/selfcall/panicgesture/PanicGestureService;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->j()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic g(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->w:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic h(Lcom/lalstef/selfcall/panicgesture/PanicGestureService;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->r:J

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic i(Lcom/lalstef/selfcall/panicgesture/PanicGestureService;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->q:I

    .line 2
    .line 3
    return-void
.end method

.method private final j()V
    .locals 4

    .line 1
    const-string v0, "Panic gesture detected \u2014 ringing the prepared call"

    .line 2
    .line 3
    const-string v1, "PanicGestureService"

    .line 4
    .line 5
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 9
    .line 10
    .line 11
    move-result-wide v2

    .line 12
    iput-wide v2, p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->s:J

    .line 13
    .line 14
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    .line 15
    .line 16
    const-string v2, "com.lalstef.selfcall.callengine.TRIGGER_PREPARED_CALL"

    .line 17
    .line 18
    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const-string v3, "com.lalstef.selfcall.callengine.PreparedCallReceiver"

    .line 26
    .line 27
    invoke-virtual {v0, v2, v3}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p0, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    const-string v2, "Failed to hand the gesture to the call engine"

    .line 37
    .line 38
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private final k()V
    .locals 7

    .line 1
    const-string v0, "notification"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "null cannot be cast to non-null type android.app.NotificationManager"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Landroid/app/NotificationManager;

    .line 13
    .line 14
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 15
    .line 16
    const/16 v2, 0x1a

    .line 17
    .line 18
    const-string v3, "panic-gesture"

    .line 19
    .line 20
    if-lt v1, v2, :cond_0

    .line 21
    .line 22
    invoke-static {}, Lu8/a;->a()V

    .line 23
    .line 24
    .line 25
    sget v2, Lv8/i;->a:I

    .line 26
    .line 27
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    const/4 v4, 0x2

    .line 32
    invoke-static {v3, v2, v4}, Lm7/h;->a(Ljava/lang/String;Ljava/lang/CharSequence;I)Landroid/app/NotificationChannel;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-static {v0, v2}, Lm7/e;->a(Landroid/app/NotificationManager;Landroid/app/NotificationChannel;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v0, v2}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const/4 v2, 0x0

    .line 52
    const/high16 v4, 0xc000000

    .line 53
    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    invoke-static {p0, v2, v0, v4}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    const/4 v0, 0x0

    .line 62
    :goto_0
    new-instance v5, Landroid/content/Intent;

    .line 63
    .line 64
    const-class v6, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;

    .line 65
    .line 66
    invoke-direct {v5, p0, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 67
    .line 68
    .line 69
    const-string v6, "com.lalstef.selfcall.panicgesture.DISARM"

    .line 70
    .line 71
    invoke-virtual {v5, v6}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    const/4 v6, 0x1

    .line 76
    invoke-static {p0, v6, v5, v4}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    new-instance v5, LU0/n$d;

    .line 81
    .line 82
    invoke-direct {v5, p0, v3}, LU0/n$d;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    sget v3, Lv8/h;->a:I

    .line 86
    .line 87
    invoke-virtual {v5, v3}, LU0/n$d;->p(I)LU0/n$d;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    sget v5, Lv8/i;->d:I

    .line 92
    .line 93
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    invoke-virtual {v3, v5}, LU0/n$d;->j(Ljava/lang/CharSequence;)LU0/n$d;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    sget v5, Lv8/i;->c:I

    .line 102
    .line 103
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    invoke-virtual {v3, v5}, LU0/n$d;->i(Ljava/lang/CharSequence;)LU0/n$d;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    new-instance v5, LU0/n$b;

    .line 112
    .line 113
    invoke-direct {v5}, LU0/n$b;-><init>()V

    .line 114
    .line 115
    .line 116
    sget v6, Lv8/i;->c:I

    .line 117
    .line 118
    invoke-virtual {p0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    invoke-virtual {v5, v6}, LU0/n$b;->h(Ljava/lang/CharSequence;)LU0/n$b;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    invoke-virtual {v3, v5}, LU0/n$d;->q(LU0/n$e;)LU0/n$d;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-virtual {v3, v2}, LU0/n$d;->n(Z)LU0/n$d;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    invoke-virtual {v3, v0}, LU0/n$d;->h(Landroid/app/PendingIntent;)LU0/n$d;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    sget v3, Lv8/i;->b:I

    .line 139
    .line 140
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    invoke-virtual {v0, v2, v3, v4}, LU0/n$d;->a(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)LU0/n$d;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {v0}, LU0/n$d;->b()Landroid/app/Notification;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    const-string v3, "build(...)"

    .line 153
    .line 154
    invoke-static {v0, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    const/16 v3, 0x22

    .line 158
    .line 159
    if-lt v1, v3, :cond_2

    .line 160
    .line 161
    const/high16 v2, 0x40000000    # 2.0f

    .line 162
    .line 163
    :cond_2
    const/16 v1, 0x6019

    .line 164
    .line 165
    :try_start_0
    invoke-static {p0, v1, v0, v2}, LU0/w;->a(Landroid/app/Service;ILandroid/app/Notification;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :catchall_0
    move-exception v0

    .line 170
    const-string v1, "PanicGestureService"

    .line 171
    .line 172
    const-string v2, "startForeground failed"

    .line 173
    .line 174
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 175
    .line 176
    .line 177
    return-void
.end method


# virtual methods
.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public onCreate()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/content/IntentFilter;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v1, "android.intent.action.SCREEN_ON"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "android.intent.action.SCREEN_OFF"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->t:Lcom/lalstef/selfcall/panicgesture/PanicGestureService$b;

    .line 20
    .line 21
    const/4 v2, 0x4

    .line 22
    invoke-static {p0, v1, v0, v2}, LV0/b;->i(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    sput-boolean v0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->v:Z

    .line 27
    .line 28
    sget-object v0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->u:Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;

    .line 29
    .line 30
    invoke-static {v0}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;->a(Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public onDestroy()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->t:Lcom/lalstef/selfcall/panicgesture/PanicGestureService$b;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catchall_0
    move-exception v0

    .line 8
    const-string v1, "PanicGestureService"

    .line 9
    .line 10
    const-string v2, "unregisterReceiver failed"

    .line 11
    .line 12
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 13
    .line 14
    .line 15
    :goto_0
    const/4 v0, 0x0

    .line 16
    sput-boolean v0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->v:Z

    .line 17
    .line 18
    sget-object v0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->u:Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;->a(Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p0}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;->f(Landroid/content/Context;)V

    .line 24
    .line 25
    .line 26
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    const-string p2, "com.lalstef.selfcall.panicgesture.DISARM"

    .line 10
    .line 11
    invoke-static {p1, p2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/4 p2, 0x2

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    .line 19
    .line 20
    .line 21
    return p2

    .line 22
    :cond_1
    sget-object p1, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->u:Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;

    .line 23
    .line 24
    invoke-virtual {p1, p0}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;->d(Landroid/content/Context;)Z

    .line 25
    .line 26
    .line 27
    move-result p3

    .line 28
    if-nez p3, :cond_2

    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    .line 31
    .line 32
    .line 33
    return p2

    .line 34
    :cond_2
    invoke-direct {p0}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->k()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, p0}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;->f(Landroid/content/Context;)V

    .line 38
    .line 39
    .line 40
    const/4 p1, 0x1

    .line 41
    return p1
.end method
