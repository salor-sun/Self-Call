.class final LZ1/i$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ1/d0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZ1/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final q:LZ1/d0;

.field private final r:Lb8/u;


# direct methods
.method public constructor <init>(LZ1/d0;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ1/i$a;->q:LZ1/d0;

    .line 5
    .line 6
    invoke-static {p2}, Lb8/u;->z(Ljava/util/Collection;)Lb8/u;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, LZ1/i$a;->r:Lb8/u;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/q0;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/i$a;->q:LZ1/d0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LZ1/d0;->a(Landroidx/media3/exoplayer/q0;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public b()Lb8/u;
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/i$a;->r:Lb8/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()J
    .locals 2

    .line 1
    iget-object v0, p0, LZ1/i$a;->q:LZ1/d0;

    .line 2
    .line 3
    invoke-interface {v0}, LZ1/d0;->c()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public d()Z
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/i$a;->q:LZ1/d0;

    .line 2
    .line 3
    invoke-interface {v0}, LZ1/d0;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public h()J
    .locals 2

    .line 1
    iget-object v0, p0, LZ1/i$a;->q:LZ1/d0;

    .line 2
    .line 3
    invoke-interface {v0}, LZ1/d0;->h()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public i(J)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/i$a;->q:LZ1/d0;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LZ1/d0;->i(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
