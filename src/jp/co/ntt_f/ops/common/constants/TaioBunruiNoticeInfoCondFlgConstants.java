
package jp.co.ntt_f.ops.common.constants;

import java.math.BigDecimal;

/**
 * <p>[概 要] 対応分類条件に関する定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変－このクラスのインスタンスは定数として扱えます。
 *            外部での同期の必要ありません。</p>
 * <p>[環 境] JavaSE8, Raspberry1.4.1</p>
 * <p>[履 歴] 2008/01/11 v3_2-35 新規<br>
 *            2020/08/18 CWIII-1489 対応</p>
 * <p>Copyright(c) 2008,2020 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/11 井堀 亮佑 初版
 * @author 2020/08/18 鈴木 蒼也 CWIII-1489 対応
 */
public final class TaioBunruiNoticeInfoCondFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaioBunruiNoticeInfoCondFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * アラーム設定の条件区分が共通を示す定数です。
     */
    public static final int JOKEN_KBN_COMMON = 0;

    /**
     * アラーム設定の条件区分がビル別を示す定数です。
     */
    public static final int JOKEN_KBN_BILL = 1;

    /**
     * アラーム設定の条件区分が装置別を示す定数です。
     */
    public static final int JOKEN_KBN_SOTI = 2;

    /**
     * アラーム設定の条件区分が対応分類指定を示す定数です。
     */
    public static final int JOKEN_KBN_SUPPORT = 3;

    /**
     * ビル資産管理会社ＣＤ（ウィザード条件設定）が指定されていない事を示す定数です。
     */
    public static final int WIZ_SISNKAI_BILL_CDW = 999;

    /**
     * 装置資産管理会社ＣＤ（ウィザード条件設定）が指定されていない事を示す定数です。
     */
    public static final int WIZ_SISNKAI_SOT_CDW = 999;

    /**
     * 装置群ＣＤ（ウィザード条件設定）が指定されていない事を示す定数です。（BigDecimal型）
     */
    public static final BigDecimal WIZ_SOTIGN_CDW = new BigDecimal("999");

    /**
     * 装置群ＣＤ（ウィザード条件設定）が指定されていない事を示す定数です。（int型）
     */
    public static final int WIZ_SOTIGN_CDW_INT = 999;

    /**
     * 装置種別群ＣＤ（ウィザード条件設定）が指定されていない事を示す定数です。（BigDecimal型）
     */
    public static final BigDecimal WIZ_SOTISBT_CDW = new BigDecimal("9999");

    /**
     * 装置種別群ＣＤ（ウィザード条件設定）が指定されていない事を示す定数です。（int型）
     */
    public static final int WIZ_SOTISBT_CDW_INT = 9999;

    /**
     * ビルＩＤ（ウィザード条件設定）が指定されていない事を示す定数です。
     */
    public static final String WIZ_BILL_IDW
                        = "999999999999999999999999999999999";

    /**
     * 監視装置ＩＤ（ウィザード条件設定）が指定されていない事を示す定数です。
     */
    public static final String WIZ_SOTI_IDW
                        = "999999999999999999999999999999999";

    /**
     * 警報種別ＣＤ（ウィザード条件設定）が指定されていない事を示す定数です。
     */
    public static final int WIZ_KEIHOUSBT_CDW = 9999;

    /**
     * 警報内容ＣＤ（ウィザード条件設定）が指定されていない事を示す定数です。
     */
    public static final int WIZ_KEIHOU_CDW = 999999;

    /**
     * 警報識別ＣＤ（ウィザード条件設定）が指定されていない事を示す定数です。
     */

    public static final int WIZ_KEIHO_SIBT_CDW = 99;

    /**
     * 警報識別詳細ＣＤ（ウィザード条件設定）が指定されていない事を示す定数です。
     */
    public static final int WIZ_KEIHO_SIST_CDW = 999;

    /**
     * 対応分類ＣＤ（ウィザード条件設定）が指定されていない事を示す定数です。
     */
    //CWIII-1489 変更行
    //public static final int WIZ_TAIOUBUNRUI_CDW = 9999;
    public static final int WIZ_TAIOUBUNRUI_CDW = 99999;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TaioBunruiNoticeInfoCondFlgConstants() {
    }
}

/*
 * $Log: TaioBunruiNoticeInfoCondFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
