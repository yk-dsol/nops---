package jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] 電力会社連絡先情報を取得するためのリクエストBOです</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 */

public class EPCContactListReqBO extends AbstractSupportRequestMsgBO {
    
    /**
     * 実行区分です。
     */
    private int execKbn;
    /**
     * <p>[概 要] 実行区分をセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param execKbn 実行区分
     */
    public void setExecKbn(int execKbn) {
        this.execKbn = execKbn;
    }
    /**
     * <p>[概 要] 実行区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return int 実行区分
     */
    public int getExecKbn() {
        return execKbn;
    }    

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EPCContactListReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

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
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 連絡先IDです。
     */
    private int renrakuId = NullValueConstants.INT_NULL;

    /**
     * 連絡先区分です。
     */
    private int renrakuKbn = NullValueConstants.INT_NULL;

    /**
     * メーカ名コードです。
     */
    private int makerCd = NullValueConstants.INT_NULL;

    /**
     * 警報IDです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * タイマーフラグです。
     */
    private int timerFlg = NullValueConstants.INT_NULL;

    /**
     * 検索条件情報です。
     */
    private List srchInfo = null;

    /**
     * 連絡先KEYリストです。
     */
    private List contactList = null;

    /**
     * 接続先OPCコード
     */
    private String setuzokuOpcCd;

    /**
     * 警報識別CDです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 画面ヘッダ情報の検索フラグ
     */
    private boolean isSelHeader = false;

    /**
     * 個別監視フラグです。
     */
    private int kansiFlg = NullValueConstants.INT_NULL;

    /**
     * 激甚状態です。
     */
    private int gekijinFlg = NullValueConstants.INT_NULL;

    /**
     * ブロック支店存在フラグです。
     */
    private int sitenFlg = NullValueConstants.INT_NULL;

    /**
     * 業拡用監視フラグです。
     */
    private int gykknsFlg = NullValueConstants.INT_NULL;

    /**
     * 起動元画面IDです。
     */
    private String gamenId = null;

    /**
     * エラーダイアログを出力するかどうかの判断フラグです。
     */
    private boolean isShowDialog = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EPCContactListReqBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public EPCContactListReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] ブロック支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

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
     * <p>[概 要] 連絡先IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先ID
     */
    public int getRenrakuId() {
        return renrakuId;
    }

    /**
     * <p>[概 要] 連絡先IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuId 連絡先ID
     */
    public void setRenrakuId(int newRenrakuId) {
        renrakuId = newRenrakuId;
    }

    /**
     * <p>[概 要] 対応基本IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ID
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] 連絡区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡区分
     */
    public int getRenrakuKbn() {
        return renrakuKbn;
    }

    /**
     * <p>[概 要] 連絡区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuKbn 連絡区分
     */
    public void setRenrakuKbn(int newRenrakuKbn) {
        renrakuKbn = newRenrakuKbn;
    }

    /**
     * <p>[概 要] メーカ名コードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ名コード
     */
    public int getMakerCd() {
        return makerCd;
    }

    /**
     * <p>[概 要] メーカ名コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMakerCd メーカ名コード
     */
    public void setMakerCd(int newMakerCd) {
        makerCd = newMakerCd;
    }

    /**
     * <p>[概 要] 警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID
     */
    public long getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ID
     */
    public void setKeihoId(long newKeihoId) {
        keihoId = newKeihoId;
    }

    /**
     * <p>[概 要] タイマーフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイマーフラグ
     */
    public int getTimerFlg() {
        return timerFlg;
    }

    /**
     * <p>[概 要] タイマーフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimerFlg タイマーフラグ
     */
    public void setTimerFlg(int newTimerFlg) {
        timerFlg = newTimerFlg;
    }

    /**
     * <p>[概 要] 接続先OPC区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 接続先OPC区分
     */
    public String getSetuzokuOpcCd() {
        return setuzokuOpcCd;
    }

    /**
     * <p>[概 要] 接続先OPC区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetuzokuOpcCd 接続先OOPC区分
     */
    public void setSetuzokuOpcCd(String newSetuzokuOpcCd) {
        setuzokuOpcCd = newSetuzokuOpcCd;
    }

    /**
     * <p>[概 要] 検索範囲情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索範囲情報
     */
    public List getSrchInfo() {
        return srchInfo;
    }

    /**
     * <p>[概 要] 検索範囲情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSrchInfo 検索範囲情報
     */
    public void setSrchInfo(List newSrchInfo) {
        srchInfo = newSrchInfo;
    }

    /**
     * <p>[概 要] 連絡先KEYリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先KEYリスト
     */
    public List getContactList() {
        return contactList;
    }

    /**
     * <p>[概 要] 連絡先KEYリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContactList 連絡先KEYリスト
     */
    public void setContactList(List newContactList) {
        contactList = newContactList;
    }

    /**
     * <p>[概 要] 警報識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD
     */
    public int getKeihoSibtCd() {
        return keihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別CD
     */
    public void setKeihoSibtCd(int newKeihoSibtCd) {
        keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] ヘッダ検索フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ヘッダ検索フラグ
     */
    public boolean getIsSelHeader() {
        return isSelHeader;
    }

    /**
     * <p>[概 要] ヘッダ検索フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFlg ヘッダ検索フラグ
     */
    public void setIsSelHeader(boolean newFlg) {
        isSelHeader = newFlg;
    }

    /**
     * <p>[概 要] 個別監視フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個別監視フラグ
     */
    public int getKansiFlg() {
        return kansiFlg;
    }

    /**
     * <p>[概 要] 個別監視フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiFlg 個別監視フラグ
     */
    public void setKansiFlg(int newKansiFlg) {
        kansiFlg = newKansiFlg;
    }

    /**
     * <p>[概 要] 業拡用監視フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡用監視フラグ
     */
    public int getGykknsFlg() {
        return gykknsFlg;
    }

    /**
     * <p>[概 要] 業拡用監視フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGykknsFlg 業拡用監視フラグ
     */
    public void setGykknsFlg(int newGykknsFlg) {
        gykknsFlg = newGykknsFlg;
    }

    /**
     * <p>[概 要] 激甚状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚状態
     */
    public int getGekijinFlg() {
        return gekijinFlg;
    }

    /**
     * <p>[概 要] 激甚状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGekijinFlg 激甚状態
     */
    public void setGekijinFlg(int newGekijinFlg) {
        gekijinFlg = newGekijinFlg;
    }

    /**
     * <p>[概 要] ブロック支店存在フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店存在フラグ
     */
    public int getSitenFlg() {
        return sitenFlg;
    }

    /**
     * <p>[概 要] ブロック支店存在フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenFlg ブロック支店存在フラグ
     */
    public void setSitenFlg(int newSitenFlg) {
        sitenFlg = newSitenFlg;
    }

    /**
     * <p>[概 要] 起動元画面IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動元画面ID
     */
    public String getGamenId() {
        return gamenId;
    }

    /**
     * <p>[概 要] 起動元画面IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGamenId 起動元画面ID
     */
    public void setGamenId(String newGamenId) {
        gamenId = newGamenId;
    }

    /**
     * <p>[概 要] エラーダイアログ出力フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーダイアログ出力フラグ
     */
    public boolean isShowDialog() {
        return isShowDialog;
    }

    /**
     * <p>[概 要] エラーダイアログ出力フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIsShowDialog エラーダイアログ出力フラグ
     */
    public void setShowDialog(boolean newIsShowDialog) {
        isShowDialog = newIsShowDialog;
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
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", keihoId = ");
        sb.append(keihoId);
        sb.append(", timerFlg = ");
        sb.append(timerFlg);
        sb.append(", gamenId = ");
        sb.append(gamenId);
        sb.append(", isShowDialog = ");
        sb.append(isShowDialog);
        return sb.toString();
    }
}

/*
 * $Log: EPCContactListReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
