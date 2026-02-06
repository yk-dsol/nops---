package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報内容取得のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class AlarmContentsGetBO implements IBusinessObject {


    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmContentsGetBO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 警報内容リストをコンテキストにマッピングする際のキーです。
     */
    public static final String ALARM_LIST_MSG_KEY = "ALARM_LIST_MSG_KEY";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 地気IDです。
     */
    private String chikiId;

    /**
     * 警報内容CDです。
     */
    private int keihouCd;

    /**
     * 警報種別CDです。
     */
    private short keihousbtCd;

    /**
     * 地気端子種別CDです。
     */
    private short tikitansisbtCd;

    /**
     * 対応分類CDです。
     */
    private short taioubunruiCd;

    /**
     * 停電マスクフラグです。
     */
    private byte tidenmskFlg;

    /**
     * 警報マスクフラグです。
     */
    private byte keihoMskFlg;

    /**
     * 自動配信対象フラグです。
     */
    private byte autoDelivFlg;

    /**
     * 自動対応管理フラグです。
     */
    private byte autoTaioFlg;

    /**
     * 時間しきい値1対象フラグです。
     */
    private byte tm1Flg;

    /**
     * 時間しきい値1設定値です。
     */
    private int tm1Value;

    /**
     * 時間しきい値1警報種別CDです。
     */
    private short tm1KhsbtCd;

    /**
     * 時間しきい値1対応分類CDです。
     */
    private short tm1ThbriCd;

    /**
     * 時間しきい値1停電マスクフラグです。
     */
    private byte tm1TmaskFlg;

    /**
     * 時間しきい値1作業警報マスクフラグです。
     */
    private byte tm1MaskFlg;

    /**
     * 時間しきい値1自動配信対象フラグです。
     */
    private byte tm1DelivFlg;

    /**
     * 時間しきい値1自動対応管理フラグです。
     */
    private byte tm1TaioFlg;

    /**
     * 時間しきい値1マクロ警報対象フラグです。
     */
    private byte tm1MacroFlg;

    /**
     * 時間しきい値2対象フラグです。
     */
    private byte tm2Flg;

    /**
     * 時間しきい値2設定値です。
     */
    private int tm2Value;

    /**
     * 時間しきい値2警報種別CDです。
     */
    private short tm2KhsbtCd;

    /**
     * 時間しきい値2対応分類CDです。
     */
    private short tm2ThbriCd;

    /**
     * 時間しきい値2停電マスクフラグです。
     */
    private byte tm2TmaskFlg;

    /**
     * 時間しきい値2作業警報マスクフラグです。
     */
    private byte tm2MaskFlg;

    /**
     * 時間しきい値2自動配信対象フラグです。
     */
    private byte tm2DelivFlg;

    /**
     * 時間しきい値2自動対応管理フラグです。
     */
    private byte tm2TaioFlg;

    /**
     * 時間しきい値2マクロ警報対象フラグです。
     */
    private byte tm2MacroFlg;

    /**
     * マクロ警報対象フラグです。
     */
    private byte macroFlg;

    /**
     * OIDです。
     */
    private String oid;

    /**
     * MIB種別です。
     */
    private short mibType;

    /**
     * 発生IDです。
     */
    private String hasseiId;

    /**
     * 発生/復旧区分です。
     */
    private byte haFuKbn;

    /**
     * 警報内容名称です。
     */
    private String keihouNm;

    /**
     * 対応分類名称 Aです。
     */
    private String taioubunruiNmA;

    /**
     * 対応分類名称 Bです。
     */
    private String taioubunruiNmB;

    /**
     * 対応分類名称 Cです。
     */
    private String taioubunruiNmC;

    /**
     * 警報種別名称 Aです。
     */
    private String keihousbtNmA;

    /**
     * 警報種別名称 Bです。
     */
    private String keihousbtNmB;

    /**
     * 警報種別名称 Cです。
     */
    private String keihousbtNmC;

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 地気IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気ID
     */
    public String getChikiId() {
        return chikiId;
    }

    /**
     * <p>[概 要] 地気IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChikiId 地気ID
     */
    public void setChikiId(String newChikiId) {
        chikiId = newChikiId;
    }

    /**
     * <p>[概 要] 警報内容CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD
     */
    public int getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容CD
     */
    public void setKeihouCd(int newKeihouCd) {
        keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    public short getKeihousbtCd() {
        return keihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別CD
     */
    public void setKeihousbtCd(short newKeihousbtCd) {
        keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要] 地気端子種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気端子種別CD
     */
    public short getTikitansisbtCd() {
        return tikitansisbtCd;
    }

    /**
     * <p>[概 要] 地気端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikitansisbtCd 地気端子種別CD
     */
    public void setTikitansisbtCd(short newTikitansisbtCd) {
        tikitansisbtCd = newTikitansisbtCd;
    }

    /**
     * <p>[概 要] 対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD
     */
    public short getTaioubunruiCd() {
        return taioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類CD
     */
    public void setTaioubunruiCd(short newTaioubunruiCd) {
        taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスクフラグ
     */
    public byte getTidenmskFlg() {
        return tidenmskFlg;
    }

    /**
     * <p>[概 要] 停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmskFlg 停電マスクフラグ
     */
    public void setTidenmskFlg(byte newTidenmskFlg) {
        tidenmskFlg = newTidenmskFlg;
    }

    /**
     * <p>[概 要] 警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスクフラグ
     */
    public byte getKeihoMskFlg() {
        return keihoMskFlg;
    }

    /**
     * <p>[概 要] 警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskFlg 警報マスクフラグ
     */
    public void setKeihoMskFlg(byte newKeihoMskFlg) {
        keihoMskFlg = newKeihoMskFlg;
    }

    /**
     * <p>[概 要] 自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動配信対象フラグ
     */
    public byte getAutoDelivFlg() {
        return autoDelivFlg;
    }

    /**
     * <p>[概 要] 自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAutoDelivFlg 自動配信対象フラグ
     */
    public void setAutoDelivFlg(byte newAutoDelivFlg) {
        autoDelivFlg = newAutoDelivFlg;
    }

    /**
     * <p>[概 要] 自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動対応管理フラグ
     */
    public byte getAutoTaioFlg() {
        return autoTaioFlg;
    }

    /**
     * <p>[概 要] 自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAutoTaioFlg 自動対応管理フラグ
     */
    public void setAutoTaioFlg(byte newAutoTaioFlg) {
        autoTaioFlg = newAutoTaioFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1対象フラグ
     */
    public byte getTm1Flg() {
        return tm1Flg;
    }

    /**
     * <p>[概 要] 時間しきい値1対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1Flg 時間しきい値1対象フラグ
     */
    public void setTm1Flg(byte newTm1Flg) {
        tm1Flg = newTm1Flg;
    }

    /**
     * <p>[概 要] 時間しきい値1設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1設定値
     */
    public int getTm1Value() {
        return tm1Value;
    }

    /**
     * <p>[概 要] 時間しきい値1設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1Value 時間しきい値1設定値
     */
    public void setTm1Value(int newTm1Value) {
        tm1Value = newTm1Value;
    }

    /**
     * <p>[概 要] 時間しきい値1警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1警報種別CD
     */
    public short getTm1KhsbtCd() {
        return tm1KhsbtCd;
    }

    /**
     * <p>[概 要] 時間しきい値1警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1KhsbtCd 時間しきい値1警報種別CD
     */
    public void setTm1KhsbtCd(short newTm1KhsbtCd) {
        tm1KhsbtCd = newTm1KhsbtCd;
    }

    /**
     * <p>[概 要] 時間しきい値1対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1対応分類CD
     */
    public short getTm1ThbriCd() {
        return tm1ThbriCd;
    }

    /**
     * <p>[概 要] 時間しきい値1対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1ThbriCd 時間しきい値1対応分類CD
     */
    public void setTm1ThbriCd(short newTm1ThbriCd) {
        tm1ThbriCd = newTm1ThbriCd;
    }

    /**
     * <p>[概 要] 時間しきい値1停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1停電マスクフラグ
     */
    public byte getTm1TmaskFlg() {
        return tm1TmaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1TmaskFlg 時間しきい値1停電マスクフラグ
     */
    public void setTm1TmaskFlg(byte newTm1TmaskFlg) {
        tm1TmaskFlg = newTm1TmaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1作業警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1作業警報マスクフラグ
     */
    public byte getTm1MaskFlg() {
        return tm1MaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1作業警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1MaskFlg 時間しきい値1作業警報マスクフラグ
     */
    public void setTm1MaskFlg(byte newTm1MaskFlg) {
        tm1MaskFlg = newTm1MaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1自動配信対象フラグ
     */
    public byte getTm1DelivFlg() {
        return tm1DelivFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1DelivFlg 時間しきい値1自動配信対象フラグ
     */
    public void setTm1DelivFlg(byte newTm1DelivFlg) {
        tm1DelivFlg = newTm1DelivFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1自動対応管理フラグ
     */
    public byte getTm1TaioFlg() {
        return tm1TaioFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1TaioFlg 時間しきい値1自動対応管理フラグ
     */
    public void setTm1TaioFlg(byte newTm1TaioFlg) {
        tm1TaioFlg = newTm1TaioFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1マクロ警報対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1マクロ警報対象フラグ
     */
    public byte getTm1MacroFlg() {
        return tm1MacroFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1マクロ警報対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1MacroFlg 時間しきい値1マクロ警報対象フラグ
     */
    public void setTm1MacroFlg(byte newTm1MacroFlg) {
        tm1MacroFlg = newTm1MacroFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2対象フラグ
     */
    public byte getTm2Flg() {
        return tm2Flg;
    }

    /**
     * <p>[概 要] 時間しきい値2対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2Flg 時間しきい値2対象フラグ
     */
    public void setTm2Flg(byte newTm2Flg) {
        tm2Flg = newTm2Flg;
    }

    /**
     * <p>[概 要] 時間しきい値2設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2設定値
     */
    public int getTm2Value() {
        return tm2Value;
    }

    /**
     * <p>[概 要] 時間しきい値2設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2Value 時間しきい値2設定値
     */
    public void setTm2Value(int newTm2Value) {
        tm2Value = newTm2Value;
    }

    /**
     * <p>[概 要] 時間しきい値2警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2警報種別CD
     */
    public short getTm2KhsbtCd() {
        return tm2KhsbtCd;
    }

    /**
     * <p>[概 要] 時間しきい値2警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2KhsbtCd 時間しきい値2警報種別CD
     */
    public void setTm2KhsbtCd(short newTm2KhsbtCd) {
        tm2KhsbtCd = newTm2KhsbtCd;
    }

    /**
     * <p>[概 要] 時間しきい値2対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2対応分類CD
     */
    public short getTm2ThbriCd() {
        return tm2ThbriCd;
    }

    /**
     * <p>[概 要] 時間しきい値2対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2ThbriCd 時間しきい値2対応分類CD
     */
    public void setTm2ThbriCd(short newTm2ThbriCd) {
        tm2ThbriCd = newTm2ThbriCd;
    }

    /**
     * <p>[概 要] 時間しきい値2停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2停電マスクフラグ
     */
    public byte getTm2TmaskFlg() {
        return tm2TmaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2TmaskFlg 時間しきい値2停電マスクフラグ
     */
    public void setTm2TmaskFlg(byte newTm2TmaskFlg) {
        tm2TmaskFlg = newTm2TmaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2作業警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2作業警報マスクフラグ
     */
    public byte getTm2MaskFlg() {
        return tm2MaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2作業警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2MaskFlg 時間しきい値2作業警報マスクフラグ
     */
    public void setTm2MaskFlg(byte newTm2MaskFlg) {
        tm2MaskFlg = newTm2MaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2自動配信対象フラグ
     */
    public byte getTm2DelivFlg() {
        return tm2DelivFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2DelivFlg 時間しきい値2自動配信対象フラグ
     */
    public void setTm2DelivFlg(byte newTm2DelivFlg) {
        tm2DelivFlg = newTm2DelivFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2自動対応管理フラグ
     */
    public byte getTm2TaioFlg() {
        return tm2TaioFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2TaioFlg 時間しきい値2自動対応管理フラグ
     */
    public void setTm2TaioFlg(byte newTm2TaioFlg) {
        tm2TaioFlg = newTm2TaioFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2マクロ警報対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2マクロ警報対象フラグ
     */
    public byte getTm2MacroFlg() {
        return tm2MacroFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2マクロ警報対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2MacroFlg 時間しきい値2マクロ警報対象フラグ
     */
    public void setTm2MacroFlg(byte newTm2MacroFlg) {
        tm2MacroFlg = newTm2MacroFlg;
    }

    /**
     * <p>[概 要] マクロ警報対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロ警報対象フラグ
     */
    public byte getMacroFlg() {
        return macroFlg;
    }

    /**
     * <p>[概 要] マクロ警報対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacroFlg マクロ警報対象フラグ
     */
    public void setMacroFlg(byte newMacroFlg) {
        macroFlg = newMacroFlg;
    }

    /**
     * <p>[概 要] OIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return OID
     */
    public String getOid() {
        return oid;
    }

    /**
     * <p>[概 要] OIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOid OID
     */
    public void setOid(String newOid) {
        oid = newOid;
    }

    /**
     * <p>[概 要] MIB種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MIB種別
     */
    public short getMibType() {
        return mibType;
    }

    /**
     * <p>[概 要] MIB種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMibType MIB種別
     */
    public void setMibType(short newMibType) {
        mibType = newMibType;
    }

    /**
     * <p>[概 要] 発生IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生ID
     */
    public String getHasseiId() {
        return hasseiId;
    }

    /**
     * <p>[概 要] 発生IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHasseiId 発生ID
     */
    public void setHasseiId(String newHasseiId) {
        hasseiId = newHasseiId;
    }

    /**
     * <p>[概 要] 発生/復旧区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生/復旧区分
     */
    public byte getHaFuKbn() {
        return haFuKbn;
    }

    /**
     * <p>[概 要] 発生/復旧区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHaFuKbn 発生/復旧区分
     */
    public void setHaFuKbn(byte newHaFuKbn) {
        haFuKbn = newHaFuKbn;
    }

    /**
     * <p>[概 要] 警報内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    public String getKeihouNm() {
        return keihouNm;
    }

    /**
     * <p>[概 要] 警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouNm 警報内容名称
     */
    public void setKeihouNm(String newKeihouNm) {
        keihouNm = newKeihouNm;
    }

    /**
     * <p>[概 要] 対応分類名称 Aを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称 A
     */
    public String getTaioubunruiNmA() {
        return taioubunruiNmA;
    }

    /**
     * <p>[概 要] 対応分類名称 Aを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNmA 対応分類名称 A
     */
    public void setTaioubunruiNmA(String newTaioubunruiNmA) {
        taioubunruiNmA = newTaioubunruiNmA;
    }

    /**
     * <p>[概 要] 対応分類名称 Bを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称 B
     */
    public String getTaioubunruiNmB() {
        return taioubunruiNmB;
    }

    /**
     * <p>[概 要] 対応分類名称 Bを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNmB 対応分類名称 B
     */
    public void setTaioubunruiNmB(String newTaioubunruiNmB) {
        taioubunruiNmB = newTaioubunruiNmB;
    }

    /**
     * <p>[概 要] 対応分類名称 Cを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称 C
     */
    public String getTaioubunruiNmC() {
        return taioubunruiNmC;
    }

    /**
     * <p>[概 要] 対応分類名称 Cを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNmC 対応分類名称 C
     */
    public void setTaioubunruiNmC(String newTaioubunruiNmC) {
        taioubunruiNmC = newTaioubunruiNmC;
    }

    /**
     * <p>[概 要] 警報種別名称 Aを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称 A
     */
    public String getKeihousbtNmA() {
        return keihousbtNmA;
    }

    /**
     * <p>[概 要] 警報種別名称 Aを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNmA 警報種別名称 A
     */
    public void setKeihousbtNmA(String newKeihousbtNmA) {
        keihousbtNmA = newKeihousbtNmA;
    }

    /**
     * <p>[概 要] 警報種別名称 Bを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称 B
     */
    public String getKeihousbtNmB() {
        return keihousbtNmB;
    }

    /**
     * <p>[概 要] 警報種別名称 Bを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNmB 警報種別名称 B
     */
    public void setKeihousbtNmB(String newKeihousbtNmB) {
        keihousbtNmB = newKeihousbtNmB;
    }

    /**
     * <p>[概 要] 警報種別名称 Cを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称 C
     */
    public String getKeihousbtNmC() {
        return keihousbtNmC;
    }

    /**
     * <p>[概 要] 警報種別名称 Cを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNmC 警報種別名称 C
     */
    public void setKeihousbtNmC(String newKeihousbtNmC) {
        keihousbtNmC = newKeihousbtNmC;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("alarmContentsGetBO = [");
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", chikiId = ");
        sb.append(chikiId);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        sb.append(", tikitansisbtCd = ");
        sb.append(tikitansisbtCd);
        sb.append(", taioubunruiCd = ");
        sb.append(taioubunruiCd);
        sb.append(", tidenmskFlg = ");
        sb.append(tidenmskFlg);
        sb.append(", keihoMskFlg = ");
        sb.append(keihoMskFlg);
        sb.append(", autoDelivFlg = ");
        sb.append(autoDelivFlg);
        sb.append(", autoTaioFlg = ");
        sb.append(autoTaioFlg);
        sb.append(", tm1Flg = ");
        sb.append(tm1Flg);
        sb.append(", tm1Value = ");
        sb.append(tm1Value);
        sb.append(", tm1KhsbtCd = ");
        sb.append(tm1KhsbtCd);
        sb.append(", tm1ThbriCd = ");
        sb.append(tm1ThbriCd);
        sb.append(", tm1TmaskFlg = ");
        sb.append(tm1TmaskFlg);
        sb.append(", tm1MaskFlg = ");
        sb.append(tm1MaskFlg);
        sb.append(", tm1DelivFlg = ");
        sb.append(tm1DelivFlg);
        sb.append(", tm1TaioFlg = ");
        sb.append(tm1TaioFlg);
        sb.append(", tm1MacroFlg = ");
        sb.append(tm1MacroFlg);
        sb.append(", tm2Flg = ");
        sb.append(tm2Flg);
        sb.append(", tm2Value = ");
        sb.append(tm2Value);
        sb.append(", tm2KhsbtCd = ");
        sb.append(tm2KhsbtCd);
        sb.append(", tm2ThbriCd = ");
        sb.append(tm2ThbriCd);
        sb.append(", tm2TmaskFlg = ");
        sb.append(tm2TmaskFlg);
        sb.append(", tm2MaskFlg = ");
        sb.append(tm2MaskFlg);
        sb.append(", tm2DelivFlg = ");
        sb.append(tm2DelivFlg);
        sb.append(", tm2TaioFlg = ");
        sb.append(tm2TaioFlg);
        sb.append(", tm2MacroFlg = ");
        sb.append(tm2MacroFlg);
        sb.append(", macroFlg = ");
        sb.append(macroFlg);
        sb.append(", oid = ");
        sb.append(oid);
        sb.append(", mibType = ");
        sb.append(mibType);
        sb.append(", hasseiId = ");
        sb.append(hasseiId);
        sb.append(", haFuKbn = ");
        sb.append(haFuKbn);
        sb.append(", keihouNm = ");
        sb.append(keihouNm);
        sb.append(", taioubunruiNmA = ");
        sb.append(taioubunruiNmA);
        sb.append(", taioubunruiNmB = ");
        sb.append(taioubunruiNmB);
        sb.append(", taioubunruiNmC = ");
        sb.append(taioubunruiNmC);
        sb.append(", keihousbtNmA = ");
        sb.append(keihousbtNmA);
        sb.append(", keihousbtNmB = ");
        sb.append(keihousbtNmB);
        sb.append(", keihousbtNmC = ");
        sb.append(keihousbtNmC);
        sb.append("]");

        return sb.toString();

    }
}

/*
 * $Log: AlarmContentsGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
