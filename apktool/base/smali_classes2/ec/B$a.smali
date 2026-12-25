.class public final Lec/B$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lec/B;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lec/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lec/B$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lec/B$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lec/B$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lec/B$a;->a:Lec/B$a;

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
.method public a()Lic/d0;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method
