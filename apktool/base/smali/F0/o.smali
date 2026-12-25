.class public final LF0/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LF0/p;


# static fields
.field public static final a:LF0/o;

.field private static b:LF0/p;

.field public static final c:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LF0/o;

    .line 2
    .line 3
    invoke-direct {v0}, LF0/o;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LF0/o;->a:LF0/o;

    .line 7
    .line 8
    new-instance v0, LF0/m;

    .line 9
    .line 10
    invoke-direct {v0}, LF0/m;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LF0/o;->b:LF0/p;

    .line 14
    .line 15
    const/16 v0, 0x8

    .line 16
    .line 17
    sput v0, LF0/o;->c:I

    .line 18
    .line 19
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
.method public a()LG/c2;
    .locals 1

    .line 1
    sget-object v0, LF0/o;->b:LF0/p;

    .line 2
    .line 3
    invoke-interface {v0}, LF0/p;->a()LG/c2;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
