.class final LV8/d$n;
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
.field final synthetic q:Lexpo/modules/audio/AudioPlayer;

.field final synthetic r:Z

.field final synthetic s:Lexpo/modules/audio/Metadata;

.field final synthetic t:Lexpo/modules/audio/AudioLockScreenOptions;


# direct methods
.method constructor <init>(Lexpo/modules/audio/AudioPlayer;ZLexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV8/d$n;->q:Lexpo/modules/audio/AudioPlayer;

    .line 2
    .line 3
    iput-boolean p2, p0, LV8/d$n;->r:Z

    .line 4
    .line 5
    iput-object p3, p0, LV8/d$n;->s:Lexpo/modules/audio/Metadata;

    .line 6
    .line 7
    iput-object p4, p0, LV8/d$n;->t:Lexpo/modules/audio/AudioLockScreenOptions;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, LV8/d$n;->q:Lexpo/modules/audio/AudioPlayer;

    .line 2
    .line 3
    iget-boolean v1, p0, LV8/d$n;->r:Z

    .line 4
    .line 5
    iget-object v2, p0, LV8/d$n;->s:Lexpo/modules/audio/Metadata;

    .line 6
    .line 7
    iget-object v3, p0, LV8/d$n;->t:Lexpo/modules/audio/AudioLockScreenOptions;

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2, v3}, Lexpo/modules/audio/AudioPlayer;->n1(ZLexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LV8/d$n;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
