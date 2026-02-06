package jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;

/**
 * <p>[概 要] 非同期処理の全国共通データ変更要求メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松田 哲郎
 */
public final class ComDataCreateMdbMessageBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComDataCreateMdbMessageBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * ComDataCreateMdbMessageBOのJMS QUEUE の JNDI名。
     */
    public static final String COM_QUEUE = "jms/ComReqQueue";

    /**
     * 繰り返し数です。
     */
    private String recycleField;

    /**
     * 共通データバージョン情報テーブルのＣＳＶファイルの名前です。
     */
    private String comnVerCSVFileName;

    /**
     * ブロック支店履歴テーブルのＣＳＶファイルの名前です。
     */
    private String sitenhisCSVFileName;

    /**
     * 県域支店履歴 テーブルのＣＳＶファイルの名前です。
     */
    private String eigyohisCSVFileName;

    /**
     * サービスセンタ履歴テーブルのＣＳＶファイルの名前です。
     */
    private String schisCSVFileName;

    /**
     * 資産管理会社履歴テーブルのＣＳＶファイルの名前です。
     */
    private String sisnkaiCSVFileName;

    /**
     * 資産管理事業本部履歴テーブルのＣＳＶファイルの名前です。
     */
    private String sisnjghbhisCSVFileName;

    /**
     * 資産管理事業部履歴テーブルのＣＳＶファイルの名前です。
     */
    private String sisnjgbuhisCSVFileName;

    /**
     * 資産管理事業所履歴テーブルのＣＳＶファイルの名前です。
     */
    private String sisnjgshhisCSVFileName;

    /**
     * 制御設備グループテーブルのＣＳＶファイルの名前です。
     */
    private String seigyogrpCSVFileName;

    /**
     * 制御項目テーブルのＣＳＶファイルの名前です。
     */
    private String seigyokomokuCSVFileName;

    /**
     * 試験設備グループテーブルのＣＳＶファイルの名前です。
     */
    private String sikengrpCSVFileName;

    /**
     * 試験項目テーブルのＣＳＶファイルの名前です。
     */
    private String sikenkomokuCSVFileName;

    /**
     * 診断設備グループテーブルのＣＳＶファイルの名前です。
     */
    private String sindangrpCSVFileName;

    /**
     * 診断計測テーブルのＣＳＶファイルの名前です。
     */
    private String sindankeisokuCSVFileName;

    /**
     * 診断内容テーブルのＣＳＶファイルの名前です。
     */
    private String sindannaiyoCSVFileName;

    /**
     * 供給先テーブルのＣＳＶファイルの名前です。
     */
    private String kyokyuCSVFileName;

    /**
     * 計測単位テーブルのＣＳＶファイルの名前です。
     */
    private String keisokutaniCSVFileName;

    /**
     * 計測内容テーブルのＣＳＶファイルの名前です。
     */
    private String keisokunaiyoCSVFileName;

    /**
     * 警報種別テーブルのＣＳＶファイルの名前です。
     */
    private String keihosbtCSVFileName;

    /**
     * 警報内容テーブルのＣＳＶファイルの名前です。
     */
    private String keihonaiyoCSVFileName;

    /**
     * フロア名テーブルのＣＳＶファイルの名前です。
     */
    private String floorCSVFileName;

    /**
     * 装置区分テーブルのＣＳＶファイルの名前です。
     */
    private String sotikbnCSVFileName;

    /**
     * 装置群名テーブルのＣＳＶファイルの名前です。
     */
    private String sotignCSVFileName;

    /**
     * 装置種別群名 テーブルのＣＳＶファイルの名前です。
     */
    private String sotisbtCSVFileName;

    /**
     * 装置分類 テーブルのＣＳＶファイルの名前です。
     */
    private String sotibunruiCSVFileName;

    /**
     * 対応分類テーブルのＣＳＶファイルの名前です。
     */
    private String taiobunruiCSVFileName;

    /**
     * 地気端子種別テーブルのＣＳＶファイルの名前です。
     */
    private String tikitansisbtCSVFileName;

    /**
     * バージョン管理のデータです。
     */
    private ArrayList listBil;

    /**
     * 終了通知内容のデータです。
     */
    private ArrayList listReturn;

    /**
     * CSVテーブルです。
     */
    private String[] csvRowData;

    /**
     * 設備監視テーブルです。
     */
    private String[] eRowData;

    /**
     * データコネクションです。
     */
    private DBConnection conn;

    /**
     * <p>[概 要] コピーコンストラクタです。全国共通データ変更要求のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public ComDataCreateMdbMessageBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。全国共通データ変更要求のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ComDataCreateMdbMessageBO() {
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
     * <p>[概 要] 繰り返し数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecycleField 繰り返し数
     */
    public void setRecycleField(String newRecycleField) {
        this.recycleField = newRecycleField;
    }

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
     * <p>[概 要] 共通データバージョン情報テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComnVerCSVFileName 共通データバージョン情報テーブルのＣＳＶファイルの名前
     */
    public void setComnVerCSVFileName(String newComnVerCSVFileName) {
        this.comnVerCSVFileName = newComnVerCSVFileName;
    }

    /**
     * <p>[概 要] ブロック支店履歴テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sitenhisCSVFileName テーブルのＣＳＶファイルの名前
     */
    public String getSitenhisCSVFileName() {
        return sitenhisCSVFileName;
    }

    /**
     * <p>[概 要] ブロック支店履歴テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenhisCSVFileName テーブルのＣＳＶファイルの名前
     */
    public void setSitenhisCSVFileName(String newSitenhisCSVFileName) {
        this.sitenhisCSVFileName = newSitenhisCSVFileName;
    }

    /**
     * <p>[概 要] 県域支店履歴 テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sitenhisCSVFileName テーブルのＣＳＶファイルの名前
     */
    public String getEigyohisCSVFileName() {
        return eigyohisCSVFileName;
    }

    /**
     * <p>[概 要] 県域支店履歴テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyohisCSVFileName テーブルのＣＳＶファイルの名前
     */
    public void setEigyohisCSVFileName(String newEigyohisCSVFileName) {
        this.eigyohisCSVFileName = newEigyohisCSVFileName;
    }

    /**
     * <p>[概 要] サービスセンタ履歴 テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sitenhisCSVFileName テーブルのＣＳＶファイルの名前
     */
    public String getSchisCSVFileName() {
        return schisCSVFileName;
    }

    /**
     * <p>[概 要] サービスセンタ履歴テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSchisCSVFileName テーブルのＣＳＶファイルの名前
     */
    public void setSchisCSVFileName(String newSchisCSVFileName) {
        this.schisCSVFileName = newSchisCSVFileName;
    }

    /**
     * <p>[概 要] 資産管理会社履歴  テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sisnkaiCSVFileName テーブルのＣＳＶファイルの名前
     */
    public String getSisnkaiCSVFileName() {
        return sisnkaiCSVFileName;
    }

    /**
     * <p>[概 要] 資産管理会社履歴 テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCSVFileName テーブルのＣＳＶファイルの名前
     */
    public void setSisnkaiCSVFileName(String newSisnkaiCSVFileName) {
        this.sisnkaiCSVFileName = newSisnkaiCSVFileName;
    }

    /**
     * <p>[概 要] 資産管理事業本部履歴  テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sisnjghbhisCSVFileName 資産管理事業本部履歴テーブルのＣＳＶファイルの名前
     */
    public String getSisnjghbhisCSVFileName() {
        return sisnjghbhisCSVFileName;
    }

    /**
     * <p>[概 要] 資産管理事業本部履歴 テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjghbhisCSVFileName 資産管理事業本部履歴テーブルのＣＳＶファイルの名前
     */
    public void setSisnjghbhisCSVFileName(String newSisnjghbhisCSVFileName) {
        this.sisnjghbhisCSVFileName = newSisnjghbhisCSVFileName;
    }

    /**
     * <p>[概 要] 資産管理事業部履歴  テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sisnjgbuhisCSVFileName 資産管理事業部履歴テーブルのＣＳＶファイルの名前
     */
    public String getSisnjgbuhisCSVFileName() {
        return sisnjgbuhisCSVFileName;
    }

    /**
     * <p>[概 要] 資産管理事業部履歴 テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgbuhisCSVFileName 資産管理事業部履歴テーブルのＣＳＶファイルの名前
     */
    public void setSisnjgbuhisCSVFileName(String newSisnjgbuhisCSVFileName) {
        this.sisnjgbuhisCSVFileName = newSisnjgbuhisCSVFileName;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴  テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sisnjgshhisCSVFileName 資産管理事業所履歴テーブルのＣＳＶファイルの名前
     */
    public String getSisnjgshhisCSVFileName() {
        return sisnjgshhisCSVFileName;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴 テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshhisCSVFileName 資産管理事業所履歴テーブルのＣＳＶファイルの名前
     */
    public void setSisnjgshhisCSVFileName(String newSisnjgshhisCSVFileName) {
        this.sisnjgshhisCSVFileName = newSisnjgshhisCSVFileName;
    }

    /**
     * <p>[概 要] 制御設備グループテーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return seigyogrpCSVFileName 制御設備グループテーブルのＣＳＶファイルの名前
     */
    public String getSeigyogrpCSVFileName() {
        return seigyogrpCSVFileName;
    }

    /**
     * <p>[概 要] 制御設備グループテーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyogrpCSVFileName 制御設備グループテーブルのＣＳＶファイルの名前
     */
    public void setSeigyogrpCSVFileName(String newSeigyogrpCSVFileName) {
        this.seigyogrpCSVFileName = newSeigyogrpCSVFileName;
    }

    /**
     * <p>[概 要] 制御項目テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return seigyokomokuCSVFileName 制御項目テーブルのＣＳＶファイルの名前
     */
    public String getSeigyokomokuCSVFileName() {
        return seigyokomokuCSVFileName;
    }

    /**
     * <p>[概 要] 制御項目テーブルのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyokomokuCSVFileName 制御項目テーブルのＣＳＶファイルの名前
     */
    public void setSeigyokomokuCSVFileName(String newSeigyokomokuCSVFileName) {
        this.seigyokomokuCSVFileName = newSeigyokomokuCSVFileName;
    }

        /**
     * <p>[概 要] 試験設備グループテーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sikengrpCSVFileName 試験設備グループテーブルのＣＳＶファイルの名前
     */
    public String getSikengrpCSVFileName() {
        return sikengrpCSVFileName;
    }

    /**
     * <p>[概 要] 試験設備グループのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikengrpCSVFileName 試験設備グループテーブルのＣＳＶファイルの名前
     */
    public void setSikengrpCSVFileName(String newSikengrpCSVFileName) {
        this.sikengrpCSVFileName = newSikengrpCSVFileName;
    }

    /**
     * <p>[概 要] 試験項目テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sikenkomokuCSVFileName 試験項目テーブルのＣＳＶファイルの名前
     */
    public String getSikenkomokuCSVFileName() {
        return sikenkomokuCSVFileName;
    }

    /**
     * <p>[概 要] 試験項目ループのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenkomokuCSVFileName 試験項目テーブルのＣＳＶファイルの名前
     */
    public void setSikenkomokuCSVFileName(String newSikenkomokuCSVFileName) {
        this.sikenkomokuCSVFileName = newSikenkomokuCSVFileName;
    }

    /**
     * <p>[概 要] 診断設備グループテーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sindangrpCSVFileName 診断設備グループテーブルのＣＳＶファイルの名前
     */
    public String getSindangrpCSVFileName() {
        return sindangrpCSVFileName;
    }

    /**
     * <p>[概 要] 診断設備グループテループのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindangrpCSVFileName 診断設備グループテーブルのＣＳＶファイルの名前
     */
    public void setSindangrpCSVFileName(String newSindangrpCSVFileName) {
        this.sindangrpCSVFileName = newSindangrpCSVFileName;
    }

    /**
     * <p>[概 要] 診断計測テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sindankeisokuCSVFileName 診断計測テーブルのＣＳＶファイルの名前
     */
    public String getSindankeisokuCSVFileName() {
        return sindankeisokuCSVFileName;
    }

    /**
     * <p>[概 要] 診断計測テループのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindankeisokuCSVFileName 診断計測テーブルのＣＳＶファイルの名前
     */
    public void setSindankeisokuCSVFileName(String newSindankeisokuCSVFileName) {
        this.sindankeisokuCSVFileName = newSindankeisokuCSVFileName;
    }

    /**
     * <p>[概 要] 診断内容テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sindannaiyoCSVFileName 診断内容テーブルのＣＳＶファイルの名前
     */
    public String getSindannaiyoCSVFileName() {
        return sindannaiyoCSVFileName;
    }

    /**
     * <p>[概 要] 診断内容テループのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindannaiyoCSVFileName 診断内容テーブルのＣＳＶファイルの名前
     */
    public void setSindannaiyoCSVFileName(String newSindannaiyoCSVFileName) {
        this.sindannaiyoCSVFileName = newSindannaiyoCSVFileName;
    }

    /**
     * <p>[概 要] 供給先テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return kyokyuCSVFileName 供給先テーブルのＣＳＶファイルの名前
     */
    public String getKyokyuCSVFileName() {
        return kyokyuCSVFileName;
    }

    /**
     * <p>[概 要] 供給先テループのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyokyuCSVFileName 供給先テーブルのＣＳＶファイルの名前
     */
    public void setKyokyuCSVFileName(String newKyokyuCSVFileName) {
        this.kyokyuCSVFileName = newKyokyuCSVFileName;
    }

    /**
     * <p>[概 要] 計測単位テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keisokutaniCSVFileName 計測単位テーブルのＣＳＶファイルの名前
     */
    public String getKeisokutaniCSVFileName() {
        return keisokutaniCSVFileName;
    }

    /**
     * <p>[概 要] 計測単位テループのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniCSVFileName 計測単位テーブルのＣＳＶファイルの名前
     */
    public void setKeisokutaniCSVFileName(String newKeisokutaniCSVFileName) {
        this.keisokutaniCSVFileName = newKeisokutaniCSVFileName;
    }

    /**
     * <p>[概 要] 計測内容テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keisokunaiyoCSVFileName 計測内容テーブルのＣＳＶファイルの名前
     */
    public String getKeisokunaiyoCSVFileName() {
        return keisokunaiyoCSVFileName;
    }

    /**
     * <p>[概 要] 計測内容テループのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokunaiyoCSVFileName 計測内容テーブルのＣＳＶファイルの名前
     */
    public void setKeisokunaiyoCSVFileName(String newKeisokunaiyoCSVFileName) {
        this.keisokunaiyoCSVFileName = newKeisokunaiyoCSVFileName;
    }

    /**
     * <p>[概 要] 警報種別テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihosbtCSVFileName 警報種別テーブルのＣＳＶファイルの名前
     */
    public String getKeihosbtCSVFileName() {
        return keihosbtCSVFileName;
    }

    /**
     * <p>[概 要] 警報種別テループのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihosbtCSVFileName 警報種別テーブルのＣＳＶファイルの名前
     */
    public void setKeihosbtCSVFileName(String newKeihosbtCSVFileName) {
        this.keihosbtCSVFileName = newKeihosbtCSVFileName;
    }

    /**
     * <p>[概 要] 警報内容テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihonaiyoCSVFileName 警報内容テーブルのＣＳＶファイルの名前
     */
    public String getKeihonaiyoCSVFileName() {
        return keihonaiyoCSVFileName;
    }

    /**
     * <p>[概 要] 警報内容テループのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihonaiyoCSVFileName 警報内容テーブルのＣＳＶファイルの名前
     */
    public void setKeihonaiyoCSVFileName(String newKeihonaiyoCSVFileName) {
        this.keihonaiyoCSVFileName = newKeihonaiyoCSVFileName;
    }

    /**
     * <p>[概 要] フロア名テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return floorCSVFileName フロア名テーブルのＣＳＶファイルの名前
     */
    public String getFloorCSVFileName() {
        return floorCSVFileName;
    }

    /**
     * <p>[概 要] フロア名テループのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCSVFileName フロア名テーブルのＣＳＶファイルの名前
     */
    public void setFloorCSVFileName(String newFloorCSVFileName) {
        this.floorCSVFileName = newFloorCSVFileName;
    }

    /**
     * <p>[概 要] 装置区分テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sotikbnCSVFileName 装置区分テーブルのＣＳＶファイルの名前
     */
    public String getSotikbnCSVFileName() {
        return sotikbnCSVFileName;
    }

    /**
     * <p>[概 要] 装置区分テループのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotikbnCSVFileName 装置区分テーブルのＣＳＶファイルの名前
     */
    public void setSotikbnCSVFileName(String newSotikbnCSVFileName) {
        this.sotikbnCSVFileName = newSotikbnCSVFileName;
    }

    /**
     * <p>[概 要] 装置群名テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sotignCSVFileName 装置群名テーブルのＣＳＶファイルの名前
     */
    public String getSotignCSVFileName() {
        return sotignCSVFileName;
    }

    /**
     * <p>[概 要] 装置群名テループのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignCSVFileName 装置群名テーブルのＣＳＶファイルの名前
     */
    public void setSotignCSVFileName(String newSotignCSVFileName) {
        this.sotignCSVFileName = newSotignCSVFileName;
    }

    /**
     * <p>[概 要] 装置種別群名 テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sotisbtCSVFileName 装置種別群名 テーブルのＣＳＶファイルの名前
     */
    public String getSotisbtCSVFileName() {
        return sotisbtCSVFileName;
    }

    /**
     * <p>[概 要] 装置種別群名 テループのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisbtCSVFileName 装置種別群名 テーブルのＣＳＶファイルの名前
     */
    public void setSotisbtCSVFileName(String newSotisbtCSVFileName) {
        this.sotisbtCSVFileName = newSotisbtCSVFileName;
    }

    /**
     * <p>[概 要] 装置分類 テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sotibunruiCSVFileName 装置分類 テーブルのＣＳＶファイルの名前
     */
    public String getSotibunruiCSVFileName() {
        return sotibunruiCSVFileName;
    }

    /**
     * <p>[概 要] 装置分類 テループのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotibunruiCSVFileName 装置分類 テーブルのＣＳＶファイルの名前
     */
    public void setSotibunruiCSVFileName(String newSotibunruiCSVFileName) {
        this.sotibunruiCSVFileName = newSotibunruiCSVFileName;
    }

    /**
     * <p>[概 要] 対応分類テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return taiobunruiCSVFileName 対応分類テーブルのＣＳＶファイルの名前
     */
    public String getTaiobunruiCSVFileName() {
        return taiobunruiCSVFileName;
    }

    /**
     * <p>[概 要] 対応分類テループのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiobunruiCSVFileName 対応分類テーブルのＣＳＶファイルの名前
     */
    public void setTaiobunruiCSVFileName(String newTaiobunruiCSVFileName) {
        this.taiobunruiCSVFileName = newTaiobunruiCSVFileName;
    }

    /**
     * <p>[概 要] 地気端子種別テーブルのＣＳＶファイルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return tikitansisbtCSVFileName 地気端子種別テーブルのＣＳＶファイルの名前
     */
    public String getTikitansisbtCSVFileName() {
        return tikitansisbtCSVFileName;
    }

    /**
     * <p>[概 要] 地気端子種別テループのＣＳＶファイルの名前を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikitansisbtCSVFileName 地気端子種別テーブルのＣＳＶファイルの名前
     */
    public void setTikitansisbtCSVFileName(String newTikitansisbtCSVFileName) {
        this.tikitansisbtCSVFileName = newTikitansisbtCSVFileName;
    }

     /**
      * <p>[概 要] 終了通知内容のデータを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return listBil
      */
     public ArrayList getListBil() {
         return listBil;
     }

     /**
      * <p>[概 要] 終了通知内容管理のデータを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newListBil ビルリスト
      */
      public void setListBil(ArrayList newListBil) {
         this.listBil = newListBil;
     }

      /**
       * <p>[概 要] バージョン管理のデータを取得します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @return listReturn
       */
      public ArrayList getListReturn() {
          return listReturn;
      }

      /**
       * <p>[概 要] バージョン管理のデータを設定します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @param newListReturn リスト
       */
       public void setListReturn(ArrayList newListReturn) {
          this.listReturn = newListReturn;
      }

     /**
      * <p>[概 要] CSVDataを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newcsvRowData データ配列
      */
     public void setCsvRowData(String[] newcsvRowData) {
         this.csvRowData = newcsvRowData;
     }

     /**
      * <p>[概 要] CSVDataを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return csvRowData
      */
     public String[] getCsvRowData() {
         return csvRowData;
     }

     /**
      * <p>[概 要] ERowDataを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newERowData データ配列
      */
     public void setERowData(String[] newERowData) {
         this.eRowData = newERowData;
     }

     /**
      * <p>[概 要] EDataを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return eRowData
      */
     public String[] getERowData() {
         return eRowData;
     }

     /**
      * <p>[概 要] データコネクションを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return dbo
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
        sb.append(", comnVerCSVFileName = ").append(comnVerCSVFileName);
        sb.append(", sitenhisCSVFileName = ").append(sitenhisCSVFileName);
        sb.append(", eigyohisCSVFileName = ").append(eigyohisCSVFileName);
        sb.append(", schisCSVFileName = ").append(schisCSVFileName);
        sb.append(", sisnkaiCSVFileName = ").append(sisnkaiCSVFileName);
        sb.append(", sisnjghbhisCSVFileName = ").append(sisnjghbhisCSVFileName);
        sb.append(", sisnjgbuhisCSVFileName = ").append(sisnjgbuhisCSVFileName);
        sb.append(", sisnjgshhisCSVFileName = ").append(sisnjgshhisCSVFileName);
        sb.append(", seigyogrpCSVFileName = ").append(seigyogrpCSVFileName);
        sb.append(", seigyokomokuCSVFileName = ").append(seigyokomokuCSVFileName);
        sb.append(", sikengrpCSVFileName = ").append(sikengrpCSVFileName);
        sb.append(", sikenkomokuCSVFileName = ").append(sikenkomokuCSVFileName);
        sb.append(", sindangrpCSVFileName = ").append(sindangrpCSVFileName);
        sb.append(", sindankeisokuCSVFileName = ").append(sindankeisokuCSVFileName);
        sb.append(", sindannaiyoCSVFileName = ").append(sindannaiyoCSVFileName);
        sb.append(", kyokyuCSVFileName = ").append(kyokyuCSVFileName);
        sb.append(", keisokutaniCSVFileName = ").append(keisokutaniCSVFileName);
        sb.append(", keisokunaiyoCSVFileName = ").append(keisokunaiyoCSVFileName);
        sb.append(", keihosbtCSVFileName = ").append(keihosbtCSVFileName);
        sb.append(", keihonaiyoCSVFileName = ").append(keihonaiyoCSVFileName);
        sb.append(", floorCSVFileName = ").append(floorCSVFileName);
        sb.append(", sotikbnCSVFileName = ").append(sotikbnCSVFileName);
        sb.append(", sotignCSVFileName = ").append(sotignCSVFileName);
        sb.append(", sotisbtCSVFileName = ").append(sotisbtCSVFileName);
        sb.append(", sotibunruiCSVFileName = ").append(sotibunruiCSVFileName);
        sb.append(", taiobunruiCSVFileName = ").append(taiobunruiCSVFileName);
        sb.append(", tikitansisbtCSVFileName = ").append(tikitansisbtCSVFileName);
        sb.append(", listBil = ").append(listBil);
        sb.append(", listReturn = ").append(listReturn);
        sb.append(", csvRowData = ").append(csvRowData);
        sb.append(", eRowData = ").append(eRowData);
        return sb.toString();
    }
}

/*
 * $Log: ComDataCreateMdbMessageBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
