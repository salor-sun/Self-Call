.class LZ1/M$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ1/M;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZ1/M;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic d(LQ1/w;)LZ1/D$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ1/M$a;->g(LQ1/w;)LZ1/M;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic e(Ld2/k;)LZ1/D$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ1/M$a;->h(Ld2/k;)LZ1/M;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public f(LD1/A;)LZ1/D;
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public g(LQ1/w;)LZ1/M;
    .locals 0

    .line 1
    return-object p0
.end method

.method public h(Ld2/k;)LZ1/M;
    .locals 0

    .line 1
    return-object p0
.end method
