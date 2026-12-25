.class Lhc/f$b;
.super Lhc/f$j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lhc/f;->f(Lab/a;Ljava/lang/Object;)Lhc/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic t:Ljava/lang/Object;

.field final synthetic u:Lhc/f;


# direct methods
.method constructor <init>(Lhc/f;Lhc/f;Lab/a;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lhc/f$b;->u:Lhc/f;

    .line 2
    .line 3
    iput-object p4, p0, Lhc/f$b;->t:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0, p2, p3}, Lhc/f$j;-><init>(Lhc/f;Lab/a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static synthetic a(I)V
    .locals 1

    .line 1
    const-string p0, "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4"

    .line 2
    .line 3
    const-string v0, "recursionDetected"

    .line 4
    .line 5
    filled-new-array {p0, v0}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "@NotNull method %s.%s must not return null"

    .line 10
    .line 11
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw v0
.end method


# virtual methods
.method protected d(Z)Lhc/f$o;
    .locals 1

    .line 1
    iget-object p1, p0, Lhc/f$b;->t:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {p1}, Lhc/f$o;->d(Ljava/lang/Object;)Lhc/f$o;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-static {v0}, Lhc/f$b;->a(I)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-object p1
.end method
