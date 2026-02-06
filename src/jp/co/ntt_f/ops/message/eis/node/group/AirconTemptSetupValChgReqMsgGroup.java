package jp.co.ntt_f.ops.message.eis.node.group;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.message.eis.common.items.UnitNo;
import jp.co.ntt_f.ops.message.eis.common.items.OndoSet;

/**
 * <p>[概 要] 空調温度設定値変更要求電文繰り返し部を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public class AirconTemptSetupValChgReqMsgGroup extends AbstractCompositeItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupValChgReqMsgGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Null オブジェクトです。
     */
    public static final AirconTemptSetupValChgReqMsgGroup NULL
                                            = new AirconTemptSetupValChgReqMsgGroup();

    /**
     * ユニット番号です。
     */
    private UnitNo unitNo = UnitNo.NULL;

    /**
     * 温度設定値です。
     */
    private OndoSet ondoSet = OndoSet.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AirconTemptSetupValChgReqMsgGroup() {
    }

    /**
     * <p>[概 要] ユニット番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット番号
     */
    public UnitNo getUnitNo() {
        return unitNo;
    }

    /**
     * <p>[概 要] ユニット番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitNo ユニット番号
     */
    public void setUnitNo(UnitNo newUnitNo) {
        unitNo = newUnitNo;
    }

    /**
     * <p>[概 要] 温度設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度設定値
     */
    public OndoSet getOndoSet() {
        return ondoSet;
    }

    /**
     * <p>[概 要] 温度設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSet 温度設定値
     */
    public void setOndoSet(OndoSet newOndoSet) {
        ondoSet = newOndoSet;
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractCompositeItem newInstance() {
        return new AirconTemptSetupValChgReqMsgGroup();
    }

    /**
     * <p>[概 要] この電文項目オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文項目オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {
        return new IEisMessageItem[] {
             unitNo,
             ondoSet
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

        unitNo = (UnitNo) items[0];
        ondoSet = (OndoSet) items[1];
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
        sb.append("unitNo = ");
        sb.append(unitNo);
        sb.append(", ondoSet = ");
        sb.append(ondoSet);
        sb.append("}");

        return new String(sb);

    }
}

/*
 * $Log: AirconTemptSetupValChgReqMsgGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
