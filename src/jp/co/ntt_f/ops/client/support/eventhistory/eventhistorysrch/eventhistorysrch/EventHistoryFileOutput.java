package jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0040 SI4 により削除
//import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.util.CsvHelper;
import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.ntt_f.ops.client.support.eventhistory.common.EventHistoryComProcess;
import jp.co.ntt_f.ops.client.support.eventhistory.common.EventHistoryDispFormat;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.EventHistoryDispAlarmCL;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.EventHistoryDispCP;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.EventHistoryDispMultiCL;
import jp.co.ntt_f.ops.common.constants.AutoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
// CWK2-0250PT2 追加開始
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
// CWK2-0250PT2 追加終了
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
// CWK2-0040SI4 削除行
//import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0030MA 削除行
//import jp.co.ntt_f.ops.common.constants.RenrakuKekaConstants;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventAlarmConfirmInfoGetBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchDataBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント履歴のＣＳＶ出力処理をするクラスです。</p>
 * <p>[詳 細] イベント履歴データのＣＳＶファイルを作成して、保存ダイアログを表示します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - なし。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/05 CWK2-0066SI4 対応。
 *            2006/05/01 CWK2-0083FC、CWK2-0141FC 対応。
 *            2006/05/10 CWK2-0040SI4 対応。
 *            2006/06/05 CWK2-0082PT2 対応。
 *            2006/07/05 CWK2-0250PT2 対応。
 *            2006/07/27 CWK2-0024MA、CWK2-0025MA 対応。
 *            2006/08/01 CWK2-0066MA  対応。
 *            2006/08/18 CWK2-0030MA  対応。
 *            2007/01/11 v2_2-33      変更。
 *            2007/03/23 CW22-0229SI  対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * @author 千葉 哲也 初版
 * @author 2006/04/05 千葉 哲也 CWK2-0066SI4 バグ修正
 * @author 2006/05/01 山口 優   CWK2-0083FC  対応
 * @author 2006/05/01 山口 優   CWK2-0141FC  対応
 * @author 2006/05/10 千葉 哲也 CWK2-0040SI4 診断情報のイベント内容部分修正
 * @author 2006/06/05 山口 優   CWK2-0082PT2 警報確認取得項目変更
 * @author 2006/07/05 山口 優   CWK2-0250PT2 警報画面表示日時対応
 * @author 2006/07/27 山口 優   CWK2-0024MA  ＭＡＣＳ遠隔制御温度値表示編集
 * @author 2006/07/27 山口 優   CWK2-0025MA  連絡・情報配信表示情報修正
 * @author 2006/08/01 山口 優   CWK2-0066MA  連絡・情報配信表示情報修正
 * @author 2006/08/18 山口 優   CWK2-0030MA  アラーム通知検索対応
 * @author 2007/01/11 松島 寿   v2_2-33      変更
 * @author 2007/03/23 松島 寿   CW22-0229SI  対応
 */
 public final class EventHistoryFileOutput {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryFileOutput.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EventHistoryFileOutput.class);

    // CWK2-0024MA 削除開始
//    /**
//     * 定数０です。
//     */
//    private static final int ZERO = 0;
//
//    /**
//     * 定数半角スペースです。
//     */
//    private static final String HALF_SPACE = " ";
    // CWK2-0024MA 削除終了

    /**
     * 定数「-」です。
     */
    private static final String STR_NULL_HALF = "-";

    /**
     * 定数「－」です。
     */
    private static final String STR_NULL = "－";

    /**
     * ＣＳＶ出力用の検索条件ヘッダです。
     */
    private static final String[] SEARCH_CONDITION = {
            "エリア", "県域", "サービスセンタ", "ビル", "設置フロア", "設備・号器", "設備資産管理会社",
            "設備資産管理事業所", "設備群", "イベント区分", "検索期間開始", "検索期間終了"
    };

    // v2_2-33 追加開始
    /**
     * ＣＳＶ出力用 出力条件「発生・復旧ペア」用のヘッダです。
     */
    private static final String[] PAIR_DETAILS = {
        "発生日時", "復旧日時", "エリア", "県域", "サービスセンタ", "ビルランク", "ビル", "フロア",
        "設備・号器", "資産管理会社(設備)", "警報種別", "警報内容", "対応分類", "RE状態", "設備試験", "設備新設"
    };
    // v2_2-33 追加終了

    /**
     * ＣＳＶ出力用のヘッダ詳細情報より前です。
     */
    private static final String[] MULTI_DETAILS_F = {
        "イベント日時", "区分１", "区分２", "区分３", "エリア", "県域", "サービスセンタ",
        "ビル", "ビル読み仮名", "ENG有無", "資産管理会社（ビル）", "フロア", "設備・号器",
        "資産管理会社（設備）", "資産管理事業所", "ユニット台数", "設備群", "設備種別群",
        "警報種別", "警報内容", "対応分類", "発生／復旧"
    };

    /**
     * ＣＳＶ出力用のヘッダ警報履歴です。
     */
    private static final String[] KEIHO_DETAILS = {
        "計測情報", "Ｍ／Ｂ", "ＲＥ状態", "設備試験", "設備新設", "遠隔試験", "警報マスク設定", "警報マスク",
        "停電マスク設定", "停電マスク", "放電中マスク", "通信異常マスク", "Ｂ系マスク", "停電原因", "警報画面表示日時",
        // CWK2-0082PT2 修正開始
//        "警報確認１確認日時", "警報確認１端末名称", "警報確認１ＩＰアドレス", "警報確認１会社", "警報確認１部署", "警報確認１担当者",
//        "警報確認２確認日時", "警報確認２端末名称", "警報確認２ＩＰアドレス", "警報確認２会社", "警報確認２部署", "警報確認２担当者",
//        "警報確認３確認日時", "警報確認３端末名称", "警報確認３ＩＰアドレス", "警報確認３会社", "警報確認３部署", "警報確認３担当者",
//        "警報確認４確認日付", "警報確認４端末名称", "警報確認４ＩＰアドレス", "警報確認４会社", "警報確認４部署", "警報確認４担当者",
//        "警報確認５確認日付", "警報確認５端末名称", "警報確認５ＩＰアドレス", "警報確認５会社", "警報確認５部署", "警報確認５担当者"
        "警報確認１確認日時", "警報確認１端末種別", "警報確認１ＩＰアドレス", "警報確認１会社", "警報確認１部署", "警報確認１担当者",
        "警報確認２確認日時", "警報確認２端末種別", "警報確認２ＩＰアドレス", "警報確認２会社", "警報確認２部署", "警報確認２担当者",
        "警報確認３確認日時", "警報確認３端末種別", "警報確認３ＩＰアドレス", "警報確認３会社", "警報確認３部署", "警報確認３担当者",
        "警報確認４確認日付", "警報確認４端末種別", "警報確認４ＩＰアドレス", "警報確認４会社", "警報確認４部署", "警報確認４担当者",
        "警報確認５確認日付", "警報確認５端末種別", "警報確認５ＩＰアドレス", "警報確認５会社", "警報確認５部署", "警報確認５担当者"
        // CWK2-0082PT2 修正終了
    };

    // CWK2-0040SI4 修正開始
    /**
     * ＣＳＶ出力用のヘッダ診断情報です。
     */
//    private static final String SINDAN_DETAILS = "診断結果";
    // CWK2-0040SI4 修正終了

    /**
     * ＣＳＶ出力用のヘッダ警報マスクです。
     */
    private static final String MASK_DETAILS = "警報マスク状態";

    /**
     * ＣＳＶ出力用のヘッダ対応基本（履歴）です。
     */
    private static final String[] TAIOU_DETAILS = {
        "対応番号", "対応状態", "ＳＣ引継", "対応優先度", "情報区分", "情報種別", "発生日時", "復旧日時", "経過時間",
        "０報連絡", "電力会社連絡", "駆付け要請", "駆付け", "修理・措置", "終報連絡", "最終検査", "記事", "停電原因",
        "集計区分", "メーカ公開", "ＦＤＣ", "対応発行日時", "対応発行会社", "対応発行部署", "対応発行者", "対応完了日時",
        "対応完了会社", "対応完了部署", "対応完了者"
    };

    /**
     * ＣＳＶ出力用のヘッダ対応履歴用 対応番号です。
     */
    private static final String TAIROUR_TAIOU_NO_DETAILS = "対応番号";

    /**
     * ＣＳＶ出力用のヘッダ対応履歴です。
     */
    private static final String[] TAIOUR_DETAILS = {
        "対応区分", "対応先会社", "対応先部署", "対応先担当者", "連絡方向",
        "対応元会社", "対応元部署", "対応元担当者", "対応内容", "連絡手段", "連絡番号", "連絡結果", "メール受領確認",
        "計測情報", "ＲＥ試験", "設備試験", "遠隔試験", "設備新設", "警報マスク設定", "警報マスク", "停電マスク設定",
        "停電マスク", "放電中マスク", "通信異常マスク", "Ｂ系マスク"
    };

    /**
     * ＣＳＶ出力用のヘッダ対応アラームです。
     */
    private static final String TALARM_DETAILS = "アラーム内容";

    /**
     * ＣＳＶ出力用のヘッダ一般遠隔制御です。
     */
    private static final String[] IPAN_DETAILS = {
        "制御項目", "制御区分", "制御・リレー番号", "制御実施デバイス", "制御結果", "制御不可情報"
    };

    /**
     * ＣＳＶ出力用のヘッダＭＡＣＳ遠隔制御です。
     */
    private static final String[] MACS_DETAILS = {
        "ゾーン番号", "ユニット番号", "室内温度（制御前）", "運転モード", "吸込み温度設定値（制御前）",
        "吹出し温度設定値（制御前）", "温度設定値（設定）", "温度設定値（設定結果）", "設定不可情報"
    };

    /**
     * ＣＳＶ出力用のヘッダ連絡・情報配信履歴です。
     */
    private static final String[] RENRAKU_DETAILS = {
        "連絡識別", "連絡番号", "連絡先会社", "連絡先部署", "連絡先担当者", "連絡方向", "連絡元会社",
        "連絡元部署", "連絡元担当者", "連絡内容", "連絡手段", "連絡結果", "メール受領確認"
    };

    /**
     * ＣＳＶ出力用のヘッダ操作履歴です。
     */
    private static final String EVENT_DETAILS = "操作内容";

    /**
     * ＣＳＶ出力用のヘッダシステム警報試験です。
     */
    private static final String[] SALARM_DETAILS = {
        "試験開始日時", "試験終了日時", "Ｍ系試験結果", "Ｂ系試験結果", "Ｍ系ＳＭＪ", "Ｍ系ＭＪ",
        "Ｍ系停電", "Ｍ系ＭＮ", "Ｂ系ＭＪ", "Ｂ系ＭＮ", "試験状態"
    };

    /**
     * ＣＳＶ出力用のヘッダ詳細情報より後です。
     */
    private static final String[] MULTI_DETAILS_B = {
        "診断情報", "関連ファイル", "端末種別", "ＩＰアドレス", "会社", "部署", "担当者"
    };

    /**
     * ＣＳＶ処理区分の警報です。
     */
    private static final int CSV_SYORI_ALARM = 1;

    // CWK2-0141FC 削除開始
    /**
     * 存在有無の表示項目です。
     */
//    private static final String[] SONZAI_STR = {"無し", "有り"};
    // CWK2-0141FC 削除終了

    /**
     * 存在有無の表示項目です。
     */
    private static final String[] SONZAI_H_STR = {STR_NULL, "有り"};

    /**
     * 発生中の表示項目です。
     */
    private static final String[] HASSEI_FLG_STR = {"未発生", "発生中"};

    /**
     * ＳＣ引継ぎフラグの表示項目です。
     */
    // CW22-0229SI 修正行
    //private static final String[] SC_HIKITUGI_FLG_STR = {"未", "済"};
    private static final String[] SC_HIKITUGI_FLG_STR = {"未", "済", "再"};

    /**
     * 制御区分の表示項目です。
     */
    private static final String[] CONTL_KBN_STR = {"初期値", "リレー一般", "シリアル一般",
                                                        "シリアルＭＡＣＳ", "温度取得", "温度変更"};

    // CWK2-0141FC 修正開始
//    /**
//     * 試験中フラグの表示項目です。
//     */
//    private static final String[] SIKEN_FLG_STR = {"未試験", "試験中"};
//
//    /**
//     * 遠隔試験中フラグの表示項目です。
//     */
////    private static final String[] ENK_SIKEN_FLG_STR = {"試験未実施", "試験実施中"};
//    private static final String[] ENK_SIKEN_FLG_STR = {"未試験", "試験中"};
    /**
     * 試験中フラグの表示項目です。
     */
    private static final String[] SIKEN_FLG_STR = {STR_NULL, "試験中"};

    /**
     * 遠隔試験中フラグの表示項目です。
     */
    private static final String[] ENK_SIKEN_FLG_STR = {STR_NULL, "試験中"};

    /**
     * 設備新設の表示項目です。
     */
    private static final String[] SHINSETSU_STR = {STR_NULL, "新設中"};
    // CWK2-0141FC 修正終了

    /**
     * 発生・復旧フラグの表示項目です。
     */
    private static final String[] HE_HU_FLG_STR = {"復旧", "発生"};

    /**
     * 警報マスク設定の表示項目です。
     */
    private static final String[] KEIHO_MASK_STR = {"対象外", "対象", "中断"};

    /**
     * 停電マスク設定の表示項目です。
     */
    private static final String[] TIDEN_MASK_STR = {"対象外", "対象", "解除"};

    // CWK2-0141FC 修正開始
//    /**
//     * マスク中フラグの表示項目です。
//     */
//    private static final String[] MASK_FLG_STR = {"通常", "マスク中"};
//
//    /**
//     * 停電マスク中フラグの表示項目です。
//     */
//    private static final String[] TIDEN_MASK_FLG_STR = {"通常", "マスク中", "判断前"};
//
//    /**
//     * 放電マスク中フラグの表示項目です。
//     */
//    private static final String[] HOUDEN_MASK_FLG_STR = {"通常", "マスク中", "判断前"};
    /**
     * マスク中フラグの表示項目です。
     */
    private static final String[] MASK_FLG_STR = {STR_NULL, "マスク中"};

    /**
     * 停電マスク中フラグの表示項目です。
     */
    private static final String[] TIDEN_MASK_FLG_STR = {STR_NULL, "マスク中", "判断前"};

    /**
     * 放電マスク中フラグの表示項目です。
     */
    private static final String[] HOUDEN_MASK_FLG_STR = {STR_NULL, "マスク中", "判断前"};
    // CWK2-0141FC 修正終了

    /**
     * 関連ファイルありの文字です。
     */
    private static final String RELATED_FILE_STR = "有り";

    /**
     * 連絡方向の表示項目です。
     */
    private static final String[] RENRAKU_DOM_STR = {STR_NULL, "←", "→"};

    /**
     * エンジンの表示項目です。
     */
    private static final String[] ENGINE_FLG_STR = {"無", "有", "有（共有）", "無（共有）"};

    /**
     * ０報・終報連絡必要数が０場合の表示項目です。
     */
    private static final String ZEROHOUSU_ENP = "未実施";

    /**
     * 運転モードＣＤの表示項目です。
     */
    private static final String[] UNTN_CD_STR = {"吸込み温度優先モード", "吹出し温度設定モード"};

    // v2_2-33 追加開始
    /**
     * ビルランク名称記号 最重要です。
     */
    private static final String BILL_RANK_KIGO_SAIJUYO = "◎";

    /**
     * ビルランク名称記号 重要です。
     */
    private static final String BILL_RANK_KIGO_JUYO = "○";

    /**
     * ビルランク名称記号 一般です。
     */
    private static final String BILL_RANK_KIGO_IPPAN = "　";

    /**
     * ビルランク名称 最重要です。
     */
    private static final String BILL_RANK_NM_SAIJUYO = "最重要";

    /**
     * ビルランク名称 重要です。
     */
    private static final String BILL_RANK_NM_JUYO = "重要";

    /**
     * ビルランク名称 一般です。
     */
    private static final String BILL_RANK_NM_IPPAN = "一般";
    // v2_2-33 追加終了

    /**
     * 経過時間算出時の時間です。
     */
    private static final int HOUR_MS = 3600000;

    /**
     * 経過時間算出時の分です。
     */
    private static final int MINITS_MS = 60000;

    /**
     * 経過時間算出時の秒です。
     */
    private static final int SECOUND_MS = 1000;

    /**
     * 時間の区切り文字です。
     */
    private static final String TIME_SPLIT = ":";

    /**
     * EventHistoryDispAlarmCLクラスです。
     */
    private EventHistoryDispAlarmCL eventHstDspAlCL;

    /**
     * EventHistoryDispAlarmCLクラスです。
     */
    private EventHistoryDispMultiCL eventHstDspMtCL;

    /**
     * ＣＳＶデータ編集用
     */
    private StringBuffer sbfDataWork = new StringBuffer();

    /**
     * ＣＳＶ出力データリスト部
     */
    private ArrayList evnetHistoryDataList;

    /**
     * ＣＳＶ出力データリスト部
     */
    private ArrayList tableColumnData;

    // v2_2-33 追加開始
    /**
     * ＣＳＶ出力データリスト部
     */
    private ArrayList tableColumnPairData = null;
    // v2_2-33 追加終了

    /**
     * 警報履歴存在フラグ
     */
    private boolean alarmHistoryExistFlg = false;

    /**
     * 警報マスク履歴存在フラグ
     */
    private boolean alarmMaskExistFlg = false;

    // CWK2-0040SI4 削除開始
    /**
     * 警報診断情報存在フラグ
     */
//    private boolean sindanInfoExistFlg = false;
    // CWK2-0040SI4 削除終了

    /**
     * 対応基本情報存在フラグ
     */
    private boolean supportBasicExistFlg = false;

    /**
     * 対応履歴情報存在フラグ
     */
    private boolean supportHistoryExistFlg = false;

    /**
     * 対応アラーム存在フラグ
     */
    private boolean alarmeNotificationExistFlg = false;

    /**
     * 連絡・情報配信履歴存在フラグ
     */
    private boolean contactInfonExistFlg = false;

    /**
     * 一般遠隔制御履歴存在フラグ
     */
    private boolean generalRemoteOperaExistFlg = false;

    /**
     * ＭＡＣＳ設備制御履歴存在フラグ
     */
    private boolean macsEqipOperaExistFlg = false;

    /**
     * 操作履歴存在フラグ
     */
    private boolean eventHistoryExistFlg = false;

    /**
     * 操作警報確認履歴存在フラグ
     */
    private boolean eventHistoryAlarmExistFlg = false;

    /**
     * システム警報試験履歴存在フラグ
     */
    private boolean systemAlarmTestExistFlg = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EventHistoryFileOutput() {
    }

    /**
     * <p>[概 要] ＣＳＶ出力処理を行います。</p>
     * <p>[詳 細] イベント履歴ＣＳＶファイルを作成するメイン部です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cp イベント履歴表示用の画面間オブジェクト
     * @param parentFrame   親画面
     * @param csvflg             ＣＳＶ処理フラグ
     * @throws CsvHelperException ＣＳＶ出力に失敗した場合
     */
    public void outputCsv(EventHistoryDispCP cp, AbstractFrame parentFrame, int csvflg)
                                                        throws CsvHelperException {
        ArrayList setCsvList = new ArrayList(); // ＣＳＶ出力データ格納リスト
        ArrayList csvlist    = new ArrayList(); // ＣＳＶ出力配列データ格納リスト

        // 検索条件の出力
        getSearchCondition(cp, setCsvList);
        // 検索条件と詳細の間
        csvlist.add("");
        setCsvList.add(csvlist);
        csvlist = new ArrayList();

        // v2_2-33 変更開始
        // 詳細情報より前の項目
        //cnvStrToAryList(csvlist, MULTI_DETAILS_F);
        // 詳細情報部分
        //setHeadList(cp, csvlist);
        // 詳細情報より後の項目
        //cnvStrToAryList(csvlist, MULTI_DETAILS_B);
        //setCsvList.add(csvlist);

        // ＣＳＶリスト部データ編集 イベント履歴情報表示画面（複合）を行います。
        //setCsvList = getCsvListMultiData(cp, setCsvList, csvflg);

        if (cp.getOutputCondition() == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
            // ヘッダ部の項目
            cnvStrToAryList(csvlist, PAIR_DETAILS);
            setCsvList.add(csvlist);

            // ＣＳＶリスト部データ編集 イベント履歴情報表示画面（ペア）を行います。
            setCsvList = getCsvListPairData(cp, setCsvList);
        } else {
            // 詳細情報より前の項目
            cnvStrToAryList(csvlist, MULTI_DETAILS_F);
            // 詳細情報部分
            setHeadList(cp, csvlist);
            // 詳細情報より後の項目
            cnvStrToAryList(csvlist, MULTI_DETAILS_B);
            setCsvList.add(csvlist);

            // ＣＳＶリスト部データ編集 イベント履歴情報表示画面（複合）を行います。
            setCsvList = getCsvListMultiData(cp, setCsvList, csvflg);
        }

        // v2_2-33 変更終了

        // ＣＳＶファイル出力
        CsvHelper.saveFile(setCsvList, parentFrame, FileNameMaker.makeCsvFileName(parentFrame.getTitle()));

        csvlist = null;
        setCsvList = null;
    }

    /**
     * <p>[概 要] ＣＳＶの検索条件部分を設定します。</p>
     * <p>[詳 細] イベント履歴ＣＳＶの検索条件部分を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cp イベント履歴表示用の画面間オブジェクト
     * @param setCsvList CSV出力リスト
     */
    public void getSearchCondition(EventHistoryDispCP cp, ArrayList setCsvList) {

        ArrayList csvlist = new ArrayList(); // 検索条件出力格納用

        // 検索条件ヘッダ部設定
        setCsvList.add(cnvStrToAryList(new ArrayList(), SEARCH_CONDITION));

        // エリア
        if (cp.getSitenNm() == null && cp.getSitenNm().equals("")) {
            csvlist.add(STR_NULL);
        } else {
            csvlist.add(cp.getSitenNm());
        }
        // 県域
        if (cp.getEigyoNm() == null && cp.getEigyoNm().equals("")) {
            csvlist.add(STR_NULL);
        } else {
            csvlist.add(cp.getEigyoNm());
        }
        // サービスセンタ
        if (cp.getScNm() == null && cp.getScNm().equals("")) {
            csvlist.add(STR_NULL);
        } else {
            csvlist.add(cp.getScNm());
        }
        // ビル
        if (cp.getBillNm() == null && cp.getBillNm().equals("")) {
            csvlist.add(STR_NULL);
        } else {
            csvlist.add(cp.getBillNm());
        }
        // 設置フロア
        if (cp.getFloorNm() == null && cp.getFloorNm().equals("")) {
            csvlist.add(STR_NULL);
        } else {
            csvlist.add(cp.getFloorNm());
        }
        // 設備・号器
        if (cp.getSotiNm() == null && cp.getSotiNm().equals("")) {
            csvlist.add(STR_NULL);
        } else {
            csvlist.add(cp.getSotiNm());
        }
        // 設備資産管理会社
        if (cp.getSisnkaiNm() == null && cp.getSisnkaiNm().equals("")) {
            csvlist.add(STR_NULL);
        } else {
            csvlist.add(cp.getSisnkaiNm());
        }
        // 設備資産管理事務所
        if (cp.getSisnjgshNm() == null && cp.getSisnjgshNm().equals("")) {
            csvlist.add(STR_NULL);
        } else {
            csvlist.add(cp.getSisnjgshNm());
        }
        // 設備郡
        if (cp.getSotignNm() == null && cp.getSotignNm().equals("")) {
            csvlist.add(STR_NULL);
        } else {
            csvlist.add(cp.getSotignNm());
        }

        // イベント区分名称を設定
        csvlist.add(EventHistoryComProcess.getEventKbn(cp));

        // 検索開始日付
        csvlist.add(EventHistoryDispFormat.getDateFormat(cp.getStartDt()));
        // 検索終了日付
        csvlist.add(EventHistoryDispFormat.getDateFormat(cp.getOverDt()));
        // 検索条件部分を設定
        setCsvList.add(csvlist);
    }

    /**
     * <p>[概 要] ＣＳＶ出力のデータを取得します。</p>
     * <p>[詳 細] イベント履歴（複合）のデータをＣＳＶ出力用のオブジェクトに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cp イベント履歴表示用の画面間オブジェクト
     * @param setCsvList    ＣＳＶデータ
     * @param csvflg ＣＳＶ処理フラグ（1：警報フォーマット、2：複合フォーマット）
     * @return イベント履歴出力用リスト
     */
    private ArrayList getCsvListMultiData(EventHistoryDispCP cp, ArrayList setCsvList, int csvflg) {

        // 画面間パラメータをListに設定します。
        if (csvflg == CSV_SYORI_ALARM) {
            // 警報フォーマットから呼び出しの場合
            eventHstDspAlCL = new EventHistoryDispAlarmCL(0);
            evnetHistoryDataList = setEvnetHistoryDataList(cp);
        } else {
            // 複合フォーマットから呼び出しの場合
            eventHstDspMtCL = new EventHistoryDispMultiCL(0);
            evnetHistoryDataList = setEvnetHistoryMultiDataList(cp);
        }

        // Listが設定されている場合、ＣＳＶ出力用のデータに格納します。
        if (evnetHistoryDataList != null) {

            // 件数確認用です。
            int rowGrpCount = 0;
            EventHistorySrchDataBO dataBo = null;

            // 件数分ＣＳＶデータを設定します。
            for (rowGrpCount = 0; rowGrpCount < evnetHistoryDataList.size(); rowGrpCount++) {
                // イベント履歴の項目を表示します。
                dataBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGrpCount);
                // システム警報試験項目のフォーマットに編集してリストに追加
                setCsvList.add(getCsvMltiListData(cp, dataBo));
            }
            // 行数、件数を表示します。
            if (MHH.isDebug()) {
                MHH.debug("イベント履歴情報ＣＳＶ出力:件数" + rowGrpCount);
            }
        }
        // 初期化
        eventHstDspAlCL = null;
        eventHstDspMtCL = null;

        return setCsvList;
    }

    /**
     * <p>[概 要] ＣＳＶ出力のデータを取得します。</p>
     * <p>[詳 細] イベント履歴（発生・復旧ペア）のデータをＣＳＶ出力用のオブジェクトに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-33 追加。</p>
     * @param cp イベント履歴表示用の画面間オブジェクト
     * @param setCsvList    ＣＳＶデータ
     * @return イベント履歴出力用リスト
     */
    private ArrayList getCsvListPairData(EventHistoryDispCP cp, ArrayList setCsvList) {

        // 画面間パラメータをListに設定します。
        eventHstDspAlCL = new EventHistoryDispAlarmCL(0);
        evnetHistoryDataList = setEvnetHistoryDataList(cp);

        // Listが設定されている場合、ＣＳＶ出力用のデータに格納します。
        if (evnetHistoryDataList != null) {
            // 件数確認用です。
            int rowGrpCount = 0;
            EventHistorySrchDataBO dataBo = null;

            for (rowGrpCount = 0; rowGrpCount < evnetHistoryDataList.size(); rowGrpCount++) {
                // イベント履歴の項目を表示します。
                dataBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGrpCount);

                //システム警報試験項目のフォーマットに編集してリストに追加
                setCsvList.add(getCsvPairListData(cp, dataBo));
            }
            // 行数、件数を表示します。
            if (MHH.isDebug()) {
                MHH.debug("イベント履歴情報ＣＳＶ出力：件数" + rowGrpCount);
            }
        }

        return setCsvList;
    }

    /**
     * <p>[概 要] ＣＳＶデータ（警報のみ）の作成を行います。</p>
     * <p>[詳 細] イベント履歴（警報のみ）の警報履歴項目、警報マスク履歴項目の設定、ソート処理を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cp イベント履歴表示用の画面間オブジェクト
     * @return イベント履歴出力用リスト
     */
    public ArrayList setEvnetHistoryDataList(EventHistoryDispCP cp) {

        // CWK2-0066SI4 修正行
        // イベント履歴一時格納用リストです。
//        ArrayList tmpEventList = new ArrayList();
        // 警報一時格納用リストです。
        ArrayList tmpKeihoList = new ArrayList();
        // 警告（復旧）一時格納用リストです。
        ArrayList restorationList = new ArrayList();

        // CWK2-0066SI4 修正開始
        // 警報（発生）一時格納用リストです。
        ArrayList outbreakList = null;
        // 診断情報一時格納用リストです。
        ArrayList sindanTempList = null;
        // 警報マスク一時格納用リストです。
        ArrayList maskTempList = null;
        // CWK2-0066SI4 修正終了

        // 診断情報（子監視装置）一時格納用リストです。
        // CWK2-0040SI4 修正行
        ArrayList sindanKoTempList = null;

        // イベント履歴のBOです。
        EventHistorySrchDataBO dataBo = null;
        // 一時格納用リストです。
        ArrayList alDataBoTmp = null;

        // 出力条件を取得します。
        int outputCondition = cp.getOutputCondition();

        // 警報履歴項目です。
        alDataBoTmp = (ArrayList)cp.getEventAlarmHistoryGetList();
        if (alDataBoTmp != null) {
            // CWK2-0066SI4 修正開始
            // 発生警報一時格納用リストです。
            outbreakList = new ArrayList();
            // 復旧警報一時格納用リストです。
            restorationList = new ArrayList();
            // CWK2-0066SI4 修正終了

            for (int i = 0; i < alDataBoTmp.size(); i++) {

                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);

                // 警報履歴項目のイベント区分を設定します
                eventHstDspAlCL.setAlarmHistoryEventKbn(dataBo);

                // CWK2-0066SI4 修正開始
//                // 出力条件（③発生・復旧ペアで発生時間による時系列）の場合の処理です。
//                if (outputCondition == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
//                    // 発生の場合は通常のListに格納します。
//                    if (dataBo.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
//                        // Listに格納します。
//                        tmpEventList.add(dataBo);
//                    // 復旧の場合は、復旧のリストに格納します。
//                    } else if (dataBo.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
//                        // Listに格納します。
//                        restorationList.add(dataBo);
//                    } else {
//                        // 発生復旧エラーです。
//                        if (MHH.isDebug()) {
//                            MHH.debug("発生／復旧フラグエラーです。" + dataBo.getKeihoId());
//                        }
//                    }
//                // 出力条件がペア以外の場合です。
//                } else {
//                    // Listに格納します。
//                    tmpEventList.add(dataBo);
//                }
                // 出力条件が出力条件（①発生・復旧時間での時系列）の場合。
                if (outputCondition == EventHistoryDispCP.OUTPUT_HAHUDT_TIME_SERIES) {

                    // ソートキーを設定
                    // CWK2-0040SI4 修正開始
//                    dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                            dataBo.getEventDt(), dataBo.getKeihoId(),
//                                EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg()));
                    dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                            dataBo.getEventDt(), dataBo.getKeihoId(),
                                EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg(),
                                EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                                EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                    // CWK2-0040SI4 修正終了
                    // Listに格納します。
                    outbreakList.add(dataBo);
                // 出力条件が出力条件（②警報画面表示時間での時系列）の場合。
                } else if (outputCondition == EventHistoryDispCP.OUTPUT_DISPDT_TIME_SERIES) {

                    // ソートキーを設定
                    // CWK2-0250PT2 修正開始
//                    if (dataBo.getYokukaiMdt() == null) {
                    if (dataBo.getYokukaiMdt() == null
                            || (dataBo.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE
                            && dataBo.getKeihoSistCd() == KeihoSistCdConstants.BIZ_RGLT)
                            || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.DT
                            || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.US
                            || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.RE_TESTING) {
                    // CWK2-0250PT2 修正終了
                        // CWK2-0040SI4 修正開始
//                        dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                                dataBo.getEventDt(), dataBo.getKeihoId(),
//                                    EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg()));
                        dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                                dataBo.getEventDt(), dataBo.getKeihoId(),
                                    EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg(),
                                    EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                                    EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                        // CWK2-0040SI4 修正終了
                    } else {
                        // CWK2-0040SI4 修正開始
//                        dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                                dataBo.getYokukaiMdt(), dataBo.getKeihoId(),
//                                    EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg()));
                        dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                                dataBo.getYokukaiMdt(), dataBo.getKeihoId(),
                                    EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg(),
                                    EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                                    EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                        // CWK2-0040SI4 修正終了
                    }
                    // Listに格納します。
                    outbreakList.add(dataBo);
                } else {

                    // 発生の場合は通常のListに格納します。
                    if (dataBo.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                        // ソートキーを設定
                        // CWK2-0040SI4 修正開始
//                        dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                                dataBo.getEventDt(), dataBo.getKeihoId(),
//                                    EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg()));
                        dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                                dataBo.getEventDt(), dataBo.getKeihoId(),
                                    EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg(),
                                    EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                                    EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                    // CWK2-0040SI4 修正終了
                        // CWK2-0040SI4 修正終了
                        // Listに格納します。
                        outbreakList.add(dataBo);
                    // 復旧の場合は、復旧のリストに格納します。
                    } else if (dataBo.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                        // Listに格納します。
                        restorationList.add(dataBo);
                    }
                }
                // CWK2-0066SI4 修正終了
            }
        }

        // 警報マスク履歴項目です。
        alDataBoTmp = (ArrayList)cp.getEventAlarmMaskHistoryGetList();
        if (alDataBoTmp != null) {
            // CWK2-0066SI4 修正行
            // 警報マスク一時格納用リストです。
            maskTempList = new ArrayList();
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 警報マスク履歴項目のイベント区分を設定します
                eventHstDspAlCL.setAlarmMaskHistoryEventKbn(dataBo);
                // CWK2-0066SI4 修正開始
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                        dataBo.getEventDt(), dataBo.getKeihoId(),
//                            EventHistorySrchDataBO.S_KBN_BRN_MASK, dataBo.getHeHuFlg()));
                dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_KEIHO_ID,
                            EventHistorySrchDataBO.S_KBN_BRN_MASK, dataBo.getHeHuFlg(),
                            EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                            EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了

                // Listに格納します。
//                tmpEventList.add(dataBo);
                maskTempList.add(dataBo);
                // CWK2-0066SI4 修正終了
            }
        }

        // 診断情報のリストを画面間パラメータから取得します。
        alDataBoTmp = (ArrayList)cp.getSindanInfoGetList();
        if (alDataBoTmp != null) {
            // CWK2-0066SI4 修正行
            // 診断情報一時格納用リストです。
            sindanTempList = new ArrayList();
            // CWK2-0040SI4 修正行
            sindanKoTempList  = new ArrayList();
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 診断項目のイベント区分を設定します
                eventHstDspAlCL.setSindanInfoHistoryEventKbn(dataBo);
                // CWK2-0066SI4 修正開始
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                        dataBo.getEventDt(), dataBo.getKeihoId(),
//                            EventHistorySrchDataBO.S_KBN_BRN_SINDAN, dataBo.getHeHuFlg()));
                dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_KEIHO_ID,
                            EventHistorySrchDataBO.S_KBN_BRN_SINDAN, dataBo.getHeHuFlg(),
                            dataBo.getShindanG(), dataBo.getSotiId(), dataBo.getKoSotiId()));

                // Listに格納します。
//                tmpEventList.add(dataBo);
//                sindanTempList.add(dataBo);
                // CWK2-0066SI4 修正終了

                // CWK2-0040SI4 修正開始
                // 親監視装置の場合
                if (dataBo.getSotiId().equals(dataBo.getKoSotiId())) {
                    sindanTempList.add(dataBo);
                } else {
                    sindanKoTempList.add(dataBo);
                }
                // CWK2-0040SI4 修正終了
            }
        }

        // CWK2-0066SI4 修正開始
//        // 画面表示情報がある場合、ソート処理を実行します。
//        if (tmpEventList != null && tmpEventList.size() > 0) {
//            // ソート処理を行います。
//            tmpEventList = eventHstDspAlCL.sortDataList(tmpEventList, outputCondition);
//
//            // 出力条件（③発生・復旧ペアで発生時間による時系列）の場合の処理です。
//            if (outputCondition == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
//                // 警報（復旧）処理です。
//                if (restorationList != null && restorationList.size() > 0) {
//                    // ソート処理を行います。
//                    restorationList = eventHstDspAlCL.sortDataList(restorationList, outputCondition);
//                    // 発生に紐づくように復旧を画面表示用のリストに設定します。
//                    tmpEventList = eventHstDspAlCL.addRestorationDataList(tmpEventList, restorationList);
//                }
//            // 出力条件（②警報画面表示時間での時系列）の場合は、確認決定日時で並べ替えします。
//            } else if (outputCondition == EventHistoryDispCP.OUTPUT_DISPDT_TIME_SERIES) {
//                // 確認決定日時がNullのデータは、表示対象外とする。
//                tmpEventList = eventHstDspAlCL.dellNullYokukaiMdtDataList(tmpEventList);
//            }
//        }

        // 検索結果が存在する場合
        // CWK2-0040SI4 修正行
       if ((restorationList != null && restorationList.size() > 0)
             || (outbreakList != null && outbreakList.size() > 0)
             || (sindanTempList != null && sindanTempList.size() > 0)
             || (sindanKoTempList != null && sindanKoTempList.size() > 0)
             || (maskTempList != null && maskTempList.size() > 0)) {

             // 警報のリストを設定
             // CWK2-0040SI4 修正行
             tmpKeihoList = EventHistoryComProcess.setKeihoList(
//                     outbreakList, restorationList, sindanTempList, maskTempList);
                     outbreakList, restorationList, sindanTempList, sindanKoTempList,
                                    maskTempList, EventHistorySrchDataBO.LIST_PTN_ALARM);

             // ソート処理を行います。
             tmpKeihoList = EventHistoryComProcess.sortDataList(tmpKeihoList);

             // 開放
             outbreakList    = null;
             restorationList = null;
             sindanTempList  = null;
             maskTempList    = null;
             // CWK2-0066SI4 修正終了
        }

        // イベント履歴のリストに格納されたリストを設定します。
        // CWK2-0066SI4 修正行
//      return tmpEventList;
      return tmpKeihoList;
    }

    /**
     * <p>[概 要] ＣＳＶデータのリスト部のデータを編集して設定します。</p>
     * <p>[詳 細] イベント履歴 （警報と複合フォーマットの両方）の出力用に編集した値を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cp イベント履歴表示用の画面間オブジェクト
     * @param dataBo イベント履歴確認項目を格納したBO
     * @return テーブルデータ表示用の配列
     */
    private ArrayList getCsvMltiListData(EventHistoryDispCP cp, EventHistorySrchDataBO dataBo) {
        tableColumnData = new ArrayList();
        sbfDataWork.delete(0, sbfDataWork.length());

        // イベント発生日時がない場合
        if (dataBo.getEventDt() == null) {

            // イベント日時に「-（半角マイナス）」を設定
            tableColumnData.add(STR_NULL_HALF);
        } else {
            // イベント履歴大区分を判定
            switch (dataBo.getEventLCd()) {

                // 警報「1」の場合
                case EventHistorySrchDataBO.L_CD_KEIHO:

                    // イベント履歴中区分が診断情報「5」及び
                    // 試験情報（警報履歴）「6」及び試験情報（警報マスク履歴）「7」以外の場合
                    if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_SINDAN
                        && dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_TESTRIREKI
                        && dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_TESTMASK) {

                        sbfDataWork.append(EventHistoryDispFormat.getHatuDate(
                                            dataBo.getEventDt(), dataBo.getKeihodtSbt()));
                        break;
                    }
                // 対応「2」の場合
                case EventHistorySrchDataBO.L_CD_TAIOU:

                    // イベント履歴中区分が対応履歴情報「9」の場合
                    if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_RIREKI) {

                        sbfDataWork.append(EventHistoryDispFormat.getHatuDate(
                                            dataBo.getEventDt(), dataBo.getKeihodtSbt()));
                        break;
                    }
                default:
                    sbfDataWork.append(EventHistoryDispFormat.getHatuDate(
                            dataBo.getEventDt(), KeihoDtSbtFlgConstants.CHG_INFO));
                    break;
            }
        }
        // イベント日付を設定
        tableColumnData.add(sbfDataWork.toString());
        sbfDataWork.delete(0, sbfDataWork.length());

        // 区分１～３を設定します。
        tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getEventLNm(), 8));
        tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getEventMNm(), 12));
        tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getEventSNm(), 13));

        // イベント履歴大区分を判定
        switch (dataBo.getEventLCd()) {

            // 対応「2」の場合
            case EventHistorySrchDataBO.L_CD_TAIOU:

                // イベント履歴中区分がアラーム通知「10」の場合
                if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_ALARM) {

                    // CWK2-0030MA 修正開始
//                    // エリア、県域、サービスセンタを設定します。
//                    tableColumnData.add(STR_NULL);
//                    tableColumnData.add(STR_NULL);
//                    tableColumnData.add(STR_NULL);
//
//                    // ビル、資産管理会社、フロアを設定します。
//                    tableColumnData.add(STR_NULL);
//                    // ツールチップ情報の表示 ビル名称読み仮名、ENG設置
//                    getToolTipInfoBill(dataBo, tableColumnData);
//                    tableColumnData.add(STR_NULL);
//                    tableColumnData.add(STR_NULL);
//
//                    // 設備・号器、資産管理会社を設定します。
//                    // CWK2-0040SI4 修正開始
////                    sbfDataWork.append(STR_NULL);
////                    sbfDataWork.append(STR_NULL);
////                    sbfDataWork.append(STR_NULL_HALF);
//                    sbfDataWork.append(STR_NULL).append(" ");
//                    sbfDataWork.append(STR_NULL).append(" ");
//                    sbfDataWork.append(STR_NULL_HALF);
//                    // CWK2-0040SI4 修正終了
//
//                    tableColumnData.add(sbfDataWork.toString());
//                    sbfDataWork.delete(0, sbfDataWork.length());
//
//                    tableColumnData.add(STR_NULL);
                    // エリア、県域、サービスセンタを設定します。
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSitenNm(), 5));
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getEigyoNm(), 5));
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getScNm(), 10));

                    // ビル、資産管理会社、フロアを設定します。
                    tableColumnData.add(EventHistoryDispFormat.getDispBillLank(
                        dataBo.getBillRid(), dataBo.getBillTaNm(), dataBo.getBillNm(), dataBo.getBlrankNm(), 12));

                    // ツールチップ情報の表示 ビル名称読み仮名、ENG設置
                    getToolTipInfoBill(dataBo, tableColumnData);
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmBil(), 30));
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(
                            EventHistoryDispFormat.getViewNm(
                                    dataBo.getFloorCd(), dataBo.getFloorTaNm(), dataBo.getFloorNm()), 20));

                    // 対応装置名称を取得
                    String taiouSotNm = EventHistoryDispFormat.getViewNm(
                            dataBo.getSotiRid(), dataBo.getTaiouSotNm(), dataBo.getSotNm1());
                    // 号器を取得
                    String goki = EventHistoryDispFormat.replaceInt(dataBo.getGoki());

                    // 設備・号器,資産管理会社を設定
                    sbfDataWork.append(taiouSotNm)
                    .append(" ")
                    .append(EventHistoryDispFormat.replaceFull(dataBo.getSotNm2(), 15))
                    .append(" ")
                    .append(goki);

                    tableColumnData.add(sbfDataWork.toString());
                    sbfDataWork.delete(0, sbfDataWork.length());

                    // 設備資産管理会社
                    String sisanKanKonNm = EventHistoryDispFormat.getViewNm(
                            dataBo.getSisnkaiSoRid(), dataBo.getSisnkaiTaNm(), dataBo.getSisnkaiNmSet());
                    // 資産管理会社名称（混在）
                    if (sisanKanKonNm != null && !sisanKanKonNm.equals("")) {
                        tableColumnData.add(EventHistoryDispFormat.replaceFull(sisanKanKonNm, 30));
                    } else {
                        tableColumnData.add(STR_NULL);
                    }
                    // CWK2-0030MA 修正修了
                } else {

                    // エリア、県域、サービスセンタを設定します。
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSitenNm(), 5));
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getEigyoNm(), 5));
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getScNm(), 10));

                    // ビル、資産管理会社、フロアを設定します。
                    tableColumnData.add(EventHistoryDispFormat.getDispBillNm(dataBo.getBlrankNm(),
                                                                      dataBo.getBillTaNm(), 12));
                    // ツールチップ情報の表示 ビル名称読み仮名、ENG設置
                    getToolTipInfoBill(dataBo, tableColumnData);
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmBil(), 30));
                    // CWK2-0083FC 修正行
//                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getFloorNm(), 5));
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getFloorNm(), 20));

                    // 対応装置名称を取得
                    String taiouSotNm = EventHistoryDispFormat.replaceFull(dataBo.getTaiouSotNm(), 20);
                    // 号器を取得
                    String goki = EventHistoryDispFormat.replaceInt(dataBo.getGoki());

                    // 設備・号器,資産管理会社を設定
                    sbfDataWork.append(taiouSotNm)
                              .append(" ")
                              .append(EventHistoryDispFormat.replaceFull(dataBo.getSotNm2(), 15))
                              .append(" ")
                              .append(goki);

                    tableColumnData.add(sbfDataWork.toString());
                    sbfDataWork.delete(0, sbfDataWork.length());

                    // 資産管理会社名称（混在）
                    if (dataBo.getSisnkaiNmSet() != null && !dataBo.getSisnkaiNmSet().equals("")) {
                        tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmSet(), 30));
                    } else {
                        tableColumnData.add(STR_NULL);
                    }
                }
            break;
            // 連絡・情報配信「3」の場合
            case EventHistorySrchDataBO.L_CD_RENRAKU:

                // 自動/手動区分CDが手動「1」の場合
                if (dataBo.getAutoKbnCd() == AutoKbnCdConstants.MANUAL) {

                    // エリア、県域、サービスセンタを設定します。
                    tableColumnData.add(STR_NULL);
                    tableColumnData.add(STR_NULL);
                    tableColumnData.add(STR_NULL);

                    // ビル、資産管理会社、フロアを設定します。
                    tableColumnData.add(STR_NULL);
                    // ツールチップ情報の表示 ビル名称読み仮名、ENG設置
                    getToolTipInfoBill(dataBo, tableColumnData);
                    tableColumnData.add(STR_NULL);
                    tableColumnData.add(STR_NULL);

                    // 設備・号器、資産管理会社を設定します。
                    // CWK2-0040SI4 修正開始
//                    sbfDataWork.append(STR_NULL);
//                    sbfDataWork.append(STR_NULL);
//                    sbfDataWork.append(STR_NULL_HALF);
                    sbfDataWork.append(STR_NULL).append(" ");
                    sbfDataWork.append(STR_NULL).append(" ");
                    sbfDataWork.append(STR_NULL_HALF);
                    // CWK2-0040SI4 修正終了

                    tableColumnData.add(sbfDataWork.toString());
                    sbfDataWork.delete(0, sbfDataWork.length());
                    tableColumnData.add(STR_NULL);
                    break;
                }
            // 操作「5」の場合
            case EventHistorySrchDataBO.L_CD_SOUSA:

                // エリア、県域、サービスセンタを設定します。
                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSitenNm(), 5));
                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getEigyoNm(), 5));
                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getScNm(), 10));

                // ビル、資産管理会社、フロアを設定します。
                tableColumnData.add(EventHistoryDispFormat.getDispBillLank(
                    dataBo.getBillRid(), dataBo.getBillTaNm(), dataBo.getBillNm(), dataBo.getBlrankNm(), 12));

                // ツールチップ情報の表示 ビル名称読み仮名、ENG設置
                getToolTipInfoBill(dataBo, tableColumnData);
                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmBil(), 30));
                // CWK2-0083FC 修正開始
//                tableColumnData.add(EventHistoryDispFormat.replaceFull(
//                        EventHistoryDispFormat.getViewNm(
//                                dataBo.getFloorCd(), dataBo.getFloorTaNm(), dataBo.getFloorNm()), 5));
                tableColumnData.add(EventHistoryDispFormat.replaceFull(
                        EventHistoryDispFormat.getViewNm(
                                dataBo.getFloorCd(), dataBo.getFloorTaNm(), dataBo.getFloorNm()), 20));
                // CWK2-0083FC 修正終了

                // 対応装置名称を取得
                String taiouSotNm = EventHistoryDispFormat.getViewNm(
                        dataBo.getSotiRid(), dataBo.getTaiouSotNm(), dataBo.getSotNm1());
                // 号器を取得
                String goki = EventHistoryDispFormat.replaceInt(dataBo.getGoki());

                // 設備・号器,資産管理会社を設定
                // CWK2-0040SI4 修正開始
//                if (dataBo.getSotiRid() == NullValueConstants.LONG_NULL) {
//                    sbfDataWork.append(taiouSotNm);
//                } else if (dataBo.getSotNm1().equals(STR_NULL)) {
//                    sbfDataWork.append(taiouSotNm);
//                } else {
//                    sbfDataWork.append(taiouSotNm)
//                    .append(" ")
//                    .append(EventHistoryDispFormat.replaceFull(dataBo.getSotNm2(), 15))
//                    .append(" ")
//                    .append(goki);
//                }

                sbfDataWork.append(taiouSotNm)
                .append(" ")
                .append(EventHistoryDispFormat.replaceFull(dataBo.getSotNm2(), 15))
                .append(" ")
                .append(goki);
                // CWK2-0040SI4 修正終了

                tableColumnData.add(sbfDataWork.toString());
                sbfDataWork.delete(0, sbfDataWork.length());

                // 設備資産管理会社
                String sisanKanKonNm = EventHistoryDispFormat.getViewNm(
                                        dataBo.getSisnkaiSoRid(), dataBo.getSisnkaiTaNm(), dataBo.getSisnkaiNmSet());
                // 資産管理会社名称（混在）
                if (sisanKanKonNm != null && !sisanKanKonNm.equals("")) {
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(sisanKanKonNm, 30));
                } else {
                    tableColumnData.add(STR_NULL);
                }
                break;
            default:
                // エリア、県域、サービスセンタを設定します。
                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSitenNm(), 5));
                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getEigyoNm(), 5));
                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getScNm(), 10));

                // ビル、資産管理会社、フロアを設定します。
                tableColumnData.add(EventHistoryDispFormat.getDispBillNm(dataBo.getBlrankNm(),
                                                                  dataBo.getBillNm(),
                                                                  dataBo.getEventMCd()));
                // ツールチップ情報の表示 ビル名称読み仮名、ENG設置
                getToolTipInfoBill(dataBo, tableColumnData);
                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmBil(), 30));
                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getFloorNm(), 5));

                // 設備・号器,資産管理会社を設定
                // CWK2-0040SI4 修正終了
//                sbfDataWork.append(EventHistoryDispFormat.replaceFull(dataBo.getSotNm1(), 20))
//                           .append(" ")
//                           .append(EventHistoryDispFormat.replaceFull(dataBo.getSotNm2(), 15))
//                           .append(" ")
//                           .append(EventHistoryDispFormat.replaceInt(dataBo.getGoki()));

                // 診断情報でないもしくは、診断情報で親監視装置の場合
                if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_SINDAN
                       || (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN
                               && dataBo.getSotiId().equals(dataBo.getKoSotiId()))) {

                    sbfDataWork.append(EventHistoryDispFormat.replaceFull(dataBo.getSotNm1(), 20))
                               .append(" ")
                               .append(EventHistoryDispFormat.replaceFull(dataBo.getSotNm2(), 15))
                               .append(" ")
                               .append(EventHistoryDispFormat.replaceInt(dataBo.getGoki()));
                } else {

                    sbfDataWork.append(EventHistoryDispFormat.replaceFull(dataBo.getKoSotiNm1(), 20))
                               .append(" ")
                               .append(EventHistoryDispFormat.replaceFull(dataBo.getKoSotiNm2(), 15))
                               .append(" ")
                               .append(EventHistoryDispFormat.replaceInt(dataBo.getKoGoki()));
                }
                // CWK2-0040SI4 修正終了

                tableColumnData.add(sbfDataWork.toString());
                sbfDataWork.delete(0, sbfDataWork.length());

                // CWK2-0083FC 修正開始
//                // 資産管理会社名称
//                if (dataBo.getSisnkaiNmSet() != null && !dataBo.getSisnkaiNmSet().equals("")) {
//                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmSet(), 30));
//                } else {
//                    tableColumnData.add(STR_NULL);
//                }
                // 資産管理会社名称
                if (dataBo.getSisnkaiNmSet() != null && !dataBo.getSisnkaiNmSet().equals("")) {
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmSet(), 20));
                } else {
                    tableColumnData.add(STR_NULL);
                }
                // CWK2-0083FC 修正終了
                break;
            }

            // ツールチップ情報の表示
            getToolTipInfoSetsubi(dataBo, tableColumnData);

        // イベント履歴大区分を判定
        switch (dataBo.getEventLCd()) {

            // 警報「1」の場合
            case EventHistorySrchDataBO.L_CD_KEIHO:

                // イベント履歴中区分が診断情報「5」の場合
                if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN) {

                    // 警報種別,警報内容,対応区分,発生／復旧を設定
                    tableColumnData.add("診断情報");
                    tableColumnData.add(STR_NULL);
                    tableColumnData.add(STR_NULL);
                    tableColumnData.add(STR_NULL);
                // イベント履歴中区分が試験情報（警報マスク履歴）「7」の場合
                } else if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_TESTMASK) {

                    // 警報種別,警報内容,対応区分,発生／復旧を設定
                    tableColumnData.add("試験情報");
                    tableColumnData.add(STR_NULL);
                    tableColumnData.add(STR_NULL);
                    tableColumnData.add(STR_NULL);
                // 上記以外の場合
                } else {

                    // 警報種別,警報内容,対応区分,発生／復旧を設定
                    sbfDataWork.append(EventHistoryDispFormat.replaceFull(dataBo.getKeihousbtNm(), 10))
                                        .append(EventHistoryDispFormat.getDispKyoyuFlg(dataBo.getKyoyuFlg()));
                    tableColumnData.add(sbfDataWork.toString());
                    sbfDataWork.delete(0, sbfDataWork.length());

                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getKeihouNm(), 5));
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getTaioubunruiNm(), 15));
                    tableColumnData.add(EventHistoryDispFormat.replaceFlg(dataBo.getHeHuFlg(),
                            EventHistoryDispFormat.getConstValue(HE_HU_FLG_STR,
                                EventHistoryDispFormat.replaceZero(dataBo.getHeHuFlg())), 2));
                }
                break;
            // 対応「2」の場合
            case EventHistorySrchDataBO.L_CD_TAIOU:

                // イベント履歴中区分がアラーム通知「10」の場合
                if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_ALARM) {

                    // 警報種別,警報内容,対応区分,発生／復旧を設定
                    // CWK2-0030MA 修正開始
//                    tableColumnData.add(STR_NULL);
//                    tableColumnData.add(STR_NULL);
//                    tableColumnData.add(STR_NULL);
//                    tableColumnData.add(STR_NULL);
                    sbfDataWork.append(EventHistoryDispFormat.replaceFull(dataBo.getKeihousbtNm(), 10))
                                            .append(EventHistoryDispFormat.getDispKyoyuFlg(dataBo.getKyoyuFlg()));
                    tableColumnData.add(sbfDataWork.toString());
                    sbfDataWork.delete(0, sbfDataWork.length());

                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getKeihouNm(), 5));
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getTaioubunruiNm(), 15));
                    tableColumnData.add(EventHistoryDispFormat.replaceFlg(dataBo.getHeHuFlg(),
                            EventHistoryDispFormat.getConstValue(HE_HU_FLG_STR,
                                EventHistoryDispFormat.replaceZero(dataBo.getHeHuFlg())), 2));
                    // CWK2-0030MA 修正修了
                // 上記以外の場合
                } else {

                    // 警報種別,警報内容,対応区分を設定
                    sbfDataWork.append(EventHistoryDispFormat.replaceFull(dataBo.getKeihousbtNm(), 10))
                                     .append(EventHistoryDispFormat.getDispKyoyuFlg(dataBo.getKyoyuFlg()));
                    tableColumnData.add(sbfDataWork.toString());
                    sbfDataWork.delete(0, sbfDataWork.length());

                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getKeihouNm(), 5));
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getTaioubunruiNm(), 15));
                    // イベント履歴中区分が対応履歴情報「9」の場合
                    if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_RIREKI) {

                        // 発生／復旧を設定
                        tableColumnData.add(EventHistoryDispFormat.replaceFlg(dataBo.getHeHuFlg(),
                                EventHistoryDispFormat.getConstValue(HE_HU_FLG_STR,
                                    EventHistoryDispFormat.replaceZero(dataBo.getHeHuFlg())), 2));
                    // 上記以外の場合
                    } else {

                        // 発生／復旧を設定
                        tableColumnData.add(STR_NULL);
                    }
                }
                break;
            // 遠隔制御「4」の場合
            case EventHistorySrchDataBO.L_CD_ENKAKU:
            // 警報試験「6」の場合
            case EventHistorySrchDataBO.L_CD_KEIHOSIKEN:

                // 警報種別,警報内容,対応区分,発生／復旧を設定
                tableColumnData.add(STR_NULL);
                tableColumnData.add(STR_NULL);
                tableColumnData.add(STR_NULL);
                tableColumnData.add(STR_NULL);
                break;
            // 連絡・情報配信「3」の場合
            case EventHistorySrchDataBO.L_CD_RENRAKU:

                // 自動/手動区分CDが手動「1」の場合
                if (dataBo.getAutoKbnCd() == AutoKbnCdConstants.MANUAL) {

                    // 警報種別,警報内容,対応区分,発生／復旧を設定
                    tableColumnData.add(STR_NULL);
                    tableColumnData.add(STR_NULL);
                    tableColumnData.add(STR_NULL);
                    tableColumnData.add(STR_NULL);
                } else if (dataBo.getAutoKbnCd() == AutoKbnCdConstants.AUTOMATIC) {

                    // 警報種別,警報内容,対応区分,発生／復旧を設定
                    sbfDataWork.append(EventHistoryDispFormat.replaceFull(dataBo.getKeihousbtNm(), 10))
                                      .append(EventHistoryDispFormat.getDispKyoyuFlg(dataBo.getKyoyuFlg()));
                    tableColumnData.add(sbfDataWork.toString());
                    sbfDataWork.delete(0, sbfDataWork.length());

                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getKeihouNm(), 5));
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getTaioubunruiNm(), 15));
                    tableColumnData.add(EventHistoryDispFormat.replaceFlg(dataBo.getHeHuFlg(),
                            EventHistoryDispFormat.getConstValue(HE_HU_FLG_STR,
                                EventHistoryDispFormat.replaceZero(dataBo.getHeHuFlg())), 2));
                }
                break;
            // 操作「5」の場合
            case EventHistorySrchDataBO.L_CD_SOUSA:

                // 警報種別,警報内容,対応区分,発生／復旧を設定
                sbfDataWork.append(EventHistoryDispFormat.replaceFull(dataBo.getKeihousbtNm(), 10))
                                        .append(EventHistoryDispFormat.getDispKyoyuFlg(dataBo.getKyoyuFlg()));
                tableColumnData.add(sbfDataWork.toString());
                sbfDataWork.delete(0, sbfDataWork.length());

                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getKeihouNm(), 5));
                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getTaioubunruiNm(), 15));
                tableColumnData.add(EventHistoryDispFormat.replaceFlg(dataBo.getHeHuFlg(),
                        EventHistoryDispFormat.getConstValue(HE_HU_FLG_STR,
                            EventHistoryDispFormat.replaceZero(dataBo.getHeHuFlg())), 2));
                break;
            default:

                break;
        }

        // 詳細情報を設定
        getCsvDetileData(cp, dataBo, tableColumnData);
        // 診断情報
        if (dataBo.getShindanG() != null && !dataBo.getShindanG().equals("")) {
            // 診断情報を有りを設定します。
            // CWK2-0040SI4 修正行
//            tableColumnData.add(RELATED_FILE_STR);
            tableColumnData.add(SONZAI_H_STR[1]);
        } else {
            // 診断情報をハイフン（無し）を設定します。
            // CWK2-0040SI4 修正行
//            tableColumnData.add(STR_NULL);
            tableColumnData.add(SONZAI_H_STR[0]);
        }

        // 関連ファイルを設定します。
        if (dataBo.getRelatedFileList() != null && dataBo.getRelatedFileList().size() > 0) {
            // 関連ファイルを有りを設定します。
            tableColumnData.add(RELATED_FILE_STR);
        } else {
            // 関連ファイルをハイフン（無し）を設定します。
            tableColumnData.add(STR_NULL);
        }

        // イベント履歴大区分を判定
        switch (dataBo.getEventLCd()) {

            // 警報「1」の場合
            case EventHistorySrchDataBO.L_CD_KEIHO:

                // 端末種別,ＩＰアドレスを設定
                tableColumnData.add(STR_NULL);
                tableColumnData.add(STR_NULL);

                // 会社,部署,担当者を設定
                tableColumnData.add(STR_NULL);
                tableColumnData.add(STR_NULL);
                tableColumnData.add(STR_NULL);
                break;
            // 対応「2」の場合
            case EventHistorySrchDataBO.L_CD_TAIOU:

                // イベント履歴中区分がアラーム通知「10」の場合
                if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_ALARM) {

                    // CWK2-0030MA 修正開始
//                    // 端末種別,ＩＰアドレスを設定
//                    tableColumnData.add(STR_NULL);
//                    tableColumnData.add(EventHistoryDispFormat.replaceHalf(dataBo.getIpAddress(), 19));
//
//                    // 会社,部署,担当者を設定
//                    tableColumnData.add(STR_NULL);
//                    tableColumnData.add(STR_NULL);
//                    tableColumnData.add("システム自動");
                    // 端末種別,ＩＰアドレスを設定
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getKtermSbtNm(), 10));
                    tableColumnData.add(EventHistoryDispFormat.replaceHalf(dataBo.getIpAddress(), 19));

                    // 会社,部署,担当者を設定
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getKaisyaNm(), 20));
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getBusyoNm(), 30));
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getTantosyaNm(), 15));
                    // CWK2-0030MA 修正修了
                // 上記以外の場合
                } else {

                    // 端末種別,ＩＰアドレスを設定
                    tableColumnData.add(STR_NULL);
                    tableColumnData.add(STR_NULL);

                    // 会社,部署,担当者を設定
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getKaisyaNm(), 20));
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getBusyoNm(), 30));
                    tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getTantosyaNm(), 15));
                }
                break;
            // CWK2-0025MA 追加開始
            // 連絡・情報配信「3」の場合
            case EventHistorySrchDataBO.L_CD_RENRAKU:

                // 端末種別,ＩＰアドレスを設定
                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getKtermSbtNm(), 10));
                tableColumnData.add(EventHistoryDispFormat.replaceHalf(dataBo.getIpAddress(), 19));

                // 会社,部署,担当者を設定
                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouCompNm(), 20));
                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouBumnNm(), 30));
                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouNm(), 15));
                break;
            // CWK2-0025MA 追加終了
            default:

                // 端末種別,ＩＰアドレスを設定
                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getKtermSbtNm(), 10));
                tableColumnData.add(EventHistoryDispFormat.replaceHalf(dataBo.getIpAddress(), 19));

                // 会社,部署,担当者を設定
                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getKaisyaNm(), 20));
                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getBusyoNm(), 30));
                tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getTantosyaNm(), 15));
                break;
        }
        return tableColumnData;
    }

    /**
     * <p>[概 要] ＣＳＶデータのリスト部のデータを編集して設定します。</p>
     * <p>[詳 細] イベント履歴 （発生・復旧ペア）の出力用に編集した値を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-33 追加。</p>
     * @param cp イベント履歴表示用の画面間オブジェクト
     * @param dataBo イベント履歴確認項目を格納したBO
     * @return テーブルデータ表示用の配列
     */
    private ArrayList getCsvPairListData(EventHistoryDispCP cp, EventHistorySrchDataBO dataBo) {
        tableColumnPairData = new ArrayList();
        // 発生日時を設定
        tableColumnPairData.add(EventHistoryDispFormat.getHatuDate(dataBo.getEventDt(), dataBo.getKeihodtSbt()));
        // 復旧日時を設定
        if (dataBo.getHukuDt() == null) {
            tableColumnPairData.add("");
        } else {
            tableColumnPairData.add(EventHistoryDispFormat.getHukuDate(dataBo.getHukuDt(), dataBo.getKeihodtFuSbt()));
        }
        // エリア名称、県域、サービスセンタ名称を設定
        tableColumnPairData.add(EventHistoryDispFormat.replaceFull(dataBo.getSitenNm(), 5));
        tableColumnPairData.add(EventHistoryDispFormat.replaceFull(dataBo.getEigyoNm(), 5));
        tableColumnPairData.add(EventHistoryDispFormat.replaceFull(dataBo.getScNm(), 10));
        // ビルランクを日本語に変換
        String blRankNm = new String();
        if (BILL_RANK_KIGO_SAIJUYO.equals(dataBo.getBlrankNm())) {
            blRankNm = BILL_RANK_NM_SAIJUYO;
        } else if (BILL_RANK_KIGO_JUYO.equals(dataBo.getBlrankNm())) {
            blRankNm = BILL_RANK_NM_JUYO;
        } else if (BILL_RANK_KIGO_IPPAN.equals(dataBo.getBlrankNm())) {
            blRankNm = BILL_RANK_NM_IPPAN;
        }
        // ビルランクを設定
        tableColumnPairData.add(blRankNm);
        // ビル名称を設定
        tableColumnPairData.add(EventHistoryDispFormat.replaceFull(dataBo.getBillNm(), 12));
        // 設置フロアを設定
        tableColumnPairData.add(EventHistoryDispFormat.replaceFull(dataBo.getFloorNm(), 5));
        // 設備名称(共通)、設備名称(個別)、号器を設定
        sbfDataWork.delete(0, sbfDataWork.length());
        sbfDataWork.append(EventHistoryDispFormat.replaceFull(dataBo.getSotNm1(), 20))
                   .append(" ")
                   .append(EventHistoryDispFormat.replaceFull(dataBo.getSotNm2(), 15))
                   .append(" ")
                   .append(EventHistoryDispFormat.replaceInt(dataBo.getGoki()));
        tableColumnPairData.add(sbfDataWork.toString());
        sbfDataWork.delete(0, sbfDataWork.length());

        // 設備資産管理会社名称を設定
        if (dataBo.getSisnkaiNmSet() != null && !"".equals(dataBo.getSisnkaiNmSet())) {
            tableColumnPairData.add(EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmSet(), 20));
        } else {
            tableColumnPairData.add(STR_NULL);
        }
        // 警報種別名称を設定
        sbfDataWork.append(EventHistoryDispFormat.replaceFull(dataBo.getKeihousbtNm(), 10))
                                .append(EventHistoryDispFormat.getDispKyoyuFlg(dataBo.getKyoyuFlg()));
        tableColumnPairData.add(sbfDataWork.toString());
        sbfDataWork.delete(0, sbfDataWork.length());
        // 警報内容名称を設定
        String wk2 = EventHistoryDispFormat.replaceFull(dataBo.getKeihouNm(), 5);
        if (STR_NULL.equals(wk2)) {
            tableColumnPairData.add("");
        } else {
            tableColumnPairData.add(wk2);
        }
        // 対応分類名称を設定
        String wk = EventHistoryDispFormat.replaceFull(dataBo.getTaioubunruiNm(), 15);
        if (STR_NULL.equals(wk)) {
            tableColumnPairData.add("");
        } else {
            tableColumnPairData.add(wk);
        }
        // ＲＥ状態を設定
        sbfDataWork.append(EventHistoryDispFormat.replaceFlg(dataBo.getResikenFlg(),
                EventHistoryDispFormat.getConstValue(SIKEN_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getResikenFlg())), 3));
        if (EventHistoryDispFormat.STR_NULL.equals(sbfDataWork.toString())) {
            tableColumnPairData.add("");
        } else {
            tableColumnPairData.add(sbfDataWork.toString());
        }
        sbfDataWork.delete(0, sbfDataWork.length());
        // 設備試験を設定
        sbfDataWork.append(EventHistoryDispFormat.replaceFlg(dataBo.getSikenFlg(),
                EventHistoryDispFormat.getConstValue(SIKEN_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getSikenFlg())), 3));
        if (EventHistoryDispFormat.STR_NULL.equals(sbfDataWork.toString())) {
            tableColumnPairData.add("");
        } else {
            tableColumnPairData.add(sbfDataWork.toString());
        }
        sbfDataWork.delete(0, sbfDataWork.length());
        // 設備新設を設定
        sbfDataWork.append(EventHistoryDispFormat.replaceFlg(dataBo.getSinsetuFlg(),
                EventHistoryDispFormat.getConstValue(SHINSETSU_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getSinsetuFlg())), 3));
        if (EventHistoryDispFormat.STR_NULL.equals(sbfDataWork.toString())) {
            tableColumnPairData.add("");
        } else {
            tableColumnPairData.add(sbfDataWork.toString());
        }

        return tableColumnPairData;
    }

    /**
     * <p>[概 要] ＣＳＶデータのリスト部のデータを編集して設定します。</p>
     * <p>[詳 細] イベント履歴 （複合）の出力用に編集した値を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cp イベント履歴表示用の画面間オブジェクト
     * @return イベント履歴出力用リスト
     */
    private ArrayList setEvnetHistoryMultiDataList(EventHistoryDispCP cp) {

        // イベント履歴一時格納用リストです。
        ArrayList tmpEventList = new ArrayList();
        // 対応履歴一時格納用リストです。
        ArrayList supportHistoryList = new ArrayList();
        // CWK2-0066SI4 修正開始
        // 警告（復旧）一時格納用リストです。
//        ArrayList restorationList = null;
        // 対応基本一時格納用リストです。
        ArrayList supportInfoList = null;
        // CWK2-0066SI4 修正終了

        // CWK2-0040SI4 修正開始
        // 診断情報（親監視装置）一時格納用リストです。
        ArrayList sindanTempList = null;
        // 診断情報（子監視装置）一時格納用リストです。
        ArrayList sindanKoTempList = null;
        // CWK2-0040SI4 修正終了

        // イベント履歴のBOです。
        EventHistorySrchDataBO dataBo = null;
        // 一時格納用リストです。
        ArrayList alDataBoTmp = null;

        // 操作履歴項目(機能起動・データ操作)です。
        alDataBoTmp = (ArrayList)cp.getEventHistoryGetList();
        if (alDataBoTmp != null) {
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 操作履歴項目のイベント区分を設定します
                eventHstDspMtCL.setEventHistoryEventKbn(dataBo);
                // CWK2-0066SI4 修正行
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_SOUSA,
//                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_SOUSA,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // Listに格納します。
                tmpEventList.add(dataBo);
            }
        }

        // 操作履歴項目(警報確認)です。
        alDataBoTmp = (ArrayList)cp.getEventHistoryAlarmGetList();
        if (alDataBoTmp != null) {
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 操作履歴項目のイベント区分を設定します
                eventHstDspMtCL.setEventHistoryEventKbn(dataBo);
                // CWK2-0066SI4 修正行
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_SOUSA,
//                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_SOUSA,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // Listに格納します。
                tmpEventList.add(dataBo);
            }
        }

        // 警報履歴項目です。
        alDataBoTmp = (ArrayList)cp.getEventAlarmHistoryGetList();
        if (alDataBoTmp != null) {
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 警報履歴項目のイベント区分を設定します
                eventHstDspMtCL.setAlarmHistoryEventKbn(dataBo);

                // CWK2-0066SI4 修正開始
//                // 発生の場合は通常のListに格納します。
//                if (dataBo.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
//                    // Listに格納します。
//                    tmpEventList.add(dataBo);
//                // 復旧の場合は、復旧のリストに格納します。
//                } else if (dataBo.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
//                    // Listに格納します。
//                    restorationList.add(dataBo);
//                } else {
//                    // 発生復旧エラーです。
//                    if (MHH.isDebug()) {
//                        MHH.debug("発生／復旧フラグエラーです。" + dataBo.getKeihoId());
//                    }
//                }
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                        dataBo.getEventDt(), dataBo.getKeihoId(),
//                            EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_KEIHOR,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了

                // Listに格納します。
                tmpEventList.add(dataBo);
                // CWK2-0066SI4 修正終了
            }
        }

        // 警報マスク履歴項目です。
        alDataBoTmp = (ArrayList)cp.getEventAlarmMaskHistoryGetList();
        if (alDataBoTmp != null) {
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 警報マスク履歴項目のイベント区分を設定します
                eventHstDspMtCL.setAlarmMaskHistoryEventKbn(dataBo);
                // CWK2-0066SI4 修正行
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_MASK,
//                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_MASK,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // Listに格納します。
                tmpEventList.add(dataBo);
            }
        }

        // 診断情報のリストを画面間パラメータから取得します。
        alDataBoTmp = (ArrayList)cp.getSindanInfoGetList();
        if (alDataBoTmp != null) {
            // CWK2-0040SI4 修正開始
            sindanTempList = new ArrayList();
            sindanKoTempList  = new ArrayList();
            // CWK2-0040SI4 修正終了

            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 診断項目のイベント区分を設定します
                eventHstDspMtCL.setSindanInfoHistoryEventKbn(dataBo);
                // CWK2-0066SI4 修正行
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_SINDAN,
//                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_SINDAN,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        dataBo.getShindanG(), dataBo.getSotiId(), dataBo.getKoSotiId()));

                // Listに格納します。
//                tmpEventList.add(dataBo);

                // 親監視装置の場合
                if (dataBo.getSotiId().equals(dataBo.getKoSotiId())) {
                    sindanTempList.add(dataBo);
                } else {
                    sindanKoTempList.add(dataBo);
                }
                // CWK2-0040SI4 修正終了
            }
        }

        // 対応基本項目です。
        alDataBoTmp = (ArrayList)cp.getEventSupportBasicGetList();
        if (alDataBoTmp != null) {
            // CWK2-0066SI4 修正行
            supportInfoList = new ArrayList();
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 対応基本項目のイベント区分を設定します
                eventHstDspMtCL.setSupportBasicEventKbn(dataBo);
                // CWK2-0066SI4 修正開始
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_TAIOU,
//                        dataBo.getTaiouId(), dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_TAIOU,
                        dataBo.getTaiouId(), dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // Listに格納します。
//                tmpEventList.add(dataBo);
                supportInfoList.add(dataBo);
                // CWK2-0066SI4 修正終了
            }
        }

        // 連絡・情報配信項目です。
        alDataBoTmp = (ArrayList)cp.getEventContactInfoPublishGetList();
        if (alDataBoTmp != null) {
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 連絡・情報配信項目のイベント区分を設定します
                eventHstDspMtCL.setContactInfoPublishEventKbn(dataBo);
                // CWK2-0066SI4 修正行
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_RENRAKU,
//                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_RENRAKU,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // Listに格納します。
                tmpEventList.add(dataBo);
            }
        }

        // 一般遠隔制御項目です。
        alDataBoTmp = (ArrayList)cp.getEventGeneralRemoteOperaGetList();
        if (alDataBoTmp != null) {
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 一般遠隔制御項目のイベント区分を設定します
                eventHstDspMtCL.setGeneralRemoteOperaEventKbn(dataBo);
                // CWK2-0066SI4 修正行
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_ENKAKU,
//                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_ENKAKU,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // Listに格納します。
                tmpEventList.add(dataBo);
            }
        }

        // MACS空調設備制御項目です。
        alDataBoTmp = (ArrayList)cp.getEventMACSEqipOperaGetList();
        if (alDataBoTmp != null) {
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // MACS空調設備制御項目のイベント区分を設定します
                eventHstDspMtCL.setMACSEqipOperaEventKbn(dataBo);
                // CWK2-0066SI4 修正行
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_ENKAKU,
//                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_ENKAKU,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // リストに格納します。
                tmpEventList.add(dataBo);
            }
        }

        // システム警報試験項目です。
        alDataBoTmp = (ArrayList)cp.getEventSystemAlarmTestGetList();
        if (alDataBoTmp != null) {
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // システム警報試験項目のイベント区分を設定します
                eventHstDspMtCL.setSystemAlarmEventKbn(dataBo);
                // CWK2-0066SI4 修正行
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_KEIHOSIKEN,
//                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_KEIHOSIKEN,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // リストに格納します。
                tmpEventList.add(dataBo);
            }
        }

        // アラーム通知項目です。
        alDataBoTmp = (ArrayList)cp.getAlarmeNotificationGetList();
        if (alDataBoTmp != null) {
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // アラーム通知項目のイベント区分を設定します
                eventHstDspMtCL.setAlarmeNotificationEventKbn(dataBo);
                // CWK2-0066SI4 修正行
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_ALARM,
//                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_ALARM,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // リストに格納します。
                tmpEventList.add(dataBo);
            }
        }

        // 対応履歴をリストに設定します。
        // CWK2-0066SI4 修正開始
//        if ((tmpEventList != null && tmpEventList.size() > 0)
//                || (ArrayList)cp.getEventSupportHistoryGetList() != null) {
        if ((supportInfoList != null && supportInfoList.size() > 0)
            || (ArrayList)cp.getEventSupportHistoryGetList() != null) {
        // CWK2-0066SI4 修正終了

            // 対応基本項目の件数を取得します。
            int basicCount = 0;
            if (cp.getEventSupportBasicGetList() != null) {
                basicCount = cp.getEventSupportBasicGetList().size();
            }

            // 対応履歴項目を取得します。
            alDataBoTmp = (ArrayList)cp.getEventSupportHistoryGetList();
            if (alDataBoTmp != null) {
                for (int i = 0; i < alDataBoTmp.size(); i++) {
                    // リクエストBOを取得します。
                    dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                    // 対応履歴項目のイベント区分を設定します
                    eventHstDspMtCL.setSupportHistoryEventKbn(dataBo);

                    // 対応履歴のみの場合は、イベント履歴のリストに設定します。
                    if (basicCount > 0) {
                        // Listに格納します。
                        supportHistoryList.add(dataBo);
                    } else {
                        // CWK2-0066SI4 修正行
                        // ソートキーを設定
                        // CWK2-0040SI4 修正開始
//                        dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                                dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_TAIOUR,
//                                dataBo.getTaiouId(), dataBo.getEventDt()));
                        dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                                dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_TAIOUR,
                                dataBo.getTaiouId(), dataBo.getEventDt(),
                                EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                                EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                        // CWK2-0040SI4 修正終了
                        // リストに格納します。
                        tmpEventList.add(dataBo);
                    }
                }
            }

            // CWK2-0066SI4 修正開始
//            // ソート処理を行います。
//            tmpEventList = eventHstDspMtCL.sortDataList(tmpEventList);
//
//            // 対応履歴処理です。
//            if (supportHistoryList != null && supportHistoryList.size() > 0) {
//                // ソート処理を行います。
//                supportHistoryList = eventHstDspMtCL.sortDataList(supportHistoryList);
//                // 対応基本に紐づくように対応履歴を画面表示用のリストに設定します。
//                tmpEventList = eventHstDspMtCL.addSupportHistoryDataList(tmpEventList, supportHistoryList);
//            }

//            // 警報（復旧）処理です。
//            if (restorationList != null && restorationList.size() > 0) {
//                // ソート処理を行います。
//                restorationList = eventHstDspMtCL.sortDataList(restorationList);
//                // 発生に紐づくように復旧を画面表示用のリストに設定します。
//                tmpEventList = eventHstDspMtCL.addRestorationDataList(tmpEventList, restorationList);
//            }

            // CWK2-0040SI4 修正開始
            if ((sindanTempList != null && sindanTempList.size() > 0)
                 || (sindanKoTempList != null && sindanKoTempList.size() > 0)) {
                // 診断情報を設定
                tmpEventList.addAll(EventHistoryComProcess.setSindanList(
                        sindanTempList, sindanKoTempList, EventHistorySrchDataBO.LIST_PTN_MULTI));
            }
            // CWK2-0040SI4 修正終了

            // 対応履歴処理です。
            if ((supportInfoList != null && supportInfoList.size() > 0)
                || (supportHistoryList != null && supportHistoryList.size() > 0)) {

                if (supportHistoryList != null && supportHistoryList.size() > 0) {

                    // 対応基本に紐づくように対応履歴を画面表示用のリストに設定します。
                    tmpEventList.addAll(EventHistoryComProcess.setTaiouList(supportInfoList, supportHistoryList));
                } else if (supportInfoList != null && supportInfoList.size() > 0) {

                    // 対応基本を設定
                    tmpEventList.addAll(supportInfoList);
                }
                // 開放
                supportInfoList    = null;
                supportHistoryList = null;
            }

            // ソート処理を行います。
            tmpEventList = EventHistoryComProcess.sortDataList(tmpEventList);
            // CWK2-0066SI4 修正終了
        }
        // イベント履歴のリストに格納されたリストを設定します。
        return tmpEventList;
    }

    /**
     * <p>[概 要] ＣＳＶデータのヘッダ部の出力を編集します。</p>
     * <p>[詳 細] ＣＳＶデータのヘッダ部の出力（詳細情報）を設定し、各イベントの存在フラグを設定する。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cp イベント履歴表示用の画面間オブジェクト
     * @param csvlist ヘッダ名称格納リスト
     */
    private void setHeadList(EventHistoryDispCP cp, ArrayList csvlist) {

        // 警報履歴のヘッダを設定。
        if (cp.getEventAlarmHistoryGetList() != null
                && cp.getEventAlarmHistoryGetList().size() > 0) {
            // 警報履歴のデータ存在フラグを設定
            alarmHistoryExistFlg = true;
            cnvStrToAryList(csvlist, KEIHO_DETAILS);
        }

        // CWK2-0040SI4 修正開始
        // 診断情報のヘッダを設定。
//        if (cp.getSindanInfoGetList() != null
//                && cp.getSindanInfoGetList().size() > 0) {
//            // 診断情報のデータ存在フラグを設定
//            sindanInfoExistFlg = true;
//            csvlist.add(SINDAN_DETAILS);
//        }
        // CWK2-0040SI4 修正終了

        // 警報マスク履歴のヘッダを設定。
        if (cp.getEventAlarmMaskHistoryGetList() != null
                && cp.getEventAlarmMaskHistoryGetList().size() > 0) {
            // 警報マスク履歴のデータ存在フラグを設定
            alarmMaskExistFlg = true;
            csvlist.add(MASK_DETAILS);
        }

        // 対応基本のヘッダを設定。
        if ((cp.getEventSupportBasicGetList() != null && cp.getEventSupportBasicGetList().size() > 0)
                || (cp.getEventSupportHistoryGetList() != null && cp.getEventSupportHistoryGetList().size() > 0)) {

            // 対応基本のヘッダを設定。
            if ((cp.getEventSupportBasicGetList() != null
                    && cp.getEventSupportBasicGetList().size() > 0)) {
                // 対応基本のデータ存在フラグを設定
                supportBasicExistFlg = true;
                cnvStrToAryList(csvlist, TAIOU_DETAILS);
            }
            // 対応履歴のヘッダを設定。
            if (cp.getEventSupportHistoryGetList() != null
                    && cp.getEventSupportHistoryGetList().size() > 0) {
                // 対応履歴のデータ存在フラグを設定
                supportHistoryExistFlg = true;

                // 対応基本が存在しない場合は対応番号を付加する
                if (!supportBasicExistFlg) {
                    csvlist.add(TAIROUR_TAIOU_NO_DETAILS);
                }
                cnvStrToAryList(csvlist, TAIOUR_DETAILS);
            }
        }

        // アラーム通知のヘッダを設定。
        if (cp.getAlarmeNotificationGetList() != null
                && cp.getAlarmeNotificationGetList().size() > 0) {
            // アラーム通知のデータ存在フラグを設定
            alarmeNotificationExistFlg = true;
            csvlist.add(TALARM_DETAILS);
        }

        // 連絡・情報配信履歴のヘッダを設定。
        if (cp.getEventContactInfoPublishGetList() != null
                && cp.getEventContactInfoPublishGetList().size() > 0) {
            // 連絡・情報配信履歴のデータ存在フラグを設定
            contactInfonExistFlg = true;
            cnvStrToAryList(csvlist, RENRAKU_DETAILS);
        }

        // 遠隔制御項目のヘッダを設定。
        if ((cp.getEventGeneralRemoteOperaGetList() != null && cp.getEventGeneralRemoteOperaGetList().size() > 0)
                || (cp.getEventMACSEqipOperaGetList() != null && cp.getEventMACSEqipOperaGetList().size() > 0)) {

            // 一般遠隔制御のヘッダを設定
            cnvStrToAryList(csvlist, IPAN_DETAILS);
            if ((cp.getEventGeneralRemoteOperaGetList() != null
                && cp.getEventGeneralRemoteOperaGetList().size() > 0)) {
                // 一般遠隔制御のデータ存在フラグを設定
                generalRemoteOperaExistFlg = true;

            }
            // MACS遠隔制御のヘッダを設定
            if (cp.getEventMACSEqipOperaGetList() != null
                && cp.getEventMACSEqipOperaGetList().size() > 0) {
                cnvStrToAryList(csvlist, MACS_DETAILS);
                // ＭＡＣＳ遠隔制御のデータ存在フラグを設定
                macsEqipOperaExistFlg = true;
            }
        }

        // 操作履歴(機能起動・データ操作・警報確認)のヘッダを設定。
        if ((cp.getEventHistoryGetList() != null && cp.getEventHistoryGetList().size() > 0)
            || (cp.getEventHistoryAlarmGetList() != null && cp.getEventHistoryAlarmGetList().size() > 0)) {
            // 操作履歴のデータ存在フラグを設定
            eventHistoryExistFlg = true;
            // 警報確認のデータ存在フラグを設定
            eventHistoryAlarmExistFlg = true;
            csvlist.add(EVENT_DETAILS);
        }

        // システム警報試験のヘッダを設定。
        if (cp.getEventSystemAlarmTestGetList() != null
                && cp.getEventSystemAlarmTestGetList().size() > 0) {
            // システム警報試験のデータ存在フラグを設定
            systemAlarmTestExistFlg = true;
            cnvStrToAryList(csvlist, SALARM_DETAILS);
        }
    }

    /**
     * <p>[概 要] ビルのツールチップ情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo  イベント履歴検索設定機能用データ BO
     * @param tableColumnData  ＣＳＶ出力リスト
     */
    private void getToolTipInfoBill(EventHistorySrchDataBO dataBo, ArrayList tableColumnData) {

        // 対応の場合は名称のみチェックします。
        if (dataBo.getEventLCd() == EventHistorySrchDataBO.L_CD_TAIOU) {
            // ビル読み仮名です。
            tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getBillKnm() , 30));
        // その他の場合はコードもチェックします。
        } else {
            // ビル読み仮名です。
            tableColumnData.add(EventHistoryDispFormat.repBillKnm(dataBo.getBillKnm(), dataBo.getEventMCd()));
        }

        // イベント履歴大区分が警報「1」の場合
        if (dataBo.getEventLCd() == EventHistorySrchDataBO.L_CD_KEIHO) {
            // ENG設置を設定
            tableColumnData.add(EventHistoryDispFormat.replaceFlg(dataBo.getEngineFlg(),
                                            EventHistoryDispFormat.getConstValue(ENGINE_FLG_STR,
                                                    EventHistoryDispFormat.replaceZero(dataBo.getEngineFlg())), 5));
        } else {
            tableColumnData.add(STR_NULL);
        }
    }

    /**
     * <p>[概 要] 設備のツールチップの情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo  イベント履歴検索設定機能用データ BO
     * @param tableColumnData  ＣＳＶ出力リスト
     */
    private void getToolTipInfoSetsubi(EventHistorySrchDataBO dataBo, ArrayList tableColumnData) {

        // 資産管理事業所です。
        String sisnjgshNm = null;
        // 設備群です。
        String sotignNm = null;
        // 設備種別群です。
        String sotisbtNm = null;

        // 資産管理事業所です。
        sisnjgshNm = EventHistoryDispFormat.replaceFull(dataBo.getSisnjgshNm(), 20);

        // CWK2-0040SI4 修正開始
//        // 設備群です。
//        sotignNm = EventHistoryDispFormat.replaceFull(dataBo.getSotignNm(), 12);
//        // 設備種別群です。
//        sotisbtNm = EventHistoryDispFormat.replaceFull(dataBo.getSotisbtNm(), 24);

        // 診断情報でないもしくは、診断情報で親監視装置の場合
        if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_SINDAN
               || (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN
                    && dataBo.getSotiId().equals(dataBo.getKoSotiId()))) {

            // 設備群です。
            sotignNm = EventHistoryDispFormat.replaceFull(dataBo.getSotignNm(), 12);
            // 設備種別群です。
            sotisbtNm = EventHistoryDispFormat.replaceFull(dataBo.getSotisbtNm(), 24);
        } else {

            // 設備群(子装置群名称）です。
            sotignNm = EventHistoryDispFormat.replaceFull(dataBo.getKoSotignNm(), 12);
            // 設備種別群（子設備種別郡名称）です。
            sotisbtNm = EventHistoryDispFormat.replaceFull(dataBo.getKoSotisbtNm(), 24);
        }
        // CWK2-0040SI4 修正終了

        // イベント履歴大区分を判定
        switch (dataBo.getEventLCd()) {

            // 警報「1」の場合
            case EventHistorySrchDataBO.L_CD_KEIHO:

                // イベント履歴中区分が警報マスク「7」以外の場合
                if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_TESTMASK) {

                    // 資産管理事業所を設定します。
                    tableColumnData.add(sisnjgshNm);

                    // ユニット数取得日時がある場合
                    if (dataBo.getUnitSyuMdt() != null && !dataBo.getUnitSyuMdt().equals("")) {

                        // ユニット台数を設定します。
                        tableColumnData.add(EventHistoryDispFormat.replaceInt(dataBo.getUnitSu()));
                    } else {
                        tableColumnData.add(STR_NULL);
                    }
                } else {
                    tableColumnData.add(STR_NULL);
                    tableColumnData.add(STR_NULL);
                }
                break;
            // 対応「2」の場合
            case EventHistorySrchDataBO.L_CD_TAIOU:

                // 資産管理事業所を設定します。
                tableColumnData.add(sisnjgshNm);

                // ユニット数取得日時がある場合
                if (dataBo.getUnitSyuMdt() != null && !dataBo.getUnitSyuMdt().equals("")) {

                    // ユニット台数を設定します。
                    tableColumnData.add(EventHistoryDispFormat.replaceInt(dataBo.getUnitSu()));
                } else {
                    tableColumnData.add(STR_NULL);
                }
                break;
            default:

                // 資産管理事業所を設定します。
                tableColumnData.add(sisnjgshNm);
                // ユニット台数を設定します。
                tableColumnData.add(STR_NULL);
                break;
        }

        // イベント履歴大区分が警報試験「6」以外の場合
        if (dataBo.getEventLCd() != EventHistorySrchDataBO.L_CD_KEIHOSIKEN) {

            // 設備群を設定します。
            tableColumnData.add(sotignNm);
            // イベント履歴大区分が操作「5」以外の場合
            if (dataBo.getEventLCd() != EventHistorySrchDataBO.L_CD_SOUSA) {

                // 設備種別群を設定します。
                tableColumnData.add(sotisbtNm);
            } else {
                tableColumnData.add(STR_NULL);
            }
        } else {
            // 設備群を設定します。
            tableColumnData.add(STR_NULL);
            // 設備種別群を設定します。
            tableColumnData.add(STR_NULL);
        }
    }

    /**
     * <p>[概 要] 経過時間を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tsVal 発生日時
     * @param tsValb 復旧日時
     * @param keihodtHaSbt 警報日時識別（発生）
     * @param keihodtFuSbt 警報日時識別（復旧）
     * @return 置き換え後の値
     */
    public String getKeikaTime(Timestamp tsVal, Timestamp tsValb, int keihodtHaSbt, int keihodtFuSbt) {
        // 返却値です。
        StringBuffer result  = new StringBuffer();

        if (tsVal == null || tsValb == null) {
            result.append(STR_NULL);
        } else {
            // 警報日時識別（発生）、警報日時識別（復旧）のいずれかが０の場合
            if (keihodtHaSbt == 0 || keihodtFuSbt == 0) {
                // 括弧をつけて整形します。
                result.append("(").append(diffDatetime(tsVal, tsValb)).append(")");
            } else {
                // 整形します。
                result.append(diffDatetime(tsVal, tsValb));
            }
        }
        return result.toString();
    }

    /**
     * <p>[概 要] 日付の減算を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param datefrom 発生日時
     * @param dateto 復旧日時
     * @return 日付の差（時分秒）
     */
    private String diffDatetime(Timestamp datefrom, Timestamp dateto) {

        long difflen = 0;

        // 戻り値
        StringBuffer sbReturn = new StringBuffer();
        StringBuffer sbWork = new StringBuffer();

        Date t1 = datefrom;
        Date t2 = dateto;

        // 開始日の方が大きい場合
        if (t1.getTime() > t2.getTime()) {
            // エラー
            return STR_NULL;
        }

        // 日付の差を求める
        difflen = t2.getTime() - t1.getTime();

        // 日付の差 diff はミリ秒になっているので、
        // 時間
        sbReturn.append(String.valueOf(difflen / HOUR_MS)).append(TIME_SPLIT);
        difflen = (difflen % HOUR_MS);
        // 分
        sbWork.append("0").append(String.valueOf(difflen / MINITS_MS));
        sbReturn.append(sbWork.substring(sbWork.length() - 2, sbWork.length())).append(TIME_SPLIT);
        difflen = (difflen % MINITS_MS);
        sbWork.delete(0, sbReturn.length());
        // 秒
        sbWork.append("0").append(String.valueOf(difflen / SECOUND_MS));
        sbReturn.append(sbWork.substring(sbWork.length() - 2, sbWork.length()));

        return sbReturn.toString();
    }

    /**
     * <p>[概 要] ヘッダ項目を設定します。</p>
     * <p>[詳 細] String配列からリストに格納します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param altList ArrayList
     * @param strAry String配列
     * @return String配列から変換したArrayList
     */
    public ArrayList cnvStrToAryList(ArrayList altList, String[] strAry) {

        for (int i = 0; i < strAry.length; i++) {
            altList.add(strAry[i]);
        }

        return altList;
    }

    /**
     * <p>[概 要] 警報履歴項目の詳細情報を取得します。</p>
     * <p>[詳 細] ＣＳＶ出力用の編集です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @param alEventNaiyo 共通処理で取得した計測情報
     * @return 詳細情報の配列
     */
    public List getAlarmHistoryEventNaiyo(EventHistorySrchDataBO dataBo, List alEventNaiyo) {

        // Ｍ系・簡易ＲＥ識別フラグを設定します。
        if (dataBo.getMbFlg() == MbFlgConstants.BKUPRE) {
            alEventNaiyo.add("Ｂ系");
        } else if (dataBo.getMbFlg() == MbFlgConstants.M) {
            alEventNaiyo.add("Ｍ系");
        } else {
            alEventNaiyo.add(STR_NULL);
        }

        // ＲＥ試験、設備試験を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getResikenFlg(),
                EventHistoryDispFormat.getConstValue(SIKEN_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getResikenFlg())), 3));

        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getSikenFlg(),
                EventHistoryDispFormat.getConstValue(SIKEN_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getSikenFlg())), 3));

        // 設備新設、遠隔試験を設定します。
        // CWK2-0141FC 修正開始
//        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getSinsetuFlg(),
//                EventHistoryDispFormat.getConstValue(SONZAI_STR,
//                    EventHistoryDispFormat.replaceZero(dataBo.getSinsetuFlg())), 3));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getSinsetuFlg(),
                EventHistoryDispFormat.getConstValue(SHINSETSU_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getSinsetuFlg())), 3));
        // CWK2-0141FC 修正終了
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getEnsikenFlg(),
                EventHistoryDispFormat.getConstValue(ENK_SIKEN_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getEnsikenFlg())), 3));

        // 警報マスク設定、警報マスクを設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMskFlg(),
                EventHistoryDispFormat.getConstValue(KEIHO_MASK_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoMskFlg())), 3));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMskcFlg(),
                EventHistoryDispFormat.getConstValue(MASK_FLG_STR,
        // CWK2-0082PT2 修正行
//                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoMskcFlg())), 3));
                        EventHistoryDispFormat.replaceZero(dataBo.getKeihoMskcFlg())), 4));

        // 停電マスク設定、停電マスクを設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getTidenmskFlg(),
                EventHistoryDispFormat.getConstValue(TIDEN_MASK_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getTidenmskFlg())), 3));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getTidenmskcFlg(),
                EventHistoryDispFormat.getConstValue(TIDEN_MASK_FLG_STR,
        // CWK2-0082PT2 修正行
//                    EventHistoryDispFormat.replaceZero(dataBo.getTidenmskcFlg())), 3));
                        EventHistoryDispFormat.replaceZero(dataBo.getTidenmskcFlg())), 4));

        // 放電中マスク、通信異常マスクを設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getHoudenFlg(),
                EventHistoryDispFormat.getConstValue(HOUDEN_MASK_FLG_STR,
        // CWK2-0082PT2 修正行
//                    EventHistoryDispFormat.replaceZero(dataBo.getHoudenFlg())), 3));
                        EventHistoryDispFormat.replaceZero(dataBo.getHoudenFlg())), 4));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getTushincFlg(),
                EventHistoryDispFormat.getConstValue(MASK_FLG_STR,
        // CWK2-0082PT2 修正行
//                    EventHistoryDispFormat.replaceZero(dataBo.getTushincFlg())), 3));
                        EventHistoryDispFormat.replaceZero(dataBo.getTushincFlg())), 4));

        // Ｂ系マスク、停電原因を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getBkeiFlg(),
                EventHistoryDispFormat.getConstValue(MASK_FLG_STR,
        // CWK2-0082PT2 修正行
//                    EventHistoryDispFormat.replaceZero(dataBo.getBkeiFlg())), 3));
                        EventHistoryDispFormat.replaceZero(dataBo.getBkeiFlg())), 4));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTidenGein(), 10));

        // 警報画面表示日時を設定します。
        // CWK2-0250PT2 修正開始
//        alEventNaiyo.add(EventHistoryDispFormat.getDateFormat(dataBo.getYokukaiMdt()));
        if ((dataBo.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE
                && dataBo.getKeihoSistCd() == KeihoSistCdConstants.BIZ_RGLT)
                || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.DT
                || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.US
                || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.RE_TESTING) {
            alEventNaiyo.add(STR_NULL_HALF);
        } else {
            alEventNaiyo.add(EventHistoryDispFormat.getDateFormat(dataBo.getYokukaiMdt()));
        }
        // CWK2-0250PT2 修正終了

        // 警報確認項目を表示します。
        if (dataBo.getAlarmConfirmInfoList() != null && dataBo.getAlarmConfirmInfoList().size() > 0) {
            setAlarmConfirmInfoList(dataBo, alEventNaiyo);
        } else {
            // ５件に満たない場合の補完
            for (int i = 0; i < 5; i++) {
                alEventNaiyo.add(STR_NULL);
                alEventNaiyo.add(STR_NULL);
                alEventNaiyo.add(STR_NULL);
                alEventNaiyo.add(STR_NULL);
                alEventNaiyo.add(STR_NULL);
                alEventNaiyo.add(STR_NULL);
            }
        }
        return alEventNaiyo;
    }

    /**
     * <p>[概 要] 警報履歴項目の警報確認情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @param alEventNaiyo 詳細情報のリスト
     */
    public void setAlarmConfirmInfoList(EventHistorySrchDataBO dataBo, List alEventNaiyo) {
        // 確認インデックスです。
        int alarmConfCount = 0;

        Iterator itrAlarmConf = dataBo.getAlarmConfirmInfoList().iterator();
        while (itrAlarmConf.hasNext()) {
            alarmConfCount++;
            EventAlarmConfirmInfoGetBO alarmConfBo = (EventAlarmConfirmInfoGetBO)itrAlarmConf.next();

            // 警報確認日時、警報確認端末名称を設定します。
            alEventNaiyo.add(EventHistoryDispFormat.getDateFormat(alarmConfBo.getKakuninMdt()));
            // CWK2-0082PT2 修正行
//            alEventNaiyo.add(EventHistoryDispFormat.replaceFullHyphen(alarmConfBo.getTermNm()));
            alEventNaiyo.add(EventHistoryDispFormat.replaceFullHyphen(alarmConfBo.getUserKbnNm()));

            // IPアドレス、警報確認会社を設定します。
            alEventNaiyo.add(EventHistoryDispFormat.replaceFull(alarmConfBo.getIpAddress(), 19));
            alEventNaiyo.add(EventHistoryDispFormat.replaceFull(alarmConfBo.getKakuCompNm(), 30));

            // 警報確認部署、警報確認担当者を設定します。
            alEventNaiyo.add(EventHistoryDispFormat.replaceFull(alarmConfBo.getKakuBumnNm(), 30));
            // CWK2-0082PT2 修正行
//            alEventNaiyo.add(EventHistoryDispFormat.replaceFull(alarmConfBo.getKakuBumnNm(), 20));
            alEventNaiyo.add(EventHistoryDispFormat.replaceFull(alarmConfBo.getKakuninNm(), 20));
        }

        // ５件に満たない場合の補完
        for (int i = alarmConfCount; i < 5; i++) {
            alEventNaiyo.add(STR_NULL);
            alEventNaiyo.add(STR_NULL);
            alEventNaiyo.add(STR_NULL);
            alEventNaiyo.add(STR_NULL);
            alEventNaiyo.add(STR_NULL);
            alEventNaiyo.add(STR_NULL);
        }
    }

    /**
     * <p>[概 要] 診断情報項目の詳細情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040SI4 対応により削除。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @param alEventNaiyo 詳細情報のリスト
     * @return 詳細情報の配列
     */
//    public List getAlarmHistoryDIEventNaiyo(EventHistorySrchDataBO dataBo, List alEventNaiyo) {
//
//        // 診断情報情報がない場合
//        if (dataBo.getSindan1() == null || StringUtil.rtrim(dataBo.getSindan1()).equals("")) {
//            alEventNaiyo.add(STR_NULL);
//        } else {
//            alEventNaiyo.add(dataBo.getSindan1());
//        }
//        return alEventNaiyo;
//    }

    /**
     * <p>[概 要] 警報履歴項目(試験情報)の詳細情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @param alEventNaiyo 詳細情報のリスト
     * @return 詳細情報の配列
     */
    public List getAlarmHistoryDTEventNaiyo(EventHistorySrchDataBO dataBo, List alEventNaiyo) {

        // 状態区分CDが設定日時「0」の場合
        if (dataBo.getJyotaiKbnCd() == JyotaiKbnCdConstants.SETUP) {

            alEventNaiyo.add("警報マスク開始");
        // 上記以外の場合(状態区分CDが解除日時「1」の場合)
        } else if (dataBo.getJyotaiKbnCd() == JyotaiKbnCdConstants.CANCEL) {
            alEventNaiyo.add("警報マスク終了");
        }

        // 詳細情報を返却
        return alEventNaiyo;
    }

    /**
     * <p>[概 要] 対応基本項目の詳細情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 対応基本項目を格納したBO
     * @param alEventNaiyo 詳細情報のリスト
     * @return 詳細情報の配列
     */
    public List getSupportBasicEventNaiyo(EventHistorySrchDataBO dataBo, List alEventNaiyo) {

        // 対応番号、対応状態を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouNo(), 11));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouJyoutaiNm(), 5));

        // ＳＣ引継、対応優先度を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getScHikitugiFlg(),
                EventHistoryDispFormat.getConstValue(SC_HIKITUGI_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getScHikitugiFlg())), 1));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouYusenNm(), 5));

        // 情報区分、情報種別を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getJohokbnNm(), 10));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getJohosbtNm(), 5));

        // 発生日時、復旧日時を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.getHatuDate(dataBo.getHatuDt(), dataBo.getKeihodtHaSbt()));
        alEventNaiyo.add(EventHistoryDispFormat.getHukuDate(dataBo.getHukuDt(), dataBo.getKeihodtFuSbt()));
        // 経過時間を設定します。
        alEventNaiyo.add(getKeikaTime(dataBo.getHatuDt(), dataBo.getHukuDt(),
                                        dataBo.getKeihodtHaSbt(), dataBo.getKeihodtFuSbt()));

        // ０報連絡、電力会社連絡を設定します。
        // ０報･終報連絡必要数
        if (dataBo.getZerohouSu() == 0) {
            alEventNaiyo.add(ZEROHOUSU_ENP);
        } else {

            // ０報連絡の文字列を設定します。
            StringBuffer sbfZerohou = new StringBuffer();
                sbfZerohou.append(EventHistoryDispFormat.replaceInt(dataBo.getZerohouE())).append("/")
                .append(EventHistoryDispFormat.replaceInt(dataBo.getZerohouSu()))
                .append(" ")
                .append(EventHistoryDispFormat.replaceFull(dataBo.getZerohouNm(), 5));

            alEventNaiyo.add(sbfZerohou.toString());
        }
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getRenDenNm(), 5));

        // 駆付け要請、駆付けを設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getKaketukeReNm(), 5));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getKaketukeNm(), 5));

        // 修理・措置、終報連絡を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getSyuuriNm(), 6));

        // ０報･終報連絡必要数
        if (dataBo.getZerohouSu() == 0) {

            alEventNaiyo.add(ZEROHOUSU_ENP);
        } else {

            // 終報連絡の文字列を設定します。
            StringBuffer sbfRenEnd = new StringBuffer();
                sbfRenEnd.append(EventHistoryDispFormat.replaceInt(dataBo.getRenEndE())).append("/")
                               .append(EventHistoryDispFormat.replaceInt(dataBo.getZerohouSu()))
                               .append(" ")
                               .append(EventHistoryDispFormat.replaceFull(dataBo.getRenEndNm(), 5));

            alEventNaiyo.add(sbfRenEnd.toString());
        }

        // 最終検査を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getEknsaNm(), 5));

        // 記事を取得します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getKiji400(), 200));

        // 停電原因、集計区分を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTidenGein(), 10));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getSyukeiKbn(), 10));

        // メーカ公開、集計区分を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getJohosbtFlg(),
                EventHistoryDispFormat.getConstValue(SONZAI_H_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getJohosbtFlg())), 2));

        // FDCカード
        if (dataBo.getTcardUmList() == null || dataBo.getTcardUmList().size() <= 0) {
            alEventNaiyo.add(STR_NULL);
        } else {
            // カード番号格納用です。
            StringBuffer cardNum = new StringBuffer();
            Iterator itr = dataBo.getTcardUmList().iterator();
            while (itr.hasNext()) {
                cardNum.append(EventHistoryDispFormat.replaceFull((String)itr.next(), 11)).append(",");
            }
            // 文字が取得できない場合はハイフンを挿入
            if (cardNum.length() <= 0) {
                cardNum.append(STR_NULL);
            } else {
                // 最後のカンマ文字を削除
                cardNum.delete(cardNum.length() - 1, cardNum.length());
            }
            alEventNaiyo.add(cardNum.toString());
        }

        // 対応発行日時、対応発行会社を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.getDateFormat(dataBo.getTaiouHakkouMdt()));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouHakkouKnm(), 20));

        // 対応発行部署、対応発行者を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouHakkouBnm(), 30));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouHakkouNm(), 15));

        // 対応完了日時、対応完了会社を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.getDateFormat(dataBo.getTaiouKanMdt()));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouEndKnm(), 20));

        // 対応完了部署、対応完了者を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouEndBnm(), 30));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouEndNm(), 15));

        // 詳細情報を返却
        return alEventNaiyo;
    }

    /**
     * <p>[概 要] 対応履歴項目の詳細情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 対応履歴項目を格納したBO
     * @param alEventNaiyo 詳細情報のリスト
     * @return 詳細情報
     */
    public List getSupportHistoryEventNaiyo(EventHistorySrchDataBO dataBo, List alEventNaiyo) {

        // 対応番号、対応区分を設定します。
//        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouNo(), 11));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouKbnNm(), 10));

        // 対応先会社、対応先部署を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getAudiCompNm(), 30));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getAudiBumnNm(), 30));

        // 対応先担当者、連絡方向を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getAudiTaioTaNm(), 20));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getRenrakuDom(),
                EventHistoryDispFormat.getConstValue(RENRAKU_DOM_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getRenrakuDom())), 1));

        // 対応元会社、対応元部署を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getJisya(), 30));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getJibmn(), 30));

        // 対応元担当者を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouNm(), 20));

        // 対応内容を取得します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouNaiyo(), 200));

        // 連絡手段、連絡番号を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getRenrakuSNm(), 3));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getAudiTel(), 25));

        // 連絡結果、メール受領確認を設定します。
        StringBuffer renrakuKeka = new StringBuffer(EventHistoryDispFormat.replaceFull(dataBo.getRenrakuKekaNm(), 2));
        // エラーの場合はNG要因を付加します。
        // CWK2-0066MA 修正開始
//        if (dataBo.getRenrakuKeka() == RenrakuKekaConstants.ERROR) {
//            renrakuKeka.append("(").append(EventHistoryDispFormat.replaceFull(dataBo.getNgYouin(), 5)).append(")");
//        }
        if (dataBo.getNgYouin() != null && !"".equals(dataBo.getNgYouin())) {
            renrakuKeka.append("(").append(dataBo.getNgYouin()).append(")");
        }
        // CWK2-0066MA 修正終了
        alEventNaiyo.add(renrakuKeka.toString());
        alEventNaiyo.add(EventHistoryDispFormat.getDateFormat(dataBo.getAudiJryoDt()));

        // 計測情報、診断情報を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.checkKeisokuGID(dataBo.getKeisokuGid()));
//        alEventNaiyo.add(EventHistoryDispFormat.checkShindanG(dataBo.getShindanG()));

        // ＲＥ試験、設備試験を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getResikenFlg(),
                EventHistoryDispFormat.getConstValue(SIKEN_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getResikenFlg())), 3));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getSikenFlg(),
                EventHistoryDispFormat.getConstValue(SIKEN_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getSikenFlg())), 3));

        // 遠隔試験、設備新設を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getEnsikenFlg(),
                EventHistoryDispFormat.getConstValue(ENK_SIKEN_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getEnsikenFlg())), 3));
        // CWK2-0141FC 修正開始
//        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getSinsetuFlg(),
//                EventHistoryDispFormat.getConstValue(SONZAI_STR,
//                    EventHistoryDispFormat.replaceZero(dataBo.getSinsetuFlg())), 3));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getSinsetuFlg(),
                EventHistoryDispFormat.getConstValue(SHINSETSU_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getSinsetuFlg())), 3));
        // CWK2-0141FC 修正開始

        // 警報マスク設定、警報マスクを設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMskFlg(),
                EventHistoryDispFormat.getConstValue(KEIHO_MASK_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoMskFlg())), 3));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMskcFlg(),
                EventHistoryDispFormat.getConstValue(MASK_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoMskcFlg())), 4));

        // 停電マスク設定、停電マスクを設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getTidenmskFlg(),
                EventHistoryDispFormat.getConstValue(TIDEN_MASK_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getTidenmskFlg())), 3));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getTidenmskcFlg(),
                EventHistoryDispFormat.getConstValue(TIDEN_MASK_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getTidenmskcFlg())), 4));

        // 放電中マスク、通信異常マスクを設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getHoudenFlg(),
                EventHistoryDispFormat.getConstValue(HOUDEN_MASK_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getHoudenFlg())), 4));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getTushincFlg(),
                EventHistoryDispFormat.getConstValue(MASK_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getTushincFlg())), 4));

        // Ｂ系マスクを設定します。
        // CWK2-0082PT2 修正開始
//        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getBkeiFlg(),
//                EventHistoryDispFormat.getConstValue(
//                        MASK_FLG_STR, EventHistoryDispFormat.replaceZero(dataBo.getBkeiFlg())), 1));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getBkeiFlg(),
                EventHistoryDispFormat.getConstValue(MASK_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getBkeiFlg())), 4));
        // CWK2-0082PT2 修正終了

        // 詳細情報を返却
        return alEventNaiyo;
    }

    /**
     * <p>[概 要] 連絡・配信項目の詳細情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 連絡・配信項目を格納したBO
     * @param alEventNaiyo 詳細情報のリスト
     * @return 詳細情報の配列
     */
    public List getContactInfoPublishEventNaiyo(EventHistorySrchDataBO dataBo, List alEventNaiyo) {


        // 連絡識別、連絡番号を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getRenHaisnSbtNm(), 10));
        alEventNaiyo.add(EventHistoryDispFormat.replaceHalf(dataBo.getRenrakuTfm(), 50));

        // 連絡先会社、連絡先部署を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getRenrakuCompNm(), 20));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getRenrakuBumnNm(), 30));

        // 連絡先担当者を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getRenrakuAiteNm(), 15));

        // 連絡方向を設定します。
        alEventNaiyo.add(RENRAKU_DOM_STR[1]);

        // 連絡元会社、連絡元部署を設定します。
        // CWK2-0025MA 修正開始
//        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouCompNm(), 20));
//        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouBumnNm(), 30));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getKaisyaNm(), 20));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getBusyoNm(), 30));
        // CWK2-0025MA 修正終了

        // 連絡元担当者を設定します。
        // CWK2-0025MA 修正行
//        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouNm(), 15));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTantosyaNm(), 15));

        // 連絡内容を取得します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getRenrakuNaiyo(), 100));

        // 連絡手段、自動／手動を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getSoshinNm(), 3));
        // 連絡結果、メール受領確認を設定します。
        StringBuffer renrakuKeka = new StringBuffer(EventHistoryDispFormat.replaceFull(dataBo.getRenrakuKekaNm(), 2));
        // エラーの場合はNG要因を付加します。
        // CWK2-0066 MA 修正開始
//        if (dataBo.getRenrakuKeka() == RenrakuKekaConstants.ERROR) {
//            renrakuKeka.append("(").append(EventHistoryDispFormat.replaceFull(dataBo.getNgYouin(), 5)).append(")");
//        }
        if (dataBo.getNgYouin() != null && !"".equals(dataBo.getNgYouin())) {
            renrakuKeka.append("(").append(dataBo.getNgYouin()).append(")");
        }
        // CWK2-0066 MA 修正終了
        alEventNaiyo.add(renrakuKeka.toString());

        alEventNaiyo.add(EventHistoryDispFormat.getDateFormat(dataBo.getAudiJryoDt()));

        // 詳細情報を返却
        return alEventNaiyo;
    }


    /**
     * <p>[概 要] 一般遠隔制御項目の詳細情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 一般遠隔制御項目を格納したHashMap
     * @param alEventNaiyo 詳細情報のリスト
     * @return 詳細情報の配列
     */
    public List getGeneralRemoteOperaEventNaiyo(EventHistorySrchDataBO dataBo, List alEventNaiyo) {

        // 制御項目、制御区分を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getSeigyokomoku(), 11));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getContlKbn(),
                EventHistoryDispFormat.getConstValue(CONTL_KBN_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getContlKbn())), 8));

        // 制御・リレー番号、制御実施デバイスを設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceInt(dataBo.getSeigyoRelayNo()));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getDivNm(), 8));

        // 制御結果、制御不可情報を取得します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getMessageNyu(), 250));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getSeigyofukainfoNm(), 20));

        // 詳細情報を返却
        return alEventNaiyo;
    }

    /**
     * <p>[概 要] MACS空調設備制御項目の詳細情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo MACS空調設備制御項目を格納したBO
     * @param alEventNaiyo 詳細情報のリスト
     * @return 詳細情報の配列
     */
    public List getMACSEqipOperaEventNaiyo(EventHistorySrchDataBO dataBo, List alEventNaiyo) {

        // 制御項目、制御区分を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getSeigyokomoku(), 11));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getContlKbn(),
                EventHistoryDispFormat.getConstValue(CONTL_KBN_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getContlKbn())), 8));

        // 制御・リレー番号、制御実施デバイスを設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceInt(dataBo.getSeigyoNo()));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getDivNm(), 8));

        // 制御結果、制御不可情報を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getMessageNyu(), 250));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getSeigyofukainfoNm(), 20));

        // ゾーン番号、ユニット番号を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getZoneNo(), 1));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getUnitNo(), 2));

        // 室内温度（制御前）、運転モードを設定します。
        // CWK2-0024MA 修正行
//        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getSituOndoMae(), 4));
        alEventNaiyo.add(EventHistoryDispFormat.getOndoFormat(dataBo.getSituOndoMae()));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getUntnCd(),
                EventHistoryDispFormat.getConstValue(UNTN_CD_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getUntnCd())), 10));

        // 吸込み温度設定値（制御前）、吹出し温度設定値（制御前）を設定します。
        // CWK2-0024MA 修正開始
//        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getOndoMaeS(), 3));
//        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getOndoMaeH(), 3));
        alEventNaiyo.add(EventHistoryDispFormat.getOndoFormat(dataBo.getOndoMaeS()));
        alEventNaiyo.add(EventHistoryDispFormat.getOndoFormat(dataBo.getOndoMaeH()));
        // CWK2-0024MA 修正終了

        // 温度設定値（設定）、温度設定値（設定結果）を設定します。
        // CWK2-0024MA 修正開始
//        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getOndoSet(), 3));
//        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getOndoSetAfter(), 3));
        alEventNaiyo.add(EventHistoryDispFormat.getOndoFormat(dataBo.getOndoSet()));
        alEventNaiyo.add(EventHistoryDispFormat.getOndoFormat(dataBo.getOndoSetAfter()));
        // CWK2-0024MA 修正終了

        String strSteHukaNm;
        // 設定不可情報CDが「1」の場合
        if (dataBo.getSteHukaCd() != null && dataBo.getSteHukaCd().equals("1")) {
            strSteHukaNm = "異常応答";
        } else {
            // 設定不可情報に「－（全角）」を設定
            strSteHukaNm = STR_NULL;
        }
        // 設定不可情報を取得します。
        alEventNaiyo.add(strSteHukaNm);


        // 詳細情報を返却
        return alEventNaiyo;
    }

    /**
     * <p>[概 要] システム警報試験項目の詳細情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo システム警報試験項目を格納したBO
     * @param alEventNaiyo 詳細情報のリスト
     * @return 詳細情報の配列
     */
    public List getSystemAlarmNaiyo(EventHistorySrchDataBO dataBo, List alEventNaiyo) {

        // 試験開始日時、試験終了日時を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.getDateFormat(dataBo.getSikenYokyuDt()));
        alEventNaiyo.add(EventHistoryDispFormat.getDateFormat(dataBo.getSikenEndDt()));

        String strSikenkmNm = STR_NULL;
        // エラーＣＤが「0000」の場合
        if (dataBo.getErrorCd() != null && dataBo.getErrorCd().equals("0000")) {
            strSikenkmNm = dataBo.getSikenkm();
        }
        // Ｍ系試験結果、Ｂ系試験結果を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(strSikenkmNm, 10));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getSikenkb(), 10));

        // Ｍ系ＳＭＪ、Ｍ系ＭＪを設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoSmjmFlg(),
                EventHistoryDispFormat.getConstValue(HASSEI_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoSmjmFlg())), 3));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMjmFlg(),
                EventHistoryDispFormat.getConstValue(HASSEI_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoMjmFlg())), 3));

        // Ｍ系停電、Ｍ系ＭＮを設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoTeimFlg(),
                EventHistoryDispFormat.getConstValue(HASSEI_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoTeimFlg())), 3));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMnmFlg(),
                EventHistoryDispFormat.getConstValue(HASSEI_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoMnmFlg())), 3));

        // Ｂ系ＭＪ、Ｂ系ＭＮを設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMjbFlg(),
                EventHistoryDispFormat.getConstValue(HASSEI_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoMjbFlg())), 3));
        alEventNaiyo.add(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMnbFlg(),
                EventHistoryDispFormat.getConstValue(HASSEI_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoMnbFlg())), 3));

        // 試験状態を設定します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getSknjis(), 10));

        // 詳細情報を返却
        return alEventNaiyo;
    }

    /**
     * <p>[概 要] アラーム通知項目の詳細情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo アラーム通知項目を格納したBO
     * @param alEventNaiyo 詳細情報のリスト
     * @return 詳細情報の配列
     */
    public List getAlarmeNotificationNaiyo(EventHistorySrchDataBO dataBo, List alEventNaiyo) {

        // 詳細情報を取得します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getEventNaiyo(), 160));

        // 詳細情報を返却
        return alEventNaiyo;
    }

    /**
     * <p>[概 要] 操作履歴項目の詳細情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 操作履歴項目を格納したBO
     * @param alEventNaiyo 詳細情報のリスト
     * @return 詳細情報の配列
     */
    public List getEventHistoryEventNaiyo(EventHistorySrchDataBO dataBo, List alEventNaiyo) {

        // 詳細情報を取得します。
        alEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getEventNaiyo(), 250));

        // 詳細情報を返却
        return alEventNaiyo;
    }

    /**
     * <p>[概 要] 詳細情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cp イベント履歴表示用の画面間オブジェクト
     * @param dataBo イベント履歴確認項目を格納したBO
     * @param altEventNaiyo ＣＳＶファイル内容
     */
    private void getCsvDetileData(EventHistoryDispCP cp, EventHistorySrchDataBO dataBo, List altEventNaiyo) {

        // 警報履歴の詳細情報
        if (alarmHistoryExistFlg) {
            if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_SINDAN
                    && dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_TESTMASK) {
                altEventNaiyo.add(EventHistoryComProcess.getFileDetails(dataBo));
                getAlarmHistoryEventNaiyo(dataBo, altEventNaiyo);
            } else {
                altEventNaiyo.add(STR_NULL);
                // イベント区分が検索条件に含まれている場合は補完
                for (int i = 0; i < 44; i++) {
                    altEventNaiyo.add(STR_NULL);
                }
            }
        }

        // CWK2-0040SI4 修正開始
        // 診断情報、警報マスク履歴以外の場合
//        if (sindanInfoExistFlg) {
//            if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN) {
//                getAlarmHistoryDIEventNaiyo(dataBo, altEventNaiyo);
//            } else {
//                    altEventNaiyo.add(STR_NULL);
//            }
//        }
        // CWK2-0040SI4 修正終了

        // 警報マスク
        if (alarmMaskExistFlg) {
            if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_TESTMASK) {
                getAlarmHistoryDTEventNaiyo(dataBo, altEventNaiyo);
            } else {
                // イベント区分が検索条件に含まれている場合は補完
                altEventNaiyo.add(STR_NULL);
            }
        }

        // 対応が存在する場合場合
        // 対応基本
        if (supportBasicExistFlg && !supportHistoryExistFlg) {
            // イベント履歴中区分が対応基本情報「8」の場合
            if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_KIHON) {
                // 対応基本の詳細情報
                getSupportBasicEventNaiyo(dataBo, altEventNaiyo);
            } else {
                for (int i = 0; i < 29; i++) {
                    altEventNaiyo.add(STR_NULL);
                }
            }
        }

        // 対応履歴
        if (!supportBasicExistFlg && supportHistoryExistFlg) {
            // イベント履歴中区分が対応履歴情報「9」の場合
            if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_RIREKI) {
                // 対応基本番号
                altEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouNo(), 11));
                // 対応履歴の詳細情報
                getSupportHistoryEventNaiyo(dataBo, altEventNaiyo);
            } else {
                // CWK2-0082PT2 追加行
                altEventNaiyo.add(STR_NULL);
                for (int i = 0; i < 25; i++) {
                    altEventNaiyo.add(STR_NULL);
                }
            }
        }

        // 対応基本 + 履歴
        if (supportBasicExistFlg && supportHistoryExistFlg) {
            // イベント履歴中区分が対応基本情報「8」の場合
            if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_KIHON) {
                // 対応基本の詳細情報
                getSupportBasicEventNaiyo(dataBo, altEventNaiyo);
            } else {
                // イベント履歴中区分が対応履歴情報「9」の場合
                if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_RIREKI) {
                    // 対応基本番号
                    altEventNaiyo.add(EventHistoryDispFormat.replaceFull(dataBo.getTaiouNo(), 11));
                    for (int i = 0; i < 28; i++) {
                        altEventNaiyo.add(STR_NULL);
                    }
                } else {
                    for (int i = 0; i < 29; i++) {
                        altEventNaiyo.add(STR_NULL);
                    }
                }
            }
            // イベント履歴中区分が対応履歴情報「9」の場合
            if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_RIREKI) {
                // 対応履歴の詳細情報
                getSupportHistoryEventNaiyo(dataBo, altEventNaiyo);
            } else {
                for (int i = 0; i < 25; i++) {
                    altEventNaiyo.add(STR_NULL);
                }
            }
        }

        // アラーム通知
        if (alarmeNotificationExistFlg) {
            // イベント履歴中区分がアラーム通知「10」の場合
            if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_ALARM) {
                // 対応アラームの詳細情報
                getAlarmeNotificationNaiyo(dataBo, altEventNaiyo);
            } else {
                altEventNaiyo.add(STR_NULL);
            }
        }

        // 連絡・情報配信履歴が存在する場合
        if (contactInfonExistFlg) {
            // 連絡・情報配信「3」の場合
            if (dataBo.getEventLCd() == EventHistorySrchDataBO.L_CD_RENRAKU) {
                // 連絡・情報配信の詳細情報
                getContactInfoPublishEventNaiyo(dataBo, altEventNaiyo);
            } else {
                for (int i = 0; i < 13; i++) {
                    altEventNaiyo.add(STR_NULL);
                }
            }
        }

        // 一般遠隔制御とＭＡＣＳ遠隔制御が存在する場合
        if (generalRemoteOperaExistFlg && macsEqipOperaExistFlg) {
            // イベント履歴中区分が一般設備制御「11」の場合
            if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_IPPAN) {
                // 一般遠隔制御の詳細情報
                getGeneralRemoteOperaEventNaiyo(dataBo, altEventNaiyo);
            } else {
                // イベント履歴中区分がＭＡＣＳ設備制御「12」でない場合
                if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_MACS) {
                    for (int i = 0; i < 6; i++) {
                        altEventNaiyo.add(STR_NULL);
                    }
                }
            }
            // イベント履歴中区分がＭＡＣＳ設備制御「12」の場合
            if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_MACS) {
                // MACS設備制御の詳細情報
                getMACSEqipOperaEventNaiyo(dataBo, altEventNaiyo);
            } else {
                for (int i = 0; i < 9; i++) {
                    altEventNaiyo.add(STR_NULL);
                }
            }
        }

        // 一般遠隔制御のデータが存在するの場合
        if (generalRemoteOperaExistFlg && !macsEqipOperaExistFlg) {
            // イベント履歴中区分が一般設備制御「11」の場合
            if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_IPPAN) {
                // 一般遠隔制御の詳細情報
                getGeneralRemoteOperaEventNaiyo(dataBo, altEventNaiyo);
            } else {
                for (int i = 0; i < 6; i++) {
                    altEventNaiyo.add(STR_NULL);
                }
            }
        }

        // ＭＡＣＳ設備制御のデータが存在する場合
        if (!generalRemoteOperaExistFlg && macsEqipOperaExistFlg) {
            // イベント履歴中区分がＭＡＣＳ設備制御「12」の場合
            if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_MACS) {
                // MACS設備制御の詳細情報
                getMACSEqipOperaEventNaiyo(dataBo, altEventNaiyo);
            } else {
                for (int i = 0; i < 15; i++) {
                    altEventNaiyo.add(STR_NULL);
                }
            }
        }

        // 操作履歴のデータが存在する場合
        if (eventHistoryExistFlg || eventHistoryAlarmExistFlg) {
            // 操作「5」の場合
            if (dataBo.getEventLCd() == EventHistorySrchDataBO.L_CD_SOUSA) {
                // 操作履歴の詳細情報
                getEventHistoryEventNaiyo(dataBo, altEventNaiyo);
            } else {
                altEventNaiyo.add(STR_NULL);
            }
        }

        // システム警報試験のデータが存在する場合
        if (systemAlarmTestExistFlg) {
            // システム警報試験「6」の場合
            if (dataBo.getEventLCd() == EventHistorySrchDataBO.L_CD_KEIHOSIKEN) {
                // システム警報試験の詳細情報
                getSystemAlarmNaiyo(dataBo, altEventNaiyo);
            } else {
                for (int i = 0; i < 11; i++) {
                    altEventNaiyo.add(STR_NULL);
                }
            }
        }
    }
}

/*
 * $Log: EventHistoryFileOutput.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */