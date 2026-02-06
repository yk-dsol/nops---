package jp.co.ntt_f.ops.common.bizcomponent.supportclassification;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応分類情報検索のパラメータ用BOクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 監視サーバ、通信サーバ共通利用</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 *  <p>[履 歴] 2007/12/12　v3_2-35　新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/12 李 哲換 v3_2-35 初版
 */
public final class SupportInfoSelectInputBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoSelectInputBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * センタ接続装置ＩＤです。
     */
    private String centerDivId = null;

    /**
     * 情報転送装置ＩＤです。
     */
    private String xferId = null;
    /**
     * 情報転送装置ユニットＩＤです。
     */
    private String xferUnitId = null;
    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * 資産管理会社CD(ビル)です。
     */
    private short sisnkaiBillCd = NullValueConstants.SHORT_NULL;

    /**
     * 資産管理会社CD(装置)です。
     */
    private short sisnkaiSotCdw = NullValueConstants.SHORT_NULL;

    /**
     * ビルIDです。
     */
    private String billIdw = null;

    /**
     * 警報内容CDです。
     */
    private int keihouCdw = NullValueConstants.INT_NULL;

    /**
     * 警報種別CDです。
     */
    private int keihousbtCdw = NullValueConstants.INT_NULL;

    /**
     * 警報識別CDです。
     */
    private int keihoSibtCdw = NullValueConstants.INT_NULL;

    /**
     * 警報識別詳細CDです。
     */
    private int keihoSistCdw = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportInfoSelectInputBO() {
        super();
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillIdw() {
        return billIdw;
    }
    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillIdw ビルID
     */
    public void setBillIdw(String newBillIdw) {
        this.billIdw = newBillIdw;
    }
    /**
     * <p>[概 要] 警報識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD
     */
    public int getKeihoSibtCdw() {
        return keihoSibtCdw;
    }
    /**
     * <p>[概 要] 警報識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCdw 警報識別CD
     */
    public void setKeihoSibtCdw(int newKeihoSibtCdw) {
        this.keihoSibtCdw = newKeihoSibtCdw;
    }
    /**
     * <p>[概 要] 警報識別詳細CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細CD
     */
    public int getKeihoSistCdw() {
        return keihoSistCdw;
    }
    /**
     * <p>[概 要] 警報識別詳細CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCdw 警報識別詳細CD
     */
    public void setKeihoSistCdw(int newKeihoSistCdw) {
        this.keihoSistCdw = newKeihoSistCdw;
    }
    /**
     * <p>[概 要] 警報内容CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD
     */
    public int getKeihouCdw() {
        return keihouCdw;
    }
    /**
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCdw 警報内容CD
     */
    public void setKeihouCdw(int newKeihouCdw) {
        this.keihouCdw = newKeihouCdw;
    }
    /**
     * <p>[概 要] 警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    public int getKeihousbtCdw() {
        return keihousbtCdw;
    }
    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCdw 警報種別CD
     */
    public void setKeihousbtCdw(int newKeihousbtCdw) {
        this.keihousbtCdw = newKeihousbtCdw;
    }
    /**
     * <p>[概 要] 資産管理会社CD(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD(ビル)
     */
    public short getSisnkaiBillCd() {
        return sisnkaiBillCd;
    }
    /**
     * <p>[概 要] 資産管理会社CD(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社CD(ビル)
     */
    public void setSisnkaiBillCd(short newSisnkaiCd) {
        this.sisnkaiBillCd = newSisnkaiCd;
    }
    /**
     * <p>[概 要] 資産管理会社CD(装置)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD(装置)
     */
    public short getSisnkaiSotCdw() {
        return sisnkaiSotCdw;
    }
    /**
     * <p>[概 要] 資産管理会社CD(装置)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSotCdw 資産管理会社CD(装置)
     */
    public void setSisnkaiSotCdw(short newSisnkaiSotCdw) {
        this.sisnkaiSotCdw = newSisnkaiSotCdw;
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
        this.sotiId = newSotiId;
    }


    /**
     * <p>[概 要] センタ接続装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ＩＤ
     */
    public String getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] センタ接続装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ＩＤ
     */
    public void setCenterDivId(String newCenterDivId) {
        this.centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ＩＤ
     */
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ＩＤ
     */
    public void setXferId(String newXferId) {
        xferId = newXferId;
    }
    /**
     * <p>[概 要] 情報転送装置ユニットＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ユニットＩＤ
     */
    public String getXferUnitId() {
        return xferUnitId;
    }

    /**
     * <p>[概 要] 情報転送装置ユニットＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferUnitId 情報転送装置ユニットＩＤ
     */
    public void setXferUnitId(String newXferUnitId) {
        xferUnitId = newXferUnitId;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("sotiId = [");
        sb.append(sotiId);
        sb.append("],");
        sb.append("sisnkaiCd = [");
        sb.append(sisnkaiBillCd);
        sb.append("],");
        sb.append("sisnkaiSotCdw = [");
        sb.append(sisnkaiSotCdw);
        sb.append("],");
        sb.append("billIdw = [");
        sb.append(billIdw);
        sb.append("],");
        sb.append("keihousbtCdw = [");
        sb.append(keihousbtCdw);
        sb.append("],");
        sb.append("keihouCdw = [");
        sb.append(keihouCdw);
        sb.append("],");
        sb.append("keihoSibtCdw = [");
        sb.append(keihoSibtCdw);
        sb.append("],");
        sb.append("keihoSistCdw = [");
        sb.append(keihoSistCdw);
        sb.append("],");
        sb.append("centerDivId = [");
        sb.append(centerDivId);
        sb.append("],");
        sb.append("xferId = [");
        sb.append(xferId);
        sb.append("]");
        return sb.toString();
    }



}

/*
 * $Log: SupportInfoSelectInputBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

