.class public final Lcom/lalstef/selfcall/panicgesture/PanicGestureService$b;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/lalstef/selfcall/panicgesture/PanicGestureService;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/lalstef/selfcall/panicgesture/PanicGestureService;


# direct methods
.method constructor <init>(Lcom/lalstef/selfcall/panicgesture/PanicGestureService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$b;->a:Lcom/lalstef/selfcall/panicgesture/PanicGestureService;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 5

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "intent"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const-string p2, "android.intent.action.SCREEN_ON"

    .line 19
    .line 20
    invoke-static {p1, p2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    if-nez p2, :cond_1

    .line 25
    .line 26
    const-string p2, "android.intent.action.SCREEN_OFF"

    .line 27
    .line 28
    invoke-static {p1, p2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 36
    .line 37
    .line 38
    move-result-wide p1

    .line 39
    iget-object v0, p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$b;->a:Lcom/lalstef/selfcall/panicgesture/PanicGestureService;

    .line 40
    .line 41
    invoke-static {v0}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->c(Lcom/lalstef/selfcall/panicgesture/PanicGestureService;)J

    .line 42
    .line 43
    .line 44
    move-result-wide v0

    .line 45
    const-wide/16 v2, 0x0

    .line 46
    .line 47
    cmp-long v0, v0, v2

    .line 48
    .line 49
    if-lez v0, :cond_2

    .line 50
    .line 51
    iget-object v0, p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$b;->a:Lcom/lalstef/selfcall/panicgesture/PanicGestureService;

    .line 52
    .line 53
    invoke-static {v0}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->c(Lcom/lalstef/selfcall/panicgesture/PanicGestureService;)J

    .line 54
    .line 55
    .line 56
    move-result-wide v0

    .line 57
    sub-long v0, p1, v0

    .line 58
    .line 59
    const-wide/16 v2, 0x2710

    .line 60
    .line 61
    cmp-long v0, v0, v2

    .line 62
    .line 63
    if-gez v0, :cond_2

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    iget-object v0, p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$b;->a:Lcom/lalstef/selfcall/panicgesture/PanicGestureService;

    .line 67
    .line 68
    invoke-static {v0}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->b(Lcom/lalstef/selfcall/panicgesture/PanicGestureService;)J

    .line 69
    .line 70
    .line 71
    move-result-wide v1

    .line 72
    sub-long v1, p1, v1

    .line 73
    .line 74
    const-wide/16 v3, 0x5dc

    .line 75
    .line 76
    cmp-long v1, v1, v3

    .line 77
    .line 78
    const/4 v2, 0x1

    .line 79
    if-gtz v1, :cond_3

    .line 80
    .line 81
    iget-object v1, p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$b;->a:Lcom/lalstef/selfcall/panicgesture/PanicGestureService;

    .line 82
    .line 83
    invoke-static {v1}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->d(Lcom/lalstef/selfcall/panicgesture/PanicGestureService;)I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    add-int/2addr v2, v1

    .line 88
    :cond_3
    invoke-static {v0, v2}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->i(Lcom/lalstef/selfcall/panicgesture/PanicGestureService;I)V

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$b;->a:Lcom/lalstef/selfcall/panicgesture/PanicGestureService;

    .line 92
    .line 93
    invoke-static {v0, p1, p2}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->h(Lcom/lalstef/selfcall/panicgesture/PanicGestureService;J)V

    .line 94
    .line 95
    .line 96
    iget-object p1, p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$b;->a:Lcom/lalstef/selfcall/panicgesture/PanicGestureService;

    .line 97
    .line 98
    invoke-static {p1}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->d(Lcom/lalstef/selfcall/panicgesture/PanicGestureService;)I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    const/4 p2, 0x3

    .line 103
    if-lt p1, p2, :cond_4

    .line 104
    .line 105
    iget-object p1, p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$b;->a:Lcom/lalstef/selfcall/panicgesture/PanicGestureService;

    .line 106
    .line 107
    const/4 p2, 0x0

    .line 108
    invoke-static {p1, p2}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->i(Lcom/lalstef/selfcall/panicgesture/PanicGestureService;I)V

    .line 109
    .line 110
    .line 111
    iget-object p1, p0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$b;->a:Lcom/lalstef/selfcall/panicgesture/PanicGestureService;

    .line 112
    .line 113
    invoke-static {p1}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->f(Lcom/lalstef/selfcall/panicgesture/PanicGestureService;)V

    .line 114
    .line 115
    .line 116
    :cond_4
    :goto_0
    return-void
.end method
