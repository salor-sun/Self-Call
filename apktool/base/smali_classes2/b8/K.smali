.class public abstract Lb8/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# direct methods
.method protected constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static b(Ljava/util/Comparator;)Lb8/K;
    .locals 1

    .line 1
    instance-of v0, p0, Lb8/K;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lb8/K;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, Lb8/l;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lb8/l;-><init>(Ljava/util/Comparator;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public static c()Lb8/K;
    .locals 1

    .line 1
    sget-object v0, Lb8/H;->q:Lb8/H;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a(Ljava/util/Comparator;)Lb8/K;
    .locals 1

    .line 1
    new-instance v0, Lb8/n;

    .line 2
    .line 3
    invoke-static {p1}, La8/l;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/util/Comparator;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, Lb8/n;-><init>(Ljava/util/Comparator;Ljava/util/Comparator;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public abstract compare(Ljava/lang/Object;Ljava/lang/Object;)I
.end method

.method public d(La8/e;)Lb8/K;
    .locals 1

    .line 1
    new-instance v0, Lb8/g;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, Lb8/g;-><init>(La8/e;Lb8/K;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public e()Lb8/K;
    .locals 1

    .line 1
    new-instance v0, Lb8/S;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lb8/S;-><init>(Lb8/K;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
