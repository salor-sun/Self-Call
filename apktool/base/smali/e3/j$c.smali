.class public interface abstract Le3/j$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le3/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le3/j$c$a;
    }
.end annotation


# static fields
.field public static final a:Le3/j$c$a;

.field public static final b:Le3/j$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Le3/j$c$a;->a:Le3/j$c$a;

    .line 2
    .line 3
    sput-object v0, Le3/j$c;->a:Le3/j$c$a;

    .line 4
    .line 5
    new-instance v0, Le3/k;

    .line 6
    .line 7
    invoke-direct {v0}, Le3/k;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Le3/j$c;->b:Le3/j$c;

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic b(Lq3/f;)Le3/j;
    .locals 0

    .line 1
    invoke-static {p0}, Le3/j$c;->c(Lq3/f;)Le3/j;

    move-result-object p0

    return-object p0
.end method

.method private static c(Lq3/f;)Le3/j;
    .locals 0

    .line 1
    sget-object p0, Le3/j;->b:Le3/j;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public abstract a(Lq3/f;)Le3/j;
.end method
