.class public final LV8/d$e1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV8/d;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:LV8/d;


# direct methods
.method public constructor <init>(LV8/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV8/d$e1;->q:LV8/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    const-string v0, "<destruct>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    aget-object p1, p1, v0

    .line 8
    .line 9
    check-cast p1, Lexpo/modules/audio/RecordingOptions;

    .line 10
    .line 11
    new-instance v0, Lexpo/modules/audio/AudioRecorder;

    .line 12
    .line 13
    iget-object v1, p0, LV8/d$e1;->q:LV8/d;

    .line 14
    .line 15
    invoke-virtual {v1}, LW9/c;->a()LL9/c;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, LL9/c;->A()Landroid/app/Activity;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "getApplicationContext(...)"

    .line 28
    .line 29
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v2, p0, LV8/d$e1;->q:LV8/d;

    .line 33
    .line 34
    invoke-virtual {v2}, LW9/c;->a()LL9/c;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-direct {v0, v1, v2, p1}, Lexpo/modules/audio/AudioRecorder;-><init>(Landroid/content/Context;LL9/c;Lexpo/modules/audio/RecordingOptions;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, LV8/d$e1;->q:LV8/d;

    .line 42
    .line 43
    invoke-static {p1}, LV8/d;->q(LV8/d;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    invoke-virtual {v0, p1}, Lexpo/modules/audio/AudioRecorder;->c1(Z)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, LV8/d$e1;->q:LV8/d;

    .line 51
    .line 52
    invoke-static {p1}, LV8/d;->x(LV8/d;)Ljava/util/concurrent/ConcurrentHashMap;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {v0}, Lexpo/modules/audio/AudioRecorder;->v0()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    return-object v0
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LV8/d$e1;->a([Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
