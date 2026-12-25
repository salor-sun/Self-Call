.class public final LEa/q;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LEa/q;

.field private static b:Ljava/lang/String;

.field private static c:Ljava/util/ArrayList;

.field private static d:Ljava/lang/String;

.field private static e:Landroid/content/pm/PackageManager;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LEa/q;

    .line 2
    .line 3
    invoke-direct {v0}, LEa/q;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LEa/q;->a:LEa/q;

    .line 7
    .line 8
    const-string v0, ""

    .line 9
    .line 10
    sput-object v0, LEa/q;->b:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, LEa/q;->c:Ljava/util/ArrayList;

    .line 18
    .line 19
    sput-object v0, LEa/q;->d:Ljava/lang/String;

    .line 20
    .line 21
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/ArrayList;
    .locals 1

    .line 1
    sget-object v0, LEa/q;->c:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LEa/q;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LEa/q;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()Landroid/content/pm/PackageManager;
    .locals 1

    .line 1
    sget-object v0, LEa/q;->e:Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sput-object p1, LEa/q;->d:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final f(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sput-object p1, LEa/q;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final g(Landroid/content/pm/PackageManager;)V
    .locals 0

    .line 1
    sput-object p1, LEa/q;->e:Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    return-void
.end method
