.class public final LL8/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LL8/b;

.field private static final b:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LL8/b;

    .line 2
    .line 3
    invoke-direct {v0}, LL8/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LL8/b;->a:LL8/b;

    .line 7
    .line 8
    invoke-static {}, Lcom/facebook/react/views/view/WindowUtilKt;->isEdgeToEdgeFeatureFlagOn()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    :try_start_0
    const-string v0, "com.zoontek.rnedgetoedge.EdgeToEdgePackage"

    .line 15
    .line 16
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    const/4 v0, 0x0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    const/4 v0, 0x1

    .line 23
    :goto_1
    sput-boolean v0, LL8/b;->b:Z

    .line 24
    .line 25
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
.method public final a()Z
    .locals 1

    .line 1
    sget-boolean v0, LL8/b;->b:Z

    .line 2
    .line 3
    return v0
.end method
