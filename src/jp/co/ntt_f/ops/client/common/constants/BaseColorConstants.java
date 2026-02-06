package jp.co.ntt_f.ops.client.common.constants;

import java.awt.Color;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import jp.co.ntt_f.ops.client.common.util.misc.ColorUtil;

/**
 * <p>[概 要] 基本色情報を定義するクラスです。</p>
 * <p>[詳 細] 基盤の画面表示で使用する前景色及び背景色を定義します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスはインスタンス化できません。
 *            また、このクラスに定義される定数も全て不変です。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2007/01/15 v2_2-52 変更</p>
 * <p>[履 歴] 2017/06/01 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 西村 正英
 * @author 2007/01/15 重井 真 v2_2-52 変更
 * @author 2017/06/01 土屋 裕児  III-V1-5-1 変更
 */
public final class BaseColorConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseColorConstants.java,v 1.3 2017/06/14 04:42:11 y-tuchiya Exp $";

    /**
     * 基本色情報のデフォルト値を格納するマップです。
     */
    private static final Map DEFAULT_COLORS;

    // static initializerによる基本色情報のデフォルト値定義。
    // このクラスに基本色情報を追加する場合は、デフォルト値の定義も
    // 漏れなく行わなければならない
    static {

        Map defaultColors = new HashMap();

        // 基本色情報のデフォルト値を定義する
        defaultColors.put("BACK_WIDGETS", new Color(216, 216, 191));
        defaultColors.put("FORE_WIDGETS", new Color(0, 0, 0));
        defaultColors.put("BACK_WIDGETS_FIELD", new Color(233, 247, 255));
        defaultColors.put("BACK_WIDGETS_ENABLEDFIELD", new Color(236, 233, 216));
        defaultColors.put("BACK_WIDGETS_EDITABLEFIELD", new Color(191, 216, 216));
        defaultColors.put("BACK_TABLE_CELL", new Color(239, 238, 183));
        defaultColors.put("BACK_TABLE_COLUMN", new Color(205, 205, 205));
        defaultColors.put("FORE_TABLE_COLUMN", new Color(0, 0, 0));
        // III-V1-5-1 追加行
        defaultColors.put("SWITCH_SITE_BACK_WIDGETS", new Color(204, 0, 0));

        DEFAULT_COLORS = Collections.unmodifiableMap(defaultColors);

    }

    /**
     * 基本色情報設定ファイルに定義された基本色情報を格納します。
     */
    private static final Map BASE_COLORS
        = ColorUtil.createColorConfigMap("BaseColorConstants", "基本", DEFAULT_COLORS);

    /**
     * ウィンドウの背景色です。
     */
    public static final Color BACK_WIDGETS = (Color)BASE_COLORS.get("BACK_WIDGETS");

    /**
     * ウィンドウの前景色です。
     */
    public static final Color FORE_WIDGETS = (Color)BASE_COLORS.get("FORE_WIDGETS");

    /**
     * 入力可能かつ有効なフィールドの背景色です。
     */
    public static final Color BACK_WIDGETS_FIELD = (Color)BASE_COLORS.get("BACK_WIDGETS_FIELD");

    /**
     * 無効なフィールドの背景色です。
     */
    public static final Color BACK_WIDGETS_ENABLEDFIELD = (Color)BASE_COLORS.get("BACK_WIDGETS_ENABLEDFIELD");

    /**
     * 入力不可かつ無効なフィールドの背景色です。
     */
    public static final Color BACK_WIDGETS_EDITABLEFIELD = (Color)BASE_COLORS.get("BACK_WIDGETS_EDITABLEFIELD");

    /**
     * スプレッドシートデータ行の背景色です。
     */
    public static final Color BACK_TABLE_CELL = (Color)BASE_COLORS.get("BACK_TABLE_CELL");

    /**
     * スプレッドシートタイトル行の背景色です。
     */
    public static final Color BACK_TABLE_COLUMN = (Color)BASE_COLORS.get("BACK_TABLE_COLUMN");

    /**
     * スプレッドシートタイトル行の前景色です。
     */
    public static final Color FORE_TABLE_COLUMN = (Color)BASE_COLORS.get("FORE_TABLE_COLUMN");
    
    // III-V1-5-1 追加開始
    /**
     * サイト切替/切戻画面のウィンドウの背景色です。
     */
    public static final Color SWITCH_SITE_BACK_WIDGETS = (Color)BASE_COLORS.get("SWITCH_SITE_BACK_WIDGETS");
    // III-V1-5-1 追加終了
    
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private BaseColorConstants() {
    }

}

/*
 * $Log: BaseColorConstants.java,v $
 * Revision 1.3  2017/06/14 04:42:11  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コメント反映(ログ、ダイアログは除く)
 *
 */
