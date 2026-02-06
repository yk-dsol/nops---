package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.util.List;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定期取得処理の県域支店情報を格納するビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坪井 誠
 */
public final class EEigyoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EEigyoBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * コンテキストへ設定する際に指定するキーです。
     */
    public static final String PARAM_KEY = "E_EIGYO_BO_KEY";

    /**
     * 処理対象県域支店コードです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店コードリストです。
     */
    private List eigyoCdList;

    /**
     * <p>[概 要] 処理対象県域支店コードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理対象県域支店コード
     */
    public int getEigyoCd() {
        return eigyoCd;
    }
    /**
     * <p>[概 要] 処理対象県域支店コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 処理対象県域支店コード
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }
    /**
     * <p>[概 要] 県域支店コードリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店リスト
     */
    public List getEigyoCdList() {
        return eigyoCdList;
    }
    /**
     * <p>[概 要] 県域支店コードリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCdList 県域支店リスト
     */
    public void setEigyoCdList(List newEigyoCdList) {
        eigyoCdList = newEigyoCdList;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("eigyoCdList = ").append(eigyoCdList.toString());
        sb.append(", eigyoCd = ").append(eigyoCd);
        return sb.toString();
    }

}

/*
 * $Log: EEigyoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
