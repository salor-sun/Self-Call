.class public abstract Lic/w0;
.super Lic/E0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lic/w0$a;
    }
.end annotation


# static fields
.field public static final c:Lic/w0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lic/w0$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lic/w0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lic/w0;->c:Lic/w0$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lic/E0;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final i(Lic/v0;Ljava/util/List;)Lic/E0;
    .locals 1

    .line 1
    sget-object v0, Lic/w0;->c:Lic/w0$a;

    invoke-virtual {v0, p0, p1}, Lic/w0$a;->b(Lic/v0;Ljava/util/List;)Lic/E0;

    move-result-object p0

    return-object p0
.end method

.method public static final j(Ljava/util/Map;)Lic/w0;
    .locals 1

    .line 1
    sget-object v0, Lic/w0;->c:Lic/w0$a;

    invoke-virtual {v0, p0}, Lic/w0$a;->c(Ljava/util/Map;)Lic/w0;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public e(Lic/S;)Lic/B0;
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lic/S;->U0()Lic/v0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lic/w0;->k(Lic/v0;)Lic/B0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public abstract k(Lic/v0;)Lic/B0;
.end method
