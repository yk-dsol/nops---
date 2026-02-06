package jp.co.ntt_f.ops.client.common.constants;


/**
 * <p>[概 要] ダイアログを生成又は使用する際に必要な定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスはインスタンス化できません。
 *            また、このクラスに定義される定数も全て不変です。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/21 v2_2-50 修正。</p>
 * <p>[履 歴] 2017/06/01 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 西村 正英
 * @author 田中 正晃
 * @author 2017/06/01 土屋 裕児  III-V1-5-1 変更
 */
public final class DialogConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DialogConstants.java,v 1.2 2017/06/05 06:54:47 y-tuchiya Exp $";

    /**
     * 選択されたボタンが「OK ボタン」であることを示します。
     */
    public static final int OK_OPTION = 0;

    /**
     * 選択されたボタンが「YES ボタン」であることを示します。
     */
    public static final int YES_OPTION = 1;

    /**
     * 選択されたボタンが「NO ボタン」であることを示します。
     */
    public static final int NO_OPTION = 2;

    // v2_2-50 追加開始
    /**
     * 選択されたボタンが「CANCEL ボタン」であることを示します。
     */
    public static final int CANCEL_OPTION = 3;
    // v2_2-50 追加終了

    /**
     * ボタン種別が「OK ボタン」であることを示します。
     */
    public static final int BUTTON_KIND_OK = 0;

    /**
     * ボタン種別が「YES/NO ボタン」であることを示します。
     */
    public static final int BUTTON_KIND_YESNO = 1;

    /**
     * ボタン種別が「ボタン無し」であることを示します。
     */
    public static final int BUTTON_KIND_NOTHING = 2;

    // v2_2-50 追加開始
    /**
     * ボタン種別が「OK/CANCEL ボタン」であることを示します。
     */
    public static final int BUTTON_KIND_OKCANCEL = 3;
    // v2_2-50 追加終了

    /**
     * メッセージ種別が「エラー」であることを示します。
     */
    public static final int MESSAGE_KIND_ERROR = 0;

    /**
     * メッセージ種別が「案内」であることを示します。
     */
    public static final int MESSAGE_KIND_INFORMATION = 1;

    /**
     * メッセージ種別が「警告」であることを示します。
     */
    public static final int MESSAGE_KIND_WARNING = 2;

    /**
     * メッセージ種別が「確認」であることを示します。
     */
    public static final int MESSAGE_KIND_QUESTION = 3;

    /**
     * メッセージ種別が「処理中」であることを示します。
     */
    public static final int MESSAGE_KIND_PROCESS = 4;

    /**
     * メッセージ種別が「メッセージ無し」であることを示します。
     */
    public static final int MESSAGE_KIND_NOTHING = 5;
    
    // III-V1-5-1 変更開始
    /**
     * タイトルで使用するヘッダ文字列です。
     */
//    public static final String TITLE_HEAD = "設備監視システム";
    public static final String TITLE_HEAD = "通信ビル監視システム";
    // III-V1-5-1 変更終了

    /**
     * エラーアイコンのファイル名です。
     */
    public static final String ICON_ERROR = "ErrorIcon.gif";

    /**
     * 案内アイコンのファイル名です。
     */
    public static final String ICON_INFORMATION = "InformationIcon.gif";

    /**
     * 警告アイコンのファイル名です。
     */
    public static final String ICON_WARNING = "WarningIcon.gif";

    /**
     * 確認アイコンのファイル名です。
     */
    public static final String ICON_QUESTION = "QuestionIcon.gif";

    /**
     * 処理中アイコンのファイル名です。
     */
    public static final String ICON_PROCESS = "ProcessIcon.gif";

    /**
     * OK ボタンのテキストです。
     */
    public static final String BUTTON_TEXT_OK = "ＯＫ";

    /**
     * YES ボタンのテキストです。
     */
    public static final String BUTTON_TEXT_YES = "はい";

    /**
     * NO ボタンのテキストです。
     */
    public static final String BUTTON_TEXT_NO = "いいえ";

    /**
     * CANCEL ボタンのテキストです。
     */
    public static final String BUTTON_TEXT_CANCEL = "CANCEL";

    // v2_2-50 追加開始
    /**
     * キャンセル ボタンのテキストです。
     */
    public static final String BUTTON_TEXT_CANCEL2 = "キャンセル";
    // v2_2-50 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private DialogConstants() {
    }

}


/*
 * $Log: DialogConstants.java,v $
 * Revision 1.2  2017/06/05 06:54:47  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コーディング完了(ログ、ダイアログは除く)
 *
 */