package jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] ビル削除要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @see AbstractCsMessage
 */
public final class DeleteBuildingRequestBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DeleteBuildingRequestBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビル削除要求電文の電文IDです。
     */
    public static final String MESSAGE_ID = "AB0031";

    /**
     * 削除対象ビルID格納リストです。
     */
    private List delBuildingList;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DeleteBuildingRequestBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] 削除対象ビルID格納リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除対象ビルID格納リスト
     */
    public List getDelBuildingList() {
        return delBuildingList;
    }

    /**
     * <p>[概 要] 削除対象ビルID格納リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelBuildingList 削除対象ビルID格納リスト
     */
    public void setDelBuildingList(List newDelBuildingList) {
        delBuildingList = newDelBuildingList;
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
        sb.append(", delBuildingList = {");
        for (int i = 0; i < delBuildingList.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append((String)delBuildingList.get(i));
        }
        sb.append("}");

        return new String(sb);

    }

}

/*
 * $Log: DeleteBuildingRequestBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */