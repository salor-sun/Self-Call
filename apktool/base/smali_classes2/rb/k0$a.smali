.class public final Lrb/k0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lrb/k0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lrb/k0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lrb/k0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lrb/k0$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lrb/k0$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lrb/k0$a;->a:Lrb/k0$a;

    .line 7
    .line 8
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
.method public a(Lic/v0;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 1

    .line 1
    const-string v0, "currentTypeConstructor"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "superTypes"

    invoke-static {p2, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "neighbors"

    invoke-static {p3, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "reportLoop"

    invoke-static {p4, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p2
.end method
