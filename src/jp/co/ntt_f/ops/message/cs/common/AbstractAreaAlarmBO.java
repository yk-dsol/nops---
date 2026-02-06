package jp.co.ntt_f.ops.message.cs.common;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 区域情報電文抽象クラスです。</p>
 * <p>[詳 細] 区域情報電文電文の親クラスとなります。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @see AbstractCsMessage
 */
public abstract class AbstractAreaAlarmBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractAreaAlarmBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビル情報格納リストです。
     */
    protected List bilInfoList = new ArrayList();

    /**
     * <p>[概 要] ビル情報格納リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報格納リスト
     */
    public List getBilInfoList() {
        return bilInfoList;
    }

    /**
     * <p>[概 要] ビル情報格納リストにビル情報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilInfoList ビル情報リスト
     */
    public void setBilInfoList(List newBilInfoList) {
        bilInfoList = newBilInfoList;
    }

    /**
     * <p>[概 要] ビル情報格納リストにビル情報を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilInfo ビル情報
     */
    public void addBilInfoList(IBilInfoBO bilInfo) {
        bilInfoList.add(bilInfo);
    }

    /**
     * <p>[概 要] ビル情報格納リストの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報格納リストの文字列表現
     */
    public String getBilListToString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", bilInfoList = {");
        for (int i = 0; i < bilInfoList.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(bilInfoList.get(i)).toString();
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();

    }

}

/*
 * $Log: AbstractAreaAlarmBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */