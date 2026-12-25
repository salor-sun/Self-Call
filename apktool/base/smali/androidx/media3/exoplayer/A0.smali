.class public final synthetic Landroidx/media3/exoplayer/A0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Landroidx/media3/exoplayer/J0$a;

.field public final synthetic r:Landroid/util/Pair;

.field public final synthetic s:LZ1/y;

.field public final synthetic t:LZ1/B;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/J0$a;Landroid/util/Pair;LZ1/y;LZ1/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/A0;->q:Landroidx/media3/exoplayer/J0$a;

    iput-object p2, p0, Landroidx/media3/exoplayer/A0;->r:Landroid/util/Pair;

    iput-object p3, p0, Landroidx/media3/exoplayer/A0;->s:LZ1/y;

    iput-object p4, p0, Landroidx/media3/exoplayer/A0;->t:LZ1/B;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/A0;->q:Landroidx/media3/exoplayer/J0$a;

    iget-object v1, p0, Landroidx/media3/exoplayer/A0;->r:Landroid/util/Pair;

    iget-object v2, p0, Landroidx/media3/exoplayer/A0;->s:LZ1/y;

    iget-object v3, p0, Landroidx/media3/exoplayer/A0;->t:LZ1/B;

    invoke-static {v0, v1, v2, v3}, Landroidx/media3/exoplayer/J0$a;->f(Landroidx/media3/exoplayer/J0$a;Landroid/util/Pair;LZ1/y;LZ1/B;)V

    return-void
.end method
