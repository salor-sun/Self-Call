.class final LZ1/O$a;
.super Lc2/C;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZ1/O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final b:LD1/X;


# direct methods
.method public constructor <init>(Lc2/A;LD1/X;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lc2/C;-><init>(Lc2/A;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LZ1/O$a;->b:LD1/X;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public d(LD1/v;)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc2/C;->t()Lc2/A;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LZ1/O$a;->b:LD1/X;

    .line 6
    .line 7
    invoke-virtual {v1, p1}, LD1/X;->d(LD1/v;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-interface {v0, p1}, Lc2/E;->k(I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public e(I)LD1/v;
    .locals 2

    .line 1
    iget-object v0, p0, LZ1/O$a;->b:LD1/X;

    .line 2
    .line 3
    invoke-virtual {p0}, Lc2/C;->t()Lc2/A;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1, p1}, Lc2/E;->f(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {v0, p1}, LD1/X;->c(I)LD1/v;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lc2/C;->equals(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    instance-of v0, p1, LZ1/O$a;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    check-cast p1, LZ1/O$a;

    .line 13
    .line 14
    iget-object v0, p0, LZ1/O$a;->b:LD1/X;

    .line 15
    .line 16
    iget-object p1, p1, LZ1/O$a;->b:LD1/X;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, LD1/X;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1

    .line 23
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 24
    return p1
.end method

.method public hashCode()I
    .locals 2

    .line 1
    invoke-super {p0}, Lc2/C;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    mul-int/lit8 v0, v0, 0x1f

    .line 6
    .line 7
    iget-object v1, p0, LZ1/O$a;->b:LD1/X;

    .line 8
    .line 9
    invoke-virtual {v1}, LD1/X;->hashCode()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    add-int/2addr v0, v1

    .line 14
    return v0
.end method

.method public l()LD1/X;
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/O$a;->b:LD1/X;

    .line 2
    .line 3
    return-object v0
.end method

.method public p()LD1/v;
    .locals 2

    .line 1
    iget-object v0, p0, LZ1/O$a;->b:LD1/X;

    .line 2
    .line 3
    invoke-virtual {p0}, Lc2/C;->t()Lc2/A;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Lc2/A;->o()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0, v1}, LD1/X;->c(I)LD1/v;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method
