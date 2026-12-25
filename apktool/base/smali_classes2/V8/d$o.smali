.class final LV8/d$o;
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

.field final synthetic r:Lexpo/modules/audio/Metadata;


# direct methods
.method constructor <init>(Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV8/d$o;->q:Lexpo/modules/audio/AudioPlayer;

    .line 2
    .line 3
    iput-object p2, p0, LV8/d$o;->r:Lexpo/modules/audio/Metadata;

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
    .locals 2

    .line 1
    iget-object v0, p0, LV8/d$o;->q:Lexpo/modules/audio/AudioPlayer;

    .line 2
    .line 3
    iget-object v1, p0, LV8/d$o;->r:Lexpo/modules/audio/Metadata;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lexpo/modules/audio/AudioPlayer;->x1(Lexpo/modules/audio/Metadata;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LV8/d$o;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
