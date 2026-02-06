package jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 発生状況一覧要求電文クラスです。</p>
 * <p>[詳 細] 発生状況一覧の要求のためのＣＳ電文クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/6 CWK2-0225 PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武藤 達彦
 * @author 2006/3/6 橋本 浩一 CWK2-0225 PT バグ修正
 */
public class GenSttnListReqMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenSttnListReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * フィルタ情報取得電文ＩＤです。（発生系、ビル状況一覧で使用します）
     */
    public static final String GEN_STTN_LIST_FILTER_MESSAGE_ID = "BA06001";

    // CWK2-0225 PT 修正開始
    // /**
    //  * 東OPC激甚フラグです。
    //  */
    // private int eastSvreFlag;
    //
    // /**
    //  * 西OPC激甚フラグです。
    //  */
    // private int westSvreFlag;
    //
    // /**
    //  * <p>[概 要] 東OPC激甚フラグを返します。</p>
    //  * <p>[詳 細] 特にありません。</p>
    //  * <p>[備 考] 特にありません。</p>
    //  * @return 東OPC激甚フラグ
    //  */
    // public int getEastSvreFlag() {
    //     return eastSvreFlag;
    // }
    //
    // /**
    //  * <p>[概 要] 東OPC激甚フラグを設定します。</p>
    //  * <p>[詳 細] 特にありません。</p>
    //  * <p>[備 考] 特にありません。</p>
    //  * @param newEastSvreFlag 東OPC激甚フラグ
    //  */
    // public void setEastSvreFlag(int newEastSvreFlag) {
    //     eastSvreFlag = newEastSvreFlag;
    // }
    //
    // /**
    //  * <p>[概 要] 西OPC激甚フラグを返します。</p>
    //  * <p>[詳 細] 特にありません。</p>
    //  * <p>[備 考] 特にありません。</p>
    //  * @return 西OPC激甚フラグ
    //  */
    // public int getWestSvreFlag() {
    //     return westSvreFlag;
    // }
    //
    // /**
    //  * <p>[概 要] 西OPC激甚フラグを設定します。</p>
    //  * <p>[詳 細] 特にありません。</p>
    //  * <p>[備 考] 特にありません。</p>
    //  * @param newWestSvreFlag 西OPC激甚フラグ
    //  */
    // public void setWestSvreFlag(int newWestSvreFlag) {
    //     westSvreFlag = newWestSvreFlag;
    // }
    /**
     * 東西２アクセスかどうかのフラグです。
     */
    private boolean twoAccessFlag;

    /**
     * <p>[概 要] 東西２アクセスかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西２アクセスの場合は true、そうでなければ false
     */
    public boolean getTwoAccessFlag() {
        return twoAccessFlag;
    }

    /**
     * <p>[概 要] 東西２アクセスかどうかを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTwoAccessFlag 東西２アクセスかどうか
     */
    public void setTwoAccessFlag(boolean newTwoAccessFlag) {
        twoAccessFlag = newTwoAccessFlag;
    }
    // CWK2-0225 PT 修正終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // 共通項目系ダンプ
        sb.append(super.toString());
        // CWK2-0225 PT 修正開始
        // sb.append(", eastSvreFlag = ");
        // sb.append(eastSvreFlag);
        // sb.append(", westSvreFlag = ");
        // sb.append(westSvreFlag);
        sb.append(", twoAccessFlag = ");
        // CWK2-0225 PT 修正終了
        sb.append(twoAccessFlag);

        return sb.toString();
    }
}

/*
 * $Log: GenSttnListReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */