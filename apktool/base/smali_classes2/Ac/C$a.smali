.class public final LAc/C$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAc/C;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field static final synthetic a:LAc/C$a;

.field private static final b:LAc/C;

.field private static final c:LAc/C;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LAc/C$a;

    .line 2
    .line 3
    invoke-direct {v0}, LAc/C$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LAc/C$a;->a:LAc/C$a;

    .line 7
    .line 8
    new-instance v0, LAc/D;

    .line 9
    .line 10
    invoke-direct {v0}, LAc/D;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LAc/C$a;->b:LAc/C;

    .line 14
    .line 15
    new-instance v0, LAc/E;

    .line 16
    .line 17
    invoke-direct {v0}, LAc/E;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, LAc/C$a;->c:LAc/C;

    .line 21
    .line 22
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

.method public static synthetic b(LAc/C$a;JJILjava/lang/Object;)LAc/C;
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    const-wide/16 p1, 0x0

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x2

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    const-wide p3, 0x7fffffffffffffffL

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, LAc/C$a;->a(JJ)LAc/C;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method


# virtual methods
.method public final a(JJ)LAc/C;
    .locals 1

    .line 1
    new-instance v0, LAc/F;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, LAc/F;-><init>(JJ)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final c()LAc/C;
    .locals 1

    .line 1
    sget-object v0, LAc/C$a;->b:LAc/C;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()LAc/C;
    .locals 1

    .line 1
    sget-object v0, LAc/C$a;->c:LAc/C;

    .line 2
    .line 3
    return-object v0
.end method
