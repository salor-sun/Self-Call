.class abstract synthetic LAc/l;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Lkotlin/jvm/functions/Function1;

.field private static final b:Lkotlin/jvm/functions/Function2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LAc/j;

    .line 2
    .line 3
    invoke-direct {v0}, LAc/j;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LAc/l;->a:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    new-instance v0, LAc/k;

    .line 9
    .line 10
    invoke-direct {v0}, LAc/k;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LAc/l;->b:Lkotlin/jvm/functions/Function2;

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, LAc/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public static synthetic b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0}, LAc/l;->d(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static final c(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    return-object p0
.end method

.method public static final e(LAc/c;)LAc/c;
    .locals 2

    .line 1
    instance-of v0, p0, LAc/G;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    sget-object v0, LAc/l;->a:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    sget-object v1, LAc/l;->b:Lkotlin/jvm/functions/Function2;

    .line 9
    .line 10
    invoke-static {p0, v0, v1}, LAc/l;->f(LAc/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)LAc/c;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method private static final f(LAc/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)LAc/c;
    .locals 2

    .line 1
    instance-of v0, p0, LAc/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LAc/b;

    .line 7
    .line 8
    iget-object v1, v0, LAc/b;->r:Lkotlin/jvm/functions/Function1;

    .line 9
    .line 10
    if-ne v1, p1, :cond_0

    .line 11
    .line 12
    iget-object v0, v0, LAc/b;->s:Lkotlin/jvm/functions/Function2;

    .line 13
    .line 14
    if-ne v0, p2, :cond_0

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance v0, LAc/b;

    .line 18
    .line 19
    invoke-direct {v0, p0, p1, p2}, LAc/b;-><init>(LAc/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method
