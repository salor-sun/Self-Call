.class final LV8/d$k;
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

.field final synthetic r:Lexpo/modules/audio/AudioPlayer;


# direct methods
.method constructor <init>(LV8/d;Lexpo/modules/audio/AudioPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV8/d$k;->q:LV8/d;

    .line 2
    .line 3
    iput-object p2, p0, LV8/d$k;->r:Lexpo/modules/audio/AudioPlayer;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, LV8/d$k;->q:LV8/d;

    .line 2
    .line 3
    invoke-static {v0}, LV8/d;->u(LV8/d;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LV8/d$k;->q:LV8/d;

    .line 10
    .line 11
    invoke-static {v0}, LV8/d;->C(LV8/d;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, LV8/d$k;->r:Lexpo/modules/audio/AudioPlayer;

    .line 15
    .line 16
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroidx/media3/exoplayer/ExoPlayer;

    .line 21
    .line 22
    invoke-interface {v0}, LD1/N;->i()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LV8/d$k;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
