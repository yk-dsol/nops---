package jp.co.ntt_f.ops.common.bizcomponent.supportautoissue;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応自動発行条件要否検索のパラメータ用BOクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 監視サーバ、通信サーバ共通利用</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/13　v3_2-16　新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/13 李 哲換 v3_2-16 初版
 */
public final class SupportAutoIssueSelectInputBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportAutoIssueSelectInputBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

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
    public SupportAutoIssueSelectInputBO() {
        super();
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
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("keihousbtCdw = [");
        sb.append(keihousbtCdw);
        sb.append("],");
        sb.append("keihoSibtCdw = [");
        sb.append(keihoSibtCdw);
        sb.append("],");
        sb.append("keihoSistCdw = [");
        sb.append(keihoSistCdw);
        sb.append("],");

        return sb.toString();
    }



}

/*
 * $Log: SupportAutoIssueSelectInputBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

