package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatsel;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;


/**
 * <p>[概 要] 削除対象フラグ更新結果電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class DelTaishoFlgUpdRsltMsgBO extends AbstractEquipStatSelResponseMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DelTaishoFlgUpdRsltMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 初期情報取得要求電文
     */
    DelTaishoFlgUpdRsltMsgBO(AbstractCsMessage requestMessage) {

        super(requestMessage);

    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());

        return sb.toString();
    }
}

/*
 * $Log: DelTaishoFlgUpdRsltMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */