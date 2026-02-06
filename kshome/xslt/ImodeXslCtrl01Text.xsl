<?xml version="1.0" encoding="UTF-8"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0"
		xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

<!--
 [概要] 起動画面が定間隔計測情報の場合メール本文を生成するテンプレートです。
 [詳細] 特にありません。
 [備考] 特にありません。
 [履歴] 2005/XX/XX 新規
 [履歴] 2010/12/03 v4-02 対応
 Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.
 @author 2005/XX/XX XXXX XXXX 初版
 @author 2010/12/03 宋   正訓 v4-02 対応
-->
<!--v4-02 追加開始-->
<xsl:output method="xml" encoding="UTF-8"/>
<!--v4-02 追加終了-->

<xsl:template match="/">
<xsl:apply-templates select="/imode/imode_mail" />
<xsl:value-of select="/imode/data_keniki" />
LINESEPARATOR<xsl:value-of select="/imode/data_svcenter" />
LINESEPARATOR<xsl:value-of select="/imode/data_bill" />
LINESEPARATOR
<xsl:for-each select="/imode/data_teikan/data_setubijyouho">
<xsl:call-template name="teikan" />
</xsl:for-each>
<xsl:value-of select="/imode/data_jikoku" />
</xsl:template>

<xsl:template match="imode_mail">
<xsl:if test="anchor_url != ''">
<xsl:value-of select="anchor_url" />
LINESEPARATOR
</xsl:if>
</xsl:template>

<xsl:template name="teikan">
<xsl:value-of select="data_floor" />
LINESEPARATOR<xsl:value-of select="data_setubikyoyuu" />
<xsl:if test="data_setubikobetsu != ''">
LINESEPARATOR<xsl:value-of select="data_setubikobetsu" />
</xsl:if>
LINESEPARATOR<xsl:value-of select="data_gouki" />
LINESEPARATOR
<xsl:if test="data_keiho != ''">
<xsl:for-each select="data_keiho/data_keihonaiyo">
<xsl:call-template name="keihonaiyo" />
</xsl:for-each>
</xsl:if>LINESEPARATOR
<xsl:if test="data_keisoku != ''">
<xsl:for-each select="data_keisoku/data_keisokunaiyo">
<xsl:call-template name="keisokunaiyo" />
</xsl:for-each>
</xsl:if>
</xsl:template>

<xsl:template name="keihonaiyo">
<xsl:if test="data_keihost != ''">
<xsl:value-of select="data_keihost" />LINESEPARATOR
</xsl:if>
<xsl:if test="data_shikiichi1 != ''">
<xsl:value-of select="data_shikiichi1" />LINESEPARATOR
</xsl:if>
<xsl:if test="data_shikiichi2 != ''">
<xsl:value-of select="data_shikiichi2" />LINESEPARATOR
</xsl:if>
</xsl:template>

<xsl:template name="keisokunaiyo">
<xsl:if test="data_keisokujyouhou != ''">
<xsl:value-of select="data_keisokujyouhou" />LINESEPARATOR
</xsl:if>
<xsl:if test="data_engunten != ''">
<xsl:value-of select="data_engunten" />LINESEPARATOR
</xsl:if>
<xsl:if test="data_tikuden != ''">
<xsl:value-of select="data_tikuden" />LINESEPARATOR
</xsl:if>
</xsl:template>

</xsl:stylesheet>
