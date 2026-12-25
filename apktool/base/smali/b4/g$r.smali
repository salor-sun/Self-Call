.class Lb4/g$r;
.super Lb4/g$R;
.source "SourceFile"

# interfaces
.implements Lb4/g$t;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb4/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "r"
.end annotation


# instance fields
.field q:Z

.field r:Lb4/g$p;

.field s:Lb4/g$p;

.field t:Lb4/g$p;

.field u:Lb4/g$p;

.field v:Ljava/lang/Float;


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lb4/g$R;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method o()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "marker"

    .line 2
    .line 3
    return-object v0
.end method
