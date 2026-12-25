.class public abstract Lb8/m;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb8/m$b;
    }
.end annotation


# static fields
.field private static final a:Lb8/m;

.field private static final b:Lb8/m;

.field private static final c:Lb8/m;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lb8/m$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lb8/m$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lb8/m;->a:Lb8/m;

    .line 7
    .line 8
    new-instance v0, Lb8/m$b;

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    invoke-direct {v0, v1}, Lb8/m$b;-><init>(I)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lb8/m;->b:Lb8/m;

    .line 15
    .line 16
    new-instance v0, Lb8/m$b;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-direct {v0, v1}, Lb8/m$b;-><init>(I)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lb8/m;->c:Lb8/m;

    .line 23
    .line 24
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lb8/m$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lb8/m;-><init>()V

    return-void
.end method

.method static synthetic a()Lb8/m;
    .locals 1

    .line 1
    sget-object v0, Lb8/m;->b:Lb8/m;

    .line 2
    .line 3
    return-object v0
.end method

.method static synthetic b()Lb8/m;
    .locals 1

    .line 1
    sget-object v0, Lb8/m;->c:Lb8/m;

    .line 2
    .line 3
    return-object v0
.end method

.method static synthetic c()Lb8/m;
    .locals 1

    .line 1
    sget-object v0, Lb8/m;->a:Lb8/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public static j()Lb8/m;
    .locals 1

    .line 1
    sget-object v0, Lb8/m;->a:Lb8/m;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public abstract d(II)Lb8/m;
.end method

.method public abstract e(JJ)Lb8/m;
.end method

.method public abstract f(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lb8/m;
.end method

.method public abstract g(ZZ)Lb8/m;
.end method

.method public abstract h(ZZ)Lb8/m;
.end method

.method public abstract i()I
.end method
