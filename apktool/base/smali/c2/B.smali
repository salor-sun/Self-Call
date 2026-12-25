.class public final Lc2/B;
.super Lc2/c;
.source "SourceFile"


# instance fields
.field private final i:I

.field private final j:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LD1/X;II)V
    .locals 6

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    .line 1
    invoke-direct/range {v0 .. v5}, Lc2/B;-><init>(LD1/X;IIILjava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(LD1/X;IIILjava/lang/Object;)V
    .locals 0

    .line 2
    filled-new-array {p2}, [I

    move-result-object p2

    invoke-direct {p0, p1, p2, p3}, Lc2/c;-><init>(LD1/X;[II)V

    .line 3
    iput p4, p0, Lc2/B;->i:I

    .line 4
    iput-object p5, p0, Lc2/B;->j:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public c()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public i()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lc2/B;->j:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public q()I
    .locals 1

    .line 1
    iget v0, p0, Lc2/B;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public r(JJJLjava/util/List;[La2/n;)V
    .locals 0

    .line 1
    return-void
.end method
