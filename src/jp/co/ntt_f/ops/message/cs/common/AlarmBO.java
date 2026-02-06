package jp.co.ntt_f.ops.message.cs.common;

import java.util.List;
import java.util.ArrayList;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
// CWII-1657 SI 追加行
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/XX/XX 初版
 * <p>        2007/12/12 v3_2-365 変更
 * <p>        2012/10/02 CWII-1657 SIバグ修正</p>
 * <p>Copyright(c) 2005, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2007/12/12 方 頴慧 v3_2-365 変更
 * @author 2012/10/02 林 範そく CWII-1657 SIバグ修正
 * @see AbstractCsMessage
 */
public final class AlarmBO extends AbstractCsMessage implements IBilInfoBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 配信SV、端末間で使用する警報電文メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0035";

    /**
     * 監視SV、配信SV間で使用する警報電文メッセージIDです。
     */
    public static final String MONITORING_MESSAGE_ID = "CB0001";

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
    private String sitenNm;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm;

    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ名称です。
     */
    private String scNm;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * ビル名称です。
     */
    private String billNm;

    /**
     * ビル読み仮名称です。
     */
    private String billKnm;

    /**
     * ビルランクCDです。
     */
    private int blrankCd = NullValueConstants.INT_NULL;

    /**
     * ビルランク記号です。
     */
    private String billRk;

    /**
     * 監視資産管理会社CDです。
     */
    private int kSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 監視資産管理会社名称です。
     */
    private String kSisnkaiNm;

    /**
     * 特定作業中フラグです。
     */
    private int tokuteiOnFlg = NullValueConstants.INT_NULL;
    //v3_2-365 追加開始
    /**
     * ビル特異情報有無フラグです。
     */
    private int biltokuinfoFlg = NullValueConstants.INT_NULL;
    //v3_2-365 追加終了
    /**
     * 警報格納リストです。
     */
    private List detailList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmBO() {
        setMessageId(MONITORING_MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message  コピーの基になるメッセージ
     */
    public AlarmBO(AbstractCsMessage message) {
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
     * <p>[概 要] ビル特異情報有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/12 v3_2-365 新規。</p>
     * @return ビル特異情報有無フラグ
     */
    public int getBilTokuInfoFlg() {
        return biltokuinfoFlg;
    }

    /**
     * <p>[概 要] ビル特異情報有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/12 v3_2-365 新規。</p>
     * @param newBiltokuinfoFlg ビル特異情報有無フラグ
     */
    public void setBilTokuInfoFlg(int newBiltokuinfoFlg) {
        biltokuinfoFlg = newBiltokuinfoFlg;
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
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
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
        //v3_2-365 追加開始
        sb.append(", biltokuinfoFlg = ");
        sb.append(biltokuinfoFlg);
        //v3_2-365 追加終了

        sb.append(", detailList = {");
        int len = detailList.size();
        // CWII-1657 SI 修正開始
        //for (int i = 0; i < len; i++) {
        //    if (i > 0) {
        //        sb.append(", ");
        //    }
        //    sb.append("[");
        //    sb.append(i);
        //    sb.append("] = ");
        //    sb.append("{");
        //    sb.append(detailList.get(i)).toString();
        //    sb.append("}");
        //}
        //sb.append("}");
        // 警報件数を出力する
        sb.append("count = ");
        sb.append(len);
        for (int i = 0; i < len; i++) {
            if (i > 9999) {
                // 10000件目を超過する警報はログ出力しない
                break;
            }
            sb.append(", ");
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            if (i < 1000) {
                // 1000件目以下の場合は警報に関する情報を全て出力する
                // 警報件数(1～1000)
                sb.append(detailList.get(i)).toString();
            } else if (i >= 1000 && i < 10000) {
                // 1001件目から10000件目の警報の場合は警報IDのみ出力する
                // 警報件数(1001～10000)
                long keihoId = NullValueConstants.LONG_NULL;
                IAlarmDetailBO  iAlarmBo = (IAlarmDetailBO) detailList.get(i);
                if (iAlarmBo instanceof AlarmDetailBO) {
                    int hehuFlg = ((AlarmDetailBO) iAlarmBo).getHeHuFlg();
                    if (hehuFlg == HeHuFlgConstants.RESTORATION) {
                        // 復旧警報IDを出力する
                        keihoId = ((AlarmDetailBO) iAlarmBo).getRecvId();
                        sb.append("recvId = ");
                    } else {
                        // 発生警報IDを出力する
                        keihoId = ((AlarmDetailBO) iAlarmBo).getGenId();
                        sb.append("genId = ");
                    }
                } else if (iAlarmBo instanceof StatChgBO) {
                    int hehuFlg = ((StatChgBO) iAlarmBo).getHeHuFlg();
                    if (hehuFlg == HeHuFlgConstants.RESTORATION) {
                        // 復旧警報IDを出力する
                        keihoId = ((StatChgBO) iAlarmBo).getRecvId();
                        sb.append("recvId = ");
                    } else {
                        // 発生警報IDを出力する
                        keihoId = ((StatChgBO) iAlarmBo).getGenId();
                        sb.append("genId = ");
                    }
                } else if (iAlarmBo instanceof CommonAlarmDetailBO) {
                    // 警報IDを出力する
                    keihoId = ((CommonAlarmDetailBO) iAlarmBo).getKeihoId();
                    sb.append("keihoId = ");
                }
                sb.append(keihoId);
            }
            sb.append("}");
        }
        sb.append("}");
        // CWII-1657 SI 修正終了

        return sb.toString();
    }

    /**
     * <p>[概 要] 警報電文のディープコピーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報電文
     */
    public Object clone() {

        AlarmBO alarm = new AlarmBO(this);

        alarm.setMessageKind(this.messageKind);
        alarm.setSitenCd(this.sitenCd);
        alarm.setSitenNm(this.sitenNm);
        alarm.setEigyoCd(this.eigyoCd);
        alarm.setEigyoNm(this.eigyoNm);
        alarm.setScCd(this.scCd);
        alarm.setScNm(this.scNm);
        alarm.setBillId(this.billId);
        alarm.setBillNm(this.billNm);
        alarm.setBillKnm(this.billKnm);
        alarm.setBlrankCd(this.blrankCd);
        alarm.setBillRk(this.billRk);
        alarm.setKSisnkaiCd(this.kSisnkaiCd);
        alarm.setKSisnkaiNm(this.kSisnkaiNm);
        alarm.setTokuteiOnFlg(this.tokuteiOnFlg);
        //v3_2-365 追加開始
        alarm.setBilTokuInfoFlg(this.biltokuinfoFlg);
        //v3_2-365 追加終了

        int len = this.detailList.size();
        for (int i = 0; i < len; i++) {
            alarm.addDetailList((IBusinessObject)
                    ((IAlarmDetailBO)this.detailList.get(i)).clone());
        }

        return (alarm);
    }
}

/*
 * $Log: AlarmBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */