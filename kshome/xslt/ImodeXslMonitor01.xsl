<?xml version="1.0" encoding="UTF-8"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0"
		xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

<!--
 [概要] 起動画面が監視系(B系警報発生状況一覧以外)の場合メール本文を生成するテンプレートです。
 [詳細] 特にありません。
 [備考] 特にありません。
 [履歴] 2007/XX/XX 新規
 [履歴] 2010/12/03 v4-02 対応
 Copyright(c) 2007,2010 NTT FACILITIES. All rights reserved.
 @author 2007/XX/XX XXXX XXXX 初版
 @author 2010/12/03 宋   正訓 v4-02 対応
-->
<!--v4-02 追加開始-->
<xsl:output method="html" encoding="UTF-8"/>
<!--v4-02 追加終了-->

<xsl:template match="/">

<html><head>
</head>
<body>
	<xsl:apply-templates select="/imode/imode_mail" />
<p>
	<xsl:apply-templates select="/imode/data_area" />
    <xsl:apply-templates select="/imode/data_bil" />
    <xsl:apply-templates select="/imode/data_setubijyoho" />
</p>
<p>
	<xsl:apply-templates select="/imode/data_keiho" />
</p>

</body>
</html>

</xsl:template>

<xsl:template match="imode_mail">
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
	<xsl:value-of select="data_bill" />・<xsl:value-of select="data_floor" /><br/>
</xsl:template>

<xsl:template match="data_setubijyoho">
	<xsl:value-of select="data_setubikyoyuu" /><br/>
	<xsl:if test="data_setubikobetsu != ''">
		<xsl:value-of select="data_setubikobetsu" /><br/>
	</xsl:if>
	<xsl:value-of select="data_gouki" /><br/>
	<xsl:value-of select="data_sisankanrikaista" /><br/>
	<br/>
</xsl:template>

<xsl:template match="data_keiho">
	<xsl:value-of select="data_keihosyubetsu" />
	<xsl:if test="data_kyouyuflg != ''">
		<xsl:value-of select="data_kyouyuflg" />
	</xsl:if>
	&#173;<xsl:value-of select="data_genrecv" /><br/>
	<xsl:value-of select="data_keihonaiyo" /><br/>
	発生 <xsl:value-of select="data_gendate" /><br/>
	<xsl:if test="data_recvdate != ''">
		復旧 <xsl:value-of select="data_recvdate" /><br/>
	</xsl:if>
</xsl:template>

</xsl:stylesheet> 
