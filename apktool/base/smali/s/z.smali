.class public interface abstract Ls/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls/i;


# virtual methods
.method public bridge synthetic a(Ls/V;)Ls/q0;
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Ls/z;->a(Ls/V;)Ls/u0;

    move-result-object p1

    return-object p1
.end method

.method public a(Ls/V;)Ls/u0;
    .locals 0

    .line 2
    new-instance p1, Ls/u0;

    invoke-direct {p1, p0}, Ls/u0;-><init>(Ls/z;)V

    return-object p1
.end method

.method public b(FFF)F
    .locals 6

    .line 1
    invoke-interface {p0, p1, p2, p3}, Ls/z;->e(FFF)J

    .line 2
    .line 3
    .line 4
    move-result-wide v1

    .line 5
    move-object v0, p0

    .line 6
    move v3, p1

    .line 7
    move v4, p2

    .line 8
    move v5, p3

    .line 9
    invoke-interface/range {v0 .. v5}, Ls/z;->d(JFFF)F

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public abstract c(JFFF)F
.end method

.method public abstract d(JFFF)F
.end method

.method public abstract e(FFF)J
.end method
