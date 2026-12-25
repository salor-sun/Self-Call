.class public interface abstract Ls/q0;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract a()Z
.end method

.method public abstract b(Ls/q;Ls/q;Ls/q;)J
.end method

.method public abstract c(JLs/q;Ls/q;Ls/q;)Ls/q;
.end method

.method public abstract d(JLs/q;Ls/q;Ls/q;)Ls/q;
.end method

.method public g(Ls/q;Ls/q;Ls/q;)Ls/q;
    .locals 6

    .line 1
    invoke-interface {p0, p1, p2, p3}, Ls/q0;->b(Ls/q;Ls/q;Ls/q;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v1

    .line 5
    move-object v0, p0

    .line 6
    move-object v3, p1

    .line 7
    move-object v4, p2

    .line 8
    move-object v5, p3

    .line 9
    invoke-interface/range {v0 .. v5}, Ls/q0;->c(JLs/q;Ls/q;Ls/q;)Ls/q;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
