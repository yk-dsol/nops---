package jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転状態情報検索結果格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class OpeStatInfoSrchRsltBO  implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoSrchRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 運転状態情報件数です。
     */
    private int opeStatInfoNum = NullValueConstants.INT_NULL;

    /**
     * 運転状態情報です。
     */
    private OpeStatInfo[] opeStatInfo;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatInfoSrchRsltBO() {

    }


    /**
     * <p>[概 要] 運転状態情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報件数
     */
    public int getOpeStatInfoNum() {

        return opeStatInfoNum;
    }


    /**
     * <p>[概 要] 運転状態情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatInfoNum 運転状態情報件数
     */
    public void setOpeStatInfoNum(int newOpeStatInfoNum) {

        opeStatInfoNum = newOpeStatInfoNum;
    }


    /**
     * <p>[概 要] 運転状態情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報
     */
    public OpeStatInfo[] getOpeStatInfo() {

        return opeStatInfo;
    }


    /**
     * <p>[概 要] 運転状態情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatInfo 運転状態情報
     */
    public void setOpeStatInfo(OpeStatInfo[] newOpeStatInfo) {

        opeStatInfo = newOpeStatInfo;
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
        sb.append(" opeStatInfoNum = ");
        sb.append(opeStatInfoNum);
        if (opeStatInfo != null) {
            for (int i = 0; i < opeStatInfo.length; i++) {
                sb.append(", opeStatInfo[");
                sb.append(i);
                sb.append("] = ");
                sb.append(opeStatInfo[i]);
            }
        } else {
            sb.append(", opeStatInfo[] =");
            sb.append(opeStatInfo);
        }

        return sb.toString();
    }
}

/*
 * $Log: OpeStatInfoSrchRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */