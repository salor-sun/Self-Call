.class public final Lv9/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lv9/d;

.field private static final b:LD3/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lv9/d;

    .line 2
    .line 3
    invoke-direct {v0}, Lv9/d;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lv9/d;->a:Lv9/d;

    .line 7
    .line 8
    const-string v0, "ExpoTintColor"

    .line 9
    .line 10
    invoke-static {v0}, LD3/g;->e(Ljava/lang/String;)LD3/g;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "memory(...)"

    .line 15
    .line 16
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lv9/d;->b:LD3/g;

    .line 20
    .line 21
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
.method public final a()LD3/g;
    .locals 1

    .line 1
    sget-object v0, Lv9/d;->b:LD3/g;

    .line 2
    .line 3
    return-object v0
.end method
