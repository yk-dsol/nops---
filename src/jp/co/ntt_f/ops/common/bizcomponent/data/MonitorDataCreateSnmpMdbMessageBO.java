package jp.co.ntt_f.ops.common.bizcomponent.data;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;

/**
 * <p>[概 要] SNMPのMDBメッセージ電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/10/06 CWK2-0063MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/10/06 広瀬 直之 CWK2-0063MA
 */
public final class MonitorDataCreateSnmpMdbMessageBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataCreateSnmpMdbMessageBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * JMS QUEUE の JNDI名です。
     */
    public static final String SNMP_QUEUE = "jms/SnmpQueue";

    /**
     * データ作成要求管理テーブル格納クラスです。
     */
    private DataSakuseiBO dbo;

    /**
     * ＳＮＭＰのデータです。
     */
    private ArrayList listSnmp;

    /**
     * 処理結果です。
     */
    private String processResult;

    /**
     * CSVテーブルです。
     */
    private String[] strSnmp;

    /**
     * データコネクションです。
     */
    private DBConnection conn;

    /**
     * 監視設備テーブルのＣＳＶファイルの名前です。
     */
    private String kansiCSVFileName;

    /**
     * ＳＮＭＰ状態テーブルのＣＳＶファイルの名前です。
     */
    private String snmpJotaiCSVFileName;

    /**
     * ＳＮＭＰ－ＭＩＢ管理テーブルのＣＳＶファイルの名前です。
     */
    private String snmpMngCSVFileName;

    /**
     * 地気テーブルのＣＳＶファイルの名前です。
     */
    private String  tikiinfoCSVFileName;

    /**
     * 計測テーブルのＣＳＶファイルの名前です。
     */
    private String keisokuinfoCSVFileName;

    /**
     * マクロ警報テーブルのＣＳＶファイルの名前です。
     */
    private String macroCSVFileName;

    /**
     * マクロ警報条件テーブルのＣＳＶファイルの名前です。
     */
    private String macrojyokenCSVFileName;

    /**
     * ビル・フロア対応テーブルのＣＳＶファイルの名前です。
     */
    private String kbfloorCSVFileName;

    /**
     * 蓄電池情報テーブルのＣＳＶファイルの名前です。
     */
    private String  battInfoCSVFileName;

    /**
     * 装置情報テーブルのＣＳＶファイルの名前です。
     */
    private String sotiHCSVFileName;

    /**
     * 装置・エンジン情報テーブルのＣＳＶファイルの名前です。
     */
    private String sotiEngineCSVFileName;

    /**
     * 耐用保持時間管理テーブルのＣＳＶファイルの名前です。
     */
    private String hojiKanriCSVFileName;

    /**
     * 計測対象収容管理テーブルのＣＳＶファイルの名前です。
     */
    private String  kskSetteiCSVFileName;

    /**
     * 簡易RE収容情報テーブルのＣＳＶファイルの名前です。
     */
    private String kaniresyuyoCSVFileName;

    /**
     * 監視設備構成テーブルのＣＳＶファイルの名前です。
     */
    private String kansikoseiCSVFileName;

    // CWK2-0063MA 追加開始
    /**
     * 共通データバージョン情報テーブルのＣＳＶファイルの名前です。
     */
    private String comnVerCSVFileName = null;
    // CWK2-0063MA 追加終了

    /**
     * 通知情報格納クラスです。
     */
    private DataCreateNoticeBO noticeBo;

    /**
     * 要求通知情報Listです。
     */
    private ArrayList noticeList;

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public MonitorDataCreateSnmpMdbMessageBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitorDataCreateSnmpMdbMessageBO() {
    }

    /**
     * <p>[概 要] データ作成要求管理テーブル格納クラスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成要求管理テーブル格納クラス
     */
    public DataSakuseiBO getDataSakuseiBO() {
        return dbo;
    }

    /**
     * <p>[概 要] データ作成要求管理テーブル格納クラスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSakuseiBO データ作成要求管理テーブル格納クラス
     */
    public void setDataSakuseiBO(DataSakuseiBO newDataSakuseiBO) {
        this.dbo = newDataSakuseiBO;
    }

    /**
     * <p>[概 要] SNMPのデータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SNMPリスト
     */
    public ArrayList getListSnmp() {
        return listSnmp;
    }

    /**
     * <p>[概 要] SNMPのデータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newListSnmp SNMPリスト
     */
     public void setListSnmp(ArrayList newListSnmp) {
        this.listSnmp = newListSnmp;
    }

    /**
     * <p>[概 要] CSVテーブルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSVテーブル
     */
    public String[] getStrSnmp() {
        return strSnmp;
    }

    /**
     * <p>[概 要] CSVテーブルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStrSnmp CSVテーブル
     */
    public void setStrSnmp(String[] newStrSnmp) {
        this.strSnmp = newStrSnmp;
    }

    /**
     * <p>[概 要] 処理結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public String getProcessResult() {
        return processResult;
    }

    /**
     * <p>[概 要] 処理結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcessResult 処理結果
     */
    public void setProcessResult(String newProcessResult) {
        this.processResult = newProcessResult;
    }

    /**
     * <p>[概 要] 監視設備テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備テーブルのＣＳＶファイルの名前
     */
    public String getKansiCSVFileName() {
        return kansiCSVFileName;
    }

    /**
     * <p>[概 要] データコネクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データコネクション
     */
    public DBConnection getDBConnection() {
        return conn;
    }

    /**
     * <p>[概 要] データコネクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDBConnection データコネクション
     */
    public void setDBConnection(DBConnection newDBConnection) {
        this.conn = newDBConnection;
    }

    /**
     * <p>[概 要] 監視設備テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiCSVFileName 監視設備テーブルのＣＳＶファイルの名前
     */
    public void setKansiCSVFileName(String newKansiCSVFileName) {
        this.kansiCSVFileName = newKansiCSVFileName;
    }

    /**
     * <p>[概 要] ＳＮＭＰ状態テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＳＮＭＰ状態テーブルのＣＳＶファイルの名前
     */
    public String getSnmpJotaiCSVFileName() {
        return snmpJotaiCSVFileName;
    }

    /**
     * <p>[概 要] ＳＮＭＰ状態テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnmpJotaiCSVFileName ＳＮＭＰ状態テーブルのＣＳＶファイルの名前
     */
    public void setSnmpJotaiCSVFileName(String newSnmpJotaiCSVFileName) {
        this.snmpJotaiCSVFileName = newSnmpJotaiCSVFileName;
    }

    /**
     * <p>[概 要] ＳＮＭＰ－ＭＩＢ管理テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＳＮＭＰ－ＭＩＢ管理テーブルのＣＳＶファイルの名前
     */
    public String getSnmpMngCSVFileName() {
        return snmpMngCSVFileName;
    }

    /**
     * <p>[概 要] ＳＮＭＰ－ＭＩＢ管理テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnmpMngCSVFileName ＳＮＭＰ－ＭＩＢ管理テーブルのＣＳＶファイルの名前
     */
    public void setSnmpMngCSVFileName(String newSnmpMngCSVFileName) {
        this.snmpMngCSVFileName = newSnmpMngCSVFileName;
    }

    /**
     * <p>[概 要] 地気テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気テーブルのＣＳＶファイルの名前
     */
    public String getTikiinfoCSVFileName() {
        return tikiinfoCSVFileName;
    }

    /**
     * <p>[概 要] 地気テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikiinfoCSVFileName 地気テーブルのＣＳＶファイルの名前
     */
    public void setTikiinfoCSVFileName(String newTikiinfoCSVFileName) {
        this.tikiinfoCSVFileName = newTikiinfoCSVFileName;
    }

    /**
     * <p>[概 要] 計測テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測テーブルのＣＳＶファイルの名前
     */
    public String getKeisokuinfoCSVFileName() {
        return keisokuinfoCSVFileName;
    }

    /**
     * <p>[概 要] 計測テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuinfoCSVFileName 計測テーブルのＣＳＶファイルの名前
     */
    public void setKeisokuinfoCSVFileName(String newKeisokuinfoCSVFileName) {
        this.keisokuinfoCSVFileName = newKeisokuinfoCSVFileName;
    }

    /**
     * <p>[概 要] マクロ警報テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロ警報テーブルのＣＳＶファイルの名前
     */
    public String getMacroCSVFileName() {
        return macroCSVFileName;
    }

    /**
     * <p>[概 要] マクロ警報テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacroCSVFileName マクロ警報テーブルのＣＳＶファイルの名前
     */
    public void setMacroCSVFileName(String newMacroCSVFileName) {
        this.macroCSVFileName = newMacroCSVFileName;
    }

    /**
     * <p>[概 要] マクロ警報条件テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロ警報条件テーブルのＣＳＶファイルの名前
     */
    public String getMacrojyokenCSVFileName() {
        return macrojyokenCSVFileName;
    }

    /**
     * <p>[概 要] マクロ警報条件テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacrojyokenCSVFileName マクロ警報条件テーブルのＣＳＶファイルの名前
     */
    public void setMacrojyokenCSVFileName(String newMacrojyokenCSVFileName) {
        this.macrojyokenCSVFileName = newMacrojyokenCSVFileName;
    }

    /**
     * <p>[概 要] ビル・フロア対応テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル・フロア対応テーブルのＣＳＶファイルの名前
     */
    public String getKbfloorCSVFileName() {
        return kbfloorCSVFileName;
    }

    /**
     * <p>[概 要] ビル・フロア対応テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKbfloorCSVFileName ビル・フロア対応テーブルのＣＳＶファイルの名前
     */
    public void setKbfloorCSVFileName(String newKbfloorCSVFileName) {
        this.kbfloorCSVFileName = newKbfloorCSVFileName;
    }

    /**
     * <p>[概 要] 蓄電池情報テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池情報テーブルのＣＳＶファイルの名前
     */
    public String getBattInfoCSVFileName() {
        return battInfoCSVFileName;
    }

    /**
     * <p>[概 要] 蓄電池情報テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBattInfoCSVFileName 蓄電池情報テーブルのＣＳＶファイルの名前
     */
    public void setBattInfoCSVFileName(String newBattInfoCSVFileName) {
        this.battInfoCSVFileName = newBattInfoCSVFileName;
    }

    /**
     * <p>[概 要] 装置情報テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置情報テーブルのＣＳＶファイルの名前
     */
    public String getSotiHCSVFileName() {
        return sotiHCSVFileName;
    }

    /**
     * <p>[概 要] 装置情報テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiHCSVFileName 装置情報テーブルのＣＳＶファイルの名前
     */
    public void setSotiHCSVFileName(String newSotiHCSVFileName) {
        this.sotiHCSVFileName = newSotiHCSVFileName;
    }

    /**
     * <p>[概 要] 装置・エンジン情報テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置・エンジン情報のＣＳＶファイルの名前
     */
    public String getSotiEngineCSVFileName() {
        return sotiEngineCSVFileName;
    }

    /**
     * <p>[概 要] 装置・エンジン情報テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiEngineCSVFileName 装置・エンジン情報のＣＳＶファイルの名前
     */
    public void setSotiEngineCSVFileName(String newSotiEngineCSVFileName) {
        this.sotiEngineCSVFileName = newSotiEngineCSVFileName;
    }

    /**
     * <p>[概 要] 耐用保持時間管理テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 耐用保持時間管理テーブルのＣＳＶファイルの名前
     */
    public String getHojiKanriCSVFileName() {
        return hojiKanriCSVFileName;
    }

    /**
     * <p>[概 要] 耐用保持時間管理テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHojiKanriCSVFileName 耐用保持時間管理テーブルのＣＳＶファイルの名前
     */
    public void setHojiKanriCSVFileName(String newHojiKanriCSVFileName) {
        this.hojiKanriCSVFileName = newHojiKanriCSVFileName;
    }

    /**
     * <p>[概 要] 計測対象収容管理テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測対象収容管理テーブルのＣＳＶファイルの名前
     */
    public String getKskSetteiCSVFileName() {
        return kskSetteiCSVFileName;
    }

    /**
     * <p>[概 要] 計測対象収容管理テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKskSetteiCSVFileName 計測対象収容管理テーブルのＣＳＶファイルの名前
     */
    public void setKskSetteiCSVFileName(String newKskSetteiCSVFileName) {
        this.kskSetteiCSVFileName = newKskSetteiCSVFileName;
    }

    /**
     * <p>[概 要] 簡易RE収容情報テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易RE収容情報テーブルのＣＳＶファイルの名前
     */
    public String getKaniresyuyoCSVFileName() {
        return kaniresyuyoCSVFileName;
    }

    /**
     * <p>[概 要] 簡易RE収容情報テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKaniresyuyoCSVFileName 簡易RE収容情報テーブルのＣＳＶファイルの名前
     */
    public void setKaniresyuyoCSVFileName(String newKaniresyuyoCSVFileName) {
        this.kaniresyuyoCSVFileName = newKaniresyuyoCSVFileName;
    }

    /**
     * <p>[概 要] 監視設備構成情報テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備構成情報テーブルのＣＳＶファイルの名前
     */
    public String getKansikoseiCSVFileName() {
        return kansikoseiCSVFileName;
    }

    /**
     * <p>[概 要] 監視設備構成情報テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansikoseiCSVFileName 監視設備構成情報テーブルのＣＳＶファイルの名前
     */
    public void setKansikoseiCSVFileName(String newKansikoseiCSVFileName) {
        kansikoseiCSVFileName = newKansikoseiCSVFileName;
    }

    // CWK2-0063MA 追加開始
    /**
     * <p>[概 要] 共通データバージョン情報テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return comnVerCSVFileName 共通データバージョン情報テーブルのＣＳＶファイルの名前
     */
    public String getComnVerCSVFileName() {
        return comnVerCSVFileName;
    }

    /**
     * <p>[概 要] 共通データバージョン情報テループのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComnVerCSVFileName 共通データバージョン情報テーブルのＣＳＶファイルの名前
     */
    public void setComnVerCSVFileName(String newComnVerCSVFileName) {
        this.comnVerCSVFileName = newComnVerCSVFileName;
    }
    // CWK2-0063MA 追加終了

    /**
     * <p>[概 要] 通知情報格納クラスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知情報格納クラス
     */
    public DataCreateNoticeBO getNoticeBo() {
        return noticeBo;
    }

    /**
     * <p>[概 要] 通知情報格納クラスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeBo 通知情報格納クラス
     */
    public void setNoticeBo(DataCreateNoticeBO newNoticeBo) {
        this.noticeBo = newNoticeBo;
    }

    /**
     * <p>[概 要] 要求通知情報リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求通知情報リスト
     */
    public ArrayList getNoticeList() {
        return noticeList;
    }

    /**
     * <p>[概 要] 要求通知情報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeList 要求通知情報リスト
     */
    public void setNoticeList(ArrayList newNoticeList) {
        this.noticeList = newNoticeList;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", strSnmp = ").append(strSnmp);
        sb.append(", processResult = ").append(processResult);
        sb.append(", kansiCSVFileName = ").append(kansiCSVFileName);
        sb.append(", snmpJotaiCSVFileName = ").append(snmpJotaiCSVFileName);
        sb.append(", snmpMngCSVFileName = ").append(snmpMngCSVFileName);
        sb.append(", tikiinfoCSVFileName = ").append(tikiinfoCSVFileName);
        sb.append(", keisokuinfoCSVFileName = ").append(keisokuinfoCSVFileName);
        sb.append(", macroCSVFileName = ").append(macroCSVFileName);
        sb.append(", macrojyokenCSVFileName = ").append(macrojyokenCSVFileName);
        sb.append(", kbfloorCSVFileName = ").append(kbfloorCSVFileName);
        sb.append(", battInfoCSVFileName = ").append(battInfoCSVFileName);
        sb.append(", sotiHCSVFileName = ").append(sotiHCSVFileName);
        sb.append(", sotiEngineCSVFileName = ").append(sotiEngineCSVFileName);
        sb.append(", hojiKanriCSVFileName = ").append(hojiKanriCSVFileName);
        sb.append(", kskSetteiCSVFileName = ").append(kskSetteiCSVFileName);
        sb.append(", kaniresyuyoCSVFileName = ").append(kaniresyuyoCSVFileName);
        sb.append(", kansikoseiCSVFileName = ").append(kansikoseiCSVFileName);
        // CWK2-0063MA 追加開始
        sb.append(", comnVerCSVFileName = ").append(comnVerCSVFileName);
        // CWK2-0063MA 追加終了

        return sb.toString();
    }
}

/*
 * $Log: MonitorDataCreateSnmpMdbMessageBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
