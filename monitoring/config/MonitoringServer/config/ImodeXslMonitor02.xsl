<?xml version="1.0" encoding="Shift_JIS"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0"
		xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
<xsl:template match="/">

<html><head>
</head>
<body>
	<xsl:apply-templates select="/imode/imode_mail" />
<p>
<xsl:for-each select="/imode"><xsl:call-template name="data_area" /></xsl:for-each>
<xsl:for-each select="/imode"><xsl:call-template name="data_bil" /></xsl:for-each>
<xsl:for-each select="/imode"><xsl:call-template name="data_setubijyoho" /></xsl:for-each>
</p>
<p>
    <xsl:for-each select="/imode"><xsl:call-template name="data_keiho" /></xsl:for-each>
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

<xsl:template name="data_area">
	<xsl:value-of select="data_keniki" /><br/>
	<xsl:value-of select="data_svcenter" /><br/>
</xsl:template>

<xsl:template name="data_bil">
	<xsl:value-of select="data_billrank" /><xsl:value-of select="data_bill" />・<xsl:value-of select="data_floor" /><br/>
</xsl:template>

<xsl:template name="data_setubijyoho">
	<xsl:value-of select="data_soti1" /><br/>
	<xsl:if test="data_soti2 != ''">
		<xsl:value-of select="data_soti2" /><br/>
	</xsl:if>
	<xsl:value-of select="data_goki" /><br/>
	<xsl:value-of select="data_setubisisan" /><br/>
	<br/>
</xsl:template>

<xsl:template name="data_keiho">
	<xsl:value-of select="data_keihost" />
	<xsl:if test="data_kyouyu != ''">
		(共有)
	</xsl:if>
	&#173;<xsl:value-of select="data_hafuflg" /><br/>
	<xsl:value-of select="data_keiho" /><br/>
	発生 <xsl:value-of select="data_hadt" /><br/>
	<xsl:if test="data_fudt != ''">
		復旧 <xsl:value-of select="data_fudt" /><br/>
	</xsl:if>
</xsl:template>

</xsl:stylesheet> 
