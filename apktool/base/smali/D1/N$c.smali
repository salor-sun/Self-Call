.class public final LD1/N$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD1/N;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field private final a:LD1/r;


# direct methods
.method public constructor <init>(LD1/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LD1/N$c;->a:LD1/r;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public varargs a([I)Z
    .locals 1

    .line 1
    iget-object v0, p0, LD1/N$c;->a:LD1/r;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LD1/r;->b([I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, LD1/N$c;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    check-cast p1, LD1/N$c;

    .line 12
    .line 13
    iget-object v0, p0, LD1/N$c;->a:LD1/r;

    .line 14
    .line 15
    iget-object p1, p1, LD1/N$c;->a:LD1/r;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, LD1/r;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LD1/N$c;->a:LD1/r;

    .line 2
    .line 3
    invoke-virtual {v0}, LD1/r;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
