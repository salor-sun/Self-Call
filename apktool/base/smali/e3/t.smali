.class public abstract Le3/t;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Le3/l$c;

.field private static final b:Le3/l$c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Le3/l$c;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-direct {v0, v1}, Le3/l$c;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Le3/t;->a:Le3/l$c;

    .line 12
    .line 13
    new-instance v0, Le3/l$c;

    .line 14
    .line 15
    sget-object v1, Lf3/s;->c:Lf3/s;

    .line 16
    .line 17
    invoke-direct {v0, v1}, Le3/l$c;-><init>(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Le3/t;->b:Le3/l$c;

    .line 21
    .line 22
    return-void
.end method

.method public static final a(Le3/v$a;)Lf3/s;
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
    sget-object v0, Le3/t;->b:Le3/l$c;

    .line 10
    .line 11
    invoke-static {p0, v0}, Le3/m;->c(Le3/l;Le3/l$c;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lf3/s;

    .line 16
    .line 17
    return-object p0
.end method

.method public static final b(Le3/v$a;)I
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
    sget-object v0, Le3/t;->a:Le3/l$c;

    .line 10
    .line 11
    invoke-static {p0, v0}, Le3/m;->c(Le3/l;Le3/l$c;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method
