package jp.co.ntt_f.ops.common.bizcomponent.data;

import java.util.ArrayList;


import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;

/**
 * <p>[概 要] REのMDBメッセージ電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/10/06 CWK2-0063MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/10/06 広瀬 直之 CWK2-0063MA
 */
public final class MonitorDataCreateReMdbMessageBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataCreateReMdbMessageBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * JMS QUEUE の JNDI名です。
     */
    public static final String RE_QUEUE = "jms/ReQueue";

    /**
     * 繰り返し数です。
     */
    private String recycleField;

    /**
     * データ作成識別CDです。
     */
    private String makeDataCDField;

    /**
     * データ作成対象IDです。
     */
    private String makeDataIDField;

    /**
     * ＲＥのデータです。
     */
    private ArrayList listRe;

    /**
     * ビルのデータです。
     */
    private ArrayList listBil;

    /**
     * データ作成要求管理テーブル格納クラスです。
     */
    private DataSakuseiBO dbo;

    /**
     * ＲＥテーブルのＣＳＶファイルの名前です。
     */
    private String reCSVFileName;

    /**
     * ＲＥ構成テーブルのＣＳＶファイルの名前です。
     */
    private String rekouseiCSVFileName;

    /**
     * Ｉ／Ｆ変換ユニットテーブルのＣＳＶファイルの名前です。
     */
    private String ifuniCSVFileName;

    /**
     * 監視設備テーブルのＣＳＶファイルの名前です。
     */
    private String kansiCSVFileName;

    /**
     * 地気テーブルのＣＳＶファイルの名前です。
     */
    private String tikiinfoCSVFileName;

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
     * リレー制御テーブルのＣＳＶファイルの名前です。
     */
    private String relayCSVFileName;

    /**
     * シリアル制御テーブルのＣＳＶファイルの名前です。
     */
    private String serialCSVFileName;

    /**
     * 監視設備階層テーブルのＣＳＶファイルの名前です。
     */
    private String kansikaisoCSVFileName;

    /**
     * 簡易ＲＥ収容情報テーブルのＣＳＶファイルの名前です。
     */
    private String kaniresyuyoCSVFileName;

    /**
     * 装置情報テーブルのＣＳＶファイルの名前です。
     */
    private String sotihCSVFileName;

    /**
     * 内訳本体情報テーブルのＣＳＶファイルの名前です。
     */
    private String sotiuCSVFileName;

    /**
     * 構成品情報テーブルのＣＳＶファイルの名前です。
     */
    private String sotikCSVFileName;

    /**
     * 装置・エンジン情報テーブルのＣＳＶファイルの名前です。
     */
    private String sotiengineCSVFileName;

    /**
     * 耐用保持時間管理テーブルのＣＳＶファイルの名前です。
     */
    private String hojikanriCSVFileName;

    /**
     * 計測対象収容情報テーブルのＣＳＶファイルの名前です。
     */
    private String ksksetteiCSVFileName;

    /**
     * センサー情報テーブルのＣＳＶファイルの名前です。
     */
    private String sensorCSVFileName;

    /**
     * ビル・フロア対応テーブルのＣＳＶファイルの名前です。
     */
    private String kbfloorCSVFileName;

    /**
     * 蓄電池情報テーブルのＣＳＶファイルの名前です。
     */
    private String batinfoCSVFileName;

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
     * CSVテーブルです。
     */
    private String[] csvRowData;

    /**
     * 通知情報格納クラスです。
     */
    private DataCreateNoticeBO noticeBo;

    /**
     * データコネクションです。
     */
    private DBConnection conn;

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
    public MonitorDataCreateReMdbMessageBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitorDataCreateReMdbMessageBO() {
    }

    /**
     * <p>[概 要] 繰り返し数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し数
     */
    public String getRecycleField() {
        return recycleField;
    }

    /**
     * <p>[概 要] データ作成識別フィールドを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成識別
     */
    public String getMakeDataCDField() {
        return makeDataCDField;
    }

    /**
     * <p>[概 要] データ作成対象IDフィールドを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成対象ID
     */
    public String getMakeDataIDField() {
        return makeDataIDField;
    }

    /**
     * <p>[概 要] 繰り返し数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecycleField 繰り返し数
     */
    public void setRecycleField(String newRecycleField) {
        this.recycleField = newRecycleField;
    }

    /**
     * <p>[概 要] データ作成識別フィールドを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMakeDataCDField データ作成識別
     */
    public void setMakeDataCDField(String newMakeDataCDField) {
        this.makeDataCDField = newMakeDataCDField;
    }

    /**
     * <p>[概 要] データ作成対象IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMakeDataIDField データ作成対象ID
     */
    public void setMakeDataIDField(String newMakeDataIDField) {
        this.makeDataIDField = newMakeDataIDField;
    }

    /**
     * <p>[概 要] ＲＥのデータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥリスト
     */
    public ArrayList getListRe() {
        return listRe;
    }

    /**
     * <p>[概 要] ＲＥのデータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newListRe ＲＥリスト
     */
    public void setListRe(ArrayList newListRe) {
        this.listRe = newListRe;
    }

    /**
     * <p>[概 要] ビルのデータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルリスト
     */
    public ArrayList getListBil() {
        return listBil;
    }

    /**
     * <p>[概 要] ビルのデータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newListBil ビルリスト
     */
    public void setListBil(ArrayList newListBil) {
        this.listBil = newListBil;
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
     * <p>[概 要]ＲＥテーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥテーブルのＣＳＶファイルの名前
     */
    public String getReCSVFileName() {
        return reCSVFileName;
    }

    /**
     * <p>[概 要] ＲＥテーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newreCSVFileName ＲＥテーブルのＣＳＶファイルの名前
     */
    public void setReCSVFileName(String newreCSVFileName) {
        this.reCSVFileName = newreCSVFileName;
    }

    /**
     * <p>[概 要] ＲＥ構成テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ構成テーブルのＣＳＶファイルの名前
     */
    public String getRekouseiCSVFileName() {
        return rekouseiCSVFileName;
    }

    /**
     * <p>[概 要] ＲＥ構成テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newrekouseiCSVFileName ＲＥ構成テーブルのＣＳＶファイルの名前
     */
    public void setRekouseiCSVFileName(String newrekouseiCSVFileName) {
        this.rekouseiCSVFileName = newrekouseiCSVFileName;
    }
    /**
     * <p>[概 要] Ｉ／Ｆ変換ユニットテーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｉ／Ｆ変換ユニットテーブルのＣＳＶファイルの名前
     */
    public String getIfuniCSVFileName() {
        return ifuniCSVFileName;
    }

    /**
     * <p>[概 要] Ｉ／Ｆ変換ユニットテーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newifuniCSVFileName Ｉ／Ｆ変換ユニットテーブルのＣＳＶファイルの名前
     */
    public void setIfuniCSVFileName(String newifuniCSVFileName) {
        this.ifuniCSVFileName = newifuniCSVFileName;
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
     * <p>[概 要] 監視設備テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newkansiCSVFileName 監視設備テーブルのＣＳＶファイルの名前
     */
    public void setKansiCSVFileName(String newkansiCSVFileName) {
        this.kansiCSVFileName = newkansiCSVFileName;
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
     * @param newtikiinfoCSVFileName 地気テーブルのＣＳＶファイルの名前
     */
    public void setTikiinfoCSVFileName(String newtikiinfoCSVFileName) {
        this.tikiinfoCSVFileName = newtikiinfoCSVFileName;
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
     * @param newkeisokuinfoCSVFileName 計測テーブルのＣＳＶファイルの名前
     */
    public void setKeisokuinfoCSVFileName(String newkeisokuinfoCSVFileName) {
        this.keisokuinfoCSVFileName = newkeisokuinfoCSVFileName;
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
     * @param newmacroCSVFileName マクロ警報テーブルのＣＳＶファイルの名前
     */
    public void setMacroCSVFileName(String newmacroCSVFileName) {
        this.macroCSVFileName = newmacroCSVFileName;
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
     * @param newmacrojyokenCSVFileName マクロ警報条件テーブルのＣＳＶファイルの名前
     */
    public void setMacrojyokenCSVFileName(String newmacrojyokenCSVFileName) {
        this.macrojyokenCSVFileName = newmacrojyokenCSVFileName;
    }
    /**
     * <p>[概 要] リレー制御テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リレー制御テーブルのＣＳＶファイルの名前
     */
    public String getRelayCSVFileName() {
        return relayCSVFileName;
    }

    /**
     * <p>[概 要] リレー制御テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newrelayCSVFileName リレー制御テーブルのＣＳＶファイルの名前
     */
    public void setRelayCSVFileName(String newrelayCSVFileName) {
        this.relayCSVFileName = newrelayCSVFileName;
    }
    /**
     * <p>[概 要] シリアル制御テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return シリアル制御テーブルのＣＳＶファイルの名前
     */
    public String getSerialCSVFileName() {
        return serialCSVFileName;
    }

    /**
     * <p>[概 要] シリアル制御テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newserialCSVFileName シリアル制御テーブルのＣＳＶファイルの名前
     */
    public void setSerialCSVFileName(String newserialCSVFileName) {
        this.serialCSVFileName = newserialCSVFileName;
    }
    /**
     * <p>[概 要] 監視設備階層テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備階層テーブルのＣＳＶファイルの名前
     */
    public String getKansikaisoCSVFileName() {
        return kansikaisoCSVFileName;
    }

    /**
     * <p>[概 要] 監視設備階層テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newkansikaisoCSVFileName 監視設備階層テーブルのＣＳＶファイルの名前
     */
    public void setKansikaisoCSVFileName(String newkansikaisoCSVFileName) {
        this.kansikaisoCSVFileName = newkansikaisoCSVFileName;
    }

    /**
     * <p>[概 要] 簡易ＲＥ収容情報テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易ＲＥ収容情報テーブルのＣＳＶファイルの名前
     */
    public String getKaniresyuyoCSVFileName() {
        return kaniresyuyoCSVFileName;
    }

    /**
     * <p>[概 要] 簡易ＲＥ収容情報テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newkaniresyuyoCSVFileName 簡易ＲＥ収容情報テーブルのＣＳＶファイルの名前
     */
    public void setKaniresyuyoCSVFileName(String newkaniresyuyoCSVFileName) {
        this.kaniresyuyoCSVFileName = newkaniresyuyoCSVFileName;
    }
    /**
     * <p>[概 要] 装置情報テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置情報テーブルのＣＳＶファイルの名前
     */
    public String getSotihCSVFileName() {
        return sotihCSVFileName;
    }

    /**
     * <p>[概 要] 装置情報テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newsotihCSVFileName 装置情報テーブルのＣＳＶファイルの名前
     */
    public void setSotihCSVFileName(String newsotihCSVFileName) {
        this.sotihCSVFileName = newsotihCSVFileName;
    }
    /**
     * <p>[概 要] 装置・エンジン情報テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置・エンジン情報テーブルのＣＳＶファイルの名前
     */
    public String getSotiengineCSVFileName() {
        return sotiengineCSVFileName;
    }

    /**
     * <p>[概 要] 内訳本体情報テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 内訳本体情報テーブルのＣＳＶファイルの名前
     */
    public String getSotiuCSVFileName() {
        return sotiuCSVFileName;
    }

    /**
     * <p>[概 要] 内訳本体情報テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiuCSVFileName 内訳本体情報テーブルのＣＳＶファイルの名前
     */
    public void setSotiuCSVFileName(String newSotiuCSVFileName) {
        this.sotiuCSVFileName = newSotiuCSVFileName;
    }

    /**
     * <p>[概 要] 構成品情報テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 構成品情報テーブルのＣＳＶファイルの名前
     */
    public String getSotikCSVFileName() {
        return sotikCSVFileName;
    }

    /**
     * <p>[概 要] 構成品情報テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotikCSVFileName 構成品情報テーブルのＣＳＶファイルの名前
     */
    public void setSotikCSVFileName(String newSotikCSVFileName) {
        this.sotikCSVFileName = newSotikCSVFileName;
    }

    /**
     * <p>[概 要] 装置・エンジン情報テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newsotiengineCSVFileName 装置・エンジン情報テーブルのＣＳＶファイルの名前
     */
    public void setSotiengineCSVFileName(String newsotiengineCSVFileName) {
        this.sotiengineCSVFileName = newsotiengineCSVFileName;
    }
    /**
     * <p>[概 要] 耐用保持時間管理テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 耐用保持時間管理テーブルのＣＳＶファイルの名前
     */
    public String getHojikanriCSVFileName() {
        return hojikanriCSVFileName;
    }

    /**
     * <p>[概 要] 耐用保持時間管理テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newhojikanriCSVFileName 耐用保持時間管理テーブルのＣＳＶファイルの名前
     */
    public void setHojikanriCSVFileName(String newhojikanriCSVFileName) {
        this.hojikanriCSVFileName = newhojikanriCSVFileName;
    }
    /**
     * <p>[概 要] 計測対象収容情報テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測対象収容情報テーブルのＣＳＶファイルの名前
     */
    public String getKsksetteiCSVFileName() {
        return ksksetteiCSVFileName;
    }

    /**
     * <p>[概 要] 計測対象収容情報テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newksksetteiCSVFileName 計測対象収容情報テーブルのＣＳＶファイルの名前
     */
    public void setKsksetteiCSVFileName(String newksksetteiCSVFileName) {
        this.ksksetteiCSVFileName = newksksetteiCSVFileName;
    }
    /**
     * <p>[概 要] 計測対象収容情報テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測対象収容情報テーブルのＣＳＶファイルの名前
     */
    public String getSensorCSVFileName() {
        return sensorCSVFileName;
    }

    /**
     * <p>[概 要] 計測対象収容情報テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newsensorCSVFileName 計測対象収容情報テーブルのＣＳＶファイルの名前
     */
    public void setSensorCSVFileName(String newsensorCSVFileName) {
        this.sensorCSVFileName = newsensorCSVFileName;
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
     * @param newkbfloorCSVFileName ビル・フロア対応テーブルのＣＳＶファイルの名前
     */
    public void setKbfloorCSVFileName(String newkbfloorCSVFileName) {
        this.kbfloorCSVFileName = newkbfloorCSVFileName;
    }
    /**
     * <p>[概 要] 蓄電池情報テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池情報テーブルのＣＳＶファイルの名前
     */
    public String getBatinfoCSVFileName() {
        return batinfoCSVFileName;
    }

    /**
     * <p>[概 要] 蓄電池情報テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newbatinfoCSVFileName 蓄電池情報テーブルのＣＳＶファイルの名前
     */
    public void setBatinfoCSVFileName(String newbatinfoCSVFileName) {
        this.batinfoCSVFileName = newbatinfoCSVFileName;
    }

    /**
     * <p>[概 要] 蓄電池情報テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池情報テーブルのＣＳＶファイルの名前
     */
    public String getKansikoseiCSVFileName() {
        return kansikoseiCSVFileName;
    }

    /**
     * <p>[概 要] 蓄電池情報テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansikoseiCSVFileName 蓄電池情報テーブルのＣＳＶファイルの名前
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
     * <p>[概 要] CSVテーブルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newcsvRowData データ配列
     */
    public void setCsvRowData(String[] newcsvRowData) {
        this.csvRowData = newcsvRowData;
    }

    /**
     * <p>[概 要] CSVテーブルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSVテーブル
     */
    public String[] getCsvRowData() {
        return csvRowData;
    }

    /**
     * <p>[概 要] 監視依頼要求通知情報格納クラスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視依頼要求通知情報格納クラス
     */
    public DataCreateNoticeBO getNoticeBo() {
        return noticeBo;
    }

    /**
     * <p>[概 要] 監視依頼要求通知情報格納クラスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeBo 監視依頼要求通知情報格納クラス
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
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", recycleField = ").append(recycleField);
        sb.append(", makeDataCDField = ").append(makeDataCDField);
        sb.append(", makeDataIDField = ").append(makeDataIDField);
        sb.append(", reCSVFileName = ").append(reCSVFileName);
        sb.append(", rekouseiCSVFileName = ").append(rekouseiCSVFileName);
        sb.append(", ifuniCSVFileName = ").append(ifuniCSVFileName);
        sb.append(", kansiCSVFileName = ").append(kansiCSVFileName);
        sb.append(", tikiinfoCSVFileName = ").append(tikiinfoCSVFileName);
        sb.append(", keisokuinfoCSVFileName = ").append(keisokuinfoCSVFileName);
        sb.append(", macroCSVFileName = ").append(macroCSVFileName);
        sb.append(", macrojyokenCSVFileName = ").append(macrojyokenCSVFileName);
        sb.append(", relayCSVFileName = ").append(relayCSVFileName);
        sb.append(", serialCSVFileName = ").append(serialCSVFileName);
        sb.append(", kansikaisoCSVFileName = ").append(kansikaisoCSVFileName);
        sb.append(", sensorCSVFileName = ").append(sensorCSVFileName);
        sb.append(", kaniresyuyoCSVFileName = ").append(kaniresyuyoCSVFileName);
        sb.append(", kbfloorCSVFileName = ").append(kbfloorCSVFileName);
        sb.append(", sotihCSVFileName = ").append(sotihCSVFileName);
        sb.append(", sotiuCSVFileName = ").append(sotiuCSVFileName);
        sb.append(", sotikCSVFileName = ").append(sotikCSVFileName);
        sb.append(", sotiengineCSVFileName = ").append(sotiengineCSVFileName);
        sb.append(", hojikanriCSVFileName = ").append(hojikanriCSVFileName);
        sb.append(", ksksetteiCSVFileName = ").append(ksksetteiCSVFileName);
        sb.append(", batinfoCSVFileName = ").append(batinfoCSVFileName);
        sb.append(", kansikoseiCSVFileName = ").append(kansikoseiCSVFileName);
        // CWK2-0063MA 追加開始
        sb.append(", comnVerCSVFileName = ").append(comnVerCSVFileName);
        // CWK2-0063MA 追加終了

        return sb.toString();
    }
}

/*
 * $Log: MonitorDataCreateReMdbMessageBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
