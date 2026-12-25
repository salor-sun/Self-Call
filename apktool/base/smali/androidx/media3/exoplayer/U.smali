.class public final synthetic Landroidx/media3/exoplayer/U;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LD1/A;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(LD1/A;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/U;->a:LD1/A;

    iput p2, p0, Landroidx/media3/exoplayer/U;->b:I

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/U;->a:LD1/A;

    iget v1, p0, Landroidx/media3/exoplayer/U;->b:I

    check-cast p1, LD1/N$d;

    invoke-static {v0, v1, p1}, Landroidx/media3/exoplayer/Y;->k1(LD1/A;ILD1/N$d;)V

    return-void
.end method
