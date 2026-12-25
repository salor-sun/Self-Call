.class final LZ1/W$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ1/c0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZ1/W;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "d"
.end annotation


# instance fields
.field private final q:I

.field final synthetic r:LZ1/W;


# direct methods
.method public constructor <init>(LZ1/W;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ1/W$d;->r:LZ1/W;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, LZ1/W$d;->q:I

    .line 7
    .line 8
    return-void
.end method

.method static synthetic a(LZ1/W$d;)I
    .locals 0

    .line 1
    iget p0, p0, LZ1/W$d;->q:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public b()V
    .locals 2

    .line 1
    iget-object v0, p0, LZ1/W$d;->r:LZ1/W;

    .line 2
    .line 3
    iget v1, p0, LZ1/W$d;->q:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LZ1/W;->X(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public g()Z
    .locals 2

    .line 1
    iget-object v0, p0, LZ1/W$d;->r:LZ1/W;

    .line 2
    .line 3
    iget v1, p0, LZ1/W$d;->q:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LZ1/W;->S(I)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public r(J)I
    .locals 2

    .line 1
    iget-object v0, p0, LZ1/W$d;->r:LZ1/W;

    .line 2
    .line 3
    iget v1, p0, LZ1/W$d;->q:I

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1, p2}, LZ1/W;->i0(IJ)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public s(LL1/F;LK1/f;I)I
    .locals 2

    .line 1
    iget-object v0, p0, LZ1/W$d;->r:LZ1/W;

    .line 2
    .line 3
    iget v1, p0, LZ1/W$d;->q:I

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1, p2, p3}, LZ1/W;->e0(ILL1/F;LK1/f;I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method
