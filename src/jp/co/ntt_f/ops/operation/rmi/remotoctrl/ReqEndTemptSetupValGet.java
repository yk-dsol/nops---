package jp.co.ntt_f.ops.operation.rmi.remotoctrl;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;


/**
 * <p>[概 要] 温度設定値取得終了要求パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class ReqEndTemptSetupValGet extends AbstractRmiRequestMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqEndTemptSetupValGet.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 温度情報グループＩＤです。
     */
    private String ondgId;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReqEndTemptSetupValGet() {

    }


    /**
     * <p>[概 要] 温度情報グループＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度情報グループＩＤ
     */
    public String getOndgId() {

        return ondgId;
    }


    /**
     * <p>[概 要] 温度情報グループＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndgId 温度情報グループＩＤ
     */
    public void setOndgId(String newOndgId) {

        ondgId = newOndgId;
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
        sb.append(", ondgId = ");
        sb.append(ondgId);
        return new String(sb);
    }
}

/*
 * $Log: ReqEndTemptSetupValGet.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */