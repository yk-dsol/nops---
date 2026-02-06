<?xml version="1.0" encoding="UTF-8"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0"
		xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
<!--
 [概要] 起動画面が監視系(B系警報発生状況一覧)の場合メール本文を生成するテンプレートです。
 [詳細] 特にありません。
 [備考] 特にありません。
 [履歴] 2007/02/07 新規
 [履歴] 2010/12/03 v4-02 対応
 Copyright(c) 2007,2010 NTT FACILITIES. All rights reserved.
 @author 寺下 真理子 初版 v2_2-25追加
 @author 2010/12/03 宋 正訓 v4-02 対応
-->
<!--v4-02 追加開始-->
<xsl:output method="xml" encoding="UTF-8"/>
<!--v4-02 追加終了-->

<xsl:template match="/">
<xsl:apply-templates select="/imode/imode_mail" />
<xsl:apply-templates select="/imode/data_area" />
<xsl:apply-templates select="/imode/data_bil" />
<xsl:apply-templates select="/imode/data_setubijyoho" />
<xsl:apply-templates select="/imode/data_keiho" />
</xsl:template>

<xsl:template match="imode_mail">
<xsl:if test="anchor_url != ''">
<xsl:value-of select="anchor_url" />
LINESEPARATOR
</xsl:if>
</xsl:template>

<xsl:template match="data_area">
<xsl:value-of select="data_keniki" />
LINESEPARATOR<xsl:value-of select="data_svcenter" />
</xsl:template>

<xsl:template match="data_bil">
LINESEPARATOR<xsl:value-of select="data_bill" />・<xsl:value-of select="data_floor" />
</xsl:template>

<xsl:template match="data_setubijyoho">
LINESEPARATOR<xsl:value-of select="data_setubikyoyuu" />
<xsl:if test="data_setubikobetsu != ''">
LINESEPARATOR<xsl:value-of select="data_setubikobetsu" />
</xsl:if>
LINESEPARATOR<xsl:value-of select="data_gouki" />
LINESEPARATOR<xsl:value-of select="data_sisankanrikaista" />
LINESEPARATOR
</xsl:template>

<xsl:template match="data_keiho">
<xsl:value-of select="data_keihosyubetsu" />
<xsl:if test="data_kyouyuflg != ''"><xsl:value-of select="data_kyouyuflg" /></xsl:if> LINESEPARATOR<xsl:value-of select="data_genrecv" />
LINESEPARATOR<xsl:value-of select="data_keihonaiyo" />
LINESEPARATOR発生 <xsl:value-of select="data_gendate" />
<xsl:if test="data_recvdate != ''">
LINESEPARATOR復旧 <xsl:value-of select="data_recvdate" />
</xsl:if>
</xsl:template>

</xsl:stylesheet> 
