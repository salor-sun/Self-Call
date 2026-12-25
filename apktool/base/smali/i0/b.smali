.class public interface abstract Li0/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK0/d;


# direct methods
.method public static synthetic b1(Li0/b;Li0/s;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    if-nez p4, :cond_1

    .line 2
    .line 3
    and-int/lit8 p3, p3, 0x1

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    sget-object p1, Li0/s;->r:Li0/s;

    .line 8
    .line 9
    :cond_0
    invoke-interface {p0, p1, p2}, Li0/b;->q0(Li0/s;LQa/e;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    .line 16
    const-string p1, "Super calls with default arguments not supported in this target, function: awaitPointerEvent"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method


# virtual methods
.method public abstract D0(JLkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;
.end method

.method public abstract f0()J
.end method

.method public abstract g()J
.end method

.method public abstract getViewConfiguration()Landroidx/compose/ui/platform/d1;
.end method

.method public abstract n0(JLkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;
.end method

.method public abstract q0(Li0/s;LQa/e;)Ljava/lang/Object;
.end method

.method public abstract u0()Li0/q;
.end method
