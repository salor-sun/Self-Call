.class final LV8/d$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV8/d;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic q:LV8/d;

.field final synthetic r:LZ1/D;

.field final synthetic s:D


# direct methods
.method constructor <init>(LV8/d;LZ1/D;D)V
    .locals 0

    .line 1
    iput-object p1, p0, LV8/d$e;->q:LV8/d;

    .line 2
    .line 3
    iput-object p2, p0, LV8/d$e;->r:LZ1/D;

    .line 4
    .line 5
    iput-wide p3, p0, LV8/d$e;->s:D

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()Lexpo/modules/audio/AudioPlayer;
    .locals 6

    .line 1
    new-instance v0, Lexpo/modules/audio/AudioPlayer;

    .line 2
    .line 3
    iget-object v1, p0, LV8/d$e;->q:LV8/d;

    .line 4
    .line 5
    invoke-static {v1}, LV8/d;->t(LV8/d;)Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, LV8/d$e;->q:LV8/d;

    .line 10
    .line 11
    invoke-virtual {v2}, LW9/c;->a()LL9/c;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, p0, LV8/d$e;->r:LZ1/D;

    .line 16
    .line 17
    iget-wide v4, p0, LV8/d$e;->s:D

    .line 18
    .line 19
    invoke-direct/range {v0 .. v5}, Lexpo/modules/audio/AudioPlayer;-><init>(Landroid/content/Context;LL9/c;LZ1/D;D)V

    .line 20
    .line 21
    .line 22
    new-instance v1, LV8/d$e$a;

    .line 23
    .line 24
    iget-object v2, p0, LV8/d$e;->q:LV8/d;

    .line 25
    .line 26
    invoke-direct {v1, v2}, LV8/d$e$a;-><init>(LV8/d;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lexpo/modules/audio/AudioPlayer;->q1(Lkotlin/jvm/functions/Function1;)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, LV8/d$e;->q:LV8/d;

    .line 33
    .line 34
    invoke-static {v1}, LV8/d;->w(LV8/d;)Ljava/util/concurrent/ConcurrentHashMap;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0}, Lexpo/modules/audio/AudioPlayer;->a1()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LV8/d$e;->a()Lexpo/modules/audio/AudioPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
