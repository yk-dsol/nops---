package jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] マクロ警報条件表示の結果電文クラスです。</p>
 * <p>[詳 細] マクロ警報条件表示の結果のためのＣＳ電文クラスです。
 *            マクロ警報条件表示の結果がこのクラスを通じてサーバ側へ渡されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class MacroAlarmCondDispBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroAlarmCondDispBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * マクロ警報情報です。
     */
    private MacroAlarmGenCondBO macroAlarmBO;

    /**
     * マクロ警報発生条件のリストです。
     */
    private List macroAlarmGenCondBO = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MacroAlarmCondDispBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public MacroAlarmCondDispBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] マクロ警報情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacroAlarmBO マクロ警報情報
     */
    public void setMacroAlarmBO(MacroAlarmGenCondBO newMacroAlarmBO) {
        macroAlarmBO = newMacroAlarmBO;
    }

    /**
     * <p>[概 要]マクロ警報情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロ警報情報
     */
    public MacroAlarmGenCondBO getMacroAlarmBO() {
        return macroAlarmBO;
    }

    /**
     * <p>[概 要] マクロ警報発生条件のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacroAlarmGenCondBO マクロ警報発生条件のリスト
     */
    public void setMacroAlarmGenCondList(List newMacroAlarmGenCondBO) {
        macroAlarmGenCondBO = newMacroAlarmGenCondBO;
    }

    /**
     * <p>[概 要]マクロ警報発生条件のリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロ警報発生条件のリスト
     */
    public List getMacroAlarmGenCondList() {
        return macroAlarmGenCondBO;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", macroAlarmBO = {");
        sb.append(macroAlarmBO);
        sb.append("}");
        sb.append(", macroAlarmGenCondBO = {");
        int size = macroAlarmGenCondBO.size();
        for (int i = 0; i < size; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(macroAlarmGenCondBO.get(i)).toString();
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: MacroAlarmCondDispBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */