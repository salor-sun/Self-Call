.class public final synthetic Landroidx/media3/exoplayer/T;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LD1/N$e;

.field public final synthetic c:LD1/N$e;


# direct methods
.method public synthetic constructor <init>(ILD1/N$e;LD1/N$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/media3/exoplayer/T;->a:I

    iput-object p2, p0, Landroidx/media3/exoplayer/T;->b:LD1/N$e;

    iput-object p3, p0, Landroidx/media3/exoplayer/T;->c:LD1/N$e;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/T;->a:I

    iget-object v1, p0, Landroidx/media3/exoplayer/T;->b:LD1/N$e;

    iget-object v2, p0, Landroidx/media3/exoplayer/T;->c:LD1/N$e;

    check-cast p1, LD1/N$d;

    invoke-static {v0, v1, v2, p1}, Landroidx/media3/exoplayer/Y;->z1(ILD1/N$e;LD1/N$e;LD1/N$d;)V

    return-void
.end method
