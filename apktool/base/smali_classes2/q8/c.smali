.class Lq8/c;
.super Lk8/q;
.source "SourceFile"


# static fields
.field static final b:Lk8/r;


# instance fields
.field private final a:Lk8/q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lq8/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lq8/c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lq8/c;->b:Lk8/r;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>(Lk8/q;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lk8/q;-><init>()V

    .line 3
    iput-object p1, p0, Lq8/c;->a:Lk8/q;

    return-void
.end method

.method synthetic constructor <init>(Lk8/q;Lq8/c$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lq8/c;-><init>(Lk8/q;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ls8/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lq8/c;->e(Ls8/a;)Ljava/sql/Timestamp;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic d(Ls8/c;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Ljava/sql/Timestamp;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lq8/c;->f(Ls8/c;Ljava/sql/Timestamp;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e(Ls8/a;)Ljava/sql/Timestamp;
    .locals 3

    .line 1
    iget-object v0, p0, Lq8/c;->a:Lk8/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lk8/q;->b(Ls8/a;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/util/Date;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance v0, Ljava/sql/Timestamp;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    invoke-direct {v0, v1, v2}, Ljava/sql/Timestamp;-><init>(J)V

    .line 18
    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    return-object p1
.end method

.method public f(Ls8/c;Ljava/sql/Timestamp;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lq8/c;->a:Lk8/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lk8/q;->d(Ls8/c;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
