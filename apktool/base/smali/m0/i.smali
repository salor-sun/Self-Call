.class public interface abstract Lm0/i;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static synthetic b0(Lm0/i;Lm0/i;ZILjava/lang/Object;)LZ/g;
    .locals 0

    .line 1
    if-nez p4, :cond_1

    .line 2
    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    :cond_0
    invoke-interface {p0, p1, p2}, Lm0/i;->V(Lm0/i;Z)LZ/g;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: localBoundingBoxOf"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method


# virtual methods
.method public abstract P(Lm0/i;JZ)J
.end method

.method public abstract Q(J)J
.end method

.method public abstract V(Lm0/i;Z)LZ/g;
.end method

.method public abstract X()Lm0/i;
.end method

.method public abstract Y(Lm0/i;J)J
.end method

.method public abstract a()Z
.end method

.method public abstract d0(J)J
.end method

.method public abstract g()J
.end method

.method public abstract z(J)J
.end method
