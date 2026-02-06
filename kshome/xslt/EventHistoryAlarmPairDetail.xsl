<?xml version="1.0" encoding="Shift_JIS"?>
<?xml-stylesheet type-"text/xml"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
<!--
    [概 要] イベント履歴帳票（警報）を生成するテンプレートです。
    [詳 細] 特にありません。
    [備 考] 特にありません。
    [履 歴] 2007/1/16 新規。
    [履 歴] 2010/12/03 v4-02 対応
    Copyright(c)2005,2010 NTT FACILITIES. All rights reserved.
    @author 2007/1/16 松島 寿 v2_2-33 初版
    @author 2010/12/03 宋   正訓 v4-02 対応
-->
    <!--v4-02 追加開始-->
    <xsl:output method="html" encoding="Shift_JIS"/>
    <!--v4-02 追加終了-->

    <xsl:template match="/">
    <html>
        <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Shift_JIS"></meta>
        <title>イベント履歴情報表示</title>
            <style type="text/css">
                p.pageBreak {page-break-before: always; }
                p.pageBreakAfter {page-break-before: always; page-break-after: always; }
                .10pt {
                    font-size:10pt;
                    font-family:'ＭＳ　ゴシック',monospace;
                }
                td{font-size:8px;font-family:'ＭＳ　ゴシック',monospace;}
                .7pt {font-size:7px;font-family:'ＭＳ　ゴシック',monospace;}
            </style>
        </head>
        
        <body bgcolor="#ffffff">
            <table width="100%" border="1" borderColor="#999999">
                <tr>
                    <td width="5%">検索条件１</td>
                    <td width="17%">エリア：<xsl:value-of select="/main/condition/srharea" /></td>
                    <td width="15%">県域：<xsl:value-of select="/main/condition/srheigyocd" /></td>
                    <td width="15%">サービスセンタ：<xsl:value-of select="/main/condition/srhsccd" /></td>
                    <td width="15%">ビル：<xsl:value-of select="/main/condition/srhbill" /></td>
                    <td width="10%">設置フロア：<xsl:value-of select="/main/condition/srhfloorcd" /></td>
                    <td width="23%">設備・号器：<xsl:value-of select="/main/condition/srhsotiid" /></td>
                </tr>
                <tr>
                    <td>検索条件２</td>
                    <td>設備資産管理会社：<xsl:value-of select="/main/condition/srhsisnkaicd" /></td>
                    <td>設備資産管理事業所：<xsl:value-of select="/main/condition/srhsisnjgshcd" /></td>
                    <td>設備郡：<xsl:value-of select="/main/condition/srhsotigncd" /></td>
                    <td colspan="3">イベント区分：<xsl:value-of select="/main/condition/srhevtkbn" /></td>
                </tr>
                <tr>
                    <td>検索期間</td>
                    <td>開始：<xsl:value-of select="/main/condition/srhstartmdt" /></td>
                    <td>終了：<xsl:value-of select="/main/condition/srhendmdt" /></td>
                    <td>&#160;</td>
                    <td>&#160;</td>
                    <td>&#160;</td>
                    <td>&#160;</td>
                </tr>
            </table><br/>
        <!-- 明細表示のテンプレート -->
        <xsl:apply-templates select="/main/syousai" />
        
        </body>
    </html>
    </xsl:template>
    
    <!--
    [概要] イベント履歴の詳細部分を生成テンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template match="dtllist">
        <table width="100%" border="1" borderColor="#999999">
            <!-- 明細ヘッダ -->
            <xsl:apply-templates select="dtlhead" />
            <!-- 明細データ -->
            <xsl:apply-templates select="OperationInf" />
        </table>
        <!-- 改ページ -->
        <xsl:apply-templates select="pagebreak1" />
    </xsl:template>
    
    <!--
    [概要] イベント履歴帳票の詳細部分を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template match="syousai">
        <xsl:apply-templates select="dtllist" />
    </xsl:template>
    
    <!--
    [概要] イベント履歴帳票のタイトル部分を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template match="dtlhead">
        <tr bgcolor="#c0c0c0" VALIGN="TOP" ALIGN="CENTER"> 
            <td width="5%">
                発生日時
            </td>
            <td width="5%">
                復旧日時
            </td>
            <td width="4%">
                エリア
            </td>
            <td width="4%">
                県域
            </td>
            <td width="6%">
                サービスセンタ
            </td>
            <td widht="10%">
                ビル
            </td>
            <td widht="4%">
                フロア
            </td>
            <td widht="3%">
                RE状態
            </td>
            <td widht="25%" colspan="2">
                設備・号器
            </td>
            <td width="9%">
                設備資産管理会社
            </td>
            <td widht="3%">
                設備<br/>状態
            </td>
            <td width="4%">
                警報種別
            </td>
            <td width="8%">
                警報内容
            </td>
            <td widht="8%">
                対応分類
            </td>
            <td widht="2%">
                診断<br/>情報
            </td>
        </tr>
    </xsl:template>

    <!--
    [概要] 詳細部分の値を設定するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template name="comdtldata">
        <td align="left">
            <xsl:value-of select="eventmd"/><br/>
            <xsl:value-of select="eventt"/>
        </td>
        <td align="left">
            <xsl:value-of select="hukumd"/><br/>
            <xsl:value-of select="hukut"/>
        </td>
        <td align="left">
            <xsl:value-of select="sitennm"/>
        </td>
        <td align="left">
            <xsl:value-of select="eigyonm"/>
        </td>
        <td align="left">
            <xsl:value-of select="scnm"/>
        </td>
        <td align="left">
            <xsl:value-of select="billnm"/>
        </td>
        <td align="left">
            <xsl:value-of select="floornm"/>
        </td>
        <td align="left">
        <xsl:choose>
            <!-- 試験中の場合 -->
            <xsl:when test="resiken='試験中'">
                <xsl:value-of select="resiken"/>
            </xsl:when>
            <xsl:otherwise>
                &#160;
            </xsl:otherwise>
        </xsl:choose>
        </td>
        <td align="left">
            <xsl:value-of select="subinm1"/><br/>
            <xsl:value-of select="subinm2"/>
        </td>
        <td align="left">
            <xsl:value-of select="goki"/>
        </td>
        <td align="left">
            <xsl:value-of select="sisnkainmset"/>
        </td>
        <td align="left">
        <xsl:choose>
            <!-- 試験状態のみの場合 -->
            <xsl:when test="sinsetujotai='新設中'">
                <xsl:value-of select="sinsetujotai"/><br/>
                <xsl:value-of select="sikenjotai"/>
            </xsl:when>
            <!-- 新設状態がある場合 -->
            <xsl:otherwise>                
                <xsl:value-of select="sikenjotai"/>
            </xsl:otherwise>
        </xsl:choose>
        </td>
        <td align="left">
            <xsl:value-of select="keihousbtnm"/>
        </td>
        <td align="left">
            <xsl:value-of select="keihounm"/>
        </td>
        <td align="left">
            <xsl:value-of select="taiobunrui"/>
        </td>
        <td align="left">
            <xsl:value-of select="shindanjoho"/>
        </td>
    </xsl:template>       
      
    <!--
    [概要] テーブルを生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 診断情報表示用。
    -->
    <xsl:template match="OperationInf">
        <tr valign="top">
            <xsl:call-template name="comdtldata"/>
        </tr>
    </xsl:template>
    
    <!--
    [概要] 改ページ制御を行うテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template match="pagebreak1">
        <xsl:call-template name ="pageBreak"/>
    </xsl:template>
   
    <!--
    [概要] 段落を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template name="pageBreak">
        <xsl:element name="p">
            <xsl:attribute name="class">pageBreak</xsl:attribute>
        </xsl:element>
    </xsl:template>
    
</xsl:stylesheet>