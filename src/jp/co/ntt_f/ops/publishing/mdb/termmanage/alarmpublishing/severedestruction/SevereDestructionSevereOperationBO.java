package jp.co.ntt_f.ops.publishing.mdb.termmanage.alarmpublishing.severedestruction;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 激甚切替処理（激甚運用中）要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0230PT 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/4/13 大藪 有理 初版
 * @see AbstractCsMessage
 */
public final class SevereDestructionSevereOperationBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SevereDestructionSevereOperationBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 激甚切替処理（激甚運用中）要求のJMS QUEUE の JNDI名です。
     */
    public static final String QUEUE = "jms/SevereDestructionSevereOperationMDBQueue";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "JB0006";

    /**
     * 激甚状態です。
     */
    private int svreFlag = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SevereDestructionSevereOperationBO() {
        super();
        setMessageId(MESSAGE_ID);
    }


    /**
     * <p>[概 要] 激甚状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚状態
     */
     public int getSvreFlag() {
         return svreFlag;
     }

     /**
      * <p>[概 要] 激甚状態を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newSvreFlag 激甚状態
      */
     public void setSvreFlag(int newSvreFlag) {
         svreFlag = newSvreFlag;
     }

      /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");
        sb.append(super.toString());
        sb.append(", svreFlag = ");
        sb.append(svreFlag);

        return sb.toString();
    }
}

/*
 * $Log: SevereDestructionSevereOperationBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
