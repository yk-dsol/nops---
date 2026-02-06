<?xml version="1.0" encoding="Shift_JIS"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0"
		xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

<!--
[概要]自動配信用の警報確認詳細情報を生成するテンプレートです。
[詳細]特にありません。
[備考]特にありません。
[履歴]2007/01/25 v2_2-25対応。
      2007/03/29 CW22-0259SI 対応。
      2007/04/02 CW22-0258SI 対応。
Copyright(c) 2007 NTT FACILITIES. All rights reserved.
@author 2007/01/25 寺下 真理子 初版
@author 2007/03/29 寺下 真理子 CW22-0259SI 対応
@author 2007/04/02 寺下 真理子 CW22-0258SI 対応
-->

<xsl:template match="/">

<html><head>
</head>
<body>
<xsl:apply-templates select="/imode/imode_mail" />
<!-- CW22-0258SI 修正開始 -->
<!--
《警報情報》<br/>
-->
<![CDATA[<<警報情報>>]]><br/>
<!-- CW22-0258SI 修正終了 -->
■県域・SC<br/>
<xsl:apply-templates select="/imode/data_keniki" /><br/>
<xsl:apply-templates select="/imode/data_svcenter" /><br/>
<xsl:apply-templates select="/imode/data_area" />
■ビル・フロア<br/>
	<xsl:apply-templates select="/imode/data_billrank" />
    <!-- CW22-0259SI 修正開始 -->
    <!--
	<xsl:apply-templates select="/imode/data_bill" />・
    -->
	<xsl:apply-templates select="/imode/data_bill" /><xsl:text>・</xsl:text>
    <!-- CW22-0259SI 修正終了 -->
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
■設備<br/>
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
■警報<br/>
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
■計測<br/>
	<xsl:apply-templates select="/imode/data_keisoku" />
<!-- CW22-0259SI 修正開始 -->
<!--
■転送CD
	<xsl:apply-templates select="/imode/sitenCd" />/
	<xsl:apply-templates select="/imode/eigyoCd" />/
-->
<xsl:text>■転送CD</xsl:text>
	<xsl:apply-templates select="/imode/sitenCd" /><xsl:text>/</xsl:text>
	<xsl:apply-templates select="/imode/eigyoCd" /><xsl:text>/</xsl:text>
<!-- CW22-0259SI 修正終了 -->
	<xsl:apply-templates select="/imode/scCd" /><br/>
<!-- CW22-0258SI 修正開始 -->
<!--
《終了》<br/>
-->
<![CDATA[<<終了>>]]><br/>
<!-- CW22-0258SI 修正終了 -->
</body>
</html>

</xsl:template>
<xsl:template match="imode_mail">
	<xsl:if test="anchor_url != ''">
	    <!-- CW22-0258SI 修正開始 -->
	    <!--
		《メール受領》<br/>
		-->
		<![CDATA[<<メール受領>>]]><br/>
		<!-- CW22-0258SI 修正終了 -->
		メール受領確認のため、下記URLをクリックしてください。<br/>
		<a>
			<xsl:attribute name="href">
				<xsl:value-of select="anchor_url" />
			</xsl:attribute>
		<xsl:value-of select="anchor_url" /></a>
		<br/><br/>
	</xsl:if>
</xsl:template>

<xsl:template name="keisoku">
		<xsl:value-of select="data_haltusei"/><br/>
		日時：<xsl:value-of select="data_haltusei_date"/><br/>
	<br/>
</xsl:template>

<xsl:template match="data_keisoku">
<!-- CW22-0291SI 修正開始 -->
<!--
	<xsl:apply-templates select="naiyo" /><xsl:apply-templates select="fugo" /><xsl:apply-templates select="value" /><xsl:apply-templates select="tani" /><br/>
-->
	<xsl:apply-templates select="naiyo" /><xsl:text> </xsl:text><xsl:apply-templates select="fugo" /><xsl:apply-templates select="value" /><xsl:apply-templates select="tani" /><br/>
<!-- CW22-0291SI 修正終了 -->
</xsl:template>

</xsl:stylesheet> 
