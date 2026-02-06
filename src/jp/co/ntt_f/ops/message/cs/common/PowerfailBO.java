package jp.co.ntt_f.ops.message.cs.common;

import java.util.List;
import java.util.ArrayList;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル停電管理電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/29 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/29 大久保彰 初版
 */
public final class PowerfailBO extends AbstractCsMessage implements IBilInfoBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 配信SV、端末間で使用するビル停電管理電文メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0043";

    /**
     * 監視SV、配信SV間で使用するビル停電管理電文メッセージIDです。
     */
    public static final String MONITORING_MESSAGE_ID = "CB0002";

    /**
     * 電文種別です。
     */
    private int messageKind = NullValueConstants.INT_NULL;

    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店名称です。
     */
    private String sitenNm = null;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm = null;

    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ名称です。
     */
    private String scNm = null;

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * ビル名称です。
     */
    private String billNm = null;

    /**
     * ビル読み仮名称です。
     */
    private String billKnm = null;

    /**
     * ビルランクCDです。
     */
    private int blrankCd = NullValueConstants.INT_NULL;

    /**
     * ビルランク記号です。
     */
    private String billRk = null;

    /**
     * ビル資産管理会社CDです。
     */
    private int kSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * ビル資産管理会社名称です。
     */
    private String kSisnkaiNm = null;

    /**
     * 特定作業中フラグです。
     */
    private int tokuteiOnFlg = NullValueConstants.INT_NULL;

    /**
     * 受電形態です。
     */
    private int receivedType = NullValueConstants.INT_NULL;

    /**
     * 受電形態名称です。
     */
    private String receivedTypeNm = null;

    /**
     * 業拡装置有無フラグです。
     */
    private int gyokakuFlg = NullValueConstants.INT_NULL;


    /**
     * 詳細情報格納リストです。
     */
    private List detailList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailBO() {
        setMessageId(MONITORING_MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message  コピーの基になるメッセージ
     */
    public PowerfailBO(AbstractCsMessage message) {
        super(message);
    }

    /**
     * <p>[概 要] 電文種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文種別
     */
    public int getMessageKind() {
        return messageKind;
    }

    /**
     * <p>[概 要] 電文種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageKind 電文種別
     */
    public void setMessageKind(int newMessageKind) {
        messageKind = newMessageKind;
    }

    /**
     * <p>[概 要] ブロック支店CDを取得します。</p>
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
     * <p>[概 要] ブロック支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称
     */
    public String getSitenNm() {
        return sitenNm;
    }

    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenNm ブロック支店名称
     */
    public void setSitenNm(String newSitenNm) {
        sitenNm = newSitenNm;
    }

    /**
     * <p>[概 要] 県域支店CDを取得します。</p>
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
     * <p>[概 要] 県域支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getEigyoNm() {
        return eigyoNm;
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm 県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {
        eigyoNm = newEigyoNm;
    }

    /**
     * <p>[概 要] サービスセンタCDを取得します。</p>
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
     * <p>[概 要] サービスセンタ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScNm() {
        return scNm;
    }

    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {
        scNm = newScNm;
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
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
     * <p>[概 要] ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {
        return billNm;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }

    /**
     * <p>[概 要] ビル読み仮名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名称
     */
    public String getBillKnm() {
        return billKnm;
    }

    /**
     * <p>[概 要] ビル読み仮名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル読み仮名称
     */
    public void setBillKnm(String newBillKnm) {
        billKnm = newBillKnm;
    }

    /**
     * <p>[概 要] ビルランクCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクCD
     */
    public int getBlrankCd() {
        return blrankCd;
    }

    /**
     * <p>[概 要] ビルランクCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビルランクCD
     */
    public void setBlrankCd(int newBlrankCd) {
        blrankCd = newBlrankCd;
    }

    /**
     * <p>[概 要] ビルランク記号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク記号
     */
    public String getBillRk() {
        return billRk;
    }

    /**
     * <p>[概 要] ビルランク記号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRk ビルランク記号
     */
    public void setBillRk(String newBillRk) {
        billRk = newBillRk;
    }

    /**
     * <p>[概 要] 監視資産管理会社CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視資産管理会社CD
     */
    public int getKSisnkaiCd() {
        return kSisnkaiCd;
    }

    /**
     * <p>[概 要] 監視資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKSisnkaiCd 監視資産管理会社CD
     */
    public void setKSisnkaiCd(int newKSisnkaiCd) {
        kSisnkaiCd = newKSisnkaiCd;
    }

    /**
     * <p>[概 要] 監視資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視資産管理会社名称
     */
    public String getKSisnkaiNm() {
        return kSisnkaiNm;
    }

    /**
     * <p>[概 要] 監視資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKSisnkaiNm 監視資産管理会社名称
     */
    public void setKSisnkaiNm(String newKSisnkaiNm) {
        kSisnkaiNm = newKSisnkaiNm;
    }

    /**
     * <p>[概 要] 特定作業中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業中フラグ
     */
    public int getTokuteiOnFlg() {
        return tokuteiOnFlg;
    }

    /**
     * <p>[概 要] 特定作業中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTokuteiOnFlg 特定作業中フラグ
     */
    public void setTokuteiOnFlg(int newTokuteiOnFlg) {
        tokuteiOnFlg = newTokuteiOnFlg;
    }

    /**
     * <p>[概 要] 受電形態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受電形態
     */
    public int getReceivedType() {
        return receivedType;
    }

    /**
     * <p>[概 要] 受電形態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceivedType 受電形態
     */
    public void setReceivedType(int newReceivedType) {
        this.receivedType = newReceivedType;
    }

    /**
     * <p>[概 要] 受電形態名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受電形態名称
     */
    public String getReceivedTypeNm() {
        return receivedTypeNm;
    }

    /**
     * <p>[概 要] 受電形態名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceivedTypeNm 受電形態名称
     */
    public void setReceivedTypeNm(String newReceivedTypeNm) {
        this.receivedTypeNm = newReceivedTypeNm;
    }

    /**
     * <p>[概 要] 業拡有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡有無フラグ
     */
    public int getGyokakuFlg() {
        return gyokakuFlg;
    }

    /**
     * <p>[概 要] 業拡有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGyokakuFlg 業拡有無フラグ
     */
    public void setGyokakuFlg(int newGyokakuFlg) {
        this.gyokakuFlg = newGyokakuFlg;
    }


    /**
     * <p>[概 要] 警報格納リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報格納リスト
     */
    public List getDetailList() {
        return detailList;
    }

    /**
     * <p>[概 要] 警報格納リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDetailList 警報格納リスト
     */
    public void setDetailList(List newDetailList) {
        detailList = newDetailList;
    }

    /**
     * <p>[概 要] 警報格納リストに警報情報を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 警報情報
     */
    public void addDetailList(IBusinessObject bo) {
        detailList.add(bo);
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append(super.toString());
        sb.append(", messageKind = ");
        sb.append(messageKind);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", sitenNm = ");
        sb.append(sitenNm);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", eigyoNm = ");
        sb.append(eigyoNm);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", scNm = ");
        sb.append(scNm);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", billKnm = ");
        sb.append(billKnm);
        sb.append(", blrankCd = ");
        sb.append(blrankCd);
        sb.append(", billRk = ");
        sb.append(billRk);
        sb.append(", kSisnkaiCd = ");
        sb.append(kSisnkaiCd);
        sb.append(", kSisnkaiNm = ");
        sb.append(kSisnkaiNm);
        sb.append(", tokuteiOnFlg = ");
        sb.append(tokuteiOnFlg);
        sb.append(", receivedType = ");
        sb.append(receivedType);
        sb.append(", receivedTypeNm = ");
        sb.append(receivedTypeNm);
        sb.append(", gyokakuFlg = ");
        sb.append(gyokakuFlg);

        sb.append(", detailList = {");
        int len = detailList.size();
        for (int i = 0; i < len; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(detailList.get(i)).toString();
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();
    }

    /**
     * <p>[概 要] ビル停電管理電文のディープコピーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル停電管理電文
     */
    public Object clone() {

        PowerfailBO powerfail = new PowerfailBO(this);

        powerfail.setMessageKind(this.messageKind);
        powerfail.setSitenCd(this.sitenCd);
        powerfail.setSitenNm(this.sitenNm);
        powerfail.setEigyoCd(this.eigyoCd);
        powerfail.setEigyoNm(this.eigyoNm);
        powerfail.setScCd(this.scCd);
        powerfail.setScNm(this.scNm);
        powerfail.setBillId(this.billId);
        powerfail.setBillNm(this.billNm);
        powerfail.setBillKnm(this.billKnm);
        powerfail.setBlrankCd(this.blrankCd);
        powerfail.setBillRk(this.billRk);
        powerfail.setKSisnkaiCd(this.kSisnkaiCd);
        powerfail.setKSisnkaiNm(this.kSisnkaiNm);
        powerfail.setTokuteiOnFlg(this.tokuteiOnFlg);
        powerfail.setReceivedType(this.receivedType);
        powerfail.setReceivedTypeNm(this.receivedTypeNm);
        powerfail.setGyokakuFlg(this.gyokakuFlg);

        int len = this.detailList.size();
        for (int i = 0; i < len; i++) {
            powerfail.addDetailList((IBusinessObject)
                    ((IPowerfailDetailBO)this.detailList.get(i)).clone());
        }

        return (powerfail);
    }
}

/*
 * $Log: PowerfailBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.3  2007/02/28 14:20:38  s-tanaka
 * UT Complete（停電）
 *
 * Revision 1.2  2007/02/24 07:53:39  a-ookubo
 * UT　Complete(停電)
 *
 * Revision 1.1  2007/02/24 04:56:24  y-nakajima
 * v2-2 フェーズ２ SCS開発ソース
 *
 */