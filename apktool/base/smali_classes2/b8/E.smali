.class public abstract Lb8/E;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb8/E$e;,
        Lb8/E$d;,
        Lb8/E$c;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lb8/E$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lb8/E;-><init>()V

    return-void
.end method

.method public static a()Lb8/E$e;
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-static {v0}, Lb8/E;->b(I)Lb8/E$e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static b(I)Lb8/E$e;
    .locals 1

    .line 1
    const-string v0, "expectedKeys"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lb8/h;->b(ILjava/lang/String;)I

    .line 4
    .line 5
    .line 6
    new-instance v0, Lb8/E$a;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lb8/E$a;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static c()Lb8/E$e;
    .locals 1

    .line 1
    invoke-static {}, Lb8/K;->c()Lb8/K;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lb8/E;->d(Ljava/util/Comparator;)Lb8/E$e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static d(Ljava/util/Comparator;)Lb8/E$e;
    .locals 1

    .line 1
    invoke-static {p0}, La8/l;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    new-instance v0, Lb8/E$b;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lb8/E$b;-><init>(Ljava/util/Comparator;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method
