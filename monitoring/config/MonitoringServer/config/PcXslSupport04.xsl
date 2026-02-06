<?xml version="1.0" encoding="Shift_JIS"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0"
		xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
<xsl:template match="/">

<html><head>
</head>
<body>
<xsl:apply-templates select="/imode/imode_mail" />
<p>《警報情報》<br/></p>
<p>■県域・SC<br/>
<xsl:apply-templates select="/imode/data_keniki" /><br/>
<xsl:apply-templates select="/imode/data_svcenter" /><br/>
</p>
<xsl:apply-templates select="/imode/data_area" />
<p>■ビル・フロア<br/>
	<xsl:apply-templates select="/imode/data_billrank" />
	<xsl:apply-templates select="/imode/data_bill" />・
	<xsl:apply-templates select="/imode/data_floor" /><br/>
	<xsl:apply-templates select="/imode/data_billshisan" /><br/>
	<xsl:if test="/imode/data_eng != ''">
		<xsl:apply-templates select="/imode/data_eng" /><br/>
	</xsl:if>
	<xsl:if test="/imode/data_sagyo != ''">
		特定作業有り<br/>
	</xsl:if>
	<xsl:if test="/imode/data_mkei != ''">
		M系異常<br/>
	</xsl:if>
	<xsl:if test="/imode/data_rest != ''">
		RE試験中<br/>
	</xsl:if>
</p>
<p>■設備<br/>
	<xsl:apply-templates select="/imode/data_soti1" /><br/>
	<xsl:if test="/imode/data_soti2 != ''">
		<xsl:apply-templates select="/imode/data_soti2" /><br/>
	</xsl:if>
	号器：<xsl:apply-templates select="/imode/data_goki" /><br/>
	<xsl:if test="/imode/data_unit != ''">
		ユニット台数：<xsl:apply-templates select="/imode/data_unit" /><br/>
	</xsl:if>
	<xsl:apply-templates select="/imode/data_setubisisan" /><br/>
	<xsl:apply-templates select="/imode/data_sisankanri" /><br/>
	<xsl:if test="/imode/data_setubist1 != ''">
		試験中<br/>
	</xsl:if>
	<xsl:if test="/imode/data_setubist2 != ''">
		新設中<br/>
	</xsl:if>
	<xsl:if test="/imode/data_setubist3 != ''">
		警報マスク中<br/>
	</xsl:if>
	<xsl:if test="/imode/data_setubist4 != ''">
		停電マスク中<br/>
	</xsl:if>
</p>
<p>■警報<br/>
	<xsl:apply-templates select="/imode/data_keihost" />
	<xsl:if test="/imode/data_kyouyu != ''">
		(共有)
	</xsl:if>
	　<xsl:apply-templates select="/imode/data_hafuflg" /><br/>
	<xsl:apply-templates select="/imode/data_keiho" /><br/>
	<xsl:if test="/imode/data_hadt != ''">
		発生　<xsl:apply-templates select="/imode/data_hadt" /><br/>
	</xsl:if>
	<xsl:if test="/imode/data_fudt != ''">
		復旧　<xsl:apply-templates select="/imode/data_fudt" /><br/>
	</xsl:if>
</p>
<p>■計測<br/>
	<xsl:apply-templates select="/imode/data_keisoku" /><br/>
</p>
<p>《終了》<br/></p>
</body>
</html>

</xsl:template>

<xsl:template match="imode_mail">
	<xsl:if test="anchor_url != ''">
		<p>《メール受領》<br/>
		<a>
			<xsl:attribute name="href">
				<xsl:value-of select="anchor_url" />
			</xsl:attribute>
		&lt;受領確認&gt;</a>
		<br/></p>
	</xsl:if>
</xsl:template>

<xsl:template name="keisoku">
	<p>
		<xsl:value-of select="data_haltusei"/><br/>
		日時：<xsl:value-of select="data_haltusei_date"/><br/>
	<br/></p>
</xsl:template>

<xsl:template match="data_keisoku">
	<xsl:apply-templates select="naiyo" /><xsl:apply-templates select="fugo" /><xsl:apply-templates select="value" /><xsl:apply-templates select="tani" /><br/>
</xsl:template>

</xsl:stylesheet> 
