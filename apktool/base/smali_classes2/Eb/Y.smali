.class LEb/Y;
.super Ljava/lang/Object;

# interfaces
.implements Lsc/b$c;


# static fields
.field public static final a:LEb/Y;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LEb/Y;

    .line 2
    .line 3
    invoke-direct {v0}, LEb/Y;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LEb/Y;->a:LEb/Y;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)Ljava/lang/Iterable;
    .locals 0

    .line 1
    check-cast p1, Lrb/e;

    .line 2
    .line 3
    invoke-static {p1}, LEb/a0;->j0(Lrb/e;)Ljava/lang/Iterable;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
