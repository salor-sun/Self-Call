.class public final LM8/T$A;
.super LM8/T;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM8/T;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "A"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM8/T$A$a;
    }
.end annotation


# static fields
.field public static final A:LM8/T$A$a;

.field public static final B:I

.field private static final C:Ljava/lang/String;


# instance fields
.field private final w:Ljava/lang/String;

.field private final x:Ljava/lang/String;

.field private final y:Ljava/lang/String;

.field private final z:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LM8/T$A$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LM8/T$A$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LM8/T$A;->A:LM8/T$A$a;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, LM8/T$A;->B:I

    .line 12
    .line 13
    sget-object v0, LM8/x;->Y:LM8/x;

    .line 14
    .line 15
    invoke-virtual {v0}, LM8/x;->f()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, LM8/T$A;->C:Ljava/lang/String;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "sku"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0}, LM8/T;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, LM8/T$A;->w:Ljava/lang/String;

    .line 11
    .line 12
    sget-object p1, LM8/x;->Y:LM8/x;

    .line 13
    .line 14
    invoke-virtual {p1}, LM8/x;->f()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, LM8/T$A;->x:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p1, p0, LM8/T$A;->y:Ljava/lang/String;

    .line 21
    .line 22
    const-string p1, "SKU not found"

    .line 23
    .line 24
    iput-object p1, p0, LM8/T$A;->z:Ljava/lang/String;

    .line 25
    .line 26
    return-void
.end method

.method public static final synthetic k()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LM8/T$A;->C:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/T$A;->y:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMessage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/T$A;->z:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final l()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/T$A;->w:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
