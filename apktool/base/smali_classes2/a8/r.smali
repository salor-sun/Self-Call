.class public abstract La8/r;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La8/r$b;,
        La8/r$a;
    }
.end annotation


# direct methods
.method public static a(La8/q;)La8/q;
    .locals 1

    .line 1
    instance-of v0, p0, La8/r$b;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    instance-of v0, p0, La8/r$a;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    instance-of v0, p0, Ljava/io/Serializable;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    new-instance v0, La8/r$a;

    .line 15
    .line 16
    invoke-direct {v0, p0}, La8/r$a;-><init>(La8/q;)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_1
    new-instance v0, La8/r$b;

    .line 21
    .line 22
    invoke-direct {v0, p0}, La8/r$b;-><init>(La8/q;)V

    .line 23
    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_2
    return-object p0
.end method
