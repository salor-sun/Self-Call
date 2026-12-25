.class public interface abstract LG1/g;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public a(LD1/G;)Lcom/google/common/util/concurrent/o;
    .locals 1

    .line 1
    iget-object v0, p1, LD1/G;->k:[B

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, v0}, LG1/g;->c([B)Lcom/google/common/util/concurrent/o;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object p1, p1, LD1/G;->m:Landroid/net/Uri;

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-interface {p0, p1}, LG1/g;->b(Landroid/net/Uri;)Lcom/google/common/util/concurrent/o;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1

    .line 19
    :cond_1
    const/4 p1, 0x0

    .line 20
    return-object p1
.end method

.method public abstract b(Landroid/net/Uri;)Lcom/google/common/util/concurrent/o;
.end method

.method public abstract c([B)Lcom/google/common/util/concurrent/o;
.end method
