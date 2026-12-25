.class public interface abstract Lm3/d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm3/d$a;
    }
.end annotation


# static fields
.field public static final a:Lm3/d$a;

.field public static final b:Lm3/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lm3/d$a;->a:Lm3/d$a;

    .line 2
    .line 3
    sput-object v0, Lm3/d;->a:Lm3/d$a;

    .line 4
    .line 5
    new-instance v0, Lm3/c;

    .line 6
    .line 7
    invoke-direct {v0}, Lm3/c;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lm3/d;->b:Lm3/d;

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic a()Z
    .locals 1

    .line 1
    invoke-static {}, Lm3/d;->b()Z

    move-result v0

    return v0
.end method

.method private static b()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method


# virtual methods
.method public abstract c()Z
.end method
