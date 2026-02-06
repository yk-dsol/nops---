package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;


import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFilterPopupMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.basejtable.BaseJTable;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.SpecialtyInfoReqKindCdConstants;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.EquipInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.EquipInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.IBilInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IBilInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IEquipInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IEquipInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IExternalSystemUrlCallBack;
import jp.co.ntt_f.ops.client.common.util.misc.SpecialtyInfoDispUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.OpeStatBO;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.IRegIntMeasDispCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.IRegIntMeasDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// III-V1-5-11 追加行
import jp.co.ntt_f.ops.message.cs.common.SsoBrowserGetOpcSbtCdReplyMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.common.SSOConst;

/**
 * <p>[概 要] アラーム通知画面の警報「テーブル」マウスアダプタです。</p>
 * <p>[詳 細] 警報ペイン（アラーム通知）の「テーブル」にマウスで右クリックされたときに
 *            ポップアップメニューを表示させます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2008/01/16 v3_2-35 新規<br>
 *           2017/12/06 III-V1-5-11 変更。</p>
 * <p>Copyright(c) 2008,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/16 方 頴慧  初版
 * @author 2017/12/06 陳 ろ III-V1-5-11 変更
 */
final class NoticeInfoMouseAdapter extends MouseAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoMouseAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(NoticeInfoMouseAdapter.class);

    /**
     * システム異常の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * ログ用のシステムエラーの際に使用するメッセージ ＩＤ です。
     */
    private static final String MESSAGE_ID_EXCEPTION_LOG = "LZ00104";

    /**
     * ＵＲＬ起動処理で失敗した場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_URL_ERROR = "CZ00113";

    // III-V1-5-11 追加開始
    /**
     * 通信異常の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CONNECT_EXCEPTION = "CZ00103";

    /**
     * 東西OPC識別CDの取得が異常の場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String GET_OPC_ERROR = "CZ00132";

    /**
     * 接続時タイムアウト、通信異常の時にメッセージに付与するパラメータです。
     */
    private static final String[] MESSAGE_PARAM = {"端末", "業務サーバ"};
    // III-V1-5-11 追加終了

    /**
     * アラーム通知画面です。
     */
    private NoticeInfoCL noticeInfoCL = null;

    /**
     * コンテキストメニューです。
     */
    private NoticeInfoPopupMenu menu = null;

    /**
     * ダイアログです。
     */
    MonitoringDialog monitoringDialog = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeInfoCL アラーム通知画面
     */
    NoticeInfoMouseAdapter(NoticeInfoCL newNoticeInfoCL) {

        this.noticeInfoCL = newNoticeInfoCL;
        // フィルタポップアップメニュー作成
        menu = createFilterPopupMenu(noticeInfoCL);
        // windowフォーカスリスナーを登録
        newNoticeInfoCL.addWindowFocusListener(new WindowFocusAdapter(menu));
    }

    /**
     * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event マウスイベント
     */
    public void mouseClicked(MouseEvent event) {

        if (event.getComponent() instanceof BaseJTable) {

            BaseJTable table = (BaseJTable) event.getComponent();
            // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
            int col = table.columnAtPoint(event.getPoint());
            int row = table.rowAtPoint(event.getPoint());
            // マウスで右クリックされたテーブル行の警報を取得
            KeihoOfAlarm alarmInfo = ((KeihoListTableModel)table.getModel()).getKeihoOfAlarm(row);
            if (alarmInfo != null) {
                // 表示メニューの「定間隔計測」有効に設定
                noticeInfoCL.getItemKeisoku().setEnabled(true);
                // 表示メニューの「設備情報」有効に設定
                noticeInfoCL.getItemEquip().setEnabled(true);
                // 表示メニューの「ビル情報」有効に設定
                noticeInfoCL.getItemBill().setEnabled(true);
                // 選択した警報を設定
                noticeInfoCL.setKeihoOfSelect(alarmInfo);
            }
        }

        if (event.getButton() == MouseEvent.BUTTON3) {
            // マウスで右クリックされたとき

            if (event.getComponent() instanceof BaseJTable) {

                BaseJTable table = (BaseJTable) event.getComponent();
                // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
                int col = table.columnAtPoint(event.getPoint());
                int row = table.rowAtPoint(event.getPoint());
                // マウスで右クリックされたテーブル行の警報を取得
                KeihoOfAlarm alarmInfo = ((KeihoListTableModel)table.getModel()).getKeihoOfAlarm(row);
                if (alarmInfo != null) {
                    // 対象オブジェクトを作成
                  NoticeInfoMenuTarget target = new NoticeInfoMenuTarget(
                          alarmInfo);
                  // コンテキストメニューを表示
                  menu.show(target, table, event.getX(), event.getY());
                }
            } else if (event.getComponent() instanceof BasePanel) {
                BasePanel panel = (BasePanel) event.getComponent();
                // 簡易しきい値パネル情報を取得
                KnniThrhldOfAlarm alarmInfo = ((KnniThrhldPanel)panel).getKnniThrhldOfAlarm();
                if (alarmInfo != null) {
                    // 対象オブジェクトを作成
                    NoticeInfoMenuTarget target = new NoticeInfoMenuTarget(
                            alarmInfo);
                    // コンテキストメニューを表示
                    menu.show(target, panel, event.getX(), event.getY());
                }
            }
        } else if (event.getButton() == MouseEvent.BUTTON1) {
            // マウスで左クリックされたとき

            // ポップアップメニューが表示されていたら消去する
            if ((menu != null) && menu.isShowing()) {
                menu.setVisible(false);
            }

            if (event.getComponent() instanceof BaseJTable) {

                BaseJTable table = (BaseJTable) event.getComponent();
                // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
                int col = table.columnAtPoint(event.getPoint());
                int row = table.rowAtPoint(event.getPoint());
                // マウスで左クリックされたテーブル行の警報を取得
                KeihoOfAlarm alarmInfo = ((KeihoListTableModel)table.getModel()).getKeihoOfAlarm(row);

                // カーソルが変更されていなければ処理しない
                if (table.getCursor().getType() != Cursor.HAND_CURSOR) {
                    return;
                }
                if (alarmInfo != null) {
                    // ビル特異情報
                    if (col == 2) {
                        tokuiInfoActionPerformed(alarmInfo.getBillId(), SpecialtyInfoReqKindCdConstants.BILL_REQCD);
                    // 装置特異情報
                    } else if (col == 4) {
                        tokuiInfoActionPerformed(alarmInfo.getSotiId(), SpecialtyInfoReqKindCdConstants.EQUIP_REQCD);
                    // 警報特異情報
                    } else if (col == 6) {
                        String keihouId = null;
                        if (alarmInfo.getKeihoID() != NullValueConstants.LONG_NULL) {
                            keihouId = String.valueOf(alarmInfo.getKeihoID());
                        }
                        tokuiInfoActionPerformed(keihouId, SpecialtyInfoReqKindCdConstants.KEIHO_REQCD);
                    }
                }
            }
        } else {
            if ((menu != null) && menu.isShowing()) {
                menu.setVisible(false);
            }
        }
    }

    /**
     * <p>[概 要] 特異情報管理機能の呼び出し処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dispTargetKey 表示キー
     * @param reqKind 要求種別
     */
    public void tokuiInfoActionPerformed(String dispTargetKey, String reqKind) {

        //東西ＯＰＣ識別ＣＤ
        String opcCd = null;
        int opcDistingCd = noticeInfoCL.getRecOpcCd();
        if (opcDistingCd != NullValueConstants.INT_NULL) {
            opcCd = String.valueOf(opcDistingCd);
        }
        // 特異情報管理機能の呼び出し処理
        SpecialtyInfoDispUtil.specialtyInfoDisp(reqKind, opcCd, dispTargetKey);
    }


    /**
     * <p>[概 要] フィルタポップアップメニューを作成します。</p>
     * <p>[詳 細] 下記のアイテム表示をサポートします。
     * <ul>
     * <li>「定間隔計測」→ビル</li>
     * <li>「定間隔計測」→設備</li>
     * <li>「ビル情報」</li>
     * <li>「設備情報」</li>
     * </ul></p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 親フレーム
     * @return 汎用フィルタポップアップメニュー
     */
    private static NoticeInfoPopupMenu createFilterPopupMenu(AbstractFrame frame) {

        NoticeInfoPopupMenu filterPopupMenu = new NoticeInfoPopupMenu();

        // 「定間隔計測」
        filterPopupMenu.addFilterPopupMenuItemCreator(new RegIntMeasDispFilterPopupMenuItemCreator());

        // 「ビル情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new BilInfoFilterPopupMenuItemCreator());

        // 「設備情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new EquipInfoFilterPopupMenuItemCreator());

        return filterPopupMenu;
    }

    /**
     * <p>[概 要] マウスがクリックされた対象です。</p>
     * <p>[詳 細] マウスクリックされたアラーム通知画面の警報「テーブル」の行が対象となります。
     *            「テーブル」の行をラップしています。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2008/01/16 v3_2-35 新規<br>
     *           2017/12/06 III-V1-5-11 変更。</p>
     * <p>Copyright(c) 2007,2017 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2008/01/16 方 頴慧 初版
     * @author 2017/12/06 陳 ろ III-V1-5-11 変更
     */
    private final class NoticeInfoMenuTarget implements
        IRegIntMeasDispFilterMenuTarget,
        IBilInfoFilterMenuTarget,
        IEquipInfoFilterMenuTarget,
        IExternalSystemUrlCallBack {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: NoticeInfoMouseAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * 設備運転状況項目クラスです。
         */
        OpeStatBO opeStatBO = null;

        /**
         * 県域支店ＣＤです。
         */
        private int paraEigyoCd = NullValueConstants.INT_NULL;

        /**
         * ビルIDです。
         */
        private String paraBillId = null;

        /**
         * 監視装置ＩＤです。
         */
       private String paraSotiId = null;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newAlarmInfo マウスクリックされたアラーム通知画面「テーブル」の行
         */
        private NoticeInfoMenuTarget(KeihoOfAlarm newAlarmInfo) {
            // ビルＩＤを設定
            this.paraBillId = newAlarmInfo.getBillId();
            // 県域支店ＣＤを設定
            this.paraEigyoCd = newAlarmInfo.getEigyoCd();
            // 監視装置ＩＤを設定
            this.paraSotiId = newAlarmInfo.getSotiId();
        }

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newAlarmInfo マウスクリックされた簡易しきい値警報ペイン
         */
        private NoticeInfoMenuTarget(KnniThrhldOfAlarm newAlarmInfo) {
            // ビルＩＤを設定
            this.paraBillId = newAlarmInfo.getBillId();
            // 県域支店ＣＤを設定
            this.paraEigyoCd = newAlarmInfo.getEigyoCD();
            // 監視装置ＩＤを設定
            this.paraSotiId = newAlarmInfo.getSotID();
        }

        /**
         * <p>[概 要] メニューアイテム「定間隔計測」のサブメニューアイテム「ビル」表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「ビル」の表示可能フラグ
         */
        public boolean canVisibleRegIntMeasDispBil() {

            return true;
        }

        /**
         * <p>[概 要] 定間隔計測表示画面受取パラメータ「ビル」を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 定間隔計測表示画面受取パラメータ「ビル」
         */
        public IRegIntMeasDispCP getCheckInfoDispCPBil() {

            return createRegIntMeasDispCP(IRegIntMeasDispCP.TYPE_BILL);
        }

        /**
         * <p>[概 要] メニューアイテム「定間隔計測」のサブメニューアイテム「設備」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「設備」の表示可能フラグ
         */
        public boolean canVisibleRegIntMeasDispEquip() {

            return true;
        }

        /**
         * <p>[概 要] 定間隔計測表示画面受取パラメータ「設備」を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 定間隔計測表示画面受取パラメータ「設備」
         */
        public IRegIntMeasDispCP getCheckInfoDispCPEquip() {

            return createRegIntMeasDispCP(IRegIntMeasDispCP.TYPE_EQUIP);
        }

        /**
         * <p>[概 要] メニューアイテム「定間隔計測」のサブメニューアイテム「蓄電池（ビル）」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 常に「表示不可」を返します</p>
         * @return サブメニューアイテム「蓄電池（ビル）」の表示可能フラグ
         */
        public boolean canVisibleRegIntMeasDispStrgbat() {

            return false;
        }

        /**
         * <p>[概 要] 定間隔計測表示画面受取パラメータ「蓄電池（ビル）」を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 定間隔計測表示画面受取パラメータ「蓄電池（ビル）」
         */
        public IRegIntMeasDispCP getCheckInfoDispCPStrgbat() {

            return null;
        }

        /**
         * <p>[概 要] メニューアイテム「定間隔計測」のサブメニューアイテム「ＥＮＧ（ビル）」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 常に「表示不可」を返します</p>
         * @return サブメニューアイテム「ＥＮＧ（ビル）」の表示可能フラグ
         */
        public boolean canVisibleRegIntMeasDispEng() {

            return false;
        }

        /**
         * <p>[概 要] 定間隔計測表示画面受取パラメータ「ＥＮＧ（ビル）」を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 定間隔計測表示画面受取パラメータ「ＥＮＧ（ビル）」
         */
        public IRegIntMeasDispCP getCheckInfoDispCPEng() {

            return null;
        }

        /**
         * <p>[概 要] メニューアイテム「ビル情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「ビル情報」の表示可能フラグ
         */
        public boolean canVisibleBilInfo() {
            return true;
        }

        /**
         * <p>[概 要] 保守支援WebB・ビル情報受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・ビル情報受取パラメータ
         */
        public IBilInfoCP getBilInfoCP() {

            BilInfoCP bilInfoCP = new BilInfoCP();

            // 結果の呼び戻しを設定
            bilInfoCP.setExternalSystemUrlCallBack(this);
            // 県域支店ＣＤ
            bilInfoCP.setEigyoCd(this.paraEigyoCd);
            // ビルＩＤ
            bilInfoCP.setBillId(this.paraBillId);

            return bilInfoCP;
        }

        /**
         * <p>[概 要] メニューアイテム「設備情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「設備情報」の表示可能フラグ
         */
        public boolean canVisibleEquipInfo() {
            return true;
        }

        /**
         * <p>[概 要] 保守支援WebB・設備情報受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・設備情報受取パラメータ
         */
        public IEquipInfoCP getEquipInfoCP() {

            EquipInfoCP equipInfoCP = new EquipInfoCP();

            // 結果の呼び戻しを設定
            equipInfoCP.setExternalSystemUrlCallBack(this);
            // 県域支店ＣＤ
            equipInfoCP.setEigyoCd(this.paraEigyoCd);
            // ビルＩＤ
            equipInfoCP.setBillId(this.paraBillId);
            // 監視装置ＩＤ
            equipInfoCP.setSotiId(this.paraSotiId);



            return equipInfoCP;
        }

        /**
         * <p>[概 要] 外部システムを URL 起動処理から返却されたコードの通知を受けます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2017/12/06 III-V1-5-11 変更</p>
         * @param code 外部システムを URL 起動処理から返却されたコード
         */
        public void callBackExternalSystemUrlCode(int code) {

            if (code != SSOConst.SSO_MSG_GENERAL_SUCCESS) {
                // III-V1-5-11 追加開始
                if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SERVER_ERROR_CD) {
                    BaseDialog dialog = BaseDialog.createDialog(noticeInfoCL,
                            noticeInfoCL.getTitle(), null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_PARAM);

                    dialog.showDialog();
                } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD) {
                    BaseDialog dialog = BaseDialog.createDialog(noticeInfoCL,
                            noticeInfoCL.getTitle(), null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, GET_OPC_ERROR);

                    dialog.showDialog();
                } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD) {
                    BaseDialog dialog = BaseDialog.createDialog(noticeInfoCL,
                            noticeInfoCL.getTitle(), null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);

                    dialog.showDialog();
                } else {
                    // III-V1-5-11 追加終了
                    BaseDialog dialog = BaseDialog.createDialog(noticeInfoCL,
                            noticeInfoCL.getTitle(), null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_URL_ERROR,
                            new String[] {String.valueOf(code)});

                    dialog.showDialog();
                // III-V1-5-11 追加行
                }
            }
        }

        /**
         * <p>[概 要] 外部システムを URL 起動処理の例外の通知を受けます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] このときにログの出力は行っていません。</p>
         * @param e 外部システムを URL 起動処理の例外
         */
        public void callBackExternalSystemUrlException(Exception e) {

            BaseDialog dialog = BaseDialog.createDialog(noticeInfoCL,
                    noticeInfoCL.getTitle(), null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);
            dialog.showDialog();
            // ログ出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(noticeInfoCL.getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_EXCEPTION_LOG);
            // Exception を付与
            logHelper.setException(e);
            logHelper.writeLog();
        }

        /**
         * <p>[概 要] 定間隔計測表示画面機能の画面間遷移パラメータを作成します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param type 表示区分
         * @return 定間隔計測表示画面機能の画面間遷移パラメータ
         */
        private RegIntMeasDispCP createRegIntMeasDispCP(int type) {

            // 定間隔計測表示画面の画面間遷移パラメータ
            RegIntMeasDispCP regIntMeasDispCP = new RegIntMeasDispCP();

            // 東西ＯＰＣ識別ＣＤ
            regIntMeasDispCP.setOpssbtCd(noticeInfoCL.getRecOpcCd());
            // ブロック支店ＣＤ  （未設定）
            // 県域支店ＣＤ      （未設定）
            // サービスセンタＣＤ（未設定）
            // ビルＩＤ
            regIntMeasDispCP.setBillId(this.paraBillId);
            // 監視装置ＩＤ
            if (type == IRegIntMeasDispCP.TYPE_EQUIP) {
                regIntMeasDispCP.setSotiId(this.paraSotiId);
            }
            // 表示区分
            regIntMeasDispCP.setType(type);

            return regIntMeasDispCP;
        }
    }
}

/**
 * <p>[概 要] 画面のフォーカス変更を受け取るアダプタです。</p>
 * <p>[詳 細] アラーム通知画面が最前面でなくなった時コンテキストメニューが
 *            表示されていた場合にそのコンテキストメニューを非表示にします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/16 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/16 方 頴慧 初版
 */
class WindowFocusAdapter implements WindowFocusListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoMouseAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * コンテキストメニューです。
     */
    private final BaseFilterPopupMenu menu;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMenu コンテキストメニュー
     */
    WindowFocusAdapter(BaseFilterPopupMenu newMenu) {

        menu = newMenu;
    }

    /**
     * <p>[概 要] Window がフォーカスされた Window に設定されたときに呼び出されます。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e ウィンドイベント
     */
    public void windowGainedFocus(WindowEvent e) {

    }

    /**
     * <p>[概 要] Window がフォーカスされた Window ではなくなったときに呼び出されます。</p>
     * <p>[詳 細] コンテキストメニューが表示されている場合は
     *            コンテキストメニューを非表示にします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e ウィンドイベント
     */
    public void windowLostFocus(WindowEvent e) {

        if ((menu != null) && menu.isShowing()) {
            menu.setVisible(false);
        }
    }
}

/*
 * $Log: NoticeInfoMouseAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
