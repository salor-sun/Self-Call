.class public final synthetic Landroidx/media3/exoplayer/H0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Landroidx/media3/exoplayer/J0$a;

.field public final synthetic r:Landroid/util/Pair;

.field public final synthetic s:LZ1/y;

.field public final synthetic t:LZ1/B;

.field public final synthetic u:Ljava/io/IOException;

.field public final synthetic v:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/J0$a;Landroid/util/Pair;LZ1/y;LZ1/B;Ljava/io/IOException;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/H0;->q:Landroidx/media3/exoplayer/J0$a;

    iput-object p2, p0, Landroidx/media3/exoplayer/H0;->r:Landroid/util/Pair;

    iput-object p3, p0, Landroidx/media3/exoplayer/H0;->s:LZ1/y;

    iput-object p4, p0, Landroidx/media3/exoplayer/H0;->t:LZ1/B;

    iput-object p5, p0, Landroidx/media3/exoplayer/H0;->u:Ljava/io/IOException;

    iput-boolean p6, p0, Landroidx/media3/exoplayer/H0;->v:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/H0;->q:Landroidx/media3/exoplayer/J0$a;

    iget-object v1, p0, Landroidx/media3/exoplayer/H0;->r:Landroid/util/Pair;

    iget-object v2, p0, Landroidx/media3/exoplayer/H0;->s:LZ1/y;

    iget-object v3, p0, Landroidx/media3/exoplayer/H0;->t:LZ1/B;

    iget-object v4, p0, Landroidx/media3/exoplayer/H0;->u:Ljava/io/IOException;

    iget-boolean v5, p0, Landroidx/media3/exoplayer/H0;->v:Z

    invoke-static/range {v0 .. v5}, Landroidx/media3/exoplayer/J0$a;->w(Landroidx/media3/exoplayer/J0$a;Landroid/util/Pair;LZ1/y;LZ1/B;Ljava/io/IOException;Z)V

    return-void
.end method
