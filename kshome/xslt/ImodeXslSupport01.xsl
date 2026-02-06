<?xml version="1.0" encoding="Shift_JIS"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0"
		xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
<xsl:template match="/">

<html><head>
</head>
<body>
<p>メール受領確認：<xsl:apply-templates select="/imode/data_mailchk" /><br/></p>
	<xsl:apply-templates select="/imode/imode_mail" />
<p><br/></p>
<p>《警報確認詳細情報》<br/></p>
<p>■エリア：<xsl:apply-templates select="/imode/data_block" /><br/></p>
<p>■県域：<xsl:apply-templates select="/imode/data_keniki" /><br/></p>
<p>■サービスセンタ：<xsl:apply-templates select="/imode/data_svcenter" /><br/></p>
<p>■ビル：
	<xsl:apply-templates select="/imode/data_bill" />：
	<xsl:apply-templates select="/imode/data_billyomi" />
<br/></p>
<p>■ビル資産管理会社：<xsl:apply-templates select="/imode/data_billshisan" /><br/></p>
<p>■ENG設置：<xsl:apply-templates select="/imode/data_eng" /><br/></p>
<p>■ビル状態：<xsl:apply-templates select="/imode/data_billst" /><br/></p>
<p>■特定作業：<xsl:apply-templates select="/imode/data_sagyo" /><br/></p>
<p>■フロア：<xsl:apply-templates select="/imode/data_floor" /><br/></p>
<p>■RE状態：<xsl:apply-templates select="/imode/data_rest" /><br/></p>
<p>■設備・号器：<xsl:apply-templates select="/imode/data_setubi" /><br/></p>
<p>■ユニット台数：<xsl:apply-templates select="/imode/data_unit" /><br/></p>
<p>■設備資産管理会社：<xsl:apply-templates select="/imode/data_setubisisan" /><br/></p>
<p>■資産管理事業所：<xsl:apply-templates select="/imode/data_sisankanri" /><br/></p>
<p>■設備状態：
	<xsl:apply-templates select="/imode/data_setubist1" />　
	<xsl:apply-templates select="/imode/data_setubist2" />　
	<xsl:apply-templates select="/imode/data_setubist3" />
<br/></p>
<p>■警報種別：<xsl:apply-templates select="/imode/data_keihost" /><br/></p>
<p>■対応分類：<xsl:apply-templates select="/imode/data_taibun" /><br/></p>
<p>■発生／復旧情報：<br/></p>
	<xsl:for-each select="/imode/volume">
		<xsl:call-template name="keisoku" />
	</xsl:for-each>
<p>■診断：<xsl:apply-templates select="/imode/data_sindan" /><br/></p>
<p>■解除情報：<xsl:apply-templates select="/imode/data_kaijyo" /><br/></p>
<p><br/></p>
<p>《終了》<br/></p>
</body>
</html>

</xsl:template>

<xsl:template match="imode_mail">
	<p>■以下の《メール受領確認》をクリック後にログインを行うと確認が通知されます。<br/></p>
	<a>
		<xsl:attribute name="href">
			<xsl:value-of select="anchor_url" />
		</xsl:attribute>
	《メール受領確認》</a>
	<p><br/></p>
</xsl:template>

<xsl:template name="keisoku">
	<p>
		<xsl:value-of select="data_haltusei"/><br/>
		日時：<xsl:value-of select="data_haltusei_date"/><br/>
		INV出力電圧：<xsl:value-of select="data_haltusei_denatu"/><br/>
		INV出力電流：<xsl:value-of select="data_haltusei_denryu"/><br/>
		周波数：<xsl:value-of select="data_haltusei_shuha"/>
	<br/></p>
</xsl:template>

</xsl:stylesheet> 
