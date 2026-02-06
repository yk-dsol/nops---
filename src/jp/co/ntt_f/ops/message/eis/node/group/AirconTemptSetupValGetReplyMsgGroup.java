package jp.co.ntt_f.ops.message.eis.node.group;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.message.eis.common.items.JyotaiCd;
import jp.co.ntt_f.ops.message.eis.common.items.OndoSet;

/**
 * <p>[概 要] 空調温度設定値取得応答電文繰り返し部を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public class AirconTemptSetupValGetReplyMsgGroup extends AbstractCompositeItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupValGetReplyMsgGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Null オブジェクトです。
     */
    public static final AirconTemptSetupValGetReplyMsgGroup NULL
                                            = new AirconTemptSetupValGetReplyMsgGroup();

    /**
     * 状態情報です。
     */
    private JyotaiCd jyotaiCd = JyotaiCd.NULL;

    /**
     * 温度設定値（吸込み）です。
     */
    private OndoSet ondoSetS = OndoSet.NULL;

    /**
     * 温度設定値（吹出し）です。
     */
    private OndoSet ondoSetH = OndoSet.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AirconTemptSetupValGetReplyMsgGroup() {
    }

    /**
     * <p>[概 要] 状態情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態情報
     */
    public JyotaiCd getJyotaiCd() {
        return jyotaiCd;
    }

    /**
     * <p>[概 要] 状態情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJyotaiCd 状態情報
     */
    public void setJyotaiCd(JyotaiCd newJyotaiCd) {
        jyotaiCd = newJyotaiCd;
    }

    /**
     * <p>[概 要] 温度設定値（吸込み）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度設定値（吸込み）
     */
    public OndoSet getOndoSetS() {
        return ondoSetS;
    }

    /**
     * <p>[概 要] 温度設定値（吸込み）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSetS 温度設定値（吸込み）
     */
    public void setOndoSetS(OndoSet newOndoSetS) {
        ondoSetS = newOndoSetS;
    }

    /**
     * <p>[概 要] 温度設定値（吹出し）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度設定値（吹出し）
     */
    public OndoSet getOndoSetH() {
        return ondoSetH;
    }

    /**
     * <p>[概 要] 温度設定値（吹出し）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSetH 温度設定値（吹出し）
     */
    public void setOndoSetH(OndoSet newOndoSetH) {
        ondoSetH = newOndoSetH;
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractCompositeItem newInstance() {
        return new AirconTemptSetupValGetReplyMsgGroup();
    }

    /**
     * <p>[概 要] この電文項目オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文項目オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {
        return new IEisMessageItem[] {
             jyotaiCd,
             ondoSetS,
             ondoSetH
        };
    }

    /**
     * <p>[概 要] フォーマット情報に従って生成された電文項目オブジェクトの参照を
     *            更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     */
    protected void updateItemReferences(IEisMessageItem[] items) {

        jyotaiCd = (JyotaiCd)items[0];
        ondoSetS = (OndoSet) items[1];
        ondoSetH = (OndoSet) items[2];

    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{");
        sb.append("jyotaiCd = ");
        sb.append(jyotaiCd);
        sb.append(", ondoSetS = ");
        sb.append(ondoSetS);
        sb.append(", ondoSetH = ");
        sb.append(ondoSetH);
        sb.append("}");

        return new String(sb);

    }
}

/*
 * $Log: AirconTemptSetupValGetReplyMsgGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
