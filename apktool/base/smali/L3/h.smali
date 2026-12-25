.class public final LL3/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD3/l;


# static fields
.field private static final b:LD3/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LL3/h;

    .line 2
    .line 3
    invoke-direct {v0}, LL3/h;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LL3/h;->b:LD3/l;

    .line 7
    .line 8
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

.method public static c()LL3/h;
    .locals 1

    .line 1
    sget-object v0, LL3/h;->b:LD3/l;

    .line 2
    .line 3
    check-cast v0, LL3/h;

    .line 4
    .line 5
    return-object v0
.end method


# virtual methods
.method public a(Landroid/content/Context;LF3/v;II)LF3/v;
    .locals 0

    .line 1
    return-object p2
.end method

.method public b(Ljava/security/MessageDigest;)V
    .locals 0

    .line 1
    return-void
.end method
