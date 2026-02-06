package jp.co.ntt_f.ops.common.bizcomponent.data;

import java.math.BigDecimal;


/**
 * <p>[概 要] データ作成用の定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/27 CWK2-0038PT3 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/08/01 野崎 啓史 CWK2-0038PT3
 */
public final class EquipConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDを表します。
     */
    public static final String FUNCTION_ID = "A1500";

    /**
     * データ作成用レコード更新者を表します。
     */
    public static final String REC_UPDATE_ID = "DATA-SAKUSEI";

    /**
     * 日付フォーマットです。
     */
    public static final String DATE_FORMAT_SLASH = "YYYY/MM/DD";

    /**
     * 日付フォーマットです。
     */
    public static final String DATE_FORMAT_HYPHEN = "YYYY-MM-DD";

    /**
     * 終了基準日を表します。
     * OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP の書式と一致します。
     */
    public static final String END_BASIC_DATE = "29991231235959";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private EquipConstants() {
    }

    /**
     * <p>[概 要] 初期値の定数を管理します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2</p>
     * <p>[履 歴] 2006/07/27 CWK2-0038PT3 対応。</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 広瀬 直之
     * @author 2006/08/01 野崎 啓史 CWK2-0038PT3
     */
    public static final class DEFAULT {

        /**
         * 運転可能初期時間（分）の初期値を表します。
         */
        // CWK2-0038PT3 修正開始
//         public static final int UNTEN_IM_TM = 0;
        public static final String UNTEN_IM_TM = "NULL";
        // CWK2-0038PT3 修正終了

        /**
         * 県域支店コードの初期値を表します。
         */
        public static final int EIGYO_CD = 0;

        /**
         * 劣化係数の初期値を表します。
         */
        public static final BigDecimal REKKAKEISU = new BigDecimal(0);

        /**
         * 設備系号器の初期値を表します。
         */
        public static final int STBGOKI = 0;

        /**
         * 装置・内訳・構成区分の初期値を表します。
         */
        public static final int SUK_KBN = 0;

        /**
         * ユーザ顧客IDの初期値を表します。
         */
        public static final String USERKOKYAKU_ID = "1";

        /**
         * 資産管理顧客IDの初期値を表します。
         */
        public static final String SISNKOKYAKU_ID = "1";

        /**
         * 装置群コードの初期値を表します。
         */
        public static final int SOTIGN_CD = 0;

        /**
         * 装置種別群コードの初期値を表します。
         */
        public static final int SOTISBT_CD = 0;

        /**
         * 装置区分コードの初期値を表します。
         */
        public static final int SOTIKBN_CD = 0;

        /**
         * 機器品名コードの初期値を表します。
         */
        public static final long KIKI_CD = 0L;

        /**
         * 対応先メーカコードの初期値を表します。
         */
        public static final int MAKER_CD = 0;

        /**
         * ブロック支店コードの初期値を表します。
         */
        public static final int SITEN_CD = 0;

        /**
         * C_BILLKBN_CDの初期値を表します。
         */
        public static final int BILLKBN_CD = 0;

        /**
         * C_KEIYAKU_YNの初期値を表します。
         */
        public static final int KEIYAKU_YN = 0;

        /**
         * 集計区分コードの初期値を表します。
         */
        public static final int SYUKEI_KBN_CD = 0;

        /**
         * 作業状態の初期値を表します。
         */
        public static final int SGUJOTAI = 0;

        /**
         * 設備ID(装置時)の初期値を表します。
         */
        public static final String SETUBI_ID = "1";

        /**
         * 計測収容管理レコードIDの初期値を表します。
         */
        public static final String KSKREC_ID = "1";

        /**
         * サービスセンタコードの初期値を表します。
         */
        public static final int SC_CD = 0;

        /**
         * フロアコードの初期値を表します。
         */
        public static final int FLOOR_CD = 0;

        /**
         * 号機の初期値を表します。
         */
        public static final int GOKI = 0;

        /**
         * 設備I/F種別の初期値を表します。
         */
        public static final int IF_SBT = 0;

        /**
         * データ転送ステータスの初期値を表します。
         */
        public static final int STATUS = 0;

        /**
         * 監視号器の初期値を表します。
         */
        public static final int KNSGOKI = 0;

        /**
         * 計測内容コードの初期値を表します。
         */
        public static final int KEISOKU_CD = 0;

        /**
         * 監視設備計測単位コードの初期値を表します。
         */
        public static final int KNSTANI_CD = 0;

        /**
         * 電流値フラグの初期値を表します。
         */
        public static final int DENRYU_FLG = 0;

        /**
         * 計測内容プライオリティの初期値を表します。
         */
        public static final int KEISOKU_PR = 0;

        /**
         * 資産管理会社ＣＤの初期値を表します。
         */
        public static final int SISNKAI_CD = 0;

        /**
         * 資産管理事業本部ＣＤの初期値を表します。
         */
        public static final int SISNJGHB_CD = 0;

        /**
         * 資産管理事業部ＣＤの初期値を表します。
         */
        public static final int SISNJGBU_CD = 0;

        /**
         * 資産管理事業所ＣＤの初期値を表します。
         */
        public static final int SISNJGSH_CD = 0;

        /**
         * 地気端子種別コードの初期値を表します。
         */
        public static final int TIKISBT_CD = 0;

        /**
         * 計測端子種別コードの初期値を表します。
         */
        public static final int KEISOKUSBT_CD = 0;

        /**
         * 補正値の初期値を表します。
         */
        public static final int HOSEI = 0;

        /**
         * 子装置番号の初期値を表します。
         */
        public static final int SOTI_NO = 0;

        /**
         * ユニット数の初期値を表します。
         */
        public static final int UNIT_SU = 0;

        /**
         * ビルIDの初期値を表します。
         */
        public static final String BILL_ID = "1";

        /**
         * 警報内容コードの初期値を表します。
         */
        public static final int KEIHO_CD = 0;

        /**
         * 警報種別コードの初期値を表します。
         */
        public static final int KEIHOSBT_CD = 0;

        /**
         * データ作成要求IDを表します。
         */
        public static final int DATA_SA_ID = 0;

        /**
         * 監視依頼IDを表します。
         */
        public static final int KANSI_IRAI_ID = 0;

        /**
         * 自動配信対象フラグの初期値を表します。
         */
        public static final int HAISIN_FLG = 0;

        /**
         * 計測端子種別CDの初期値を表します。
         */
        public static final int KEISOKUTANSISBT_CD = 0;

        /**
         * 警報マスクフラグの初期値を表します。
         */
        public static final int MASK_FLG = 0;

        /**
         * 優先順位の初期値を表します。
         */
        public static final int PRIORITY = 0;

        /**
         * 親装置区分コードの初期値を表します。
         */
        public static final int PSOTIKBN_CD = 0;

        /**
         * 制御種別CDの初期値を表します。
         */
        public static final int SEIGYOSBT_CD = 0;

        /**
         * 時間しきい値1対応分類コードの初期値を表します。
         */
        public static final int SIKI1_TAIBUN_CD = 0;

        /**
         * 時間しきい値1設定値の初期値を表します。
         */
        public static final int SIKI1_VALUE = 0;

        /**
         * 時間しきい値2対応分類コードの初期値を表します。
         */
        public static final int SIKI2_TAIBUN_CD = 0;

        /**
         * 時間しきい値2設定値の初期値を表します。
         */
        public static final int SIKI2_VALUE = 0;

        /**
         * 対応分類コードの初期値を表します。
         */
        public static final int TAIOBUNRUI_CD = 0;

        /**
         * 自動対応管理フラグの初期値を表します。
         */
        public static final int TAIO_FLG = 0;

        /**
         * 地気端子種別CDの初期値を表します。
         */
        public static final int TIKITANSISBT_CD = 0;

        /**
         * 停電時警報抑止フラグの初期値を表します。
         */
        public static final int YOKUSI_FLG = 0;

        /**
         * サービスセンタ略称の初期値を表します。
         */
        public static final String SC_RN = " ";
    }
}

/*
 * $Log: EquipConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */