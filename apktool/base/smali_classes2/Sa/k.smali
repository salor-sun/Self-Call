.class public abstract LSa/k;
.super LSa/j;
.source "SourceFile"

# interfaces
.implements Lbb/j;


# instance fields
.field private final r:I


# direct methods
.method public constructor <init>(ILQa/e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, LSa/j;-><init>(LQa/e;)V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LSa/k;->r:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public p()I
    .locals 1

    .line 1
    iget v0, p0, LSa/k;->r:I

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, LSa/a;->n()LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lbb/E;->k(Lbb/j;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "renderLambdaToString(...)"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    invoke-super {p0}, LSa/a;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method
