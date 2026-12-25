.class public LR3/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR3/e;


# static fields
.field private static final a:LR3/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LR3/g;

    .line 2
    .line 3
    invoke-direct {v0}, LR3/g;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LR3/g;->a:LR3/g;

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

.method public static b()LR3/e;
    .locals 1

    .line 1
    sget-object v0, LR3/g;->a:LR3/g;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a(LF3/v;LD3/h;)LF3/v;
    .locals 0

    .line 1
    return-object p1
.end method
