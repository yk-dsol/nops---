package jp.co.ntt_f.ops.common.bizcomponent.data;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;

/**
 * <p>[概 要] ビルのMDBメッセージ電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/10/06 CWK2-0063MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/10/06 広瀬 直之 CWK2-0063MA
 */
public final class MonitorDataCreateBilMdbMessageBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataCreateBilMdbMessageBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * JMS QUEUE の JNDI名です。
     */
    public static final String BIL_QUEUE = "jms/BilQueue";

    /**
     * ビルのデータです。
     */
    private ArrayList listBil;

    /**
     * データ作成要求管理テーブル格納クラスです。
     */
    private DataSakuseiBO dbo;

    /**
     * データコネクションです。
     */
    private DBConnection conn;

    /**
     * 機器設置ビル管理テーブルのＣＳＶファイルの名前です。
     */
    private String kikiCSVFileName;

    /**
     * 簡易ＲＥテーブルのＣＳＶファイルの名前です。
     */
    private String kanCSVFileName;

    /**
     * 簡易ＲＥ収容情報テーブルのＣＳＶファイルの名前です。
     */
    private String kaniresCSVFileName;

    /**
     * 停電／エンジン共有ビルテーブルのＣＳＶファイルの名前です。
     */
    private String shareCSVFileName;

    /**
     * ビル・フロア対応テーブルのＣＳＶファイルの名前です。
     */
    private String kbfloorCSVFileName;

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

    // CWK2-0063MA 追加開始
    /**
     * 共通データバージョン情報テーブルのＣＳＶファイルの名前です。
     */
    private String comnVerCSVFileName = null;
    // CWK2-0063MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public MonitorDataCreateBilMdbMessageBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitorDataCreateBilMdbMessageBO() {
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
     * <p>[概 要] 機器設置ビル管理テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器設置ビル管理テーブルのＣＳＶファイルの名前
     */
    public String getKikiCSVFileName() {
        return kikiCSVFileName;
    }

    /**
     * <p>[概 要] 機器設置ビル管理テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCSVFileName 機器設置ビル管理テーブルのＣＳＶファイルの名前
     */
    public void setKikiCSVFileName(String newKikiCSVFileName) {
        this.kikiCSVFileName = newKikiCSVFileName;
    }

    /**
     * <p>[概 要] 簡易ＲＥテーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易ＲＥテーブルのＣＳＶファイルの名前
     */
    public String getKanCSVFileName() {
        return kanCSVFileName;
    }

    /**
     * <p>[概 要] 簡易ＲＥテーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanCSVFileName 簡易ＲＥテーブルのＣＳＶファイルの名前
     */
    public void setKanCSVFileName(String newKanCSVFileName) {
        this.kanCSVFileName = newKanCSVFileName;
    }

    /**
     * <p>[概 要] 簡易ＲＥ収容情報テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易ＲＥ収容情報テーブルのＣＳＶファイルの名前
     */
    public String getKaniresCSVFileName() {
        return kaniresCSVFileName;
    }

    /**
     * <p>[概 要] 簡易ＲＥ収容情報テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKaniresCSVFileName 簡易ＲＥ収容情報テーブルのＣＳＶファイルの名前
     */
    public void setKaniresCSVFileName(String newKaniresCSVFileName) {
        this.kaniresCSVFileName = newKaniresCSVFileName;
    }

    /**
     * <p>[概 要] 停電／エンジン共有ビルテーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電／エンジン共有ビルテーブルのＣＳＶファイルの名前
     */
    public String getShareCSVFileName() {
        return shareCSVFileName;
    }

    /**
     * <p>[概 要] 停電／エンジン共有ビルテーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShareCSVFileName 停電／エンジン共有ビルテーブルのＣＳＶファイルの名前
     */
    public void setShareCSVFileName(String newShareCSVFileName) {
        this.shareCSVFileName = newShareCSVFileName;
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
     * @param newSotihCSVFileName 装置情報テーブルのＣＳＶファイルの名前
     */
    public void setSotihCSVFileName(String newSotihCSVFileName) {
        this.sotihCSVFileName = newSotihCSVFileName;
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
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", ArrayList = ").append(listBil.toString());
        sb.append(", kikiCSVFileName = ").append(kikiCSVFileName);
        sb.append(", kanCSVFileName = ").append(kanCSVFileName);
        sb.append(", kaniresCSVFileName = ").append(kaniresCSVFileName);
        sb.append(", shareCSVFileName = ").append(shareCSVFileName);
        sb.append(", kbfloorCSVFileName = ").append(kbfloorCSVFileName);
        sb.append(", sotihCSVFileName = ").append(sotihCSVFileName);
        sb.append(", sotiuCSVFileName = ").append(sotiuCSVFileName);
        sb.append(", sotikCSVFileName = ").append(sotikCSVFileName);
        // CWK2-0063MA 追加開始
        sb.append(", comnVerCSVFileName = ").append(comnVerCSVFileName);
        // CWK2-0063MA 追加終了
        return sb.toString();
    }
}

/*
 * $Log: MonitorDataCreateBilMdbMessageBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
