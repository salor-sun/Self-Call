.class public final Li0/x$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li0/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field static final synthetic a:Li0/x$a;

.field private static final b:Li0/x;

.field private static final c:Li0/x;

.field private static final d:Li0/x;

.field private static final e:Li0/x;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Li0/x$a;

    .line 2
    .line 3
    invoke-direct {v0}, Li0/x$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Li0/x$a;->a:Li0/x$a;

    .line 7
    .line 8
    invoke-static {}, Li0/A;->b()Li0/x;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Li0/x$a;->b:Li0/x;

    .line 13
    .line 14
    invoke-static {}, Li0/A;->a()Li0/x;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Li0/x$a;->c:Li0/x;

    .line 19
    .line 20
    invoke-static {}, Li0/A;->d()Li0/x;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, Li0/x$a;->d:Li0/x;

    .line 25
    .line 26
    invoke-static {}, Li0/A;->c()Li0/x;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Li0/x$a;->e:Li0/x;

    .line 31
    .line 32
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
.method public final a()Li0/x;
    .locals 1

    .line 1
    sget-object v0, Li0/x$a;->b:Li0/x;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Li0/x;
    .locals 1

    .line 1
    sget-object v0, Li0/x$a;->e:Li0/x;

    .line 2
    .line 3
    return-object v0
.end method
