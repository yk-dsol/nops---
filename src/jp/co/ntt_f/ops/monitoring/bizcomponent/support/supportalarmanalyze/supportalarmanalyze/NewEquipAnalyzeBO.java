package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze;

//CWK2-0287PT2 追加
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 新設中設備判定ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/07/11 CWK2-0287PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福 初版
 * @author 2006/07/11 内海 淳 CWK2-0287PT2 対応
 */
public class NewEquipAnalyzeBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NewEquipAnalyzeBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId = null;

    //CWK2-0287PT2 追加開始
    /**
     * サービスセンタ履歴ＩＤです。
     */
    private long scRid = NullValueConstants.LONG_NULL;
    //CWK2-0287PT2 追加終了

    //CWK2-0287PT2 追加開始
    /**
     * 資産管理会社履歴ＩＤです。
     */
    private long sisnkaiRid = NullValueConstants.LONG_NULL;
    //CWK2-0287PT2 追加終了

    //CWK2-0287PT2 追加開始
    /**
     * 資産管理会社ＣＤです。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;
    //CWK2-0287PT2 追加終了

    //CWK2-0287PT2 追加開始
    /**
     * ビルＩＤです。
     */
    private String billId = null;
    //CWK2-0287PT2 追加終了

    /**
     * 検索結果です。
     */
    private String kensakukeka = null;

    /**
     * <p>[概 要] 監視装置ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        this.sotiId = newSotiId;
    }

    //CWK2-0287PT2 追加開始
    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ履歴ＩＤ
     */
    public long getScRid() {
        return scRid;
    }
    //CWK2-0287PT2 追加終了

    //CWK2-0287PT2 追加開始
    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScRid サービスセンタ履歴ＩＤ
     */
    public void setScRid(long newScRid) {
        scRid = newScRid;
    }
    //CWK2-0287PT2 追加終了

    //CWK2-0287PT2 追加開始
    /**
     * <p>[概 要] 資産管理会社履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ＩＤ
     */
    public long getSisnkaiRid() {
        return sisnkaiRid;
    }
    //CWK2-0287PT2 追加終了

    //CWK2-0287PT2 追加開始
    /**
     * <p>[概 要] 資産管理会社履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiRid 資産管理会社履歴ＩＤ
     */
    public void setSisnkaiRid(long newSisnkaiRid) {
        sisnkaiRid = newSisnkaiRid;
    }
    //CWK2-0287PT2 追加終了

    //CWK2-0287PT2 追加開始
    /**
     * <p>[概 要] 資産管理会社ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ
     */
    public int getSisnkaiCd() {
        return sisnkaiCd;
    }
    //CWK2-0287PT2 追加終了

    //CWK2-0287PT2 追加開始
    /**
     * <p>[概 要] 資産管理会社ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社ＣＤ
     */
    public void setSisnkaiCd(int newSisnkaiCd) {
        sisnkaiCd = newSisnkaiCd;
    }
    //CWK2-0287PT2 追加終了

    //CWK2-0287PT2 追加開始
    /**
     * <p>[概 要] ビルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }
    //CWK2-0287PT2 追加終了

    //CWK2-0287PT2 追加開始
    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }
    //CWK2-0287PT2 追加終了

    /**
     * <p>[概 要] 検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果
     */
    public String getKensakukeka() {
        return kensakukeka;
    }

    /**
     * <p>[概 要] 検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKensakukeka 検索結果
     */
    public void setKensakukeka(String newKensakukeka) {
        this.kensakukeka = newKensakukeka;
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
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", kensakukeka = ");
        sb.append(kensakukeka);
        //CWK2-0287PT2 追加開始
        sb.append(", scRid = ");
        sb.append(scRid);
        sb.append(", sisnkaiRid = ");
        sb.append(sisnkaiRid);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", billId = ");
        sb.append(billId);
        //CWK2-0287PT2 追加終了

        return sb.toString();
    }

}

/*
 * $Log: NewEquipAnalyzeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
