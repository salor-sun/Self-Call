.class public abstract Le3/s;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Le3/l$c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Le3/l$c;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Le3/l$c;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Le3/s;->a:Le3/l$c;

    .line 9
    .line 10
    return-void
.end method

.method public static final a(Le3/v$a;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Le3/v$a;->c()Lq3/f$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lq3/f$b;->f()Le3/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v0, Le3/s;->a:Le3/l$c;

    .line 10
    .line 11
    invoke-static {p0, v0}, Le3/m;->c(Le3/l;Le3/l$c;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method
