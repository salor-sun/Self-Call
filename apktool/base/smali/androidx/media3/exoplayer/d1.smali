.class public final synthetic Landroidx/media3/exoplayer/d1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La8/e;


# instance fields
.field public final synthetic q:Landroidx/media3/exoplayer/e1;

.field public final synthetic r:Z

.field public final synthetic s:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/e1;ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/d1;->q:Landroidx/media3/exoplayer/e1;

    iput-boolean p2, p0, Landroidx/media3/exoplayer/d1;->r:Z

    iput p3, p0, Landroidx/media3/exoplayer/d1;->s:I

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d1;->q:Landroidx/media3/exoplayer/e1;

    iget-boolean v1, p0, Landroidx/media3/exoplayer/d1;->r:Z

    iget v2, p0, Landroidx/media3/exoplayer/d1;->s:I

    check-cast p1, Landroidx/media3/exoplayer/e1$c;

    invoke-static {v0, v1, v2, p1}, Landroidx/media3/exoplayer/e1;->j(Landroidx/media3/exoplayer/e1;ZILandroidx/media3/exoplayer/e1$c;)Landroidx/media3/exoplayer/e1$c;

    move-result-object p1

    return-object p1
.end method
