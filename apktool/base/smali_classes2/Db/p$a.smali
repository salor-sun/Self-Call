.class public final LDb/p$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LDb/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LDb/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:LDb/p$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LDb/p$a;

    .line 2
    .line 3
    invoke-direct {v0}, LDb/p$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LDb/p$a;->a:LDb/p$a;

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
.method public a(LHb/y;)Lrb/m0;
    .locals 1

    .line 1
    const-string v0, "javaTypeParameter"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method
