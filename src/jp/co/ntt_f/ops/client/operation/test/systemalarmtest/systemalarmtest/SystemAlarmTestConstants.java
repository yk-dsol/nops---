package jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest;

import java.awt.Color;

// v3_2-365 追加行
import jp.co.ntt_f.ops.client.base.util.ClientUtil;

/**
 * <p>[概 要] システム警報試験で利用する定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/11/08 v3_1-56,v3_2-365 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2007/11/08 原口 雅則 v3_1-56,v3_2-365 変更
 */
public final class SystemAlarmTestConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    //**** 文字表示色 ****

    /**
     * デフォルトの文字色（黒色）です。
     */
    public static final Color CHAR_BASE = new Color(0, 0, 0);

    /**
     * SMJ用赤色です。
     */
    public static final Color CHAR_SMJ = new Color(255, 0, 0);

    /**
     * MJ用赤色です。
     */
    public static final Color CHAR_MJ = new Color(255, 0, 0);

    /**
     * 異常用赤色です。
     */
    public static final Color CHAR_TRBL = new Color(255, 0, 0);

    /**
     * MN用黄色です。
     */
    public static final Color CHAR_MN = new Color(255, 200, 0);

    /**
     * 停電用緑色です。
     */
    public static final Color CHAR_POWERFAIL = new Color(0, 216, 0);

    /**
     * 試験実施中用赤色です。
     */
    public static final Color CHAR_DURING_SIKEN = new Color(255, 0, 0);

    /**
     * 試験実施日時（今回）用青色です。
     */
    public static final Color CHAR_SIKEN_MDT = new Color(0, 0, 255);


    //**** テーブルカラムのインデックス ****

    /**
     * 選択カラムのインデックスです。
     */
    // v3_2-365 変更行
    //public static final int INDEX_SELECT = 0;
    static final int INDEX_SELECT = 0;

    /**
     * ビルカラムのインデックスです。
     */
    // v3_2-365 変更行
    //public static final int INDEX_BILL = 1;
    static final int INDEX_BILL = 1;

    // v3_2-365 追加開始
    /**
     * ビル特異情報です。
     */
    static final int INDEX_TOKUI_BILL = 2;
    // v3_2-365 追加終了

    /**
     * フロアカラムのインデックスです。
     */
    // v3_2-365 変更行
    //public static final int INDEX_FLOOR = 2;
    static final int INDEX_FLOOR = 3;

    /**
     * 設備・号器カラムのインデックスです。
     */
    // v3_2-365 変更行
    //public static final int INDEX_EQUIPGOKI = 3;
    static final int INDEX_EQUIPGOKI = 4;

    /**
     * 試験結果（Ｍ系）カラムのインデックスです。
     */
    // v3_2-365 変更行
    //public static final int INDEX_SIKENKM = 4;
    static final int INDEX_SIKENKM = 5;

    // v3_2-365 追加開始
    /**
     * Ｍ系（ＲＥ）特異情報です。
     */
    static final int INDEX_TOKUI_M_KEI = 6;
    // v3_2-365 追加終了

    /**
     * 試験結果（Ｂ系）カラムのインデックスです。
     */
    // v3_2-365 変更行
    //public static final int INDEX_SIKENKB = 5;
    static final int INDEX_SIKENKB = 7;

    // v3_2-365 追加開始
    /**
     * Ｂ系（ＳＩＲＵ）特異情報です。
     */
    static final int INDEX_TOKUI_B_KEI = 8;
    // v3_2-365 追加終了

    /**
     * 発生中警報（Ｍ系・ＳＭＪ）カラムのインデックスです。
     */
    // v3_2-365 変更行
    //public static final int INDEX_KEIHOSMJM = 6;
    static final int INDEX_KEIHOSMJM = 9;

    /**
     * 発生中警報（Ｍ系・ＭＪ）カラムのインデックスです。
     */
    // v3_2-365 変更行
    //public static final int INDEX_KEIHOMJM = 7;
    static final int INDEX_KEIHOMJM = 10;

    /**
     * 発生中警報（Ｍ系・停電）カラムのインデックスです。
     */
    // v3_2-365 変更行
    //public static final int INDEX_KEIHOTEIM = 8;
    static final int INDEX_KEIHOTEIM = 11;

    /**
     * 発生中警報（Ｍ系・ＭＮ）カラムのインデックスです。
     */
    // v3_2-365 変更行
    //public static final int INDEX_KEIHOMNM = 9;
    static final int INDEX_KEIHOMNM = 12;

    /**
     * 発生中警報（Ｂ系・ＭＪ）カラムのインデックスです。
     */
    // v3_2-365 変更行
    //public static final int INDEX_KEIHOMJB = 10;
    static final int INDEX_KEIHOMJB = 13;

    /**
     * 発生中警報（Ｂ系・ＭＮ）カラムのインデックスです。
     */
    // v3_2-365 変更行
    //public static final int INDEX_KEIHOMNB = 11;
    static final int INDEX_KEIHOMNB = 14;

    /**
     * 試験状態カラムのインデックスです。
     */
    // v3_2-365 変更行
    //public static final int INDEX_SKNJIS = 12;
    static final int INDEX_SKNJIS = 15;

    /**
     * 試験実施日時カラムのインデックスです。
     */
    // v3_2-365 変更行
    //public static final int INDEX_SIKENMDT = 13;
    static final int INDEX_SIKENMDT = 16;

    // v3_1-56 追加開始
    /**
     * TBSE-B情報ファイルのヘッダです。
     */
    static final String TBSE_B_FILE_HEADER = "エリア,県域支店,サービスセンタ,ビル,CTALCE,Ｂ系ビル,MJ受信日時,MN受信日時";

    /**
     * TBSE-B情報ファイルのインデックス（エリア）です。
     */
    static final int TBSE_B_FILE_INDEX_SITEN = 0;

    /**
     * TBSE-B情報ファイルのインデックス（県域支店）です。
     */
    static final int TBSE_B_FILE_INDEX_EIGYO = 1;

    /**
     * TBSE-B情報ファイルのインデックス（サービスセンタ）です。
     */
    static final int TBSE_B_FILE_INDEX_SC = 2;

    /**
     * TBSE-B情報ファイルのインデックス（ビル）です。
     */
    static final int TBSE_B_FILE_INDEX_BILL = 3;

    /**
     * TBSE-B情報ファイルのインデックス（CTALCE）です。
     */
    static final int TBSE_B_FILE_INDEX_CTALCE = 4;

    /**
     * TBSE-B情報ファイルのインデックス（Ｂ系ビル）です。
     */
    static final int TBSE_B_FILE_INDEX_BILL_BKEI = 5;

    /**
     * TBSE-B情報ファイルのインデックス（MJ受信日時）です。
     */
    static final int TBSE_B_FILE_INDEX_RECEIVE_MJ = 6;

    /**
     * TBSE-B情報ファイルのインデックス（MN受信日時）です。
     */
    static final int TBSE_B_FILE_INDEX_RECEIVE_MN = 7;

    /**
     * TBSE-B情報ファイルの格納フォルダ取得キーです。
     */
    static final String TBSE_B_FILE_DIRECTORY = "directory";

    /**
     * 警報通知有りの文字列（上段）です。
     */
    static final String MESSAGE_ALARM_NOTICE_UPPER = "警報通知";

    /**
     * 警報通知有りの文字列（下段）です。
     */
    static final String MESSAGE_ALARM_NOTICE_LOWER = "有り　　";
    // v3_1-56 追加終了

    // v3_2-365 追加開始
    /**
     * 特異情報有りの場合のツールチップの文言です。
     */
    static final String TOOLTIPTEXT_TOKUI_ARI = ClientUtil.TOOL_TIP_HEAD_TEXT
                                                + "特異情報有り"
                                                + ClientUtil.TOOL_TIP_FOOT_TEXT;
    // v3_2-365 追加終了

    // v3_1-56 追加開始
    //**** メッセージＩＤ ****
    /**
     * システム警報試験対象データが０件の場合のメッセージＩＤです。
     */
    static final String MESSAGE_ID_NO_DATA = "CE01002";

    /**
     * ファイルが存在しない場合のメッセージＩＤです。
     */
    static final String MESSAGE_ID_FILE_NOT_FOUND = "CZ00021";

    /**
     * ファイルフォーマットエラーの場合のメッセージＩＤです。
     */
    static final String MESSAGE_ID_FILE_FORMAT_ERROR = "CZ00024";

    /**
     * ファイル出力に失敗した際に使用するメッセージＩＤです。
     */
    static final String MESSAGE_ID_OUTPUT_ERROR = "CZ00112";

    /**
     * 日付が未入力の場合のメッセージＩＤです。
     */
    static final String MESSAGE_ID_NO_INPUT = "CZ00001";

    /**
     * フォルダが存在しない場合のメッセージＩＤです。
     */
    static final String MESSAGE_ID_DIRECTORY_NOT_EXISTS = "CE01013";

    /**
     * クリアボタン押下時のメッセージＩＤです。
     */
    static final String MESSAGE_ID_CLEAR = "CE01014";

    /**
     * 日付が有効範囲外の場合のメッセージＩＤです。
     */
    static final String MESSAGE_ID_OUT_OF_RANGE = "CE01015";

    /**
     * 激甚切り戻し中の場合のメッセージＩＤです。
     */
    static final String MESSAGE_ID_GEKIJIN_RETURN = "CE01016";
    // v3_1-56 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SystemAlarmTestConstants() {
    }

}

/*
 * $Log: SystemAlarmTestConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
