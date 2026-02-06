package jp.co.ntt_f.ops.message.cs.datareflect.datareflect.datareflect;

import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 初期ロード依頼電文です。</p>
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
public final class InitLoadReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitLoadReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "CL0001";

    /**
     * 初期ロード対象端末リストです。
     */
    private List initLoadTermList = new ArrayList();

    /**
     * 初期ロード対象ビルIDリストです。
     */
    private List initLoadBillIdList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public InitLoadReqBO() {
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 要求電文
     */
    public InitLoadReqBO(AbstractCsMessage message) {
        super(message);
    }


    /**
     * <p>[概 要] 初期ロード対象端末リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期ロード対象端末リスト
     */
    public List getInitLoadTermList() {
        return initLoadTermList;
    }

    /**
     * <p>[概 要] 初期ロード対象端末リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInitLoadTermList 初期ロード対象端末リスト
     */
    public void setInitLoadTermList(List newInitLoadTermList) {
        initLoadTermList = newInitLoadTermList;
    }

    /**
     * <p>[概 要] 初期ロード対象ビルIDリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期ロード対象ビルIDリスト
     */
    public List getInitLoadBillIdList() {
        return initLoadBillIdList;
    }

    /**
     * <p>[概 要] 初期ロード対象ビルIDリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInitLoadBillIdList 初期ロード対象ビルIDリスト
     */
    public void setInitLoadBillIdList(List newInitLoadBillIdList) {
        initLoadBillIdList = newInitLoadBillIdList;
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

        sb.append(", initLoadTermList = {");
        int len = initLoadTermList.size();
        for (int i = 0; i < len; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(initLoadTermList.get(i)).toString();
            sb.append("}");
        }
        sb.append("}");


        sb.append(", initLoadBillIdList = {");
        int initLoadBillIdSize = initLoadBillIdList.size();
        for (int i = 0; i < initLoadBillIdSize; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append(initLoadBillIdList.get(i)).toString();
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: InitLoadReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */