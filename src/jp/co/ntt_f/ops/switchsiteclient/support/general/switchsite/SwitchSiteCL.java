package jp.co.ntt_f.ops.switchsiteclient.support.general.switchsite;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.switchsiteclient.base.gui.SwitchSiteCloseButtonActionAdapter;
import jp.co.ntt_f.ops.switchsiteclient.base.log.LogHelperWrapper;
import jp.co.ntt_f.ops.switchsiteclient.base.util.db.DataSourceControllerProxy;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

import com.klg.jclass.table.JCTableEnum;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.StringTokenizer;

/**
 * <p>[概 要] サイト切替またはサイト切戻画面</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/05/09 III-V1-5-1 新規<br>
 *            2017/10/31 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.13 $</p>
 * @author 2017/05/09 土屋 裕児 初版
 * @author 2017/10/31 田頭 翼 III-V1-5-1 変更
 */
public final class SwitchSiteCL extends AbstractFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SwitchSiteCL.java,v 1.13 2017/11/06 10:47:10 t.tagashira Exp $";

    // ▼▼▼ 定数の宣言 ▼▼▼
    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SwitchSiteCL.class);
    
    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SwitchSiteCL";

    /**
     * 機能名に画面IDを設定します。
     */
    public static final String FUNCTION_ID = "I010100";
    
    /**
     * システム名を設定します。
     */
    public static final String SYSTEM_NAME = "通信ビル監視システム";
    
    /**
     * サイト切替時の画面名を設定します。
     */
    public static final String SWITCH_SITE_FUNCTION_NAME = "サイト切替";
    
    /**
     * サイト切戻時の画面名を設定します。
     */
    public static final String SWITCH_BACK_FUNCTION_NAME = "サイト切戻";

    /**
     * ユーザ選択時、該当ユーザが存在しなかった場合のメッセージIDです。
     */
    private static final String NO_SUCH_USER = "CI01007";

    /**
     * 認証APIでユーザ情報取得失敗したときに出力するメッセージIDです。
     */
    private static final String API_GETINFOMATION_ERROR = "CI01001";

    /**
     * システム異常の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * システム異常の場合のログメッセージＩＤです。
     */
    private static final String MESSAGE_LOG_ID_EXCEPTION = "LZ00104";
    
    /**
     * サイト切替切戻実行確認ダイアログを特定する為のキー。
     */
    private static final String SWITCH_SITE_CONF_DIALOG_TYPE = "SWITCH_SITE_CONF_DIALOG_TYPE";
    
    /**
     * サイト切替切戻正常終了ダイアログを特定する為のキー。
     */
    private static final String SWITCH_SITE_SUCCESS_DIALOG_TYPE = "SWITCH_SITE_SUCCESS_DIALOG_TYPE";
    
    /**
     * サイト切替切戻一部処理異常終了ダイアログを特定する為のキー。
     */
    private static final String SWITCH_SITE_ERROR_DIALOG_TYPE = "SWITCH_SITE_ERROR_DIALOG_TYPE";
    
    /**
     * 画面起動エラーダイアログを特定する為のキー。
     */
    private static final String START_UP_ERROR_DIALOG_TYPE = "START_UP_ERROR_DIALOG_TYPE";
    
    /**
     * 排他エラーダイアログを特定する為のキー。
     */
    private static final String EXCLUSIVE_DIALOG_TYPE = "EXCLUSIVE_DIALOG_TYPE";
    
    /**
     * 運用中サイトフラグが現用サイト運用中の値。
     */
    public static final int GENYOU_OPERATING = 0;
    
    /**
     * 運用中サイトフラグが予備サイト運用中の値。
     */
    public static final int YOBI_OPERATING = 1;
    
    /**
     * 運用中サイトフラグが未取得、取得不可の場合の値。
     */
    private static final int NON_OPERATING = 2;
    
    /**
     * 処理項目/処理状態テーブルのヘッダーのレイアウト情報を取得するためのCD。
     */
    static final Integer HEADER  = new Integer(0); // ヘッダー
    
    /**
     * サイト切替切戻の処理状態(CD)。
     */
    static final Integer INIT    = new Integer(1); // 初期状態
    static final Integer RUNNING = new Integer(2); // 実行中
    static final Integer SUCCESS = new Integer(3); // 成功(完了)
    static final Integer ERROR   = new Integer(4); // 異常終了
    
    /**
     * サイト切替切戻の処理(CD)。
     */
    static final int OPERATION_VIP_CLOSE       = 1; // 運用中サイトのＶＩＰ更新（閉塞）処理
    static final int OPERATION_FLG_CHANGE      = 2; // 運用中サイトの運用中サイトフラグ更新処理
    static final int OPERATION_CE_CLOSE        = 3; // 運用中サイトのＣＥルータ更新（閉塞）処理
    static final int OPPOSITE_CE_OPEN          = 4; // 対向サイトのＣＥルータ更新（開放）処理
    static final int OPPOSITE_FLG_CHANGE       = 5; // 対向サイトの運用中サイトフラグ更新処理
    static final int OPPOSITE_VIP_OPEN         = 6; // 対向サイトのＶＩＰ更新（開放）処理
    static final int OPPOSITE_THRESHHOLD_START = 7; // 対向サイトの簡易しきい値定間隔計測開始処理
    
    // ログメッセージ用の定数
    /**
     * サイト名。
     */
    public static final String GENYOU = "現用サイト";
    
    /**
     * サイト名。
     */
    public static final String YOBI = "予備サイト";
    
    /**
     * 現用サイト運用中のサイト切替確認用メッセージ。
     */
    public static final String GENYOU_KAKUNIN = "運用サイトを現用サイトから予備サイトへ切り替え";
    
    /**
     * 予備サイト運用中のサイト切戻確認用メッセージ。
     */
    public static final String YOBI_KAKUNIN = "運用サイトを予備サイトから現用サイトへ切り戻し";
    // ▲▲▲ 定数の宣言 ▲▲▲
    
    // ▼▼▼ 画面部品関連の宣言 ▼▼▼
    /**
     * このクラスの唯一のインスタンスです。
     */
    private static SwitchSiteCL thisInstance = null;
    
    /**
     * サイト切替/切戻画面のベースパネル(縁の赤色用)
     */
    private BasePanel jContentPane = null;
    
    /**
     * サイト切替/切戻画面のベースパネル
     */
    private BasePanel switchSiteBasePanel = null;
    
    /**
     * サイト切替/切戻画面のデフォルトの高さです。
     */
    private final int defaultHeight = 500;
    
    /**
     * サイト切替/切戻画面のデフォルトの幅です。
     */
    private final int defaultWidth = 512;
    
    /**
     * 実行状況テキストボックス(テキストフィールド)
     */
    private static BaseLabel excutionStatusLabel = null;
    
    /**
     * サイト切替/切戻画面で使用するボタンのサイズ定義です。
     */
    private static final Dimension BUTTON_SIZE = new Dimension(150, 35);
    
    /**
     * サイト切替/切戻の実行ボタンです。
     */
    private BaseButton switchSiteButton = null;
    
    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;
    
    /**
     * 処理項目/処理状態テーブルです。
     */
    private BaseTable processingStateTable = null;
    
    /**
     * 処理項目/処理状態テーブルの列数です。
     */
    public static final int COLUMN_LENGTH = 2;
    
    /**
     * 機能名です。
     * サイト切替、切戻しのどちらの処理か判定できるまでは、機能名はサイト切替切戻でログ出力等を行う。
     */
    public static String functionName = "サイト切替切戻";
    
    /**
     * 現用サイト⇒予備サイト切替時の処理項目の値です。
     */
    private static final ArrayList switch_Site_ProcessingItemList = new ArrayList() {
        {
            add(" 現用サイト　ＶＩＰ更新（閉塞）処理");
            add(" 現用サイト　運用中サイトフラグ更新処理");
            add(" 現用サイト　ＣＥルータ更新（閉塞）処理");
            add(" 予備サイト　ＣＥルータ更新（開放）処理");
            add(" 予備サイト　運用中サイトフラグ更新処理");
            add(" 予備サイト　ＶＩＰ更新（開放）処理");
            add(" 予備サイト　簡易しきい値定間隔計測開始処理");
        }
    };
    
    /**
     * 予備サイト⇒現用サイト切戻時の処理項目の値です。
     */
    private static final ArrayList switch_Back_ProcessingItemList = new ArrayList() {
        {
            add(" 予備サイト　ＶＩＰ更新（閉塞）処理");
            add(" 予備サイト　運用中サイトフラグ更新処理");
            add(" 予備サイト　ＣＥルータ更新（閉塞）処理");
            add(" 現用サイト　ＣＥルータ更新（開放）処理");
            add(" 現用サイト　運用中サイトフラグ更新処理");
            add(" 現用サイト　ＶＩＰ更新（開放）処理");
            add(" 現用サイト　簡易しきい値定間隔計測開始処理");
        }
    };
    
    /**
     * 実行する処理項目の値です。
     */
    private static List switchProcessingItemList = new ArrayList();
    
    /**
     * サイト切戻時の処理状態の値です。
     */
    static final HashMap ProcessingStateMap = new HashMap() {
        {
            put(INIT, "実行待ち ");
            put(RUNNING, "実行中 ");
            put(SUCCESS, "完了 ");
            put(ERROR, "異常終了 ");
        }
    };
    
    /**
     * ダイアログ識別用の文字列格納変数です。
     */
    private String dialogType = "";
    
    /**
     * 端末共通情報を取得です。
     */
    private ClientCommonInfo comInfo = ClientCommonInfo.getInstance();
    
    /**
     * 現用サイトDBコネクションの接続状態。
     */
    private boolean canGenyouDataSource = false;
    
    /**
     * 予備サイトDBコネクションの接続状態。
     */
    private boolean canYobiDataSource = false;
    
    /**
     * 現用サイトDBコネクション。
     */
    DBConnection genyouDBconct = null;
    
    /**
     * 予備サイトDBコネクション。
     */
    DBConnection yobiDBconct = null;
    
    /**
     * 現用サイトの運用中サイトフラグ。
     * 0:現用サイト運用中, 1:予備サイト運用中, 2:その他(運用サイトフラグ未取得、取得不可)
     */
    private int genyouOperatingSiteFlg = 2;
    
    /**
     * 予備サイトの運用中サイトフラグ。
     * 0:現用サイト運用中, 1:予備サイト運用中, 2:その他(運用サイトフラグ未取得、取得不可)
     */
    private int yobiOperatingSiteFlg = 2;
    
    /**
     * 運用中サイトフラグ(切替前の運用フラグ)。
     * 0:現用サイト運用中, 1:予備サイト運用中, 2:その他(運用サイトフラグ未取得、取得不可)
     */
    int beforeOperatingSiteFlg = 2;
    
    /**
     * 排他制用レコードの登録処理の完了判定フラグ。
     * true:レコード登録済み, false:未登録
     */
    boolean exclusiveRecord = false;
    
    /**
     * サイト切替切戻一部処理異常終了ダイアログ用エラーメッセージマップ
     */
    private HashMap errorMessegeParam = new HashMap();
    
    /**
     * サイト切替切戻一部処理異常終了ダイアログ用エラーメッセージ文字列
     */
    StringBuffer dialogErrorMessage = new StringBuffer();
    
    /**
     * ログ出力用インスタンス
     */
    private final LogHelperWrapper logHelper = new LogHelperWrapper();
    
    /**
     * 端末ID。
     */
    private String termID = getZeroFillIpaddress(comInfo.getTermIpAddrss());
    
    /**
     * サイト切替切戻実行回数。
     * 画面起動後にサイト切替を複数回実行した場合の画面初期化判定に使用。
     */
    private static int docount = 0;
    
    /**
     * 統制端末でログインしている他端末の端末ID。
     */
    List rockTermIDList = new ArrayList();
    // ▲▲▲ 画面部品関連の宣言 ▲▲▲

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     */
    private SwitchSiteCL() {
        super(true, false, 0);
        
        // このクラスのインスタンスを格納します
        SwitchSiteCL.thisInstance = this;
    }
    
    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     * @return このクラスのインスタンス
     */
    public static SwitchSiteCL getInstance() {

        // インスタンスが作成されていなければ新たに作成する。
        if (thisInstance == null) {
            SwitchSiteCL.thisInstance = new SwitchSiteCL();
        }
        return thisInstance;
    }
    
    // ▼▼▼ 画面初期表示処理関連 ▼▼▼
    /**
     * <p>[概 要] 画面初期表示処理を実行します。</p>
     * <p>[詳 細] 運用中サイトフラグの状態によって、表示画面を切り替えます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     */
    public void initialize(Hashtable args) {
        
        logHelper.writeInformationLog(functionName, "LY00001");
        
        // ログイン機能で設定したサイト切替切戻フラグを取得してサイト切替切戻機能としてログインされた事を確認する。
        // 上記が確認できない場合はエラーとして処理を終了する。
        if (!ClientCommonInfo.getInstance().isSwitchSiteFlg()) {
            logHelper.writeErrorLog(functionName, "LY00002");
            startUpErrorDialog();
            //III-V1-5-1 追加開始
            // 画面の位置とサイズを設定
            // ウィンドウクローズ操作を「何も行わない」に設定
            this.setBounds(ClientUtil.getCenterRectangle(new Dimension(0, 0)));
            //III-V1-5-1 追加開始
            return;
        }
        
        // 現用サイト、予備サイトのDBコネクションを取得する。
        // ただし、現用、予備の両サイトのデータソースが取得できていない場合、画面起動エラーダイアログを表示して処理終了
        getDBConct();
        
        // 運用中サイトフラグの取得及びサイト切替切戻機能の可否チェック呼び出し
        getAndCheckOperatingSiteFlg();
        
        //III-V1-5-1 追加開始
        // サイト切替切戻機能が実行可能か取得した運用中サイトフラグから判断する。
        // 実行不可の場合、画面起動エラーダイアログを表示して処理終了
        if (!checkOperatingSiteFlg()) {
            startUpErrorDialog();
            // 画面の位置とサイズを設定
            // ウィンドウクローズ操作を「何も行わない」に設定
            this.setBounds(ClientUtil.getCenterRectangle(new Dimension(0, 0)));
            return;
        }
        //III-V1-5-1 追加終了

        // サイト切替切戻画面の重複起動チェック及び排他制御用のレコードを登録
        checkMultipleStartUp();
        
        // 機能名を設定
        if (beforeOperatingSiteFlg == GENYOU_OPERATING) {
            functionName = SWITCH_SITE_FUNCTION_NAME;
        } else {
            functionName = SWITCH_BACK_FUNCTION_NAME;
        }
        
        // 画面の位置とサイズを設定
        // ウィンドウクローズ操作を「何も行わない」に設定
        this.setBounds(ClientUtil.getCenterRectangle(new Dimension(defaultWidth, defaultHeight)));
        this.setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        
        // メインパネルをコンテンツに設定
        this.setContentPane(getJContentPane());
        
        // タイトル・処理状態・処理項目を設定
        this.setTitle(SYSTEM_NAME + "　" +  functionName);
        initProcessCondition();
        
        // フォーカスオーダの設定
        this.setFocusOrder();
        
        // 実行状況テキストボックスに初期表示のメッセージを設定
        // 運用中サイトフラグをもとにメッセージを変更
        if (beforeOperatingSiteFlg == GENYOU_OPERATING) {
            excutionStatusLabel.setText("<html>&nbsp;現在の運用中サイトは現用サイトです。<br>&nbsp;サイト切替実行ボタンを押下することで予備サイトへ切り替わります。");
        } else {
            excutionStatusLabel.setText("<html>&nbsp;現在の運用中サイトは予備サイトです。<br>&nbsp;サイト切戻実行ボタンを押下することで現用サイトへ切り戻ります。");
        }
    }
    
    // ▼▼▼▼ 現用サイト、予備サイトのDBコネクションを取得処理 ▼▼▼▼
    /**
     * <p>[概 要] 現用サイトおよび予備サイトのDBコネクションを取得する。</p>
     * <p>[詳 細] 各データソースからコネクションが取得可能な場合のみ取得を行う。</p>
     * <p>[備 考] 現用、予備の両方とも取得不可の場合は、画面起動エラーダイアログを表示して処理終了。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     */
    void getDBConct() {
        
        // データソースコントローラからDBコネクションが取得可能か確認する。
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        canGenyouDataSource = dscProxy.canGenyouDataSource();
        canYobiDataSource = dscProxy.canYobiDataSource();
        if (!canGenyouDataSource && !canYobiDataSource) {
            // 現用、予備両方とも取得できない場合は、
            // 画面起動エラーダイアログを表示して処理終了
            logHelper.writeFatalErrorLog(functionName, "LY00003", new String[] {GENYOU + "と" + YOBI});
            startUpErrorDialog();
        }

        // 取得可能なDBコネクションを取得
        if (canGenyouDataSource) {
            try {
                genyouDBconct = dscProxy.getGenyouDBConnection();
            } catch (SQLException e) {
                logHelper.writeWarningLog(functionName, "LY00004", new String[] {GENYOU}, e);
            }
        }
        if (canYobiDataSource) {
            try {
                yobiDBconct = dscProxy.getYobiDBConnection();
            } catch (SQLException e) {
                logHelper.writeWarningLog(functionName, "LY00004", new String[] {YOBI}, e);
            }
        }
    }
    // ▲▲▲▲ 現用サイト、予備サイトのDBコネクションを取得処理 ▲▲▲▲
    
    // ▼▼▼▼ 運用中サイトフラグの取得及びサイト切替切戻機能の可否チェック処理 ▼▼▼▼
    /**
     * <p>[概 要] 現用サイトおよび予備サイトの運用中サイトフラグを取得、判定する。</p>
     * <p>[詳 細] コネクションがnull以外の場合、運用中サイトフラグを取得して、取得した状態をもとにサイト切替切戻の起動判定を行う。</p>
     * <p>[備 考] 判定結果が起動不可の場合は、画面起動エラーダイアログを表示して処理終了。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     */
    void getAndCheckOperatingSiteFlg() {
        
        // 現用サイトのコネクションが取得できた場合、現用サイト(東スキーマ)から運用中サイトフラグを取得する。
        if (genyouDBconct != null) {
            try {
                genyouOperatingSiteFlg = getOperatingSiteFlg(genyouDBconct);
            } catch (Exception e) {
                logHelper.writeWarningLog(functionName, "LY00005", new String[] {GENYOU}, e);
            }
        }
        
        // 予備サイトのコネクションが取得できた場合、予備サイト(東スキーマ)から運用中サイトフラグを取得する。
        if (yobiDBconct != null) {
            try {
                yobiOperatingSiteFlg = getOperatingSiteFlg(yobiDBconct);
            } catch (Exception e) {
                logHelper.writeWarningLog(functionName, "LY00005", new String[] {YOBI}, e);
            }
        }
        
        // III-V1-5-1 削除開始
        // サイト切替切戻機能が実行可能か取得した運用中サイトフラグから判断する。
        // 実行不可の場合、画面起動エラーダイアログを表示して処理終了
        //if (!checkOperatingSiteFlg()) {
        //    startUpErrorDialog();
        //}
        // III-V1-5-1 削除終了
        
        // 有効な運用中サイトフラグを運用中サイトフラグの確認結果として格納する。
        beforeOperatingSiteFlg = Math.min(genyouOperatingSiteFlg, yobiOperatingSiteFlg);
    }
    
    /**
     * <p>[概 要] 運用中サイトフラグを取得する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     * @param conct DBコネクション
     * @return result SQLの実行結果
     * @throws SQLException SQL例外
     */
    int getOperatingSiteFlg(DBConnection conct) throws SQLException {

        int operatingSiteFlg = 2;
        // シンプルSQLHINT節を設定します。
        SelectClause selectClauseSel = new SelectClause();
        selectClauseSel.column("A_OPERATING_SITE_FLG");;
        
        // シンプルSQLwhere節を設定します。
        WhereClause where = new WhereClause();
        where.intColumn("A_OPSSBT_CD").in(new int[] {1, 2});
        
        // シンプルSQLHINT節を設定します。
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(DBUtil.createSelHintComment(CLASS_NAME));
        
        ArrayList resultList = (ArrayList) SimpleSQLExecuter.select(conct, "E_OPERATING_SITE", selectClauseSel, where, hintClauseSel);
        
        // SQLの実行結果(List)から運用中サイトフラグを取り出す。
        if (resultList != null && resultList.size() > 0) {
            HashMap resultMap = (HashMap) resultList.get(0);
            operatingSiteFlg = Integer.valueOf(String.valueOf(resultMap.get("A_OPERATING_SITE_FLG"))).intValue();
        }

        return operatingSiteFlg;
    }
    
    /**
     * <p>[概 要] 現用サイトおよび予備サイトの運用中サイトフラグを判定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     * @return boolean true:画面起動可能, false:画面起動不可
     */
    boolean checkOperatingSiteFlg() {

        // 現用、予備の運用中サイトフラグが両方とも取得できていない場合、画面起動不可
        if (genyouOperatingSiteFlg == NON_OPERATING && yobiOperatingSiteFlg == NON_OPERATING) {
            logHelper.writeFatalErrorLog(functionName, "LY00006");
            return false;
        }
        
        // 現用、予備の運用中サイトフラグが両方とも取得出来ているが、値が異なる場合、画面起動不可
        if ((genyouOperatingSiteFlg == GENYOU_OPERATING && yobiOperatingSiteFlg == YOBI_OPERATING)
                || (genyouOperatingSiteFlg == YOBI_OPERATING && yobiOperatingSiteFlg == GENYOU_OPERATING)) {
            logHelper.writeFatalErrorLog(functionName, "LY00007", new String[] {String.valueOf(genyouOperatingSiteFlg), String.valueOf(yobiOperatingSiteFlg)});
            return false;
        }
        
        // 切替え先の運用中サイトフラグが取得出来ない場合、画面起動不可
        if ((genyouOperatingSiteFlg == GENYOU_OPERATING && yobiOperatingSiteFlg == NON_OPERATING)
                || (genyouOperatingSiteFlg == NON_OPERATING && yobiOperatingSiteFlg == YOBI_OPERATING)) {
            logHelper.writeFatalErrorLog(functionName, "LY00008", new String[] {String.valueOf(genyouOperatingSiteFlg), String.valueOf(yobiOperatingSiteFlg)});
            return false;
        }
        
        return true;
    }
    // ▲▲▲▲ 運用中サイトフラグの取得及びサイト切替切戻機能の可否チェック処理 ▲▲▲▲
    
    // ▼▼▼▼ サイト切替切戻画面の重複起動チェック及び排他制御用のレコードを更新処理 ▼▼▼▼
    /**
     * <p>[概 要] サイト切替切戻画面の重複起動チェック及び排他制御用のレコードを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 排他制御用のレコード登録不可の場合は、画面起動エラーダイアログを表示して処理終了。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     */
    void checkMultipleStartUp() {
        
        int updateRecodeCount = 0;
        
        try {
            
            // 排他制御用のレコードに端末IDが登録されていない場合、
            // 他の端末での多重起動防止のため、排他制御用のレコードを更新する。
            if (beforeOperatingSiteFlg == GENYOU_OPERATING) {
                updateRecodeCount = updateMultipleStartUpCheckRecord(yobiDBconct, termID, null);
                yobiDBconct.commit();
                exclusiveRecord = true;
            } else if (beforeOperatingSiteFlg == YOBI_OPERATING) {
                updateRecodeCount = updateMultipleStartUpCheckRecord(genyouDBconct, termID, null);
                genyouDBconct.commit();
                exclusiveRecord = true;
            } else {
                // 存在しない運用中サイトフラグが設定されていた場合、排他エラーダイアログを表示して処理終了
                logHelper.writeFatalErrorLog(functionName, "LY00009", new String[] {String.valueOf(beforeOperatingSiteFlg)});
                multipleErrorDialog();
            }
            
            // レコードが1件も更新できない場合、端末IDを取得して排他エラーダイアログを表示して処理終了
            if (updateRecodeCount == 0) {
                
                if (beforeOperatingSiteFlg == GENYOU_OPERATING) {
                    rockTermIDList = getMultipleStartUpCheckRecord(yobiDBconct);
                } else if (beforeOperatingSiteFlg == YOBI_OPERATING) {
                    rockTermIDList = getMultipleStartUpCheckRecord(genyouDBconct);
                }
                
                // 排他エラーダイアログを表示して処理終了
                logHelper.writeInformationLog(functionName, "LY00010", rockTermIDList.toArray());
                multipleErrorDialog();
            }
        } catch (Exception e) {
            logHelper.writeFatalErrorLog(functionName, "LY00011", e);
            try {
                if (genyouDBconct != null) {
                    genyouDBconct.rollback();
                }
                if (yobiDBconct != null) {
                    yobiDBconct.rollback();
                }
            } catch (SQLException e1) {
                logHelper.writeFatalErrorLog(functionName, "LY00012", e1);
            }
            multipleErrorDialog();
        }
    }
    
    // ▼▼▼▼▼ 排他レコード関連処理 ▼▼▼▼▼
    /**
     * <p>[概 要] 排他レコードの端末IDを更新する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 更新する際にselect for updateにてロック処理を行う。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     * @param conct DBコネクション
     * @param updateTtermID 更新する端末IDの値
     * @param targetTermID 更新するレコードを特定するための端末IDの値
     * @return recordCount updateしたレコードの件数
     * @throws SQLException SQL実行時の例外
     */
    int updateMultipleStartUpCheckRecord(DBConnection conct, String updateTtermID,
            String targetTermID) throws SQLException {

        // シンプルSQLupdate節を設定します。
        UpdateClause update = new UpdateClause();
        if (updateTtermID == null) {
            update.stringColumn("A_TERM_ID").setNull();
        } else {
            update.stringColumn("A_TERM_ID").setValue(updateTtermID);
        }
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(comInfo.getUserId());
        
        // シンプルSQLwhere節を設定します。
        WhereClause where = new WhereClause();
        where.intColumn("A_GAMEN_KINOU_CD").equal(3);
        if (targetTermID == null) {
            where.stringColumn("A_TERM_ID").isNull();
        } else {
            where.stringColumn("A_TERM_ID").equal(targetTermID);
        }
        
        // シンプルSQLHINT節を設定します。
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(DBUtil.createSelHintComment(CLASS_NAME));
        int recordCount = SimpleSQLExecuter.update(conct, "E_TOUSEI_HAITA", update, where, hintClauseSel, true);

        return recordCount;
    }
    
    /**
     * <p>[概 要] 排他レコードの端末IDを取得する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     * @param conct DBコネクション
     * @return record 排他レコードに登録されている端末IDの検索結果
     * @throws SQLException SQL実行時の例外
     */
    List getMultipleStartUpCheckRecord(DBConnection conct) throws SQLException {

        // シンプルSQLselect節を設定します。
        SelectClause select = new SelectClause();
        select.column("A_TERM_ID");
        
        // シンプルSQLwhere節を設定します。
        WhereClause where = new WhereClause();
        where.intColumn("A_GAMEN_KINOU_CD").equal(3);
        
        // シンプルSQLHINT節を設定します。
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(DBUtil.createSelHintComment(CLASS_NAME));
        List record = (List) SimpleSQLExecuter.select(conct, "E_TOUSEI_HAITA", select, where, hintClauseSel);
        
        return record;
    }
    // ▲▲▲▲▲ 排他レコード関連処理 ▲▲▲▲▲
    // ▲▲▲▲ サイト切替切戻画面の重複起動チェック及び排他制御用のレコードを更新処理 ▲▲▲▲
    
    // ▼▼▼▼ 画面部品関連処理 ▼▼▼▼
    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] サイト切替/切戻画面のコンテントペインを生成。</p>
     * <p>[備 考] カラーをデフォルトではなく赤色に変更する。(赤い縁表示のため)。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     * @return jContentPane コンテントペイン
     */
    private BasePanel getJContentPane() {
        
        if (jContentPane == null) {
            jContentPane = new BasePanel();
            jContentPane.setBackground(BaseColorConstants.SWITCH_SITE_BACK_WIDGETS);
            jContentPane.setLayout(null);
            jContentPane.add(getSwitchSiteBasePanel(), null);
        }
        return jContentPane;
    }
    
    /**
     * <p>[概 要] サイト切替/切戻画面のベースパネルを返します。</p>
     * <p>[詳 細] サイト切替/切戻画面のベースパネルのサイズ指定と各画面部品を追加する。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     * @return switchSiteBasePanel サイト切替/切戻画面のベースパネル
     */
    private BasePanel getSwitchSiteBasePanel()
    {
        if (switchSiteBasePanel == null) {
            switchSiteBasePanel = new BasePanel();
            switchSiteBasePanel.setLayout(null);
            switchSiteBasePanel.setBounds(5, 5, 496, 461);
            switchSiteBasePanel.add(getExcutionStatusLabel(), null);
            switchSiteBasePanel.add(getSwitchSiteButton(), null);
            switchSiteBasePanel.add(getCloseButton(), null);
            switchSiteBasePanel.add(getProcessingStateTable(), null);
        }
        return switchSiteBasePanel;
    }
    
    /**
     * <p>[概 要] 実行状況テキストボックス(ラベル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] サイト切替/切戻画面用にカラーを淡青色に変更する。<br>
     *           文字列の表示位置(上下)を中央寄せに変更する。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     * @return excutionStatusLabel 実況状況テキストボックス(ラベル)
     */
    BaseLabel getExcutionStatusLabel() {
        if (excutionStatusLabel == null) {
            excutionStatusLabel = new BaseLabel();
            excutionStatusLabel.setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
            excutionStatusLabel.setOpaque(true);
            excutionStatusLabel.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
            excutionStatusLabel.setBounds(13, 15, 470, 50);
            excutionStatusLabel.setPreferredSize(new java.awt.Dimension(4, 20));
            excutionStatusLabel.setMinimumSize(new java.awt.Dimension(4, 20));
            excutionStatusLabel.setVerticalTextPosition(BaseLabel.CENTER);
        }
        return (BaseLabel) excutionStatusLabel;
    }
    
    /**
     * <p>[概 要] サイト切替/切戻の実行ボタンを返します。</p>
     * <p>[詳 細] サイト切替/切戻の実行ボタンのアクションリスナーを登録します。</p>
     * <p>[備 考] サイト切替/切戻の実行ボタン押下時にサイト切替切戻実行確認ダイアログを表示する。<br>
     *           ダイアログの確認結果がTureの場合、サイト切替または切戻を実行する。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     * @return switchSiteButton サイト切替/切戻の実行ボタン
     */
    BaseButton getSwitchSiteButton() {
        
        // ボタン表示の文言の判定
        if (switchSiteButton == null) {
            switchSiteButton = new BaseButton(functionName + "実行");
            switchSiteButton.setSize(BUTTON_SIZE);
            switchSiteButton.setLocation(70, 80);
            switchSiteButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    switchSiteConfirmationDialog();
                }
            });
        }
        return switchSiteButton;
    }
    
    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 閉じるボタン専用のアクションリスナーを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     * @return closeButton 閉じるボタン
     */
    BaseButton getCloseButton() {
        if (closeButton == null) {
            closeButton = new BaseButton("閉じる");
            closeButton.setSize(BUTTON_SIZE);
            closeButton.setLocation(272, 80);
            closeButton.addActionListener(new SwitchSiteCloseButtonActionAdapter(this));
        }
        return closeButton;
    }
    
    /**
     * <p>[概 要] 画面終了時(閉じるボタン押下時)に呼ばれます。</p>
     * <p>[詳 細] VM を終了します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     */
    public void switchSiteCloseActionPerformed() {
        
        // 排他制御用のレコードの端末IDをnullに更新する。
        if (exclusiveRecord) {
            try {
                if (beforeOperatingSiteFlg == GENYOU_OPERATING) {
                    updateMultipleStartUpCheckRecord(yobiDBconct, null, termID);
                    yobiDBconct.commit();
                } else if (beforeOperatingSiteFlg == YOBI_OPERATING) {
                    updateMultipleStartUpCheckRecord(genyouDBconct, null, termID);
                    genyouDBconct.commit();
                }
                
            } catch (Exception e) {
                logHelper.writeFatalErrorLog(functionName, "LY00011", e);
                try {
                    if (genyouDBconct != null) {
                        genyouDBconct.rollback();
                    }
                    if (yobiDBconct != null) {
                        yobiDBconct.rollback();
                    }
                } catch (SQLException e1) {
                    logHelper.writeFatalErrorLog(functionName, "LY00012", e1);
                }
            }
        }
        
        logHelper.writeInformationLog(functionName, "LY00031");
        
        // DBコネクションの解放
        closeDBconct();
        
        // Javaプロセス終了
        System.exit(1);
    }
    
    /**
     * <p>[概 要] 現用サイト、予備サイトのDBコネクションをクローズします。</p>
     * <p>[詳 細] コネクションが取得済みの場合、クローズを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     */
    void closeDBconct() {
        try {
            if (genyouDBconct != null && !genyouDBconct.isClosed()) {
                try {
                    genyouDBconct.rollback();
                    genyouDBconct.close();
                } catch (SQLException e) {
                    logHelper.writeFatalErrorLog(functionName, "LY00013", new String[] {GENYOU} , e);
                }
            }
        } catch (SQLException e) {
            logHelper.writeFatalErrorLog(functionName, "LY00013", new String[] {GENYOU} , e);
        }
        
        try {
            if (yobiDBconct != null && !yobiDBconct.isClosed()) {
                try {
                    yobiDBconct.rollback();
                    yobiDBconct.close();
                } catch (SQLException e) {
                    logHelper.writeFatalErrorLog(functionName, "LY00013", new String[] {GENYOU} , e);
                }
            }
        } catch (SQLException e) {
            logHelper.writeFatalErrorLog(functionName, "LY00013", new String[] {GENYOU} , e);
        }
    }
    
    /**
     * <p>[概 要] 処理項目/処理状態テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     * @return processingStateTable 処理項目/処理状態テーブル
     */
    BaseTable getProcessingStateTable() {
        if (processingStateTable == null) {
            processingStateTable = new BaseTable();

            // 縦横のスクロールバーを非表示にする。
            processingStateTable.setHorizSBDisplay(JCTableEnum.SBDISPLAY_NEVER);
            processingStateTable.setVertSBDisplay(JCTableEnum.SBDISPLAY_NEVER);
            
            // 行選択を不可にする。
            processingStateTable.setSelectionPolicy(JCTableEnum.SELECT_NONE);

            // テーブルのサイズと位置を指定する。
            processingStateTable.setBounds(13, 130, 470, 450);
            processingStateTable.setPixelHeight(JCTableEnum.ALL, 40);

            // テーブルヘッダー設定(各列幅も同時に指定する)
            processingStateTable.setColumnHeader(processingStateTableHeader(), new int[] {370, 100});

            // セル情報を設定
            processingStateTable.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

        }
        return processingStateTable;
    }
    
    /**
     * <p>[概 要] 処理項目/処理状態テーブルのヘッダを生成して返します。</p>
     * <p>[詳 細] テーブルヘッダの各列名、ヘッダの高さ、ヘッダのセルスタイルを設定して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     * @return columnHeader 処理項目/処理状態テーブルのヘッダ
     */
    public static BaseTableRow processingStateTableHeader() {

        BaseTableRow columnHeader = new BaseTableRow(COLUMN_LENGTH);
        columnHeader.setValueAt("処理項目", 0);
        columnHeader.setValueAt("処理状態", 1);
        columnHeader.setHeight(40);
        columnHeader.setCellStyleAt(createCellStyle(HEADER, 0), 0);
        columnHeader.setCellStyleAt(createCellStyle(HEADER, 1), 1);
        
        return columnHeader;
    }
    
    /**
     * <p>[概 要] 処理項目/処理状態テーブルの初期状態をスプレッドシートに反映します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     */
    void initProcessCondition() {
        
        // 画面に合わせた処理項目を取得する。
        if (beforeOperatingSiteFlg == GENYOU_OPERATING) {
            switchProcessingItemList = switch_Site_ProcessingItemList;
        } else {
            switchProcessingItemList = switch_Back_ProcessingItemList;
        }

        // 処理項目をスプレッドシートに設定
        for (int row = 0; row < switchProcessingItemList.size(); row++) {

            int column = 0;
            BaseTableRow tableRow = new BaseTableRow(COLUMN_LENGTH);

            // 処理項目を設定
            tableRow.setValueAt(switchProcessingItemList.get(row), column);
            tableRow.setCellStyleAt(createCellStyle(INIT, column), column);
            column++;

            // 処理状態(実行待ち)を設定
            tableRow.setValueAt(ProcessingStateMap.get(INIT), column);
            tableRow.setCellStyleAt(createCellStyle(INIT, column), column);

            // テーブルに行を追加
            processingStateTable.addTableRowGroup(tableRow);
        }
    }
    
    /**
     * <p>[概 要] 指定されたセルのセルスタイルを作成し返します。</p>
     * <p>[詳 細] 処理項目/処理状態セルの表示位置、色、フォント(ボールド)及び選択不可を設定して返します。</p>
     * <p>[備 考] 処理項目は左寄せ、処理状態は右寄せ、上下は共に中央寄せとする。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     * @param state サイト切替切戻処理の状態
     * @param column 列
     * @return セルスタイル
     */
    static BaseCellStyle createCellStyle(Integer state , int column) {
        
        BaseCellStyle style = new BaseCellStyle();
        
        // 表示箇所(ヘッダー、テーブル)毎に設定を変更
        if (state.equals(HEADER)) {
            // ヘッダーの項目のスタイル設定
            style.setHorizontalAlignment(BaseLabel.CENTER);
        } else {
            
            // ヘッダー以外の項目のスタイル設定
            // カラム毎の位置を指定する。
            if (column == 0) {
                style.setHorizontalAlignment(BaseLabel.LEFT);
            } else {
                style.setHorizontalAlignment(BaseLabel.RIGHT);
            }
            
            // サイト切替の状態毎に処理状態、処理項目のフォントを変更する。
            // ※初期状態は指定なし
            if (state.equals(RUNNING)) {
                style.setFont(new Font("ＭＳ ゴシック", Font.BOLD, 12));
            } 
            else if(state.equals(SUCCESS)) {
                style.setFont(new Font("ＭＳ ゴシック", Font.PLAIN, 12));
                style.setForeground(Color.BLUE);
            }
            else if(state.equals(ERROR)) {
                style.setFont(new Font("ＭＳ ゴシック", Font.PLAIN, 12));
                style.setForeground(Color.RED);
            }
        }
        
        // 共通項目設定(セル内の上下位置、選択不可)
        style.setVerticalAlignment(BaseLabel.CENTER);
        style.setEditable(false);
        
        return style;
    }
    
    /**
     * <p>[概 要] スプレッドシートの状態を変更します。</p>
     * <p>[詳 細] サイト切替切戻処理の実行状況に合わせてた表示にテーブルの行単位で変更可能。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     * @param table 変更対象の行情報
     * @param state 変更する状態(CD)
     */
    void changeTableRow(BaseTableRow table, Integer state) {
        
        int column = 0;

        // 処理項目のスタイルを変更
        table.setCellStyleAt(createCellStyle(state, column), column);
        column++;

        // 処理状態の内容とスタイルを変更
        table.setValueAt(ProcessingStateMap.get(state), column);
        table.setCellStyleAt(createCellStyle(state, column), column);
    }
    
    /**
     * <p>[概 要] スプレッドシートの状態を初期状態にします。</p>
     * <p>[詳 細] 画面表示中に複数回サイト切替をした場合の処理です。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     */
    private void backTableInfo() {
        for(int i = 1; i <= 7; i++) {
            changeTableRow((BaseTableRow) getProcessingStateTable().getTableRow(i), INIT);
        }
    }
    
    // ▲▲▲▲ 画面部品関連処理 ▲▲▲▲
    
    /**
     * <p>[概 要] フォーカスオーダーを設定します。</p>
     * <p>[詳 細] サイト切替/切戻の実行ボタン、閉じるボタンの順にフォーカスに設定する。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setFocusOrder() {
       
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        order.addOrderComponent(switchSiteButton);
        order.addOrderComponent(closeButton);
        this.setFocusTraversalPolicy(order);
    }
    // ▲▲▲ 画面初期表示処理関連 ▲▲▲
    
    // ▼▼▼ ダイアログ関連処理 ▼▼▼
    /**
     * <p>[概 要] サイト切替切戻実行確認ダイアログを表示します。</p>
     * <p>[詳 細] サイト切替/切戻の実行ボタン及び、閉じるボタンを非活性化してダイアログを表示する。<br>
     *           「はい」ボタンを押下時にサイト切替切戻処理を実行、<br>
     *           「いいえ」ボタン押下時にサイト切替切戻ボタンを活性化する。</p>
     * <p>[備 考] 「いいえ」ボタンにフォーカスする。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    void switchSiteConfirmationDialog() {
        
        // ダイアログの押下結果判定の為のダイアログの種別の更新と、
        // サイト切替/切戻の実行ボタン及び、閉じるボタンを非活性化する。
        dialogType = SWITCH_SITE_CONF_DIALOG_TYPE;
        switchSiteButton.setEnabled(false);
        closeButton.setEnabled(false);
        
        String messageValue = null;
        
        if (beforeOperatingSiteFlg == GENYOU_OPERATING) {
            messageValue = GENYOU_KAKUNIN;
        } else {
            messageValue = YOBI_KAKUNIN;
        }

        // サイト切替切戻実行確認ダイアログを表示する。
        BaseDialog dialog = null;
        dialog = BaseDialog.createDialog(this,
                                         functionName,
                                         null,
                                         DialogConstants.BUTTON_KIND_YESNO,
                                         DialogConstants.MESSAGE_KIND_QUESTION,
                                         "CY00001",
                                         new String[] {messageValue});
        dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
        dialog.showDialog();
        
        // フォーカスオーダーをNOボタンに設定する。
        dialog.getNoButton().setRequestFocusEnabled(true);
        dialog.getNoButton().requestFocusInWindow();
    }
    
    /**
     * <p>[概 要] サイト切替切戻正常終了ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    void switchSuccessDialog() {
        
        dialogType = SWITCH_SITE_SUCCESS_DIALOG_TYPE;

        // サイト切替切戻正常終了ダイアログを表示する。
        BaseDialog dialog = null;
        dialog = BaseDialog.createDialog(this,
                                         functionName,
                                         null,
                                         DialogConstants.BUTTON_KIND_OK,
                                         DialogConstants.MESSAGE_KIND_INFORMATION,
                                         "CY00002",
                                         new String[] {functionName});
        dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
        dialog.showDialog();
    }
    
    /**
     * <p>[概 要] サイト切替切戻一部処理異常終了ダイアログを表示します。</p>
     * <p>[詳 細] 「OK」ボタン押下時にサイト切替切戻ボタンを活性化する。</p>
     * <p>[備 考] エラーが発生した処理と失敗したCEルータのIPアドレスをメッセージ表示する。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    void switchErrorDialog() {
        
        // ※エラーメッセージを作成するメソッドまでは作成済み(createErraeDialogMessage)
        dialogType = SWITCH_SITE_ERROR_DIALOG_TYPE;

        // サイト切替切戻一部処理異常終了ダイアログを表示する。
        BaseDialog dialog = null;
        dialog = BaseDialog.createDialog(this,
                                         functionName,
                                         null,
                                         DialogConstants.BUTTON_KIND_OK,
                                         DialogConstants.MESSAGE_KIND_ERROR,
                                         "CY00010",
                                         new String[] {functionName, dialogErrorMessage.toString()});
        dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
        dialog.showDialog();
    }
    
    /**
     * <p>[概 要] サイト切替切戻一部処理異常終了ダイアログ用のエラーメッセージを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param errorProcessingNum 失敗した処理のサイト切替切戻の処理(CD)
     */
    public void createErraeDialogMessage(int errorProcessingNum) {
        
        // 失敗した処理をメッセージに追加
        dialogErrorMessage.append(switchProcessingItemList.get(errorProcessingNum -1));
        
        // 失敗した処理に紐づくIPアドレスがある場合、メッセージに追加
        if (errorMessegeParam.containsKey(Integer.valueOf(errorProcessingNum))) {
            dialogErrorMessage.append(createErrorIpMessage(errorProcessingNum));
        }
        
        // 処理単位でメッセージに改行を追加
        dialogErrorMessage.append("\n");
    } 
    
    /**
     * <p>[概 要] IPアドレスをダイアログ、ログ出力用にメッセージ修正します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param errorProcessingNum 失敗した処理のサイト切替切戻の処理(CD)
     * @return ipMessage.toString IPアドレスの文字列
     */
    public String createErrorIpMessage(int errorProcessingNum) {
        
        StringBuffer ipMessage = new StringBuffer();
        
        // サイト切替切戻の処理(CD)に対応したIPアドレスリストが存在する場合、
        // IPアドレスのメッセージを作成して返す。
        if (errorMessegeParam.containsKey(Integer.valueOf(errorProcessingNum))) {
            
            ipMessage.append(" ");
            List errorIpList = (List) errorMessegeParam.get(Integer.valueOf(errorProcessingNum));
            
            for (int i = 0; i < errorIpList.size(); i++) {
                ipMessage.append(errorIpList.get(i));
                if (i != errorIpList.size()-1) {
                    ipMessage.append(",");
                }
            }
        }
        
        return ipMessage.toString();
    }
    
    /**
     * <p>[概 要] 処理が失敗したサーバのIPアドレスを処理単位で保存する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param errorProcessingNum 失敗した処理のサイト切替切戻の処理(CD)
     * @param ipAddress IPアドレス
     */
    public void setErrorIpList(int errorProcessingNum, String ipAddress) {
        
        // 同じ処理にすでにIPアドレスが存在するかを確認して、
        // 存在する場合はリストに追加、存在しない場合、リストを作成してマップに追加する。
        // IPアドレスが重複している場合は追加しない。
        if (errorMessegeParam.containsKey(Integer.valueOf(errorProcessingNum))) {
            List errorIpList = (List) errorMessegeParam.get(Integer.valueOf(errorProcessingNum));
            if(!errorIpList.contains(ipAddress)) {
                errorIpList.add(ipAddress);
            }
        } else {
            List errorIpList = new ArrayList();
            errorIpList.add(ipAddress);
            errorMessegeParam.put(Integer.valueOf(errorProcessingNum), errorIpList);
        }
    }
    
    /**
     * <p>[概 要] 排他エラーダイアログを表示します。</p>
     * <p>[詳 細] 画面描画契機に対向サイトの統制端末排他制御En(東スキーマ)に<br>
     *           排他用のレコードが登録できない場合に表示する。</p>
     * <p>[備 考] 「OK」ボタン押下契機にプロセス終了。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    void multipleErrorDialog() {
        
        dialogType = EXCLUSIVE_DIALOG_TYPE;
        HashMap termIDMap = (HashMap) rockTermIDList.get(0);
        
        // 排他エラーダイアログを表示する。
        BaseDialog dialog = null;
        dialog = BaseDialog.createDialog(this,
                                         "サイト切替切戻",
                                         null,
                                         DialogConstants.BUTTON_KIND_OK,
                                         DialogConstants.MESSAGE_KIND_ERROR,
                                         "CY00003",
                                         new String[] {(String) termIDMap.get("A_TERM_ID")});
        dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
        dialog.showDialog();
    }
    
    /**
     * <p>[概 要] 画面起動エラーダイアログを表示します。</p>
     * <p>[詳 細] 画面描画契機に表示画面描画できないエラーが発生した場合に表示する。</p>
     * <p>[備 考] 「OK」ボタン押下契機にプロセス終了。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    void startUpErrorDialog() {
        
        dialogType = START_UP_ERROR_DIALOG_TYPE;
        
        // 画面起動エラーダイアログを表示する。
        BaseDialog dialog = null;
        dialog = BaseDialog.createDialog(this,
                                         "サイト切替切戻",
                                         null,
                                         DialogConstants.BUTTON_KIND_OK,
                                         DialogConstants.MESSAGE_KIND_ERROR,
                                         "CY00004");
        dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
        dialog.showDialog();
    }
    
    /**
     * <p>[概 要] 各ダイアログのボタン押下契機の処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param newAnswer ダイアログ押下したボタン
     */
    public void receiveDialogAnswer(int newAnswer) {

      // サイト切替切戻実行確認ダイアログ
      if (dialogType.equals(SWITCH_SITE_CONF_DIALOG_TYPE)) {
          if (newAnswer == DialogConstants.YES_OPTION) {
              
              // サイト切替切戻の複数回実行時の初期化処理
              if (docount > 0) {
                  dialogErrorMessage = new StringBuffer();
                  backTableInfo();
              }
              
              // サイト切替切戻確認ダイアログで「はい」が選択された場合、
              // サイト切替または切戻処理を呼び出す。
              excutionStatusLabel.setText(" " + functionName +"処理を実行中です・・・");
              SwitchSiteMain switchSiteMain = new SwitchSiteMain();
              switchSiteMain.start();
              
              docount++;
              
          }
          if (newAnswer == DialogConstants.NO_OPTION) {

              // サイト切替切戻確認ダイアログで「いいえ」が選択された場合、
              // サイト切替切戻ボタンと閉じるボタンを活性化する。
              switchSiteButton.setEnabled(true);
              closeButton.setEnabled(true);
              
          }
      }
      
      // サイト切替切戻正常終了ダイアログ
      if (dialogType.equals(SWITCH_SITE_SUCCESS_DIALOG_TYPE)) {
          if (newAnswer == DialogConstants.BUTTON_KIND_OK) {
              // 何もしない
          }
      }
      
      // サイト切替切戻一部処理異常終了ダイアログ
      if (dialogType.equals(SWITCH_SITE_ERROR_DIALOG_TYPE)) {
          if (newAnswer == DialogConstants.BUTTON_KIND_OK) {
              // サイト切替/切戻の実行ボタンを再度押下できるように活性化する。
              switchSiteButton.setEnabled(true);
          }
      }
      
      // 排他エラーダイアログ
      if (dialogType.equals(EXCLUSIVE_DIALOG_TYPE)) {
          // Javaプロセス終了
          switchSiteCloseActionPerformed();
      }
      
      // 画面起動エラーダイアログ
      if (dialogType.equals(START_UP_ERROR_DIALOG_TYPE)) {
          // Javaプロセス終了
          switchSiteCloseActionPerformed();
      }
      
    }
    // ▲▲▲ ダイアログ関連処理 ▲▲▲
    
    // ▼▼▼ getter,setter関連 ▼▼▼
    /**
     * <p>[概 要] 運用中サイトフラグを返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return int 運用中サイトフラグ
     */
    public int getResultOperatingSiteFlg() {
        return beforeOperatingSiteFlg;
    }

    /**
     * <p>[概 要] 現用サイトDBコネクションが取得可能かを返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return boolean true:取得可能, false:取得不可
     */
    public boolean canGenyouDataSource() {
        return canGenyouDataSource;
    }

    /**
     * <p>[概 要] 予備サイトDBコネクションが取得可能かを返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return boolean true:取得可能, false:取得不可
     */
    public boolean canYobiDataSource() {
        return canYobiDataSource;
    }

    /**
     * <p>[概 要] 現用サイトDBコネクションを返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return DBConnection 現用サイトDBコネクション
     */
    public DBConnection getGenyouDBconct() {
        return genyouDBconct;
    }

    /**
     * <p>[概 要] 予備サイトDBコネクションを返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return DBConnection 予備サイトDBコネクション
     */
    public DBConnection getYobiDBconct() {
        return yobiDBconct;
    }
    
    /**
     * <p>[概 要] サイト切替切戻処理の処理名称一覧を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return switchProcessingItemList サイト切替切戻処理の処理名称一覧
     */
    public List getSwitchProcessingItemList() {
        return switchProcessingItemList;
    }
    // ▲▲▲ getter,setter関連 ▲▲▲
    
    /**
     * <p>[概 要] プロセス終了時の処理。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] ×ボタンを無効化するために何もしない。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    public void closeActionPerformed() {
        // 画面デフォルトの閉じるボタン時のアクションだが、
        // 本画面では×ボタンを無効にするため、使用しない。
    }
    
    /**
     * <p>[概 要] IPアドレスをゼロ埋めして返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param ipaddress IPアドレス
     * @return 編集済IPアドレス
     */
    public static String getZeroFillIpaddress(String ipaddress) {

        // トークン編集用バッファ領域
        StringBuffer token;
        // IPアドレス編集用バッファ領域
        StringBuffer sbip = new StringBuffer("");
        // StringTokenizerオブジェクトの生成
        StringTokenizer stip = new StringTokenizer(ipaddress, ".");

        // IPアドレスの編集
        while (stip.hasMoreTokens()) {
            token = new StringBuffer("");
            token.append(stip.nextToken());
            int fillLength = 3 - token.length();

            // トークンの編集
            for (int fillLoop = 0; fillLoop < fillLength; fillLoop++) {
                token.insert(0, "0");
            }

            // ドット編集
            sbip.append(".");
            sbip.append(token.toString());
        }

        // 先頭のドットを削除する
        sbip.deleteCharAt(0);
        return sbip.toString();
    }

}

/*
 * $Log: SwitchSiteCL.java,v $
 * Revision 1.13  2017/11/06 10:47:10  t.tagashira
 * SI故障一覧109対応
 *
 * Revision 1.12  2017/11/06 09:16:21  t.tagashira
 * SI故障一覧109対応
 *
 * Revision 1.11  2017/10/31 04:20:46  t.tagashira
 * SI故障一覧109対応
 *
 * Revision 1.10  2017/10/31 04:14:15  t.tagashira
 * SI故障一覧109対応
 *
 * Revision 1.9  2017/10/31 04:08:24  t.tagashira
 * SI故障一覧109対応
 *
 * Revision 1.7  2017/08/16 06:00:33  y-tuchiya
 * サイト切替、JTESTバグ修正
 *
 * Revision 1.6  2017/07/24 07:54:01  y-tuchiya
 * SSH(JSch⇒Ganymed)への変更対応
 *
 * Revision 1.5  2017/07/12 01:29:45  y-tuchiya
 * UT-故障(007)対応
 *
 * Revision 1.4  2017/07/04 04:20:24  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コーディング完了(ログ追加完了)
 *
 * Revision 1.3  2017/06/29 09:00:37  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コーディング完了(ログ追加完了)
 *
 * Revision 1.2  2017/06/14 04:42:09  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コメント反映(ログ、ダイアログは除く)
 *
 */