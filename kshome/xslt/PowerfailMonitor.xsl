<?xml version="1.0" encoding="UTF-8"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0"
		xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
<!--
 [概要] 起動画面が停電監視画面の場合Fax用の添付ファイルを生成するテンプレートです。
 [詳細] 特にありません。
 [備考] 特にありません。
 [履歴] 2007/03/12 新規
        2007/04/02 CW22-0258SI 対応。
        2010/12/03 v4-02 対応
 Copyright(c) 2007,2010 NTT FACILITIES. All rights reserved.
 @author 松田 勉 初版 v2_2-18追加
 @author 2007/04/06 寺下 真理子 CW22-0258SI 対応
 @author 2010/12/03 宋   正訓 v4-02 対応
-->
<!--v4-02 追加開始-->
<xsl:output method="html" encoding="UTF-8"/>
<!--v4-02 追加終了-->

<xsl:template match="/">

<html><head>
</head>
<body>
	<xsl:apply-templates select="/imode/imode" />
<p>
    &lt;&lt;停電情報&gt;&gt;<br />
    ■県域：ＳＣ<br />
	<xsl:apply-templates select="/imode/data_area" />
    ■ビル<br />
    <xsl:apply-templates select="/imode/data_bil" />
    ■警報<br />
	<xsl:apply-templates select="/imode/data_keiho" />
	<xsl:apply-templates select="/imode/data_tenso" />
    &lt;&lt;終了&gt;&gt;
</p>

</body>
</html>

</xsl:template>

<xsl:template match="imode">
	<xsl:if test="anchor_url != ''">
		<p><a>
			<xsl:attribute name="href">
				<xsl:value-of select="anchor_url" />
			</xsl:attribute>
		<xsl:value-of select="anchor_url" /></a>
		<br/><br/></p>
	</xsl:if>
</xsl:template>

<xsl:template match="data_area">
	<xsl:value-of select="data_keniki" /><br/>
	<xsl:value-of select="data_svcenter" /><br/>
</xsl:template>

<xsl:template match="data_bil">
	<xsl:value-of select="data_bill" /><br/>
	<xsl:value-of select="data_billshisan" /><br/>
	<xsl:value-of select="data_eng" /><br/>
</xsl:template>

<xsl:template match="data_keiho">
	<xsl:value-of select="data_keihosyubetsu" /><br/>
	発生　<xsl:value-of select="data_gendate" /><br/>
	復旧　<xsl:if test="data_recvdate != ''"><xsl:value-of select="data_recvdate" /></xsl:if><br/>
	経過　<xsl:value-of select="data_keika" /><br/>
</xsl:template>

<xsl:template match="data_tenso">
	■転送CD<xsl:value-of select="data_sitencd" />/<xsl:value-of select="data_eigyocd" />/<xsl:value-of select="data_sccd" /><br/>
</xsl:template>

</xsl:stylesheet> 

