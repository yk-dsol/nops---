package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;

import java.text.DateFormat;
import java.util.Locale;
import javax.swing.JPanel;

/**
 * <p>[概 要]デフォルトの日付フォーマット</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境]JDK 21.0.8</p>
 * <p>Copyright(c) 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>[履 歴] 2026/02/10 松山勝彦 IV-V1-2-1新規
 * @author 2026/02/10 松山勝彦 IV-V1-2-1 初版
 */
public class PopupCalendar extends JPanel {
    public static final int DATE = 2;

    /**
     * <p>[概 要] デフォルトの日付フォーマットを取得する</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 日付フォーマット
     */
    public static DateFormat getDefaultDateFormat() {
        return DateFormat.getDateInstance(DateFormat.SHORT, Locale.getDefault());

    }

}
