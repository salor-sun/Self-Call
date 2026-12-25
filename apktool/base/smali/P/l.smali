.class public abstract LP/l;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:LP/i;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LP/j;

    .line 2
    .line 3
    invoke-direct {v0}, LP/j;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LP/k;

    .line 7
    .line 8
    invoke-direct {v1}, LP/k;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1}, LP/l;->e(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)LP/i;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, LP/l;->a:LP/i;

    .line 16
    .line 17
    return-void
.end method

.method public static synthetic a(LP/m;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LP/l;->c(LP/m;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0}, LP/l;->d(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static final c(LP/m;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    return-object p1
.end method

.method private static final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    return-object p0
.end method

.method public static final e(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)LP/i;
    .locals 1

    .line 1
    new-instance v0, LP/l$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LP/l$a;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final f()LP/i;
    .locals 2

    .line 1
    sget-object v0, LP/l;->a:LP/i;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.SaverKt.autoSaver, kotlin.Any>"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
