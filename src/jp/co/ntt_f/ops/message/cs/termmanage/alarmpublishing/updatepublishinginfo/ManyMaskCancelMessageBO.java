package jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.updatepublishinginfo;

import java.util.List;
import java.util.ArrayList;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 多発警報設定解除電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractCsMessage
 */
public final class ManyMaskCancelMessageBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyMaskCancelMessageBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 多発警報設定解除電文のメッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0040";

    /**
     * 多発警報設定解除リストです。
     */
    private List manyMaskCancelList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ManyMaskCancelMessageBO() {
        setMessageId(MESSAGE_ID);
    }


    /**
     * <p>[概 要] 多発警報設定解除リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 多発警報設定解除リスト
     */
    public List getManyMaskCancelList() {
        return manyMaskCancelList;
    }

    /**
     * <p>[概 要] 多発警報設定解除リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newManyMaskCancelList 多発警報設定解除リスト
     */
    public void setDetailList(List newManyMaskCancelList) {
        manyMaskCancelList = newManyMaskCancelList;
    }

    /**
     * <p>[概 要] 多発警報設定解除リストに多発警報設定解除情報を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 多発警報設定解除情報
     */
    public void addDetailList(ManyMaskCancelBO bo) {
        manyMaskCancelList.add(bo);
    }


    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append(super.toString());
        sb.append(", manyMaskCancelList = {");
        int len = manyMaskCancelList.size();
        for (int i = 0; i < len; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(manyMaskCancelList.get(i)).toString();
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: ManyMaskCancelMessageBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */