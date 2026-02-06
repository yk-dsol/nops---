package jp.co.ntt_f.ops.message.cs.datareflect.datareflect.datareflect;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 初期ロード対象端末データ格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 */
public final class InitLoadTermBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitLoadTermBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 端末管理IDです。
     */
    private String termId;

    /**
     * ユーザ区分CDです。
     */
    private int userkbnCd = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] 端末管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ID
     */
    public String getTermId() {
        return termId;
    }

    /**
     * <p>[概 要] 端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermId 端末管理ID
     */
    public void setTermId(String newTermId) {
        termId = newTermId;
    }

    /**
     * <p>[概 要] ユーザ区分CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分CD
     */
    public int getUserkbnCd() {
        return userkbnCd;
    }

    /**
     * <p>[概 要] ユーザ区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserkbnCd ユーザ区分CD
     */
    public void setUserkbnCd(int newUserkbnCd) {
        userkbnCd = newUserkbnCd;
    }


    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("termId = ");
        sb.append(termId);
        sb.append(", userkbnCd = ");
        sb.append(userkbnCd);

        return sb.toString();
    }
}

/*
 * $Log: InitLoadTermBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */