<?xml version="1.0" encoding="UTF-8"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0"
		xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
<!--
 [概要] 起動画面が監視系(B系警報発生状況一覧以外)の場合メール本文を生成するテンプレートです。
 [詳細] 特にありません。
 [備考] 特にありません。
 [履歴] 2007/01/30 新規
 [履歴] 2010/12/03 v4-02 対応
 Copyright(c) 2007,2010 NTT FACILITIES. All rights reserved.
 @author 寺下 真理子 初版 v2_2-25追加
 @author 2010/12/03 宋 正訓 v4-02 対応
-->
<!--v4-02 追加開始-->
<xsl:output method="xml" encoding="UTF-8"/>
<!--v4-02 追加終了-->

<xsl:template match="/">
DALETE
<![CDATA[<<警報情報>>]]>
■県域・SC
<xsl:apply-templates select="/imode/data_area" />
■ビル・フロア
<xsl:apply-templates select="/imode/data_bil" />
■設備
<xsl:apply-templates select="/imode/data_setubijyoho" />
■警報
<xsl:apply-templates select="/imode/data_keiho" />
■計測DALETEBACK
<xsl:for-each select="/imode/data_keisoku">
<xsl:call-template name="keisoku" />
</xsl:for-each>
■転送CD<xsl:value-of select="/imode/forwardingCd" />
<![CDATA[<<終了>>]]>
</xsl:template>

<xsl:template match="data_area">
<xsl:value-of select="data_keniki" />
LINESEPARATOR<xsl:value-of select="data_svcenter" />
</xsl:template>

<xsl:template match="data_bil">
<xsl:value-of select="data_bill" />
<xsl:if test="data_bill != '' or data_floor != ''">・</xsl:if>
<xsl:value-of select="data_floor" />
LINESEPARATOR<xsl:value-of select="data_billshisan" />
LINESEPARATOR<xsl:value-of select="data_eng" />

<xsl:if test="data_sagyo != ''">
LINESEPARATOR<xsl:value-of select="data_sagyo" />
</xsl:if>
<xsl:if test="data_mflg != ''">
LINESEPARATOR<xsl:value-of select="data_mflg" />
</xsl:if>
<xsl:if test="data_rest != ''">
LINESEPARATOR<xsl:value-of select="data_rest" />
</xsl:if>
</xsl:template>

<xsl:template match="data_setubijyoho">
<xsl:value-of select="data_setubikyoyuu" />
<xsl:if test="data_setubikobetsu != ''">
LINESEPARATOR<xsl:value-of select="data_setubikobetsu" />
</xsl:if>
LINESEPARATOR号器:<xsl:value-of select="data_gouki" />
<xsl:if test="data_unit != ''">
LINESEPARATORユニット台数:<xsl:value-of select="data_unit" />
</xsl:if>
LINESEPARATOR<xsl:value-of select="data_sisankanrikaista" />
LINESEPARATOR<xsl:value-of select="data_sisankanrijigyousyo" />

<xsl:if test="data_setubishikenflg != ''">
LINESEPARATOR<xsl:value-of select="data_setubishikenflg" />
</xsl:if>
<xsl:if test="data_setubisinsetsuflg != ''">
LINESEPARATOR<xsl:value-of select="data_setubisinsetsuflg" />
</xsl:if>
<xsl:if test="data_setubikeihoumasukuflg != ''">
LINESEPARATOR<xsl:value-of select="data_setubikeihoumasukuflg" />
</xsl:if>
<xsl:if test="data_setubiteidenmasukuflg != ''">
LINESEPARATOR<xsl:value-of select="data_setubiteidenmasukuflg" />
</xsl:if>
</xsl:template>

<xsl:template match="data_keiho">
<xsl:value-of select="data_keihosyubetsu" />
<xsl:if test="data_kyouyuflg != ''">
<xsl:value-of select="data_kyouyuflg" />
</xsl:if>
<xsl:text> </xsl:text>
<xsl:value-of select="data_genrecv" />
LINESEPARATOR<xsl:value-of select="data_keihonaiyo" />
LINESEPARATOR発生 <xsl:value-of select="data_gendate" />
<xsl:if test="data_genrecv != '発生' and data_recvdate != ''">
LINESEPARATOR復旧 <xsl:value-of select="data_recvdate" />
</xsl:if>
</xsl:template>

<xsl:template name="keisoku">
<xsl:if test="data_keisokunaiyo != ''">
LINESEPARATOR<xsl:value-of select="data_keisokunaiyo" />
</xsl:if>
<xsl:if test="data_keisokuchi != ''">
<xsl:text> </xsl:text>
<xsl:value-of select="data_keisokuchi" />
</xsl:if>
</xsl:template>

</xsl:stylesheet> 
