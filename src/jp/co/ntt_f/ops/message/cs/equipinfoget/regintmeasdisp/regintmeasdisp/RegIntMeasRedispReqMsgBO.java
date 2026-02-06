package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;
//CWK2-0075SP 修正開始
import java.sql.Timestamp;
//CWK2-0075SP 修正終了
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 定間隔計測再表示要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/18 伊藤正顕 CWK2-0023SP 対応。
 *            2006/04/25 伊藤正顕 CWK2-0075SP 対応。
 *            2006/08/02 CWK2-0044PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/04/18 伊藤正顕 CWK2-0023SP 故障改修
 * @author 2006/04/25 伊藤正顕 CWK2-0075SP 故障改修
 * @author 2006/08/02 伊藤正顕 CWK2-0044PT3 故障改修
 */
public class RegIntMeasRedispReqMsgBO extends AbstractRegIntMeasDispReqMsgBO
    implements IReceptEquipInfoGetBO, IComAlarmBilStatGetBO, IEquipInfoGetBO,
    //CWK2-0075SP 修正開始
    //IAlarmInfoGetBO, IMeasInfoGetBO, IEngStrgbatInfoGetBO {
    IAlarmInfoGetBO, IMeasInfoGetBO, IEngStrgbatInfoGetBO, IEquipChangeBO {
    //CWK2-0075SP 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasRedispReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * オプション区分です。
     */
    private int optionDiv;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタCDです。
     */
    private int[] scCd;

    /**
     * 資産管理会社条件要否です。
     */
    private boolean neededSisnkai;
    //CWK2-0023SP 追加開始
    /**
     * 計測値取得要否フラグです。
     */
    private boolean keisokuValGetFlg = false;
    //CWK2-0023SP 追加終了
    //CWK2-0075SP 追加開始
    /**
     * 初回要求フラグです。
     */
    private boolean firstReqFlg = false;

    /**
     * データ作成日時です。
     */
    private Timestamp dataCreateDate = null;

    /**
     * レコード更新日時です。
     */
    private Timestamp recordUpdateDate = null;

    /**
     * ユニット取得日時です。
     */
    private Timestamp unitGetDate = null;
    //CWK2-0075SP 追加終了
    //CWK2-0044PT3 追加開始
    /**
     * 再表示制御処理フラグです。
     */
    private boolean redispCtrlFlg = false;

    /**
     * 設備変更有無フラグです。
     */
    private boolean equipChangeFlg = false;
    //CWK2-0044PT3 追加終了


    /**
     * 装置ID(監視装置ＩＤ)です。<br />
     * バーコード番号検索を行ったときに取得した監視装置ＩＤの配列を設定します。<br />
     * ビル検索後、メニュー起動時の非同期処理ではこの値を設定することはありません。
     */
    private String[] divId;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasRedispReqMsgBO() {

    }


    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public final String getBillId() {

        return billId;
    }


    /**
     * <p>[概 要] 装置ID(監視装置ＩＤ)を返します。</p>
     * <p>[詳 細] オプション区分がバーコード検索 (<CODE>IOptionDiv.OPTION_BARCODE</CODE>)
     * 時のみ設定されています。<BR />
     * ビル検索 (<CODE>IOptionDiv.OPTION_BILL</CODE>),
     * メニュー起動(<CODE>IOptionDiv.OPTION_MENU</CODE>)
     * の場合は設定されていません。
     * </p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置ID(監視装置ＩＤ)
     */
    public final String[] getDivId() {

        return divId;
    }


    /**
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public final int getEigyoCd() {

        return eigyoCd;
    }


    /**
     * <p>[概 要] オプション区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return オプション区分
     */
    public final int getOptionDiv() {

        return optionDiv;
    }


    /**
     * <p>[概 要] 定間隔計測再表示応答電文を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測再表示応答電文
     */
    public AbstractRegIntMeasDispReplyMsgBO getResponseMessage() {

        return new RegIntMeasRedispReplyMsgBO(this);
    }


    /**
     * <p>[概 要] サービスセンタCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    public final int[] getScCd() {

        return scCd;
    }


    /**
     * <p>[概 要] ブロック支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public final int getSitenCd() {

        return sitenCd;
    }


    /**
     * <p>[概 要] 資産管理会社条件要否を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社条件が要のときは true 否のときは false
     */
    public final boolean isNeededSisnkai() {

        return neededSisnkai;
    }


    /**
     * <p>[概 要] 計測値取得要否フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0023SP対応により追加。</p>
     * @return 計測値取得要否フラグ
     */
    public boolean isKeisokuValGetFlg() {

        return keisokuValGetFlg;
    }


    /**
     * <p>[概 要] 初回要求フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @return 初回要求フラグ
     */
    public boolean isFirstReqFlg() {

        return firstReqFlg;
    }


    /**
     * <p>[概 要] データ作成日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @return データ作成日時
     */
    public Timestamp getDataCreateDate() {

        return dataCreateDate;
    }


    /**
     * <p>[概 要] レコード更新日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @return レコード更新日時
     */
    public Timestamp getRecordUpdateDate() {

        return recordUpdateDate;
    }


    /**
     * <p>[概 要] ユニット取得日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @return ユニット取得日時
     */
    public Timestamp getUnitGetDate() {

        return unitGetDate;
    }


    /**
     * <p>[概 要] 再表示制御処理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0044PT3対応により追加。</p>
     * @return 再表示制御処理フラグ
     */
    public boolean isRedispCtrlFlg() {

        return redispCtrlFlg;
    }


    /**
     * <p>[概 要] 設備変更有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0044PT3対応により追加。</p>
     * @return 設備変更有無フラグ
     */
    public boolean isEquipChangeFlg() {

        return equipChangeFlg;
    }


    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public final void setBillId(String newBillId) {

        billId = newBillId;
    }


    /**
     * <p>[概 要] 装置ID(監視装置ＩＤ)を設定します。</p>
     * <p>[詳 細] オプション区分がバーコード検索 (IOptionDiv.OPTION_BARCODE)
     * 時のみ設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDivId 装置ID(監視装置ＩＤ)
     */
    public final void setDivId(String[] newDivId) {

        divId = newDivId;
    }


    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public final void setEigyoCd(int newEigyoCd) {

        eigyoCd = newEigyoCd;
    }


    /**
     * <p>[概 要] 資産管理会社条件要否を設定します。</p>
     * <p>[詳 細] 資産管理会社条件が要のときは true 否のときは false を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNeededSisnkai 資産管理会社条件要否
     */
    public final void setNeededSisnkai(boolean newNeededSisnkai) {

        neededSisnkai = newNeededSisnkai;
    }


    /**
     * <p>[概 要] オプション区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOptionDiv オプション区分
     */
    public final void setOptionDiv(int newOptionDiv) {

        optionDiv = newOptionDiv;
    }


    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタCD
     */
    public final void setScCd(int[] newScCd) {

        scCd = newScCd;
    }


    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店CD
     */
    public final void setSitenCd(int newSitenCd) {

        sitenCd = newSitenCd;
    }


    /**
     * <p>[概 要] 計測値取得要否フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0023SP対応により追加。</p>
     * @param newKeisokuValGetFlg 計測値取得要否フラグ
     */
    public void setKeisokuValGetFlg(boolean newKeisokuValGetFlg) {

        keisokuValGetFlg = newKeisokuValGetFlg;
    }


    /**
     * <p>[概 要] 初回要求フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @param newFirstReqFlg 初回要求フラグ
     */
    public void setFirstReqFlg(boolean newFirstReqFlg) {

        firstReqFlg = newFirstReqFlg;
    }


    /**
     * <p>[概 要] データ作成日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @param newDataCreateDate データ作成日時
     */
    public void setDataCreateDate(Timestamp newDataCreateDate) {

        dataCreateDate = newDataCreateDate;
    }


    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @param newRecordUpdateDate レコード更新日時
     */
    public void setRecordUpdateDate(Timestamp newRecordUpdateDate) {

        recordUpdateDate = newRecordUpdateDate;
    }


    /**
     * <p>[概 要] ユニット取得日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @param newUnitGetDate ユニット取得日時
     */
    public void setUnitGetDate(Timestamp newUnitGetDate) {

        unitGetDate = newUnitGetDate;
    }


    /**
     * <p>[概 要] 再表示制御処理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0044PT3対応により追加。</p>
     * @param newRedispCtrlFlg 再表示制御処理フラグ
     */
    public void setRedispCtrlFlg(boolean newRedispCtrlFlg) {

        redispCtrlFlg = newRedispCtrlFlg;
    }


    /**
     * <p>[概 要] 設備変更有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0044PT3対応により追加。</p>
     * @param newEquipChangeFlg 設備変更有無フラグ
     */
    public void setEquipChangeFlg(boolean newEquipChangeFlg) {

        equipChangeFlg = newEquipChangeFlg;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", optionDiv = ");
        sb.append(optionDiv);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(arrayToString("scCd", scCd));
        sb.append(arrayToString("divId", divId));

        sb.append(", neededSisnkai = ");
        sb.append(neededSisnkai);
        //CWK2-0023SP 追加開始
        sb.append(", keisokuValGetFlg = ");
        sb.append(keisokuValGetFlg);
        //CWK2-0023SP 追加終了
        //CWK2-0075SP 追加開始
        sb.append(", firstReqFlg = ");
        sb.append(firstReqFlg);
        sb.append(", dataCreateDate = ");
        sb.append(dataCreateDate);
        sb.append(", recordUpdateDate = ");
        sb.append(recordUpdateDate);
        sb.append(", unitGetDate = ");
        sb.append(unitGetDate);
        //CWK2-0075SP 追加終了
        //CWK2-0044PT3 追加開始
        sb.append(", redispCtrlFlg = ");
        sb.append(redispCtrlFlg);
        sb.append(", equipChangeFlg = ");
        sb.append(equipChangeFlg);
        //CWK2-0044PT3 追加終了
        return sb.toString();
    }
}

/*
 * $Log: RegIntMeasRedispReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */