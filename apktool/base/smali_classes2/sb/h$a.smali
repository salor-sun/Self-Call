.class public final Lsb/h$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lsb/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field static final synthetic a:Lsb/h$a;

.field private static final b:Lsb/h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lsb/h$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lsb/h$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lsb/h$a;->a:Lsb/h$a;

    .line 7
    .line 8
    new-instance v0, Lsb/h$a$a;

    .line 9
    .line 10
    invoke-direct {v0}, Lsb/h$a$a;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lsb/h$a;->b:Lsb/h;

    .line 14
    .line 15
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
.method public final a(Ljava/util/List;)Lsb/h;
    .locals 1

    .line 1
    const-string v0, "annotations"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    sget-object p1, Lsb/h$a;->b:Lsb/h;

    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance v0, Lsb/i;

    .line 16
    .line 17
    invoke-direct {v0, p1}, Lsb/i;-><init>(Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public final b()Lsb/h;
    .locals 1

    .line 1
    sget-object v0, Lsb/h$a;->b:Lsb/h;

    .line 2
    .line 3
    return-object v0
.end method
