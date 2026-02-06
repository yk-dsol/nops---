package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtest;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 発生中警報件数検索結果格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class UdgenTrblNumSrchRsltBO  implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UdgenTrblNumSrchRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Ｍ系・簡易ＲＥ識別フラグです。
     */
    private int mbFlg = NullValueConstants.INT_NULL;

    /**
     * 警報種別ＣＤです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 件数（警報ＩＤ）です。
     */
    private int keihoIdNum = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UdgenTrblNumSrchRsltBO() {

    }


    /**
     * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｍ系・簡易ＲＥ識別フラグ
     */
    public int getMbFlg() {
        return mbFlg;
    }


    /**
     * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMbFlg Ｍ系・簡易ＲＥ識別フラグ
     */
    public void setMbFlg(int newMbFlg) {

        mbFlg = newMbFlg;
    }


    /**
     * <p>[概 要] 警報種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別ＣＤ
     */
    public int getKeihousbtCd() {
        return keihousbtCd;
    }


    /**
     * <p>[概 要] 警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別ＣＤ
     */
    public void setKeihousbtCd(int newKeihousbtCd) {

        keihousbtCd = newKeihousbtCd;
    }


    /**
     * <p>[概 要] 件数（警報ＩＤ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 件数（警報ＩＤ）
     */
    public int getKeihoIdNum() {
        return keihoIdNum;
    }


    /**
     * <p>[概 要] 件数（警報ＩＤ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoIdNum 件数（警報ＩＤ）
     */
    public void setKeihoIdNum(int newKeihoIdNum) {

        keihoIdNum = newKeihoIdNum;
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
        sb.append("mbFlg = ");
        sb.append(mbFlg);
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        sb.append(", keihoIdNum = ");
        sb.append(keihoIdNum);

        return sb.toString();
    }
}

/*
 * $Log: UdgenTrblNumSrchRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */