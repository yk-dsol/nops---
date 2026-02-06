package jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 初期ロードビル終了電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/03/22 CW22-0154 SIバグ修正。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2007/03/22 山田 直樹 CW22-0154 SIバグ修正
 * @see AbstractCsMessage
 */
public final class InitialLoadingBuildingEndBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitialLoadingBuildingEndBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 初期ロードビル終了の電文IDです。
     */
    public static final String MESSAGE_ID = "AB0042";

    //CW22-0154 SI追加開始
    /**
     * 電文種別です。
     */
    private int messageKind = NullValueConstants.INT_NULL;
    //CW22-0154 SI追加終了

    /**
     * 初期ロード終了対象ビルID格納リストです。
     */
    private List endBuildingList;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public InitialLoadingBuildingEndBO() {
        super();
        setMessageId(MESSAGE_ID);
    }
    //CW22-0154 SI追加開始
    /**
     * <p>[概 要] 電文種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文種別
     */
    public int getMessageKind() {
        return messageKind;
    }

    /**
     * <p>[概 要] 電文種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageKind 電文種別
     */
    public void setMessageKind(int newMessageKind) {
        messageKind = newMessageKind;
    }
    //CW22-0154 SI追加終了

    /**
     * <p>[概 要] 初期ロード終了対象ビルID格納リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期ロード終了対象ビルID格納リスト
     */
    public List getEndBuildingList() {
        return endBuildingList;
    }

    /**
     * <p>[概 要] 初期ロード終了対象ビルID格納リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEndBuildingList 初期ロード終了対象ビルID格納リスト
     */
    public void setEndBuildingList(List newEndBuildingList) {
        endBuildingList = newEndBuildingList;
    }

    /**
     * <p>[概 要] このオブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return オブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        //CW22-0154 SI追加開始
        sb.append(", messageKind = ");
        sb.append(messageKind);
        //CW22-0154 SI追加終了
        sb.append(", endBuildingList = {");
        for (int i = 0; i < endBuildingList.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append((String)endBuildingList.get(i));
        }
        sb.append("}");

        return new String(sb);

    }

}

/*
 * $Log: InitialLoadingBuildingEndBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
