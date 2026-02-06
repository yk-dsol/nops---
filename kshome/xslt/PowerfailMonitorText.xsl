<?xml version="1.0" encoding="UTF-8"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0"
		xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
<!--
 [概要] 起動画面が停電監視画面の場合メール本文を生成するテンプレートです。
 [詳細] 特にありません。
 [備考] 特にありません。
 [履歴] 2007/02/07 新規
        2010/12/03 v4-02 対応
 Copyright(c) 2007,2010 NTT FACILITIES. All rights reserved.
 @author 寺下 真理子 初版 v2_2-18追加
 @author 2010/12/03 宋   正訓 v4-02 対応
-->
<!--v4-02 追加開始-->
<xsl:output method="xml" encoding="UTF-8"/>
<!--v4-02 追加終了-->

<xsl:template match="/">
DALETE
<![CDATA[<<停電情報>>]]>
■県域・SC
<xsl:apply-templates select="/imode/data_area" />
■ビル
<xsl:apply-templates select="/imode/data_bil" />
■警報
<xsl:apply-templates select="/imode/data_keiho" />
■転送CD<xsl:apply-templates select="/imode/data_tenso" />
<![CDATA[<<終了>>]]>
</xsl:template>


<xsl:template match="data_area">
<xsl:value-of select="data_keniki" />
LINESEPARATOR<xsl:value-of select="data_svcenter" />
</xsl:template>

<xsl:template match="data_bil">
<xsl:value-of select="data_bill" />
LINESEPARATOR<xsl:value-of select="data_billshisan" />
LINESEPARATOR<xsl:value-of select="data_eng" />
</xsl:template>

<xsl:template match="data_keiho">
<xsl:value-of select="data_keihosyubetsu" />
LINESEPARATOR発生 <xsl:value-of select="data_gendate" />
<xsl:if test="data_recvdate = ''">
LINESEPARATOR復旧DALETEBACK
</xsl:if>
<xsl:if test="data_recvdate != ''">
LINESEPARATOR復旧 <xsl:value-of select="data_recvdate" />
</xsl:if>
LINESEPARATOR経過 <xsl:value-of select="data_keika" />
</xsl:template>

<xsl:template match="data_tenso">
<xsl:value-of select="data_sitencd" />/<xsl:value-of select="data_eigyocd" />/<xsl:value-of select="data_sccd" />
</xsl:template>
</xsl:stylesheet> 
