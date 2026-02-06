package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.equipstatsel;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] スナップグループ管理の取得の１レコードを表すクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class DelTaishoFlgGetRsltBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DelTaishoFlgGetRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 削除対象フラグです。
     */
    private int delTaishoFlg;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DelTaishoFlgGetRsltBO() {

    }


    /**
     * <p>[概 要] 削除対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除対象フラグ
     */
    public int getDelTaishoFlg() {

        return delTaishoFlg;
    }


    /**
     * <p>[概 要] 削除対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelTaishoFlg 削除対象フラグ
     */
    public void setDelTaishoFlg(BigDecimal newDelTaishoFlg) {

        if (newDelTaishoFlg != null) {
            this.delTaishoFlg = newDelTaishoFlg.intValue();
        } else {
            this.delTaishoFlg = NullValueConstants.INT_NULL;
        }
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのレコードの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        // 削除対象フラグ
        sb.append("delTaishoFlg = ");
        sb.append(delTaishoFlg);

        return new String(sb);
    }
}


/*
 * $Log: DelTaishoFlgGetRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */