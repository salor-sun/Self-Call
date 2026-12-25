.class Lb8/O$a;
.super Lb8/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb8/O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "a"
.end annotation


# instance fields
.field private final transient s:Lb8/v;

.field private final transient t:[Ljava/lang/Object;

.field private final transient u:I

.field private final transient v:I


# direct methods
.method constructor <init>(Lb8/v;[Ljava/lang/Object;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lb8/w;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb8/O$a;->s:Lb8/v;

    .line 5
    .line 6
    iput-object p2, p0, Lb8/O$a;->t:[Ljava/lang/Object;

    .line 7
    .line 8
    iput p3, p0, Lb8/O$a;->u:I

    .line 9
    .line 10
    iput p4, p0, Lb8/O$a;->v:I

    .line 11
    .line 12
    return-void
.end method

.method static synthetic M(Lb8/O$a;)I
    .locals 0

    .line 1
    iget p0, p0, Lb8/O$a;->v:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic N(Lb8/O$a;)[Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lb8/O$a;->t:[Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic O(Lb8/O$a;)I
    .locals 0

    .line 1
    iget p0, p0, Lb8/O$a;->u:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method B()Lb8/u;
    .locals 1

    .line 1
    new-instance v0, Lb8/O$a$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lb8/O$a$a;-><init>(Lb8/O$a;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method b([Ljava/lang/Object;I)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb8/w;->a()Lb8/u;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lb8/u;->b([Ljava/lang/Object;I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public contains(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    instance-of v0, p1, Ljava/util/Map$Entry;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p1, Ljava/util/Map$Entry;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget-object v2, p0, Lb8/O$a;->s:Lb8/v;

    .line 19
    .line 20
    invoke-virtual {v2, v0}, Lb8/v;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    return p1

    .line 32
    :cond_0
    return v1
.end method

.method public bridge synthetic iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb8/O$a;->p()Lb8/Y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method o()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public p()Lb8/Y;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb8/w;->a()Lb8/u;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lb8/u;->p()Lb8/Y;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public size()I
    .locals 1

    .line 1
    iget v0, p0, Lb8/O$a;->v:I

    .line 2
    .line 3
    return v0
.end method
