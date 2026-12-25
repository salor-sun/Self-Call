.class public final LG/l;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LG/l;

.field public static b:Z

.field public static final c:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LG/l;

    .line 2
    .line 3
    invoke-direct {v0}, LG/l;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LG/l;->a:LG/l;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    sput-boolean v0, LG/l;->b:Z

    .line 10
    .line 11
    const/16 v0, 0x8

    .line 12
    .line 13
    sput v0, LG/l;->c:I

    .line 14
    .line 15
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
