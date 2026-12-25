.class public final Lca/f0;
.super Lca/g;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    new-instance v0, Lca/e0;

    .line 2
    .line 3
    invoke-direct {v0}, Lca/e0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, v0}, Lca/g;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic g(Lexpo/modules/kotlin/jni/JavaScriptTypedArray;)Lba/j;
    .locals 0

    .line 1
    invoke-static {p0}, Lca/f0;->h(Lexpo/modules/kotlin/jni/JavaScriptTypedArray;)Lba/j;

    move-result-object p0

    return-object p0
.end method

.method private static final h(Lexpo/modules/kotlin/jni/JavaScriptTypedArray;)Lba/j;
    .locals 1

    .line 1
    const-string v0, "it"

    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method


# virtual methods
.method public b()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method
