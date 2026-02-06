package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzenotice;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 検索用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/02/05 v2_2-18 新規</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/02/05 田中 壮一 初版
 */
final class TaiocyuSelectBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiocyuSelectBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報ＩＤです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId = null;

    /**
     * 警報種別CDです。
     */
    private int keihouSbtCd  = NullValueConstants.INT_NULL;

    /**
     * 警報識別CDです。
     */
    private int keihouSibtCd  = NullValueConstants.INT_NULL;

    /**
     * 警報識別詳細CDです。
     */
    private int keihouSistCd  = NullValueConstants.INT_NULL;

    /**
     * 警報内容CDです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ履歴ＩＤです。
     */
    private long ScRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理会社履歴ＩＤです。
     */
    private long SisnkaiRid = NullValueConstants.LONG_NULL;

    /**
     * ビルＩＤです。
     */
    private String BillId = null;

    /**
     * 資産管理会社ＣＤです。
     */
    private int SisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] 警報ＩＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ＩＤ
     */
    public long getKeihoId() {
        return keihoId;
    }
    /**
     * <p>[概 要] 警報ＩＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ＩＤ
     */
    public void setKeihoId(long newKeihoId) {
        this.keihoId = newKeihoId;
    }


    /**
     * <p>[概 要] 監視装置ＩＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 警報種別CDを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    public int getkeihouSbtCd() {
        return keihouSbtCd;
    }
    /**
     * <p>[概 要] 警報種別CDを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSbtCd 警報種別CD
     */
    public void setkeihouSbtCd(int newKeihoSbtCd) {
        this.keihouSbtCd = newKeihoSbtCd;
    }


    /**
     * <p>[概 要] 警報識別CDを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD
     */
    public int getKeihoSibtCd() {
        return keihouSibtCd;
    }
    /**
     * <p>[概 要] 警報識別CDを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別CD
     */
    public void setKeihoSibtCd(int newKeihoSibtCd) {
        this.keihouSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細CD
     */
    public int getKeihoSistCd() {
        return keihouSistCd;
    }
    /**
     * <p>[概 要] 警報識別詳細CDを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newkeihouSistCd 警報識別詳細CD
     */
    public void setKeihoSistCd(int newkeihouSistCd) {
        this.keihouSistCd = newkeihouSistCd;
    }

    /**
     * <p>[概 要] 警報内容CDを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD
     */
    public int getkeihouCd() {
        return keihouCd;
    }
    /**
     * <p>[概 要] 警報内容CDを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newkeihouCd 警報内容CD
     */
    public void setkeihouCd(int newkeihouCd) {
        this.keihouCd = newkeihouCd;
    }

    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ履歴ＩＤ
     */
    public long getScRid() {
        return ScRid;
    }
    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScRid サービスセンタ履歴ＩＤ
     */
    public void setScRid(long newScRid) {
        this.ScRid = newScRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ＩＤ
     */
    public long getSisnkaiRid() {
        return SisnkaiRid;
    }
    /**
     * <p>[概 要] 資産管理会社履歴ＩＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiRid 資産管理会社履歴ＩＤ
     */
    public void setSisnkaiRid(long newSisnkaiRid) {
        this.SisnkaiRid = newSisnkaiRid;
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return BillId;
    }
    /**
     * <p>[概 要] ビルＩＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        this.BillId = newBillId;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ
     */
    public int getSisnkaiCd() {
        return SisnkaiCd;
    }
    /**
     * <p>[概 要] 資産管理会社ＣＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社ＣＤ
     */
    public void setSisnkaiCd(int newSisnkaiCd) {
        this.SisnkaiCd = newSisnkaiCd;
    }

}

/*
 * $Log: TaiocyuSelectBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.3  2007/03/06 09:04:30  k-hou
 * SI修正(SI061)
 *
 * Revision 1.2  2007/02/24 11:11:32  y-nakajima
 * UT Complete(停電) 中嶋確認
 *
 */
