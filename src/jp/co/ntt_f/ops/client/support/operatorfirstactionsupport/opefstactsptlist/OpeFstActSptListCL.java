package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.EventObject;
import java.util.GregorianCalendar;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.table.TableColumnModel;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.DefaultTreeSelectionModel;
import javax.swing.tree.MutableTreeNode;
import javax.swing.tree.TreeCellRenderer;
import javax.swing.tree.TreePath;
import javax.swing.tree.TreeSelectionModel;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseScrollPane;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTree;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldResCP;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizCL;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizCP;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist.base.CondListTable;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist.base.KanniThrhldCondListTable;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist.base.KanniThrhldListTable;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist.base.NoticeInfoListTable;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist.base.OpeFstActSptListBaseTable;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist.base.TaiouListTable;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizCP;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizNoticeInfoCL;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizResCP;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizTaiouCL;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.KanniKubunConstants;
import jp.co.ntt_f.ops.common.constants.KanninStsCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeihouNaiyoListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListDelReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListDelResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListJokenMoveReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListJokenMoveResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListKanniThrhldJokenListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListKanniThrhldListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListNoticeInfoJokenListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListNoticeInfoListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListSrchReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListSrchResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListTaioubunruiJokenListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListTaioubunruiListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListTaioubunruiNoticeInfoJokenListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListUpdReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListUpdResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListYusenChgReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListYusenChgResBO;

/**
 * <p>[概 要] オペレータ初動サポート一覧画面</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/09 v3_2-35 新規
 * <p>[履 歴] 2008/03/25 CW32-0406 SI修正。</p>
 * <p>[履 歴] 2008/03/27 CW32-0411 SI修正。</p>
 * <p>[履 歴] 2008/04/01 CW32-0417 SI修正。</p>
 * <p>[履 歴] 2008/04/22 CW32-0494 SI修正。</p>
 * <p>[履 歴] 2008/04/23 CW32-0491 SI修正。</p>
 * <p>[履 歴] 2008/04/25 CW32-0477 SI修正。</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/09 胡 佳平 初版
 * @author 2008/03/25 胡 佳平 CW32-0406 SI修正
 * @author 2008/03/27 胡 佳平 CW32-0411 SI修正
 * @author 2008/04/01 胡 佳平 CW32-0417 SI修正
 * @author 2008/04/22 胡 佳平 CW32-0494 SI修正
 * @author 2008/04/23 胡 佳平 CW32-0491 SI修正
 * @author 2008/04/25 胡 佳平 CW32-0477 SI修正
 */
public class OpeFstActSptListCL extends AbstractFrame implements MouseListener,
        ListSelectionListener {
    /**
    * 履歴情報格納変数です。
    */
    private static final String rcsid = "$Id: OpeFstActSptListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
    * このクラスの唯一のインスタンスです。
    */
    private static OpeFstActSptListCL thisInstance = null;
    /**
    * 選択OPCエラーflagです。
    */
    private boolean selectOPCERR = false;
    /**
    * 機能IDに画面IDを設定します。
    */
    public static final String FUNCTION_ID = "M010101";
    /**
    * 機能名に画面名を設定します。
    */
    public static final String FUNCTION_NAME = "オペレータ初動サポート一覧";
    /**
    * コンテントパネルです。
    */
    private BasePanel mainPane = null;
    /**
    * メニューバーです。
    */
    private OpeFstActSptListMenu menuBar = null;
    /**
    * treeviewのscrollパネルです。
    */
    private BaseScrollPane treePane = null;
    /**
    * tableのscrollパネルです。
    */
    private BasePanel tablePane = null;
    /**
    * treeviewのtreeです。
    */
    private BaseTree tree = null;
    /**
    * ツールバー オブジェクト
    */
    private OpeFstActSptListToolBar toolBar = null;
    /**
    * popupメニューです。
    */
    private OpeFstActSptListPopMenu popMenu = null;
    /**
    * テーブル表示のパネルです。
    */
    private BaseScrollPane[] rightPanel = new BaseScrollPane[7];
    /**
    * テーブルです。
    */
    private OpeFstActSptListBaseTable[] naiyouTable = new OpeFstActSptListBaseTable[7];
    /**
    * treeのroot nodeです。
    */
    private DefaultMutableTreeNode treeRoot = null;
    /**
    * treeの対応分類leaf nodeです。
    */
    private DefaultMutableTreeNode taiouTreeNode = null;
    /**
    * treeのアラームleaf nodeです。
    */
    private DefaultMutableTreeNode noticeTreeNode = null;
    /**
    * treeの簡易しきい値leaf nodeです。
    */
    private DefaultMutableTreeNode kaniTreeNode = null;
    /**
    * ダイアログです。
    */
    BaseDialog dialog = null;
    /**
    * 対応分類・アラーム作成ウィザード画面起動元種別です。
    */
    private int taiouSysalmWizStartUpSbt = NullValueConstants.INT_NULL;
    /**
    * 今表示のテーブルの種別です。
    */
    private int stepIndex = NullValueConstants.INT_NULL;
    /**
    * popupDailogの状態。
    */
    int dialogStat = 0;
    /**
    * 画面持ち回データです。
    */
    private OpeFstActSptListCLBO clBO = null;
    /**
     * 端末共通情報オブジェクトです。
     */
    private ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
    /**
     * 検索フラグです。
     */
    private int srchFlg = NullValueConstants.INT_NULL;
    /**
     * 簡易しきい値ウィザードの起動情報です。
     */
    private KanniThrhldWizCP kanniCp = null;
    /**
     * 対応分類・アラーム作成ウィザード画面間パラメータです。
     */
    private TaiouNoticeInfoWizCP taiouSysalmWizCP = null;
    /**
     * オペレータ初動サポート一覧画面のイベント処理です。
     */
    private OpeFstActSptListExecThread thread = null;

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static synchronized OpeFstActSptListCL getInstance() {
        if (thisInstance == null) {
            OpeFstActSptListCL.thisInstance = new OpeFstActSptListCL();
        }
        return thisInstance;
    }
     /**
      * <p> [概 要] コンストラクタです。 </p>
      * <p> [詳 細] 特にありません。 </p>
      * <p> [備 考] 特にありません。 </p>
      */
     public OpeFstActSptListCL() {
         super();
         clBO = new OpeFstActSptListCLBO();

         // 起動時、端末情報のOPC区分が東OPCの場合
         if (Integer.parseInt(clientInfo.getConnOpcKbn()) == OpsSbtCdConstants.EAST) {
             // 画面持ち回りデータの接続先OPCに東OPCを設定
             clBO.setOpcSbtCd(OpsSbtCdConstants.EAST);
         // 西OPCの場合
         } else if (Integer.parseInt(clientInfo.getConnOpcKbn()) == OpsSbtCdConstants.WEST) {
             // 画面持ち回りデータの接続先OPCに西OPCを設定
             clBO.setOpcSbtCd(OpsSbtCdConstants.WEST);
         }
         initialize();
     }
     /**
      * <p>[概 要] 接続先OPCを返します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      */
    private void getSelectOPC() {
        // 通常運用中
        if (clientInfo.getEastOpcSvreFlag() == GekijinFlgConstants.USUALLY_OPERATION
                && clientInfo.getWestOpcSvreFlag() == GekijinFlgConstants.USUALLY_OPERATION) {
            // OPC区分が東OPCの場合
            if (Integer.parseInt(clientInfo.getConnOpcKbn()) == OpsSbtCdConstants.EAST) {
                // 画面持ち回りデータの接続先OPCに東OPCを設定
                clBO.setOpcSbtCd(OpsSbtCdConstants.EAST);
            // 西OPCの場合
            } else if (Integer.parseInt(clientInfo.getConnOpcKbn()) == OpsSbtCdConstants.WEST) {
                // 画面持ち回りデータの接続先OPCに設定に西OPCを設定
                clBO.setOpcSbtCd(OpsSbtCdConstants.WEST);
            }
        }
        // 激甚運用中
        if (clientInfo.getEastOpcSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION
                || clientInfo.getWestOpcSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION) {
            // 画面持ち回りデータの接続先ＯＰＣが未設定（前回接続先OPC未設定）の場合
            if (clBO.getOpcSbtCd() == NullValueConstants.INT_NULL) {
                // 端末情報のOPC区分が東OPCの場合
                if (Integer.parseInt(clientInfo.getConnOpcKbn()) == OpsSbtCdConstants.EAST) {
                    // 画面持ち回りデータのOPCに東OPCを設定
                    clBO.setOpcSbtCd(OpsSbtCdConstants.EAST);
                // 西OPCの場合
                } else if (Integer.parseInt(clientInfo.getConnOpcKbn()) == OpsSbtCdConstants.WEST) {
                    // 画面持ち回りデータのOPCに設定に西OPCを設定
                    clBO.setOpcSbtCd(OpsSbtCdConstants.WEST);
                }
            }
        }
    }
    /**
      * <p>[概 要] 初期処理を実行します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      */
     private void initialize() {
         // 機能IDを設定します。
         setFunctionId(FUNCTION_ID);
         // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
         this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1020, 514));
         this.setTitle(FUNCTION_NAME);
         this.setContentPane(getMainPane());
         this.setJMenuBar(getMenu());
         stepIndex = OpeFstActSptListConstants.STEP_ROOT;
         //フォーカストラヴァーサルポリシーを生成
         BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
         //フォーカスオーダーを設定
         // TreeView
         order.addOrderComponent(getTree());
         // 一覧View
         order.addOrderComponent(getNaiyouTable(OpeFstActSptListConstants.STEP_TAIOUBUNRUI));
         order.addOrderComponent(getNaiyouTable(OpeFstActSptListConstants.STEP_TAIOUBUNRUICOND));
         order.addOrderComponent(getNaiyouTable(OpeFstActSptListConstants.STEP_NOTICEINFO));
         order.addOrderComponent(getNaiyouTable(OpeFstActSptListConstants.STEP_NOTICEINFOCOND));
         order.addOrderComponent(getNaiyouTable(OpeFstActSptListConstants.STEP_KANNITHRHLD));
         order.addOrderComponent(getNaiyouTable(OpeFstActSptListConstants.STEP_KANNITHRHLDCOND));
         // 新規追加アイコン
         order.addOrderComponent(getToolBar().getAddiButton());
         // 条件追加アイコン
         order.addOrderComponent(getToolBar().getCondButton());
         // 最新に更新アイコン
         order.addOrderComponent(getToolBar().getReloadButton());
         this.setFocusTraversalPolicy(order);
     }
    /**
     * <p>[概 要] 初期表示要求を送信します。（TreeViewの対応分類、アラーム、簡易しきい値のノードを取得）</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initTreeView() {
        // オペレータ初動サポート一覧の表示情報検索要求
        OpeFstActSptListSrchReqBO reqBO = new OpeFstActSptListSrchReqBO();
        // 要求種別です。
        int[] reqSbt = new int[3];
        //１：対応分類
        reqSbt[0] = OpeFstActSptListSrchReqBO.REQSBT_TAIOUBUNRUI;
        //２：アラーム
        reqSbt[1] = OpeFstActSptListSrchReqBO.REQSBT_SYSALM;
        //３：簡易しきい値を設定
        reqSbt[2] = OpeFstActSptListSrchReqBO.REQSBT_KANNITHRHLD;
        reqBO.setReqSbt(reqSbt);
        //選択OPC
        reqBO.setSelectOpcSbtCd(clBO.getOpcSbtCd());
        // messageID
        reqBO.setMessageId("BM0101");
        //検索キー NULL
        reqBO.setSrchId(NullValueConstants.LONG_NULL);
        srchFlg = OpeFstActSptListConstants.SRCH_INIT;
        // DB処理
        sendMessage(reqBO);
    }
    /**
     * <p>[概 要] 対応分類一覧検索要求を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initTaioubunrui() {
        // オペレータ初動サポート一覧の表示情報検索要求
        OpeFstActSptListSrchReqBO reqBO = new OpeFstActSptListSrchReqBO();
        // 要求種別です。
        int[] reqSbt = new int[1];
        //１：対応分類
        reqSbt[0] = OpeFstActSptListSrchReqBO.REQSBT_TAIOUBUNRUI;
        reqBO.setReqSbt(reqSbt);
        //選択OPC
        reqBO.setSelectOpcSbtCd(clBO.getOpcSbtCd());
        // messageID
        reqBO.setMessageId("BM0101");
        //検索キー NULL
        reqBO.setSrchId(NullValueConstants.LONG_NULL);
        srchFlg = OpeFstActSptListConstants.SRCH_NORMAL;
        // DB処理
        sendMessage(reqBO);
    }
    /**
     * <p>[概 要] アラーム一覧検索要求を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initSysalm() {
        // オペレータ初動サポート一覧の表示情報検索要求
        OpeFstActSptListSrchReqBO reqBO = new OpeFstActSptListSrchReqBO();
        // 要求種別です。
        int[] reqSbt = new int[1];
        //２：アラーム
        reqSbt[0] = OpeFstActSptListSrchReqBO.REQSBT_SYSALM;
        reqBO.setReqSbt(reqSbt);
        //選択OPC
        reqBO.setSelectOpcSbtCd(clBO.getOpcSbtCd());
        // messageID
        reqBO.setMessageId("BM0101");
        //検索キー NULL
        reqBO.setSrchId(NullValueConstants.LONG_NULL);
        srchFlg = OpeFstActSptListConstants.SRCH_NORMAL;
        // DB処理
        sendMessage(reqBO);
    }
    /**
     * <p>[概 要] 簡易しきい値一覧検索要求を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initKanniThrhld() {
        // オペレータ初動サポート一覧の表示情報検索要求
        OpeFstActSptListSrchReqBO reqBO = new OpeFstActSptListSrchReqBO();
        // 要求種別です。
        int[] reqSbt = new int[1];
        //３：簡易しきい値を設定
        reqSbt[0] = OpeFstActSptListSrchReqBO.REQSBT_KANNITHRHLD;
        reqBO.setReqSbt(reqSbt);
        //選択OPC
        reqBO.setSelectOpcSbtCd(clBO.getOpcSbtCd());
        // messageID
        reqBO.setMessageId("BM0101");
        //検索キー NULL
        reqBO.setSrchId(NullValueConstants.INT_NULL);
        srchFlg = OpeFstActSptListConstants.SRCH_NORMAL;
        // DB処理
        sendMessage(reqBO);
    }
    /**
     * <p>[概 要] 対応分類条件一覧検索要求を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param srchId 選択されたノードの対応分類CD
     */
    private void initTaioubunruiJo(long srchId) {
        // オペレータ初動サポート一覧の表示情報検索要求
        OpeFstActSptListSrchReqBO reqBO = new OpeFstActSptListSrchReqBO();
        // 要求種別です。
        int[] reqSbt = new int[1];
        //４：対応分類条件
        reqSbt[0] = OpeFstActSptListSrchReqBO.REQSBT_TAIOUBUNRUI_JOKEN;
        reqBO.setReqSbt(reqSbt);
        //選択OPC
        reqBO.setSelectOpcSbtCd(clBO.getOpcSbtCd());
        // messageID
        reqBO.setMessageId("BM0101");
        //検索キー 選択されたノードの対応分類CD
        reqBO.setSrchId(srchId);
        srchFlg = OpeFstActSptListConstants.SRCH_NORMAL;
        // DB処理
        sendMessage(reqBO);
    }
    /**
     * <p>[概 要] アラーム条件一覧検索要求を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param srchId 選択されたノードのアラームID
     */
    private void initSysalmJo(long srchId) {
        // オペレータ初動サポート一覧の表示情報検索要求
        OpeFstActSptListSrchReqBO reqBO = new OpeFstActSptListSrchReqBO();
        // 要求種別です。
        int[] reqSbt = new int[1];
        //５：アラーム条件
        reqSbt[0] = OpeFstActSptListSrchReqBO.REQSBT_SYSALM_JOKEN;
        reqBO.setReqSbt(reqSbt);
        //選択OPC
        reqBO.setSelectOpcSbtCd(clBO.getOpcSbtCd());
        // messageID
        reqBO.setMessageId("BM0101");
        //検索キー 選択されたノードのアラームID
        reqBO.setSrchId(srchId);
        srchFlg = OpeFstActSptListConstants.SRCH_NORMAL;
        // DB処理
        sendMessage(reqBO);
    }
    /**
     * <p>[概 要] 簡易しきい値条件詳細一覧検索要求を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param srchId 選択されたノードの簡易しきい値管理ID
     */
    private void initKanniThrhldJo(long srchId) {
        // オペレータ初動サポート一覧の表示情報検索要求
        OpeFstActSptListSrchReqBO reqBO = new OpeFstActSptListSrchReqBO();
        // 要求種別です。
        int[] reqSbt = new int[1];
        // ６：簡易しきい値詳細
        reqSbt[0] = OpeFstActSptListSrchReqBO.REQSBT_KANNITHRHLD_JOKEN;
        reqBO.setReqSbt(reqSbt);
        // 選択OPC
        reqBO.setSelectOpcSbtCd(clBO.getOpcSbtCd());
        // messageID
        reqBO.setMessageId("BM0101");
        // 検索キー 選択されたノードの簡易しきい値管理ID
        reqBO.setSrchId(srchId);
        srchFlg = OpeFstActSptListConstants.SRCH_NORMAL;
        // DB処理
        sendMessage(reqBO);
    }
    /**
     * <p>[概 要] 端末送信処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqMessage CS間メッセージ
     */
    public void sendMessage(AbstractCsMessage newReqMessage) {

        // 検索要求
        if (newReqMessage instanceof OpeFstActSptListSrchReqBO) {
            // 要求電文に設定されている選択OPCを設定
            // 選択OPC変更時は、要求電文に選択変更したOPCが設定されている
            newReqMessage.setOpcSbtCd(((OpeFstActSptListSrchReqBO)newReqMessage).getSelectOpcSbtCd());
        } else {
            // 画面持ち回りデータの選択OPCを設定
            newReqMessage.setOpcSbtCd(clBO.getOpcSbtCd());
        }
        // 電文送信
        thread = new OpeFstActSptListExecThread(this, newReqMessage);
        thread.start();
    }
    /**
     * <p>[概 要] 対応分類条件、アラーム条件の移動後処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqBO 条件移動先設定要求のCS間メッセージ
     */
    public void setJokenMoveRes(OpeFstActSptListJokenMoveReqBO newReqBO) {
        // 画面閉じる
        if (newReqBO.getProcResult() == OpeFstActSptListYusenChgCL.DIALOG_GAME_CLOSE) {
            closeActionPerformed();
        }
        // TreeViewの選択ノードを移動元の対応分類／アラームに変更する。
        if (newReqBO.getProcResult() == OpeFstActSptListJokenMoveResBO.PROCRESULT_OK) {
            // 移動元の対応分類／アラーム一覧を再表示する）
            // アラーム
            if (newReqBO.getReqSbt() == OpeFstActSptListJokenMoveReqBO.REQSBT_SYSALM) {
                    for (int j = 0; j < newReqBO.getSysalmJokenList().size(); j++) {
                        OpeFstActSptListNoticeInfoJokenListBO moveListBO =
                            (OpeFstActSptListNoticeInfoJokenListBO) newReqBO
                                .getSysalmJokenList().get(j);
                             // 移動元アラーム一覧中に移動の内容削除する。
                            clBO.getNoticCondList().remove(moveListBO);
                    }
            // 対応分類
            } else if (newReqBO.getReqSbt() == OpeFstActSptListJokenMoveReqBO.REQSBT_TAIOUBUNRUI) {

                    for (int j = 0; j < newReqBO.getTaioubunruiJokenList().size(); j++) {
                        OpeFstActSptListTaioubunruiJokenListBO moveListBO
                            = (OpeFstActSptListTaioubunruiJokenListBO) newReqBO
                                .getTaioubunruiJokenList().get(j);
                            // 移動元対応分類中に移動の内容削除する。
                            clBO.getTaiouCondList().remove(moveListBO);
                    }
            }
            showNaiyou();
            // フォーカスをツリーに設定
            getTree().requestFocus();
        }
    }

    /**
     * <p>[概 要] 対応分類条件、またはアラーム条件の優先順位変更の後処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqBO  優先順位変更要求のCS間メッセージ
     */
    public void setJokenYusenChgRes(OpeFstActSptListYusenChgReqBO newReqBO) {
        if (newReqBO.getProcResult() == OpeFstActSptListYusenChgResBO.PROCRESULT_OK) {
            // アラーム
            if (newReqBO.getReqSbt() == OpeFstActSptListYusenChgReqBO.REQSBT_SYSALM) {
                // 画面持ち回りデータのアラーム一覧リストに優先順位変更後のリスト設定
                clBO.setNoticList(newReqBO.getSysalmList());
                // アラームのツリー・一覧表示
                alarmNaiyou();
            // 対応分類
            } else if (newReqBO.getReqSbt() == OpeFstActSptListUpdReqBO.REQSBT_TAIOUBUNRUI) {
                // 画面持ち回りデータの対応分類一覧リストに優先順位変更後のリスト設定
                clBO.setTaiouList(newReqBO.getTaioubunruiList());
                // 対応分類のツリー・一覧表示
                taiouNaiyou();
            }
        }
        // 画面閉じる
        if (newReqBO.getProcResult() == OpeFstActSptListYusenChgCL.DIALOG_GAME_CLOSE) {
            closeActionPerformed();
        }
    }
    /**
     * <p>[概 要] 簡易しきい値作成ウィザードの後処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resCP 簡易しきい値作成ウィザードの結果情報
     */
    public void setKanniThrhldResCP(KanniThrhldResCP resCP) {
        // 簡易しきい値ウィザード処理結果の判定を行う
        // 正常の場合
        if (KanniThrhldResCP.PROCRESULT_OK == resCP.getProcResult()) {
            // 有効無効判定結果です。(true:有効 false:無効)
            boolean setJoYukoFlg = true;
            // 県域
            StringBuffer billNm = new StringBuffer();
            // 号器
            StringBuffer goki = new StringBuffer();
            // 計測内容（上限）
            StringBuffer kanniUp = new StringBuffer();
            // 計測内容（下限）
            StringBuffer kanniDown = new StringBuffer();
            // CW32-0494 SI削除開始
            // CW32-0411 SI追加開始
            // ビル
            // オペレータ初動サポート一覧（変更）の場合
            //if (resCP.getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_OPERATOR_FIRSTACTION_CHANGE) {
            //    // ビルの変更はないため、変更前のデータからビル名（県域、サービスセンタ、ビルランク、ビル名）を取得する
            //    for (int i = 0; i < clBO.getKaniList().size(); i++) {
            //        OpeFstActSptListKanniThrhldListBO kannilistBO
            //            = (OpeFstActSptListKanniThrhldListBO) clBO.getKaniList().get(i);
            //        if (kannilistBO.getKanniShikiiId() == resCP.getKanniShikiiId()) {
            //            billNm.append(kannilistBO.getBillNmDisp());
            //            break;
            //        }
            //    }
            // オペレータ初動サポート一覧（新規）の場合
            //} else {
            //// 新規追加したデータからビル名（県域、サービスセンタ、ビルランク、ビル名）を取得する
            //// CW32-0411 SI追加終了
            // CW32-0494 SI削除終了

            // ビル
            if (resCP.getEigyoNm().length() > 0) {
                billNm.append(resCP.getEigyoNm());
                billNm.append("／");
                billNm.append(resCP.getScNm());
                billNm.append("／");
                if (resCP.getBlrankNm() != null && !resCP.getBlrankNm().equals("　")) {
                    billNm.append(resCP.getBlrankNm());
                }
                billNm.append(resCP.getBillNm());
            }
            // CW32-0494 SI削除開始
            //// CW32-0411 SI追加開始
            //}
            //// CW32-0411 SI追加終了
            // CW32-0494 SI削除開始

            // 設備・号器
            if (resCP.getGoki() != NullValueConstants.INT_NULL) {
                goki.append(resCP.getFloorNm());
                goki.append("／");
                goki.append(resCP.getSotNm());
                goki.append(" ");
                goki.append(resCP.getGoki());
            }
            // 計測内容（上限）
            if (resCP.getKanniKubun() == KanniKubunConstants.MAX_THRHLD
                    || resCP.getKanniKubun() == KanniKubunConstants.MAX_MIN_THRHLD) {
                kanniUp.append(resCP.getKeisokuNm());

                // CW32-0411 SI修正開始
                // kanniUp.append("（上限）");
                // if (resCP.getKyokuseiNm().equals("0")) {
                //    kanniUp.append(" ");
                // } else if (resCP.getKyokuseiNm().equals("1")) {
                //    kanniUp.append("-");
                // }
                kanniUp.append("（上限）、");
                kanniUp.append(resCP.getKyokuseiNm());
                // CW32-0411 SI修正終了

                kanniUp.append(resCP.getKanniUpValue().toString());
                kanniUp.append(resCP.getKeisokuTaniNm());
                kanniUp.append("、");
                if (resCP.getKanninUpKeizoku() == 0) {
                    kanniUp.append("即時通知");
                } else {
                    kanniUp.append(resCP.getKanninUpKeizoku());
                    kanniUp.append("分継続");
                }
            }
            // 計測内容（下限）
            if (resCP.getKanniKubun() == KanniKubunConstants.MIN_THRHLD
                    || resCP.getKanniKubun() == KanniKubunConstants.MAX_MIN_THRHLD) {
                kanniDown.append(resCP.getKeisokuNm());

                // CW32-0411 SI修正開始
                // kanniDown.append("（下限）");
                // if (resCP.getKyokuseiNm().equals("0")) {
                //     kanniDown.append(" ");
                // } else if (resCP.getKyokuseiNm().equals("1")) {
                //     kanniDown.append("-");
                // }
                kanniDown.append("（下限）、");
                kanniDown.append(resCP.getKyokuseiNm());
                // CW32-0411 SI修正終了

                kanniDown.append(resCP.getKanniDownValue().toString());
                kanniDown.append(resCP.getKeisokuTaniNm());
                kanniDown.append("、");

                // CW32-0411 SI修正開始
                // if (resCP.getKanninUpKeizoku() == 0) {
                if (resCP.getKanninDownKeizoku() == 0) {
                // CW32-0411 SI修正終了
                    kanniDown.append("即時通知");
                } else {
                    kanniDown.append(resCP.getKanninDownKeizoku());
                    kanniDown.append("分継続");
                }
            }
            // 簡易しきい値ステータス
            StringBuffer kanniStsCdDisp = new StringBuffer();
            if (resCP.getKanniSts() == KanninStsCdConstants.END_NOTICE_ALARM_CONFIRM) {
                kanniStsCdDisp.append("アラーム確認待ち");
            } else if (resCP.getKanniSts() == KanninStsCdConstants.TIMEOUT_NO_TARGET_EQUIP) {
                // CW32-0411 SI修正開始
                // kanniStsCdDisp.append("-");
                setJoYukoFlg = false;
                // CW32-0411 SI修正終了
            } else if (resCP.getKanniSts() == KanninStsCdConstants.REGINT_MEAS_ERR_SYSTEM_TRBL) {
                // CW32-0411 SI修正開始
                // kanniStsCdDisp.append("定間隔計測失敗");
                // kanniStsCdDisp.append("\n");
                // kanniStsCdDisp.append("システム異常");
                kanniStsCdDisp.append("しきい値監視失敗\n（システム異常）");
                // CW32-0411 SI修正終了
                setJoYukoFlg = false;
            } else if (resCP.getKanniSts() == KanninStsCdConstants.REGINT_MEAS_ERR_NO_TARGET_EQUIP) {
                // CW32-0411 SI修正開始
                // kanniStsCdDisp.append("しきい値監視失敗");
                // kanniStsCdDisp.append("\n");
                // kanniStsCdDisp.append("対象ＲＥなし");
                kanniStsCdDisp.append("しきい値監視失敗\n（対象ＲＥなし）");
                // CW32-0411 SI修正終了
                setJoYukoFlg = false;
            } else if (resCP.getKanniSts() == KanninStsCdConstants.REGINT_MEAS_ERR_REQ_NUM_ERR) {
                // CW32-0411 SI修正開始
                // kanniStsCdDisp.append("しきい値監視失敗");
                // kanniStsCdDisp.append("\n");
                // kanniStsCdDisp.append("要求数オーバー");
                kanniStsCdDisp.append("しきい値監視失敗\n（要求数オーバー）");
                // CW32-0411 SI修正終了
                setJoYukoFlg = false;
            }

            // 簡易しきい値一覧の設定
            OpeFstActSptListKanniThrhldListBO listBO
                = new OpeFstActSptListKanniThrhldListBO();
            listBO.setKanniShikiiId(resCP.getKanniShikiiId());
            listBO.setKanniShikiiNm(resCP.getKanniShikiiNm());
            listBO.setBillNmDisp(billNm.toString());
            listBO.setSotNmDisp(goki.toString());
            listBO.setKeisokuUpDisp(kanniUp.toString());
            listBO.setKeisokuDownDisp(kanniDown.toString());
            listBO.setKanniStsCd(resCP.getKanniSts());
            listBO.setKanniStsCdDisp(kanniStsCdDisp.toString());
            // オペレータ初動サポート一覧（新規）
            if (resCP.getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_OPERATOR_FIRSTACTION_ADD) {
                clBO.getKaniList().add(listBO);
            // オペレータ初動サポート一覧（変更）
            } else if (resCP.getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_OPERATOR_FIRSTACTION_CHANGE) {
                // CW32-0494 SI修正開始
                // for (int i = 0; i < clBO.getKaniList().size(); i++) {
                //    OpeFstActSptListKanniThrhldListBO kannilistBO
                //        = (OpeFstActSptListKanniThrhldListBO) clBO.getKaniList().get(i);
                //    if (kannilistBO.getKanniShikiiId() == resCP.getKanniShikiiId()) {
                //        // 変更前の内容削除
                //        clBO.getKaniList().remove(i);
                //        // 変更後の内容追加
                //        clBO.getKaniList().add(i, listBO);
                //        break;
                //    }
                // }
                int index = -1;
                // 簡易しき値一覧選択の場合
                if (isKani()) {
                    // 選択している行取得
                    index = getNaiyouTable(stepIndex).getSelectedRow();
                // 簡易しき値名　または　条件一覧選択の場合
                } else {
                    // 選択しているノード取得
                    index = kaniTreeNode.getIndex(clBO.getTreeSelect());
                }
                if (index != -1) {
                    // 変更前の内容削除
                    clBO.getKaniList().remove(index);
                    // 変更後の内容追加
                    clBO.getKaniList().add(index, listBO);
                }
                // CW32-0494 SI修正終了

            }

            // 簡易しきい値条件一覧の設定
            OpeFstActSptListKanniThrhldJokenListBO jokenListBO
            = new OpeFstActSptListKanniThrhldJokenListBO();
            jokenListBO.setKanniShikiiId(resCP.getKanniShikiiId());
            jokenListBO.setKanniShikiiNm(resCP.getKanniShikiiNm());
            jokenListBO.setBillNmDisp(billNm.toString());
            jokenListBO.setSotNmDisp(goki.toString());
            jokenListBO.setKeisokuUpDisp(kanniUp.toString());
            jokenListBO.setKeisokuDownDisp(kanniDown.toString());
            // 連絡先
            jokenListBO.setRenrakuNm("連絡先：" + resCP.getRenrakuNm());
            // 通知内容
            jokenListBO.setTuchiNm("通知内容：" + resCP.getTuchiNm());
            // 終了予定日の設定(YYYY/MM/DD HH:MM 9999/Z9/Z9 Z9:99)
            StringBuffer endYtiTimeSB = new StringBuffer();
            Timestamp endYtiTime = resCP.getEndYtiTime();
            Calendar cale = new GregorianCalendar();
            cale.setTime(endYtiTime);
            endYtiTimeSB.append(String.valueOf(cale.get(Calendar.YEAR)));
            endYtiTimeSB.append("/");
            endYtiTimeSB.append(getFormartNum(cale.get(Calendar.MONTH) + 1));
            endYtiTimeSB.append("/");
            endYtiTimeSB.append(getFormartNum(cale.get(Calendar.DAY_OF_MONTH)));
            endYtiTimeSB.append(" ");
            endYtiTimeSB.append(getFormartNum(cale.get(Calendar.HOUR_OF_DAY)));
            endYtiTimeSB.append(":");
            NumberFormat formatter = new DecimalFormat("00");
            endYtiTimeSB.append(formatter.format(cale.get(Calendar.MINUTE)));
            jokenListBO.setEndYtiTimeDisp("終了予定：" + endYtiTimeSB.toString());
            // 有効フラグ
            jokenListBO.setSetJoYukoFlg(setJoYukoFlg);
            ArrayList condList = new ArrayList();
            condList.add(jokenListBO);
            clBO.setKaniCondList(condList);

            // 簡易しきい値一覧リストを表示（ツリー、一覧）
            kaniNaiyou();

            // 簡易しきい値条件一覧を表示中の場合
            if (stepIndex == OpeFstActSptListConstants.STEP_KANNITHRHLDCOND) {
                // 簡易しきい値条件一覧を表示
                getNaiyouTable(OpeFstActSptListConstants.STEP_KANNITHRHLDCOND).initList(clBO.getKaniCondList());
                for (int i = 0; i < clBO.getKaniList().size(); i++) {
                    OpeFstActSptListKanniThrhldListBO thrhldListBO =
                        (OpeFstActSptListKanniThrhldListBO) clBO.getKaniList().get(i);
                    if (thrhldListBO.getKanniShikiiId() == resCP.getKanniShikiiId()) {
                        // ツリーを簡易しきい値名選択状態に設定
                        clBO.setBackupTreeSelect((DefaultMutableTreeNode)kaniTreeNode.getChildAt(i));
                        getTree().setSelectionPath(new TreePath(clBO.getBackupTreeSelect().getPath()));
                        break;
                    }
                }
            }
        // 削除済(存在なし)エラー
        } else if (KanniThrhldResCP.PROCRESULT_EXISTERR == resCP.getProcResult()) {
            for (int i = 0; i < clBO.getKaniList().size(); i++) {
                OpeFstActSptListKanniThrhldListBO kannilistBO
                    = (OpeFstActSptListKanniThrhldListBO) clBO.getKaniList().get(i);
                if (kannilistBO.getKanniShikiiId() == kanniCp.getKanniShikiiId()) {
                    // 削除済みの内容を削除
                    clBO.getKaniList().remove(i);
                    break;
                }
            }
            kaniNaiyou();
            // TOPノード移動する
            clBO.setBackupTreeSelect(treeRoot);
            getTree().setSelectionPath(new TreePath(treeRoot.getPath()));
        }
        // フォーカスをツリーに設定
        getTree().requestFocus();
    }
    /**
     * <p>[概 要] スペース編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 追加前に内容
     * @return　追加後に内容
     */
    private String getFormartNum(int value) {
        if (value < 10) {
            return " " + String.valueOf(value);
        }
        return String.valueOf(value);
    }
    /**
     * <p>[概 要] 対応分類・アラーム作成ウィザードの後処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSysalmWizResCP 対応分類・アラーム作成ウィザード画面返却パラメータ
     */
    public void setTaiouSysalmWizResCP(TaiouNoticeInfoWizResCP newTaiouSysalmWizResCP) {
        // 処理正常
        if (newTaiouSysalmWizResCP.getProcResult() == TaiouNoticeInfoWizResCP.PROCRESULT_OK) {
            // 対応分類処理
            OpeFstActSptListTaioubunruiNoticeInfoJokenListBO jokenListBO = null;
            if (taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_TAIOUBUNRUI_ADD
                    || taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_TAIOUBUNRUI_CHANGE) {
                jokenListBO = new OpeFstActSptListTaioubunruiJokenListBO();
            } else {
                jokenListBO = new OpeFstActSptListNoticeInfoJokenListBO();
            }
            // 装置資産管理会社名称設定されている場合
            if (newTaiouSysalmWizResCP.getSisnkiSotNm() != null
                    && newTaiouSysalmWizResCP.getSisnkiSotNm().length() > 0) {
                jokenListBO.setSisnkaiSotNmDisp("設備資産管理会社：" + newTaiouSysalmWizResCP.getSisnkiSotNm());
            }
            // ビル資産管理会社名称設定されている場合
            if (newTaiouSysalmWizResCP.getSisnkaiBillNm() != null
                    && newTaiouSysalmWizResCP.getSisnkaiBillNm().length() > 0) {
                jokenListBO.setSisnkaiBillNmDisp("ビル資産管理会社：" + newTaiouSysalmWizResCP.getSisnkaiBillNm());
            }
            // 装置群名称設定されている場合
            if (newTaiouSysalmWizResCP.getSotignNm() != null
                    && newTaiouSysalmWizResCP.getSotignNm().length() > 0) {
                jokenListBO.setSotignNmDisp("設備群：" + newTaiouSysalmWizResCP.getSotignNm());
            }
            // 装置種別群名称設定されている場合
            if (newTaiouSysalmWizResCP.getSotisbtNm() != null
                    && newTaiouSysalmWizResCP.getSotisbtNm().length() > 0) {
                jokenListBO.setSotisbtNmDisp("設備種別群：" + newTaiouSysalmWizResCP.getSotisbtNm());
            }
            // ビル名を設定
            if (newTaiouSysalmWizResCP.getBillNm() != null) {
                String blrank = newTaiouSysalmWizResCP.getBlrankNm();
                // ビルランク一般（全角スペース）の場合、左詰め""する
                if (blrank.equals(PaddingCharConstants.DOUBLE_PADDING_CHAR)) {
                    blrank = "";
                }
                jokenListBO.setBillNmDisp(newTaiouSysalmWizResCP.getEigyoNm()
                    + PaddingCharConstants.DOUBLE_SLASH_CHAR
                    + newTaiouSysalmWizResCP.getScNm() + PaddingCharConstants.DOUBLE_SLASH_CHAR
                    + blrank + newTaiouSysalmWizResCP.getBillNm());
            }
            // 装置名を設定
            if (newTaiouSysalmWizResCP.getSotNm() != null) {
                jokenListBO.setSotNmDisp(newTaiouSysalmWizResCP.getFloorNm()
                    + PaddingCharConstants.DOUBLE_SLASH_CHAR
                    + newTaiouSysalmWizResCP.getSotNm() + " "
                    + String.valueOf(newTaiouSysalmWizResCP.getGoki()));
            }
            // 警報内容を設定する。
            if (newTaiouSysalmWizResCP.getSetteikeihounaiyou() != null
                    && newTaiouSysalmWizResCP.getSetteikeihounaiyou().size() > 0) {
                OpeFstActSptComKeihouNaiyoListBO listBO
                    = (OpeFstActSptComKeihouNaiyoListBO) newTaiouSysalmWizResCP.getSetteikeihounaiyou().get(0);
                // CW32-0417 SI修正開始
                //listBO.setKeihouNm("警報：" + listBO.getKeihouNm());
                //for (int i = 1; i < newTaiouSysalmWizResCP.getSetteikeihounaiyou().size(); i++) {
                //    listBO = (OpeFstActSptComKeihouNaiyoListBO) newTaiouSysalmWizResCP.getSetteikeihounaiyou().get(i);
                //    listBO.setKeihouNm("　　　" + listBO.getKeihouNm());
                //}
                for (int i = 0; i < newTaiouSysalmWizResCP.getSetteikeihounaiyou().size(); i++) {
                    listBO = (OpeFstActSptComKeihouNaiyoListBO) newTaiouSysalmWizResCP.getSetteikeihounaiyou().get(i);
                    if (listBO.getKeihouNm() != null && listBO.getKeihouNm().length() > 0) {
                        if (i == 0) {
                            listBO.setKeihouNm("警報：" + listBO.getKeihouNm());
                        } else {
                            listBO.setKeihouNm("　　　" + listBO.getKeihouNm());
                        }
                    }
                }
                // CW32-0417 SI修正終了
            }
            jokenListBO.setKeihouList(newTaiouSysalmWizResCP.getSetteikeihounaiyou());
            // 有効無効判定結果
            jokenListBO.setSetJoYukoFlg(true);
            if (taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_TAIOUBUNRUI_ADD
                    || taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_TAIOUBUNRUI_CHANGE) {
                ((OpeFstActSptListTaioubunruiJokenListBO)jokenListBO)
                        .setTaioubunruiJokenId(newTaiouSysalmWizResCP.getJokenId());
                ((OpeFstActSptListTaioubunruiJokenListBO)jokenListBO)
                        .setTaioubunruiJokenNm(newTaiouSysalmWizResCP.getJokenNm());
                // CW32-0417 SI追加開始
                // 新規追加・変更したDBデータ（ウィザード条件設定）を設定
                ((OpeFstActSptListTaioubunruiJokenListBO)jokenListBO).setResEnData(
                    newTaiouSysalmWizResCP.getTaioualmBO());
                // CW32-0417 SI追加終了
                // 新規
                if (taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_TAIOUBUNRUI_ADD) {
                    clBO.getTaiouCondList().add(jokenListBO);
                // 変更
                } else if (taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_TAIOUBUNRUI_CHANGE) {
                    for (int i = 0; i < clBO.getTaiouCondList().size(); i++) {
                        OpeFstActSptListTaioubunruiJokenListBO listBO
                            = (OpeFstActSptListTaioubunruiJokenListBO) clBO.getTaiouCondList().get(i);
                        if (listBO.getTaioubunruiJokenId() == newTaiouSysalmWizResCP.getJokenId()) {
                            // 変更前に内容削除
                            clBO.getTaiouCondList().remove(i);
                            // 変更後の内容追加
                            clBO.getTaiouCondList().add(i, jokenListBO);
                            break;
                        }
                    }
                }
                getNaiyouTable(OpeFstActSptListConstants.STEP_TAIOUBUNRUICOND).initList(clBO.getTaiouCondList());
            }
            // アラーム処理
            if (taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_ARAMU_ADD
                    || taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_ARAMU_CHANGE) {
                ((OpeFstActSptListNoticeInfoJokenListBO)jokenListBO).setAlmSetJoId(newTaiouSysalmWizResCP.getJokenId());
                ((OpeFstActSptListNoticeInfoJokenListBO)jokenListBO).setAlmSetJoNm(newTaiouSysalmWizResCP.getJokenNm());
                // CW32-0417 SI追加開始
                // 新規追加・変更したDBデータ（ウィザード条件設定）を設定
                ((OpeFstActSptListNoticeInfoJokenListBO)jokenListBO).setResEnData(
                        newTaiouSysalmWizResCP.getTaioualmBO());
                // CW32-0417 SI追加
                // 対応分類名設定
                if (newTaiouSysalmWizResCP.getTaioubunruiNmw() != null
                        && newTaiouSysalmWizResCP.getTaioubunruiNmw().length() > 0) {
                    ((OpeFstActSptListNoticeInfoJokenListBO)jokenListBO).setTaioubunruiNmDisp("対応分類："
                            + newTaiouSysalmWizResCP.getTaioubunruiNmw());
                    // CW32-0417 SI削除開始
                    // 対応分類設定されている場合、警報リストを初期化
                    // jokenListBO.setKeihouList(null);
                    // CW32-0417 SI削除終了
                }
                // 新規
                if (taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_ARAMU_ADD) {
                    clBO.getNoticCondList().add(jokenListBO);
                // 変更
                } else if (taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_ARAMU_CHANGE) {
                    for (int i = 0; i < clBO.getNoticCondList().size(); i++) {
                        OpeFstActSptListNoticeInfoJokenListBO listBO
                            = (OpeFstActSptListNoticeInfoJokenListBO) clBO.getNoticCondList().get(i);
                        if (listBO.getAlmSetJoId() == newTaiouSysalmWizResCP.getJokenId()) {
                            // 変更前に内容削除
                            clBO.getNoticCondList().remove(i);
                            // 変更後の内容追加
                            clBO.getNoticCondList().add(i, jokenListBO);
                            break;
                        }
                    }
                }
                getNaiyouTable(OpeFstActSptListConstants.STEP_NOTICEINFOCOND).initList(clBO.getNoticCondList());
            }
        // 条件削除済(存在なし)エラー
        } else if (newTaiouSysalmWizResCP.getProcResult() == TaiouNoticeInfoWizResCP.PROCRESULT_EXISTERR_JOKEN) {
            // 対応分類処理
            if (taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_TAIOUBUNRUI_ADD
                    || taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_TAIOUBUNRUI_CHANGE) {
                for (int i = 0; i < clBO.getTaiouCondList().size(); i++) {
                    OpeFstActSptListTaioubunruiJokenListBO listBO
                        = (OpeFstActSptListTaioubunruiJokenListBO) clBO.getTaiouCondList().get(i);
                    if (listBO.getTaioubunruiJokenId() == taiouSysalmWizCP.getJokenId()) {
                        // 削除済の内容一覧中削除する。
                        clBO.getTaiouCondList().remove(i);
                        break;
                    }
                }
                getNaiyouTable(OpeFstActSptListConstants.STEP_TAIOUBUNRUICOND).initList(clBO.getTaiouCondList());
            }
            // アラーム処理
            if (taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_ARAMU_ADD
                    || taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_ARAMU_CHANGE) {
                for (int i = 0; i < clBO.getNoticCondList().size(); i++) {
                    OpeFstActSptListNoticeInfoJokenListBO listBO
                        = (OpeFstActSptListNoticeInfoJokenListBO) clBO.getNoticCondList().get(i);
                    if (listBO.getAlmSetJoId() == taiouSysalmWizCP.getJokenId()) {
                        // 削除済の内容一覧中削除する。
                        clBO.getNoticCondList().remove(i);
                        break;
                    }
                }
                getNaiyouTable(OpeFstActSptListConstants.STEP_NOTICEINFOCOND).initList(clBO.getNoticCondList());
            }
        // 名称削除済(存在なし)エラー
        } else if (newTaiouSysalmWizResCP.getProcResult() == TaiouNoticeInfoWizResCP.PROCRESULT_EXISTERR) {
            // 対応分類処理
            if (taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_TAIOUBUNRUI_ADD
                    || taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_TAIOUBUNRUI_CHANGE) {
                for (int i = 0; i < clBO.getTaiouList().size(); i++) {
                    OpeFstActSptListTaioubunruiListBO listBO =
                        (OpeFstActSptListTaioubunruiListBO) clBO.getTaiouList().get(i);
                    if (listBO.getTaioubunruiCd() == taiouSysalmWizCP.getTaioubunruiCdAlmId()) {
                        clBO.getTaiouList().remove(listBO);
                        // Tree選択の場合
                        // CW-32 0477 SI修正開始
                        // if (clBO.getSelectFlg() == OpeFstActSptListConstants.SELECT_TREE
                        if (belongTaiou()
                        // CW-32 0477 SI修正終了
                                || taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_TAIOUBUNRUI_CHANGE) {
                            // フォーカスtopノード移動
                            clBO.setBackupTreeSelect(treeRoot);
                            getTree().setSelectionPath(new TreePath(treeRoot.getPath()));
                        }
                        taiouNaiyou();
                        break;
                    }
                }
            }
            // アラーム処理
            if (taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_ARAMU_ADD
                    || taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_ARAMU_CHANGE) {
                for (int i = 0; i < clBO.getNoticList().size(); i++) {
                    OpeFstActSptListNoticeInfoListBO listBO =
                        (OpeFstActSptListNoticeInfoListBO) clBO.getNoticList().get(i);
                    if (listBO.getAlmID() == taiouSysalmWizCP.getTaioubunruiCdAlmId()) {
                        clBO.getNoticList().remove(listBO);
                        // Tree選択の場合
                        // CW-32 0477 SI修正開始
                        // if (clBO.getSelectFlg() == OpeFstActSptListConstants.SELECT_TREE
                        if (belongAlarm()
                        // CW-32 0477 SI修正終了
                                || taiouSysalmWizStartUpSbt == TaiouNoticeInfoWizCP.STARTUPSBT_ARAMU_CHANGE) {
                            // フォーカスtopノード移動
                            clBO.setBackupTreeSelect(treeRoot);
                            getTree().setSelectionPath(new TreePath(treeRoot.getPath()));
                        }
                        alarmNaiyou();
                        break;
                    }
                }
            }
        }
        // フォーカスはツリー中に変更
        getTree().requestFocus();
    }
    /**
     * <p>[概 要] 対応分類、アラーム作成・変更の後処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResBO 登録結果のCS間メッセージ
     */
    public void setListUpdResBO(OpeFstActSptListUpdResBO newResBO) {
        if (newResBO.getDialogMessageId() != null && newResBO.getDialogMessageId().equals("CM01006")) {
            closeActionPerformed();
        }
        // アラーム
        if (newResBO.getReqSbt() == OpeFstActSptListUpdReqBO.REQSBT_SYSALM) {
            // 登録要求
            if (newResBO.getProcSbt() == OpeFstActSptListUpdReqBO.PROCSBT_ADD) {
                // 処理結果正常の場合
                if (OpeFstActSptListUpdResBO.PROCRESULT_OK == newResBO.getProcResult()) {
                    // アラーム一覧レストの内容を追加する
                    clBO.getNoticList().add(newResBO.getSysalmData());
                    alarmNaiyou();
                }
            }
            // 変更
            if (newResBO.getProcSbt() == OpeFstActSptListUpdReqBO.PROCSBT_CHG) {
                // 処理結果正常の場合
                if (OpeFstActSptListUpdResBO.PROCRESULT_OK == newResBO.getProcResult()) {
                    for (int i = 0; i < clBO.getNoticList().size(); i++) {
                        OpeFstActSptListNoticeInfoListBO listBO =
                            (OpeFstActSptListNoticeInfoListBO) clBO.getNoticList().get(i);
                        if (listBO.getAlmID() == newResBO.getSysalmData().getAlmID()) {
                            // 変更前に内容削除
                            clBO.getNoticList().remove(listBO);
                            // 変更後の内容追加
                            clBO.getNoticList().add(i, newResBO.getSysalmData());
                            // レストの内容手ブール
                            alarmNaiyou();
                            // CW-32 0477 SI修正開始
                            // if (clBO.getSelectFlg() == OpeFstActSptListConstants.SELECT_TREE) {
                            if (!isAlarm()) {
                            // CW-32 0477 SI修正終了
                                // フォーカス変更したノードに移動
                                clBO.setBackupTreeSelect((DefaultMutableTreeNode) noticeTreeNode.getChildAt(i));
                                getTree().setSelectionPath(new TreePath(clBO.getBackupTreeSelect().getPath()));
                            }
                        }
                    }
                }
                // 処理結果削除済みエラーの場合
                if (OpeFstActSptListUpdResBO.PROC_RESULT_EXISTERR == newResBO.getProcResult()) {
                    for (int i = 0; i < clBO.getNoticList().size(); i++) {
                        OpeFstActSptListNoticeInfoListBO listBO =
                            (OpeFstActSptListNoticeInfoListBO) clBO.getNoticList().get(i);
                        if (listBO.getAlmID() == newResBO.getSysalmData().getAlmID()) {
                            clBO.getNoticList().remove(listBO);
                            // CW-32 0477 SI修正開始
                            // if (clBO.getSelectFlg() == OpeFstActSptListConstants.SELECT_TREE) {
                            if (belongAlarm()) {
                            // CW-32 0477 SI修正開始
                                // フォーカスtopノード移動
                                clBO.setBackupTreeSelect(treeRoot);
                                getTree().setSelectionPath(new TreePath(treeRoot.getPath()));
                            }
                            alarmNaiyou();
                        }
                    }
                }
            }
         }
        // 対応分類
        if (newResBO.getReqSbt() == OpeFstActSptListUpdReqBO.REQSBT_TAIOUBUNRUI) {
            // 登録要求
            if (newResBO.getProcSbt() == OpeFstActSptListUpdReqBO.PROCSBT_ADD) {
                // 処理結果正常の場合
                if (OpeFstActSptListUpdResBO.PROCRESULT_OK == newResBO.getProcResult()) {
                    clBO.getTaiouList().add(newResBO.getTaioubunruiData());
                    taiouNaiyou();
                }
            }
            // 変更要求
            if (newResBO.getProcSbt() == OpeFstActSptListUpdReqBO.PROCSBT_CHG) {
                // 処理結果正常の場合
                if (OpeFstActSptListUpdResBO.PROCRESULT_OK == newResBO.getProcResult()) {
                    for (int i = 0; i < clBO.getTaiouList().size(); i++) {
                        OpeFstActSptListTaioubunruiListBO listBO =
                            (OpeFstActSptListTaioubunruiListBO) clBO.getTaiouList().get(i);
                        if (listBO.getTaioubunruiCd() == newResBO.getTaioubunruiData().getTaioubunruiCd()) {
                            // 変更前に内容削除
                            clBO.getTaiouList().remove(listBO);
                            // 変更後の内容追加
                            clBO.getTaiouList().add(i, newResBO.getTaioubunruiData());
                            taiouNaiyou();
                            // CW-32 0477 SI修正開始
                            // if (clBO.getSelectFlg() == OpeFstActSptListConstants.SELECT_TREE) {
                            if (!isTaiou()) {
                            // CW-32 0477 SI修正終了
                                // フォーカス変更したノードに移動
                                clBO.setBackupTreeSelect((DefaultMutableTreeNode) taiouTreeNode.getChildAt(i));
                                getTree().setSelectionPath(new TreePath(clBO.getBackupTreeSelect().getPath()));
                            }
                        }
                    }
                }
                // 処理結果削除済みエラーの場合
                if (OpeFstActSptListUpdResBO.PROC_RESULT_EXISTERR == newResBO.getProcResult()) {
                    for (int i = 0; i < clBO.getTaiouList().size(); i++) {
                        OpeFstActSptListTaioubunruiListBO listBO =
                            (OpeFstActSptListTaioubunruiListBO) clBO.getTaiouList().get(i);
                        if (listBO.getTaioubunruiCd() == newResBO.getTaioubunruiData().getTaioubunruiCd()) {
                            clBO.getTaiouList().remove(listBO);
                            // CW-32 0477 SI修正開始
                            // if (clBO.getSelectFlg() == OpeFstActSptListConstants.SELECT_TREE) {
                            if (belongTaiou()) {
                            // CW-32 0477 SI修正終了
                                // フォーカスtopノード移動
                                clBO.setBackupTreeSelect(treeRoot);
                                getTree().setSelectionPath(new TreePath(treeRoot.getPath()));
                            }
                            taiouNaiyou();
                        }
                    }
                }
            }
         }
        // フォーカスをツリーに設定
        getTree().requestFocus();
    }
    /**
     * <p>[概 要] サーバからの結果電文を受信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage オペレータ初動サポート一覧の表示情報検索結果
     */
    public void receiveMessage(AbstractCsMessage newResMessage) {
        // 検索要求の場合
        if (newResMessage instanceof OpeFstActSptListSrchResBO) {
            OpeFstActSptListSrchResBO resBo = (OpeFstActSptListSrchResBO) newResMessage;
            // 処理結果正常の場合、または（最新に更新、かつ、削除済みエラーの場合
            if (OpeFstActSptListSrchResBO.PROCRESULT_OK == resBo.getProcResult()
                    || OpeFstActSptListSrchResBO.PROC_RESULT_EXISTERR == resBo.getProcResult()
                    && srchFlg == OpeFstActSptListConstants.SRCH_RENEW) {
                // 戻る用node設定
                clBO.setBackupTreeSelect(clBO.getTreeSelect());
                // 要求種別
                int[] reqSbt = resBo.getReqSbt();
                // 受信したリストを画面持ち回りデータに設定
                for (int i = 0; i < reqSbt.length; i++) {
                    // 対応分類
                    if (reqSbt[i] == OpeFstActSptListSrchReqBO.REQSBT_TAIOUBUNRUI) {
                        clBO.setTaiouList(resBo.getResultListTaioubunrui());
                    }
                    // アラーム
                    if (reqSbt[i] == OpeFstActSptListSrchReqBO.REQSBT_SYSALM) {
                        clBO.setNoticList(resBo.getResultListSysalm());
                    }
                    // 簡易しきい値
                    if (reqSbt[i] == OpeFstActSptListSrchReqBO.REQSBT_KANNITHRHLD) {
                        clBO.setKaniList(resBo.getResultListKanniThrhld());
                    }
                    // 対応分類条件
                    if (reqSbt[i] == OpeFstActSptListSrchReqBO.REQSBT_TAIOUBUNRUI_JOKEN) {
                        clBO.setTaiouCondList(resBo.getResultListTaioubunruiJoken());
                        // CW32-0491 SI追加開始
                        // 検索（対応分類条件一覧検索）の場合
                        if (srchFlg == OpeFstActSptListConstants.SRCH_NORMAL) {
                            // 選択されたノードを取得する
                            int index = taiouTreeNode.getIndex(clBO.getTreeSelect());
                            OpeFstActSptListTaioubunruiListBO listBO
                                = (OpeFstActSptListTaioubunruiListBO) clBO.getTaiouList().get(index);
                            // 画面待ち回りデータの対応分類一覧リスト（親）に、検索結果の親名称を設定
                            listBO.setTaioubunruiNm(resBo.getResultParentNm());
                        }
                        // CW32-0491 SI追加終了
                    }
                    // アラーム条件
                    if (reqSbt[i] == OpeFstActSptListSrchReqBO.REQSBT_SYSALM_JOKEN) {
                        clBO.setNoticCondList(resBo.getResultListSysalmJoken());
                        // CW32-0491 SI追加開始
                        // 検索（アラーム条件一覧検索）の場合
                        if (srchFlg == OpeFstActSptListConstants.SRCH_NORMAL) {
                            // 選択されたノードを取得する
                            int index = noticeTreeNode.getIndex(clBO.getTreeSelect());
                            OpeFstActSptListNoticeInfoListBO listBO
                                = (OpeFstActSptListNoticeInfoListBO) clBO.getNoticList().get(index);
                            // 画面待ち回りデータのアラーム一覧リスト（親）に、検索結果の親名称を設定
                            listBO.setAlmNm(resBo.getResultParentNm());
                        }
                        // CW32-0491 SI追加終了
                    }
                    // 簡易しきい値条件詳細
                    if (reqSbt[i] == OpeFstActSptListSrchReqBO.REQSBT_KANNITHRHLD_JOKEN) {
                        clBO.setKaniCondList(resBo.getResultListKanniThrhldJoken());
                        // CW32-0491 SI追加開始
                        // 検索（簡易しきい値条件詳細一覧検索）の場合
                        if (srchFlg == OpeFstActSptListConstants.SRCH_NORMAL) {
                            // 選択されたノードを取得する
                            int index = kaniTreeNode.getIndex(clBO.getTreeSelect());
                            OpeFstActSptListKanniThrhldListBO listBO
                                = (OpeFstActSptListKanniThrhldListBO) clBO.getKaniList().get(index);
                            OpeFstActSptListKanniThrhldJokenListBO jokenListBO
                                = (OpeFstActSptListKanniThrhldJokenListBO)resBo.getResultListKanniThrhldJoken().get(0);
                            // 画面待ち回りデータの簡易しきい値一覧リストに、簡易しきい値名称を設定
                            listBO.setKanniShikiiNm(jokenListBO.getKanniShikiiNm());
                        }
                        // CW32-0491 SI追加終了
                    }
                }
                // 一覧検索要求でない（最新に更新、初期化処理、選択OPC変更）の場合
                if (srchFlg != OpeFstActSptListConstants.SRCH_NORMAL) {
                    // 対応分類のツリー・一覧表示
                    taiouNaiyou();
                    // アラームのツリー・一覧表示
                    alarmNaiyou();
                    // 簡易しきい値のツリー・一覧表示
                    kaniNaiyou();
                    // 初期化処理の場合
                    if (srchFlg == OpeFstActSptListConstants.SRCH_INIT) {
                        clBO.setBackupTreeSelect(treeRoot);
                        // CW32-0406 SI追加開始
                        getTree().requestFocus();
                        // CW32-0406 SI追加終了
                    }
                    // 選択OPC変更の処理
                    if (srchFlg == OpeFstActSptListConstants.SRCH_OPC) {
                        clBO.setOpcSbtCd(resBo.getOpcSbtCd());
                        if (resBo.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
                            treeRoot.setUserObject("東日本エリア");
                            getMenu().getMenuItemEastOPC().setSelected(true);
                            getMenu().getMenuItemWestOPC().setSelected(false);
                        } else if (resBo.getOpcSbtCd() == OpsSbtCdConstants.WEST) {
                            treeRoot.setUserObject("西日本エリア");
                            getMenu().getMenuItemEastOPC().setSelected(false);
                            getMenu().getMenuItemWestOPC().setSelected(true);
                        }
                        // 初期表示設定
                        clBO.setBackupTreeSelect(treeRoot);
                        clBO.setTreeSelect(null);
                        getTree().getSelectionModel().clearSelection();
                        getTree().requestFocus();
                        getTree().expandPath(new TreePath(treeRoot.getPath()));
                        getTree().collapsePath(new TreePath(taiouTreeNode.getPath()));
                        getTree().collapsePath(new TreePath(noticeTreeNode.getPath()));
                        getTree().collapsePath(new TreePath(kaniTreeNode.getPath()));
                        // ツリー・一覧表示
                        showNaiyou();
                    }
                    // 最新に更新処理
                    if (srchFlg == OpeFstActSptListConstants.SRCH_RENEW) {
                        // 条件一覧表示中の場合（要求種別＝対応分類一覧、アラーム一覧、簡易しきい値一覧、条件一覧の４つ）
                        if (reqSbt.length == 4) {
                            int index = -1;
                            DefaultMutableTreeNode changeNode = null;
                            // 対応分類一覧検索の場合
                            if (reqSbt[3] == OpeFstActSptListSrchReqBO.REQSBT_TAIOUBUNRUI_JOKEN) {
                                // 選択されていたノードを検索
                                changeNode = taiouTreeNode;
                                for (int i = 0; i < clBO.getTaiouList().size(); i++) {
                                    OpeFstActSptListTaioubunruiListBO listBO =
                                        (OpeFstActSptListTaioubunruiListBO) clBO.getTaiouList().get(i);
                                    if (listBO.getTaioubunruiCd() == resBo.getSrchId()) {
                                        index = i;
                                        break;
                                    }
                                }
                            }
                            // アラーム一覧検索の場合
                            if (reqSbt[3] == OpeFstActSptListSrchReqBO.REQSBT_SYSALM_JOKEN) {
                                // 選択されていたノードを検索
                                changeNode = noticeTreeNode;
                                for (int i = 0; i < clBO.getNoticList().size(); i++) {
                                    OpeFstActSptListNoticeInfoListBO listBO =
                                        (OpeFstActSptListNoticeInfoListBO) clBO.getNoticList().get(i);
                                    if (listBO.getAlmID() == resBo.getSrchId()) {
                                        index = i;
                                        break;
                                    }
                                }
                            }
                            // 簡易しきい値一覧検索の場合
                            if (reqSbt[3] == OpeFstActSptListSrchReqBO.REQSBT_KANNITHRHLD_JOKEN) {
                                // 選択されていたノードを検索
                                changeNode = kaniTreeNode;
                                for (int i = 0; i < clBO.getKaniList().size(); i++) {
                                    OpeFstActSptListKanniThrhldListBO listBO =
                                        (OpeFstActSptListKanniThrhldListBO) clBO.getKaniList().get(i);
                                    if (listBO.getKanniShikiiId() == resBo.getSrchId()) {
                                        index = i;
                                        break;
                                    }
                                }
                            }
                            // 選択されていたノードありの場合
                            if (index != -1) {
                                // 選択されていたノードを選択にする
                                clBO.setBackupTreeSelect((DefaultMutableTreeNode)changeNode.getChildAt(index));
                            // 選択されていたノードなしの場合
                            } else {
                                // トップノードを選択にする
                                clBO.setBackupTreeSelect(treeRoot);
                                getTree().requestFocus();
                            }
                            // ツリーを選択状態にする
                            getTree().setSelectionPath(new TreePath(clBO.getBackupTreeSelect().getPath()));
                        }
                    }
                } else {
                    // テーブルの内容変更
                    showNaiyou();
                    // メニュー表示
                    getPopMenu().popUp();
                }
            // 処理結果異常（正常以外）の場合
            } else {
                // 他OPCエラーの場合
                if (resBo.getDialogMessageId() != null && resBo.getDialogMessageId().equals("CM01006")
                        || srchFlg == OpeFstActSptListConstants.SRCH_INIT) {
                    if (resBo.getDialogMessageId() != null && resBo.getDialogMessageId().equals("CM01006")) {
                        selectOPCERR = true;
                    }
                    // 画面終了（閉じる）を設定
                    dialogStat = OpeFstActSptListConstants.DIALOG_GAME_CLOSE;
                // 一覧、条件一覧検索の場合
                } else if (srchFlg == OpeFstActSptListConstants.SRCH_NORMAL) {
                        // 削除済みエラーの場合
                        if (resBo.getProcResult() == OpeFstActSptListSrchResBO.PROC_RESULT_EXISTERR) {
                        // 削除済みエラーを設定
                        dialogStat = OpeFstActSptListConstants.DIALOG_LIST_SRCH_RES_EXISTERR;
                        // アラーム名選択の場合
                        if (belongAlarm()) {
                            for (int i = 0; i < clBO.getNoticList().size(); i++) {
                                OpeFstActSptListNoticeInfoListBO listBO = (OpeFstActSptListNoticeInfoListBO) clBO
                                        .getNoticList().get(i);
                                if (listBO.getAlmID() == resBo.getSrchId()) {
                                    // 削除済みとなったアラームIDを画面持ち回りデータから削除
                                    clBO.getNoticList().remove(i);
                                    break;
                                }
                            }
                        }
                        // 簡易しきい値名選択の場合
                        if (belongKani()) {
                            for (int i = 0; i < clBO.getKaniList().size(); i++) {
                                OpeFstActSptListKanniThrhldListBO listBO = (OpeFstActSptListKanniThrhldListBO) clBO
                                        .getKaniList().get(i);
                                if (listBO.getKanniShikiiId() == resBo.getSrchId()) {
                                    // 削除済みとなった簡易しきい値管理IDを画面持ち回りデータから削除
                                    clBO.getKaniList().remove(i);
                                    break;
                                }
                            }
                        }
                        // 対応分類名選択の場合
                        if (belongTaiou()) {
                            for (int i = 0; i < clBO.getTaiouList().size(); i++) {
                                OpeFstActSptListTaioubunruiListBO listBO = (OpeFstActSptListTaioubunruiListBO) clBO
                                        .getTaiouList().get(i);
                                if (listBO.getTaioubunruiCd() == resBo.getSrchId()) {
                                    // 削除済みとなった対応分類CDを画面持ち回りデータから削除
                                    clBO.getTaiouList().remove(i);
                                    break;
                                }
                            }
                        }
                    // その他エラーの場合
                    } else {
                        // 変更前に戻るを設定
                        dialogStat = OpeFstActSptListConstants.DIALOG_LIST_RETURN;
                    }
                }
                // 返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
                dialog = createDialog(this, DialogConstants.BUTTON_KIND_OK, resBo);
                dialog.showDialog();
            }
        }
        // 削除
        if (newResMessage instanceof OpeFstActSptListDelResBO) {
            OpeFstActSptListDelResBO resBo = (OpeFstActSptListDelResBO) newResMessage;
            // 処理結果正常と削除済みの場合
            if (OpeFstActSptListDelResBO.PROCRESULT_OK == resBo.getProcResult()
                    || resBo.getProcResult() == OpeFstActSptListDelResBO.PROC_RESULT_EXISTERR) {
                // ツリーまたは簡易しきい値条件選択の場合
                // CW-0477 SI修正開始
                // if (clBO.getSelectFlg() == OpeFstActSptListConstants.SELECT_TREE
                if (OpeFstActSptListDelReqBO.REQSBT_TAIOUBUNRUI == resBo.getReqSbt() && belongTaiou()
                        || OpeFstActSptListDelReqBO.REQSBT_SYSALM == resBo.getReqSbt() && belongAlarm()
                        || OpeFstActSptListDelReqBO.REQSBT_KANNITHRHLD == resBo.getReqSbt() && belongKani()
                // CW-0477 SI修正終了
                        || OpeFstActSptListDelReqBO.REQSBT_KANNITHRHLD_JOKEN == resBo.getReqSbt()
                        || resBo.getProcResult() == OpeFstActSptListDelResBO.PROC_RESULT_EXISTERR
                        && (OpeFstActSptListDelReqBO.REQSBT_TAIOUBUNRUI_JOKEN == resBo.getReqSbt()
                                || OpeFstActSptListDelReqBO.REQSBT_SYSALM_JOKEN == resBo.getReqSbt())) {
                    // TOPノード移動する
                    clBO.setBackupTreeSelect(treeRoot);
                    getTree().setSelectionPath(new TreePath(treeRoot.getPath()));
                }
                afterDelProc(resBo);
            } else {
                // 他OPCエラーの場合
                if (resBo.getDialogMessageId() != null && resBo.getDialogMessageId().equals("CM01006")) {
                    // 画面を閉じる
                    selectOPCERR = true;
                    dialogStat = OpeFstActSptListConstants.DIALOG_GAME_CLOSE;
                } else {
                    // 変更前に戻る
                    dialogStat = OpeFstActSptListConstants.DIALOG_LIST_RETURN;
                }
                // 返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
                dialog = createDialog(this, DialogConstants.BUTTON_KIND_OK, resBo);
                dialog.showDialog();
            }
        }
    }
    /**
     * <p>[概 要] 削除結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResBo 削除結果BOです
     */
    private void afterDelProc(OpeFstActSptListDelResBO newResBo) {
        // 要求種別が１：対応分類の場合
        // と要求種別が４：対応分類条件 削除済みの場合
        if (OpeFstActSptListDelReqBO.REQSBT_TAIOUBUNRUI == newResBo.getReqSbt()
                || OpeFstActSptListDelResBO.PROC_RESULT_EXISTERR == newResBo.getProcResult()
                && OpeFstActSptListDelReqBO.REQSBT_TAIOUBUNRUI_JOKEN == newResBo.getReqSbt()) {
            // 画面持ち回りデータから削除する
            for (int i = 0; i < clBO.getTaiouList().size(); i++) {
                OpeFstActSptListTaioubunruiListBO listBO =
                    (OpeFstActSptListTaioubunruiListBO) clBO.getTaiouList().get(i);
                if (listBO.getTaioubunruiCd() == newResBo
                        .getDelDataTaioubunrui().getTaioubunruiCd()) {
                    clBO.getTaiouList().remove(i);
                    break;
                }
            }
            // 対応分類ツリー、一覧表示
            taiouNaiyou();
        }
        // 要求種別が２：アラームの場合
        // 要求種別が５：アラーム条件　削除済みの場合
        if (OpeFstActSptListDelReqBO.REQSBT_SYSALM == newResBo.getReqSbt()
                || OpeFstActSptListDelResBO.PROC_RESULT_EXISTERR == newResBo.getProcResult()
                && OpeFstActSptListDelReqBO.REQSBT_SYSALM_JOKEN == newResBo.getReqSbt()) {
            // 画面持ち回りデータから削除する
            for (int i = 0; i < clBO.getNoticList().size(); i++) {
                OpeFstActSptListNoticeInfoListBO listBO =
                    (OpeFstActSptListNoticeInfoListBO) clBO.getNoticList().get(i);
                if (listBO.getAlmID() == newResBo
                        .getDelDataSysalm().getAlmID()) {
                    clBO.getNoticList().remove(i);
                    break;
                }
            }
            // アラームツリー、一覧表示
            alarmNaiyou();
        }
        // 要求種別が３：簡易しきい値の場合
        if (OpeFstActSptListDelReqBO.REQSBT_KANNITHRHLD == newResBo.getReqSbt()) {
            // 画面持ち回りデータから削除する
            for (int i = 0; i < clBO.getKaniList().size(); i++) {
                OpeFstActSptListKanniThrhldListBO listBO =
                    (OpeFstActSptListKanniThrhldListBO) clBO.getKaniList().get(i);
                if (listBO.getKanniShikiiId() == newResBo
                        .getDelDataKanniThrhld().getKanniShikiiId()) {
                    clBO.getKaniList().remove(i);
                    break;
                }
            }
            // 簡易しきい値ツリー、一覧表示
            kaniNaiyou();
        }
        // 要求種別が４：対応分類条件 正常の場合
        if (OpeFstActSptListDelResBO.PROCRESULT_OK == newResBo.getProcResult()
                && OpeFstActSptListDelReqBO.REQSBT_TAIOUBUNRUI_JOKEN == newResBo.getReqSbt()) {
            // 画面持ち回りデータから削除する
            for (int i = 0; i < newResBo.getDelListTaioubunruiJoken().size(); i++) {
                OpeFstActSptListTaioubunruiJokenListBO jokenBO =
                    (OpeFstActSptListTaioubunruiJokenListBO)
                    newResBo.getDelListTaioubunruiJoken().get(i);
                for (int j = 0; j < clBO.getTaiouCondList().size(); j++) {
                    OpeFstActSptListTaioubunruiJokenListBO listBO =
                        (OpeFstActSptListTaioubunruiJokenListBO)
                        clBO.getTaiouCondList().get(j);
                    if (listBO.getTaioubunruiJokenId() == jokenBO.getTaioubunruiJokenId()) {
                        clBO.getTaiouCondList().remove(j);
                        break;
                    }
                }
            }
            // 対応分類条件一覧表示
            getNaiyouTable(OpeFstActSptListConstants.STEP_TAIOUBUNRUICOND).initList(clBO.getTaiouCondList());
        }
        // 要求種別が５：アラーム条件　正常の場合
        if (OpeFstActSptListDelResBO.PROCRESULT_OK == newResBo.getProcResult()
                && OpeFstActSptListDelReqBO.REQSBT_SYSALM_JOKEN == newResBo.getReqSbt()) {
            // 画面持ち回りデータから削除する
            for (int i = 0; i < newResBo.getDelListSysalmJoken().size(); i++) {
                OpeFstActSptListNoticeInfoJokenListBO jokenBO =
                    (OpeFstActSptListNoticeInfoJokenListBO)
                    newResBo.getDelListSysalmJoken().get(i);
                for (int j = 0; j < clBO.getNoticCondList().size(); j++) {
                    OpeFstActSptListNoticeInfoJokenListBO listBO =
                        (OpeFstActSptListNoticeInfoJokenListBO)
                        clBO.getNoticCondList().get(j);
                    if (listBO.getAlmSetJoId() == jokenBO.getAlmSetJoId()) {
                        clBO.getNoticCondList().remove(j);
                        break;
                    }
                }
            }
            // アラーム条件一覧表示
            getNaiyouTable(OpeFstActSptListConstants.STEP_NOTICEINFOCOND).initList(clBO.getNoticCondList());
        }
        // 要求種別が６：簡易しきい値詳細一覧
        if (OpeFstActSptListDelReqBO.REQSBT_KANNITHRHLD_JOKEN == newResBo.getReqSbt()) {
            // 画面持ち回りデータから削除する
            for (int i = 0; i < clBO.getKaniList().size(); i++) {
                OpeFstActSptListKanniThrhldListBO listBO =
                    (OpeFstActSptListKanniThrhldListBO) clBO.getKaniList().get(i);
                if (listBO.getKanniShikiiId() == newResBo
                        .getDelDataKanniThrhldJoken().getKanniShikiiId()) {
                    clBO.getKaniList().remove(i);
                    break;
                }
            }
            // 簡易しきい値詳細一覧表示
            kaniNaiyou();
        }
        // フォーカスをツリーに設定
        getTree().requestFocus();
    }

    /**
     * <p>[概 要] 対応分類（親ノード）の選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return boolean ture:対応分類選択状態
     */
    public boolean isTaiou() {
        return (taiouTreeNode.equals(clBO.getTreeSelect()));
    }
    /**
     * <p>[概 要] 対応分類名（子ノード）選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return boolean true:対応分類名（子ノード）選択状態
     */
    public boolean belongTaiou() {
        if (clBO.getTreeSelect() != null) {
            return (taiouTreeNode.equals(clBO.getTreeSelect().getParent()));
        }
        return false;
    }
    /**
     * <p>[概 要] アラーム（親ノード）の選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return boolean true:アラーム（親ノード）の選択状態
     */
    public boolean isAlarm() {
        return (noticeTreeNode.equals(clBO.getTreeSelect()));
    }
    /**
     * <p>[概 要] アラーム名（子ノード）選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return boolean true:アラーム名（子ノード）選択状態
     */
    public boolean belongAlarm() {
        if (clBO.getTreeSelect() != null) {
            return (noticeTreeNode.equals(clBO.getTreeSelect().getParent()));
        }
        return false;
    }
    /**
     * <p>[概 要] 簡易しきい値（親ノード）の選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return boolean true:簡易しきい値（親ノード）選択状態
     */
    public boolean isKani() {
        return (kaniTreeNode.equals(clBO.getTreeSelect()));
    }
    /**
     * <p>[概 要] 簡易しきい値名（子ノード）の選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return boolean true:簡易しきい値名（子ノード）選択状態
     */
    public boolean belongKani() {
        if (clBO.getTreeSelect() != null) {
            return (kaniTreeNode.equals(clBO.getTreeSelect().getParent()));
        }
        return false;
    }
    /**
     * <p>[概 要] トップノード（rootノード）の選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return boolean true:トップノード（rootノード）選択状態
     */
    public boolean isRoot() {
        if (clBO.getTreeSelect() != null) {
            return (clBO.getTreeSelect().equals(treeRoot));
        }
        return true;
    }
    /**
     * <p>[概 要] 子ノードを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentNode 子ノードを削除する親ノード
     */
    private void removeAllChildnode(DefaultMutableTreeNode parentNode) {
        DefaultTreeModel treeM = (DefaultTreeModel) getTree().getModel();
        int count = parentNode.getChildCount();
        for (int i = 0; i < count; i++) {
            treeM.removeNodeFromParent((MutableTreeNode) parentNode
                    .getChildAt(0));
        }
    }
    /**
     * <p>[概 要] 条件追加の処理を行います。</p>
     * <p>[詳 細] 対応分類・アラーム作成ウィザードを起動します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void condProc() {
        // 対応分類選択、または、対応分類名選択の場合
        if (isTaiou() || belongTaiou()) {
            // 画面間パラメータ設定
            int index = 0;
            taiouSysalmWizCP = new TaiouNoticeInfoWizCP();
            if (belongTaiou()) {
                index = taiouTreeNode.getIndex(clBO.getTreeSelect());
            } else {
                index = getNaiyouTable(OpeFstActSptListConstants.STEP_TAIOUBUNRUI).getSelectedRow();
            }
            OpeFstActSptListTaioubunruiListBO listBO =
                (OpeFstActSptListTaioubunruiListBO) clBO.getTaiouList().get(index);
            taiouSysalmWizCP.setTaioubunruiCdAramuId(listBO.getTaioubunruiCd());
            taiouSysalmWizCP.setStartUpSbt(TaiouNoticeInfoWizCP.STARTUPSBT_TAIOUBUNRUI_ADD);
            taiouSysalmWizCP.setSelectOpcSbtCd(clBO.getOpcSbtCd());
            taiouSysalmWizStartUpSbt = TaiouNoticeInfoWizCP.STARTUPSBT_TAIOUBUNRUI_ADD;
            // 対応分類作成ウィザード画面呼ぶ
            TaiouNoticeInfoWizTaiouCL cl = new TaiouNoticeInfoWizTaiouCL(this,
                    taiouSysalmWizCP);
            cl.show();
        }
        // アラーム選択、または、アラーム名選択の場合
        if (isAlarm() || belongAlarm()) {
            // 画面間パラメータ設定
            int index = 0;
            taiouSysalmWizCP = new TaiouNoticeInfoWizCP();
            if (belongAlarm()) {
                index = noticeTreeNode.getIndex(clBO.getTreeSelect());
            } else {
                index = getNaiyouTable(OpeFstActSptListConstants.STEP_NOTICEINFO).getSelectedRow();
            }
            OpeFstActSptListNoticeInfoListBO listBO = (OpeFstActSptListNoticeInfoListBO) clBO.getNoticList().get(index);
            taiouSysalmWizCP.setTaioubunruiCdAramuId(listBO.getAlmID());
            taiouSysalmWizCP
                    .setStartUpSbt(TaiouNoticeInfoWizCP.STARTUPSBT_ARAMU_ADD);
            taiouSysalmWizCP.setSelectOpcSbtCd(clBO.getOpcSbtCd());
            taiouSysalmWizStartUpSbt = TaiouNoticeInfoWizCP.STARTUPSBT_ARAMU_ADD;
            // アラーム作成ウィザード画面呼ぶ
            TaiouNoticeInfoWizNoticeInfoCL cl = new TaiouNoticeInfoWizNoticeInfoCL(this,
                    taiouSysalmWizCP);
            cl.show();
        }
    }
    /**
     * <p>[概 要] 条件移動の処理を行います。</p>
     * <p>[詳 細] 移動先選択画面を起動します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void moveJouken() {
        OpeFstActSptListTaiouNoticeInfoCP taiouSysalmCP = new OpeFstActSptListTaiouNoticeInfoCP();

        // 対応分類名が選択されている場合
        if (belongTaiou()) {
            // 選択されている行を移動条件リストに設定
            int []index = getNaiyouTable(stepIndex).getSelectedRows();
            ArrayList joukenList = new ArrayList();
            for (int i = 0; i < index.length; i++) {
                OpeFstActSptListTaioubunruiJokenListBO jokenListBO
                        = (OpeFstActSptListTaioubunruiJokenListBO)
                        clBO.getTaiouCondList().get(index[i]);
                joukenList.add(jokenListBO);
            }
            int treeIndex = taiouTreeNode.getIndex(clBO.getTreeSelect());
            OpeFstActSptListTaioubunruiListBO listBO =
                (OpeFstActSptListTaioubunruiListBO) clBO.getTaiouList().get(treeIndex);
            // 画面間パラメータ設定
            taiouSysalmCP.setReqSbt(OpeFstActSptListTaiouNoticeInfoCP.REQSBT_TAIOUBUNRUI);
            taiouSysalmCP.setTaioubunruiList(clBO.getTaiouList());
            taiouSysalmCP.setTaioubunruiJokenList(joukenList);
            taiouSysalmCP.setTaioubunruiListBO(listBO);
            taiouSysalmCP.setSelectOpcSbtCd(clBO.getOpcSbtCd());
        }
        // アラーム名が選択されている場合
        if (belongAlarm()) {
            // 選択されている行を移動条件リストに設定
            int []index = getNaiyouTable(stepIndex).getSelectedRows();
            ArrayList joukenList = new ArrayList();
            for (int i = 0; i < index.length; i++) {
                OpeFstActSptListNoticeInfoJokenListBO jokenListBO
                        = (OpeFstActSptListNoticeInfoJokenListBO)
                        clBO.getNoticCondList().get(index[i]);
                joukenList.add(jokenListBO);
            }
            int treeIndex = noticeTreeNode.getIndex(clBO.getTreeSelect());
            OpeFstActSptListNoticeInfoListBO listBO =
                (OpeFstActSptListNoticeInfoListBO) clBO.getNoticList().get(treeIndex);
            // 画面間パラメータ設定
            taiouSysalmCP.setReqSbt(OpeFstActSptListTaiouNoticeInfoCP.REQSBT_ARAMU);
            taiouSysalmCP.setSysalmList(clBO.getNoticList());
            taiouSysalmCP.setSysalmJokenList(joukenList);
            taiouSysalmCP.setNoticeInfoListBO(listBO);
            taiouSysalmCP.setSelectOpcSbtCd(clBO.getOpcSbtCd());
        }
        // 移動先選択画面呼ぶ
        OpeFstActSptListJokenMoveCL opefstactsptListJoukenMoveCL = new OpeFstActSptListJokenMoveCL(this);
        opefstactsptListJoukenMoveCL.show();
        opefstactsptListJoukenMoveCL.recieveParament(taiouSysalmCP);
    }
    /**
     * <p>[概 要] 優先順位変更の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void sortProc() {
        OpeFstActSptListTaiouNoticeInfoCP taiouSysalmCP = new OpeFstActSptListTaiouNoticeInfoCP();
        //対応分類が選択されている場合
        if (isTaiou()) {
            // 画面間パラメータ設定
            taiouSysalmCP.setReqSbt(OpeFstActSptListTaiouNoticeInfoCP.REQSBT_TAIOUBUNRUI);
            taiouSysalmCP.setTaioubunruiList(clBO.getTaiouList());
        }
        //アラームが選択されている場合
        if (isAlarm()) {
            // 画面間パラメータ設定
            taiouSysalmCP.setReqSbt(OpeFstActSptListTaiouNoticeInfoCP.REQSBT_ARAMU);
            taiouSysalmCP.setSysalmList(clBO.getNoticList());
        }
        taiouSysalmCP.setSelectOpcSbtCd(clBO.getOpcSbtCd());
        // 優先順位変更画面呼ぶ
        OpeFstActSptListYusenChgCL opefstactsptListYusenChgCL = new OpeFstActSptListYusenChgCL(this);
        opefstactsptListYusenChgCL.show();
        opefstactsptListYusenChgCL.recieveParament(taiouSysalmCP);
    }
    /**
     * <p>[概 要] 最新に更新の処理（検索要求電文送信）を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void renewProc() {
        // オペレータ初動サポート一覧の表示情報検索要求
        OpeFstActSptListSrchReqBO reqBO = new OpeFstActSptListSrchReqBO();
        // 要求種別です。
        int[] reqSbt = null;
        if (belongTaiou() || belongKani() || belongAlarm()) {
            reqSbt = new int[4];
        } else {
            reqSbt = new int[3];
        }
        //１：対応分類
        reqSbt[0] = OpeFstActSptListSrchReqBO.REQSBT_TAIOUBUNRUI;
        //２：アラーム
        reqSbt[1] = OpeFstActSptListSrchReqBO.REQSBT_SYSALM;
        //３：簡易しきい値を設定
        reqSbt[2] = OpeFstActSptListSrchReqBO.REQSBT_KANNITHRHLD;
       if (belongTaiou()) {
            //選択するの番号取得
            int index = taiouTreeNode.getIndex(clBO.getTreeSelect());
            OpeFstActSptListTaioubunruiListBO taiouBo = (OpeFstActSptListTaioubunruiListBO) clBO.getTaiouList()
                    .get(index);
            //４：対応分類条件
            reqSbt[3] = OpeFstActSptListSrchReqBO.REQSBT_TAIOUBUNRUI_JOKEN;
            reqBO.setSrchId(taiouBo.getTaioubunruiCd());
        }
        if (belongAlarm()) {
            //選択するの番号取得
            int index = noticeTreeNode.getIndex(clBO.getTreeSelect());
            OpeFstActSptListNoticeInfoListBO taiouBo = (OpeFstActSptListNoticeInfoListBO) clBO.getNoticList()
                    .get(index);
            //５：アラーム条件
            reqSbt[3] = OpeFstActSptListSrchReqBO.REQSBT_SYSALM_JOKEN;
            //検索キー 選択されたノードのアラームID
            reqBO.setSrchId(taiouBo.getAlmID());
        }
        if (belongKani()) {
            //選択するの番号取得
            int index = kaniTreeNode.getIndex(clBO.getTreeSelect());
            OpeFstActSptListKanniThrhldListBO taiouBo = (OpeFstActSptListKanniThrhldListBO) clBO.getKaniList()
                    .get(index);
            // ６：簡易しきい値詳細
            reqSbt[3] = OpeFstActSptListSrchReqBO.REQSBT_KANNITHRHLD_JOKEN;
            // 検索キー 選択されたノードの簡易しきい値管理ID
            reqBO.setSrchId(taiouBo.getKanniShikiiId());
        }
        reqBO.setReqSbt(reqSbt);
        //選択OPC
        reqBO.setSelectOpcSbtCd(clBO.getOpcSbtCd());
        // messageID
        reqBO.setMessageId("BM0101");
        srchFlg = OpeFstActSptListConstants.SRCH_RENEW;
        // 電文送信
        sendMessage(reqBO);
    }
    /**
     * <p>[概 要] 選択OPC変更の処理（検索要求電文送信）を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOPC 東西OPC識別CD
     */
    public void selectOPC(int newOPC) {
        // オペレータ初動サポート一覧の表示情報検索要求
        OpeFstActSptListSrchReqBO reqBO = new OpeFstActSptListSrchReqBO();
        // 要求種別です。
        int[] reqSbt = new int[3];
        //１：対応分類
        reqSbt[0] = OpeFstActSptListSrchReqBO.REQSBT_TAIOUBUNRUI;
        //２：アラーム
        reqSbt[1] = OpeFstActSptListSrchReqBO.REQSBT_SYSALM;
        //３：簡易しきい値を設定
        reqSbt[2] = OpeFstActSptListSrchReqBO.REQSBT_KANNITHRHLD;
        reqBO.setReqSbt(reqSbt);
        //選択OPC
        reqBO.setSelectOpcSbtCd(newOPC);
        // messageID
        reqBO.setMessageId("BM0101");
        //検索キー NULL
        reqBO.setSrchId(NullValueConstants.LONG_NULL);
        srchFlg = OpeFstActSptListConstants.SRCH_OPC;
        // 電文送信
        sendMessage(reqBO);
    }
    /**
     * <p>[概 要] 変更の処理を行います。</p>
     * <p>[詳 細] 対応分類・アラームの変更、簡易しきい値の変更を行います。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void changeProc() {
        // 簡易しきい値選択、または、（簡易しきい値名選択、かつ、ツリー選択）の場合
        if (isKani() || belongKani() && clBO.getSelectFlg() == OpeFstActSptListConstants.SELECT_TREE) {
            OpeFstActSptListKanniThrhldListBO listBO;
            // 簡易しき値選択の場合
            if (isKani()) {
                int index = getNaiyouTable(stepIndex).getSelectedRow();
                listBO = (OpeFstActSptListKanniThrhldListBO) clBO.getKaniList().get(index);
            // 簡易しき値名選択の場合
            } else {
                // 選択されているノード取得
                int index = kaniTreeNode.getIndex(clBO.getTreeSelect());
                listBO = (OpeFstActSptListKanniThrhldListBO) clBO.getKaniList().get(index);
            }
            // 簡易しきい値作成ウィザード起動
            kanniCp = new KanniThrhldWizCP();
            kanniCp.setStartUpSbt(KanniThrhldWizCP.STARTUPSBT_OPERATOR_FIRSTACTION_CHANGE);
            kanniCp.setSelectOpcSbtCd(clBO.getOpcSbtCd());
            kanniCp.setKanniShikiiID(listBO.getKanniShikiiId());
            KanniThrhldWizCL cl = new KanniThrhldWizCL(this, kanniCp);
            cl.show();
        }
        // 対応分類選択、または、（対応分類名選択、かつ、ツリー選択）の場合
        if (isTaiou() || belongTaiou() && clBO.getSelectFlg() == OpeFstActSptListConstants.SELECT_TREE) {
            ArrayList list = new ArrayList();
            // 対応分類一覧リストBO
            OpeFstActSptListTaioubunruiListBO listBO;
            if (isTaiou()) {
                int index = getNaiyouTable(stepIndex).getSelectedRow();
                listBO = (OpeFstActSptListTaioubunruiListBO) clBO.getTaiouList().get(index);
            } else {
                // 選択されているノード取得
                int index = taiouTreeNode.getIndex(clBO.getTreeSelect());
                listBO = (OpeFstActSptListTaioubunruiListBO) clBO.getTaiouList().get(index);
            }
            list.add(listBO);
            // 画面間パラメータ設定
            OpeFstActSptListTaiouNoticeInfoCP taiouSysalmCP = new OpeFstActSptListTaiouNoticeInfoCP();
            taiouSysalmCP.setProcSbt(OpeFstActSptListTaiouNoticeInfoCP.PROCSBT_CHANGE);
            taiouSysalmCP.setReqSbt(OpeFstActSptListTaiouNoticeInfoCP.REQSBT_TAIOUBUNRUI);
            taiouSysalmCP.setSelectOpcSbtCd(clBO.getOpcSbtCd());
            taiouSysalmCP.setTaioubunruiList(list);
            //対応分類作成・変更画面起動
            OpeFstActSptListTaiouEntryChgCL opefstactsptListTaiouEntryChgCL =
                new OpeFstActSptListTaiouEntryChgCL(this);
            opefstactsptListTaiouEntryChgCL.show();
            opefstactsptListTaiouEntryChgCL.recieveParament(taiouSysalmCP);
        }
        // アラーム選択、または、（アラーム名選択、かつ、ツリー選択）の場合
        if (isAlarm() || belongAlarm() && clBO.getSelectFlg() == OpeFstActSptListConstants.SELECT_TREE) {
            ArrayList list = new ArrayList();
            OpeFstActSptListNoticeInfoListBO listBO;
            if (isAlarm()) {
                int index = getNaiyouTable(stepIndex).getSelectedRow();
                listBO = (OpeFstActSptListNoticeInfoListBO) clBO.getNoticList().get(index);
            } else {
                // 選択するの番号取得
                int index = noticeTreeNode.getIndex(clBO.getTreeSelect());
                listBO = (OpeFstActSptListNoticeInfoListBO) clBO.getNoticList().get(index);
            }
            list.add(listBO);
            // 画面間パラメータ設定
            OpeFstActSptListTaiouNoticeInfoCP taiouSysalmCP = new OpeFstActSptListTaiouNoticeInfoCP();
            taiouSysalmCP.setProcSbt(OpeFstActSptListTaiouNoticeInfoCP.PROCSBT_CHANGE);
            taiouSysalmCP.setReqSbt(OpeFstActSptListTaiouNoticeInfoCP.REQSBT_ARAMU);
            taiouSysalmCP.setSelectOpcSbtCd(clBO.getOpcSbtCd());
            taiouSysalmCP.setSysalmList(list);
            //アラーム作成・変更画面起動
            OpeFstActSptListNoticeInfoEntryChgCL opefstactsptListSysalmEntryChgCL =
                new OpeFstActSptListNoticeInfoEntryChgCL(this);
            opefstactsptListSysalmEntryChgCL.show();
            opefstactsptListSysalmEntryChgCL.recieveParament(taiouSysalmCP);
        }
        // 対応分類名選択、かつ、テーブル選択の場合
        if (belongTaiou() && clBO.getSelectFlg() == OpeFstActSptListConstants.SELECT_TABLE) {
            // 画面間パラメータ設定
            taiouSysalmWizCP = new TaiouNoticeInfoWizCP();
            taiouSysalmWizCP.setStartUpSbt(TaiouNoticeInfoWizCP.STARTUPSBT_TAIOUBUNRUI_CHANGE);
            taiouSysalmWizCP.setSelectOpcSbtCd(clBO.getOpcSbtCd());
            int index = taiouTreeNode.getIndex(clBO.getTreeSelect());
            OpeFstActSptListTaioubunruiListBO listBO =
                (OpeFstActSptListTaioubunruiListBO) clBO.getTaiouList().get(index);
            taiouSysalmWizCP.setTaioubunruiCdAramuId(listBO.getTaioubunruiCd());
            index = getNaiyouTable(OpeFstActSptListConstants.STEP_TAIOUBUNRUICOND).getSelectedRow();
            OpeFstActSptListTaioubunruiJokenListBO jokenListBO =
                (OpeFstActSptListTaioubunruiJokenListBO) clBO.getTaiouCondList().get(index);
            taiouSysalmWizStartUpSbt = TaiouNoticeInfoWizCP.STARTUPSBT_TAIOUBUNRUI_CHANGE;
            taiouSysalmWizCP.setJokenId(jokenListBO.getTaioubunruiJokenId());
            // 対応分類作成ウィザード画面起動
            TaiouNoticeInfoWizTaiouCL cl = new TaiouNoticeInfoWizTaiouCL(this,
                    taiouSysalmWizCP);
            cl.show();
        }
        // アラーム名選択、かつ、テーブル選択の場合
        if (belongAlarm() && clBO.getSelectFlg() == OpeFstActSptListConstants.SELECT_TABLE) {
            // 画面間パラメータ設定
            taiouSysalmWizCP = new TaiouNoticeInfoWizCP();
            taiouSysalmWizCP
                    .setStartUpSbt(TaiouNoticeInfoWizCP.STARTUPSBT_ARAMU_CHANGE);
            taiouSysalmWizCP.setSelectOpcSbtCd(clBO.getOpcSbtCd());
            taiouSysalmWizStartUpSbt = TaiouNoticeInfoWizCP.STARTUPSBT_ARAMU_CHANGE;
            int index = noticeTreeNode.getIndex(clBO.getTreeSelect());
            OpeFstActSptListNoticeInfoListBO listBO = (OpeFstActSptListNoticeInfoListBO) clBO.getNoticList().get(index);
            taiouSysalmWizCP.setTaioubunruiCdAramuId(listBO.getAlmID());
            index = getNaiyouTable(OpeFstActSptListConstants.STEP_NOTICEINFOCOND).getSelectedRow();
            OpeFstActSptListNoticeInfoJokenListBO jokenListBO =
                (OpeFstActSptListNoticeInfoJokenListBO) clBO.getNoticCondList().get(index);
            taiouSysalmWizCP.setJokenId(jokenListBO.getAlmSetJoId());
            // アラーム作成ウィザード画面起動
            TaiouNoticeInfoWizNoticeInfoCL cl = new TaiouNoticeInfoWizNoticeInfoCL(this,
                    taiouSysalmWizCP);
            cl.show();
        }
        // 簡易しきい値名選択、かつ、テーブル選択の場合
        if (belongKani() && clBO.getSelectFlg() == OpeFstActSptListConstants.SELECT_TABLE) {
            int index = getNaiyouTable(stepIndex).getSelectedRow();
            OpeFstActSptListKanniThrhldJokenListBO listBO =
                (OpeFstActSptListKanniThrhldJokenListBO) clBO.getKaniCondList().get(index);
            // 簡易しきい値作成ウィザード画面起動
            kanniCp = new KanniThrhldWizCP();
            kanniCp.setStartUpSbt(KanniThrhldWizCP.STARTUPSBT_OPERATOR_FIRSTACTION_CHANGE);
            kanniCp.setSelectOpcSbtCd(clBO.getOpcSbtCd());
            kanniCp.setKanniShikiiID(listBO.getKanniShikiiId());
            KanniThrhldWizCL kanniThrhldWizCL = new KanniThrhldWizCL(this, kanniCp);
            kanniThrhldWizCL.show();
        }
    }
    /**
     * <p>[概 要] 新規追加の処理を行います。</p>
     * <p>[詳 細] 対応分類・アラームの変更、簡易しきい値の変更を行います。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void newProc() {
            // 簡易しきい値選択、または、簡易しきい値名選択の場合
            if (isKani() || belongKani()) {
                // 画面間パラメータ設定
                kanniCp = new KanniThrhldWizCP();
                kanniCp.setStartUpSbt(KanniThrhldWizCP.STARTUPSBT_OPERATOR_FIRSTACTION_ADD);
                kanniCp.setSelectOpcSbtCd(clBO.getOpcSbtCd());
                // 簡易しきい値作成ウィザード起動
                KanniThrhldWizCL kanniThrhldWizCL = new KanniThrhldWizCL(this, kanniCp);
                kanniThrhldWizCL.show();
            }
            // 対応分類選択、または、対応分類名選択の場合
            if (isTaiou() || belongTaiou()) {
                // 画面間パラメータ設定
                OpeFstActSptListTaiouNoticeInfoCP taiouSysalmCP = new OpeFstActSptListTaiouNoticeInfoCP();
                taiouSysalmCP.setProcSbt(OpeFstActSptListTaiouNoticeInfoCP.PROCSBT_ADD);
                taiouSysalmCP.setReqSbt(OpeFstActSptListTaiouNoticeInfoCP.REQSBT_TAIOUBUNRUI);
                taiouSysalmCP.setSelectOpcSbtCd(clBO.getOpcSbtCd());
                //対応分類作成・変更画面起動
                OpeFstActSptListTaiouEntryChgCL opefstactsptListTaiouEntryChgCL =
                    new OpeFstActSptListTaiouEntryChgCL(this);
                opefstactsptListTaiouEntryChgCL.show();
                opefstactsptListTaiouEntryChgCL.recieveParament(taiouSysalmCP);
            }
            // アラーム選択、または、アラーム名選択の場合
            if (isAlarm() || belongAlarm()) {
                // 画面間パラメータ設定
                OpeFstActSptListTaiouNoticeInfoCP taiouSysalmCP = new OpeFstActSptListTaiouNoticeInfoCP();
                taiouSysalmCP.setProcSbt(OpeFstActSptListTaiouNoticeInfoCP.PROCSBT_ADD);
                taiouSysalmCP.setReqSbt(OpeFstActSptListTaiouNoticeInfoCP.REQSBT_ARAMU);
                taiouSysalmCP.setSelectOpcSbtCd(clBO.getOpcSbtCd());
                //アラム作成・変更画面起動
                OpeFstActSptListNoticeInfoEntryChgCL opefstactsptListSysalmEntryChgCL =
                    new OpeFstActSptListNoticeInfoEntryChgCL(this);
                opefstactsptListSysalmEntryChgCL.show();
                opefstactsptListSysalmEntryChgCL.recieveParament(taiouSysalmCP);
            }
    }
    /**
     * <p>[概 要] 削除の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void delProc() {

        // 削除確認ダイアログのメッセージIDを設定する
        String messageID = null;
        // ツリー選択の場合
        if (clBO.getSelectFlg() == OpeFstActSptListConstants.SELECT_TREE) {
            // 対応分類名選択の場合
            if (belongTaiou()) {
                messageID = OpeFstActSptListConstants.TREE_SAKUJO_TAIOU_MSGID;
            }
            //アラーム名選択の場合
            if (belongAlarm()) {
                messageID = OpeFstActSptListConstants.TREE_SAKUJO_ALARM_MSGID;
            }
            //簡易しきい値名選択の場合
            if (belongKani()) {
                messageID = OpeFstActSptListConstants.TREE_SAKUJO_KANNI_MSGID;
            }
            dialogStat = OpeFstActSptListConstants.DIALOG_TREE_SAKUJO;
        }
        // テーブル選択の場合
        if (clBO.getSelectFlg() == OpeFstActSptListConstants.SELECT_TABLE) {
            // 対応分類選択の場合
            if (isTaiou()) {
                messageID = OpeFstActSptListConstants.SHEET_SAKUJO_TAIOU_MSGID;
            }
            // アラーム選択の場合
            if (isAlarm()) {
                messageID = OpeFstActSptListConstants.SHEET_SAKUJO_ALARM_MSGID;
            }
            // 簡易しきい値選択の場合
            if (isKani()) {
                messageID = OpeFstActSptListConstants.SHEET_SAKUJO_KANNI_MSGID;
            }
            // 対応分類名選択の場合
            if (belongTaiou()) {
                messageID = OpeFstActSptListConstants.SHEET_JOUKEN_SAKUJO_TAIOU_MSGID;
            }
            // アラーム名選択の場合
            if (belongAlarm()) {
                messageID = OpeFstActSptListConstants.SHEET_JOUKEN_SAKUJO_ALARM_MSGID;
            }
            // 簡易しきい値名選択の場合
            if (belongKani()) {
                messageID = OpeFstActSptListConstants.SHEET_JOUKEN_SAKUJO_KANNI_MSGID;
            }
            dialogStat = OpeFstActSptListConstants.DIALOG_SHEET_SAKUJO;
        }
        // ダイアログを生成
        dialog = BaseDialog.createDialog(this, FUNCTION_NAME, null,
                        DialogConstants.BUTTON_KIND_YESNO,
                        DialogConstants.MESSAGE_KIND_QUESTION,
                        messageID);
        dialog.showDialog();
    }

    /**
     * <p>[概 要] 簡易しきい値一覧テーブルの内容変更します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void kaniNaiyou() {
        getNaiyouTable(OpeFstActSptListConstants.STEP_KANNITHRHLD).initList(clBO.getKaniList());
        treeNaiyouChange(kaniTreeNode, clBO.getKaniList());
    }
    /**
     * <p>[概 要] アラームのツリー・一覧テーブルの内容を変更します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void alarmNaiyou() {
        getNaiyouTable(OpeFstActSptListConstants.STEP_NOTICEINFO).initList(clBO.getNoticList());
        treeNaiyouChange(noticeTreeNode, clBO.getNoticList());
    }
    /**
     * <p> [概 要] 対応分類のツリー・一覧テーブルの内容を変更します。 </p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] 特にありません。 </p>
     */
    private void taiouNaiyou() {
        getNaiyouTable(OpeFstActSptListConstants.STEP_TAIOUBUNRUI).initList(clBO.getTaiouList());
        treeNaiyouChange(taiouTreeNode, clBO.getTaiouList());
    }
    /**
     * <p>[概 要] ツリーの内容を変更します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTreeNode 設定のノード
     * @param newiList 設定の内容
     */
    private void treeNaiyouChange(DefaultMutableTreeNode newTreeNode, List newiList) {
        // ツリーの展開状態を取得
        boolean collapsed = getTree().isCollapsed(new TreePath(newTreeNode.getPath()));
        // 子ノードクリア
        removeAllChildnode(newTreeNode);
        for (int i = 0; i < newiList.size(); i++) {
            // ノードの名前
            String name = null;
            // 対応分類ノード
            if (newTreeNode.equals(taiouTreeNode)) {
                // 対応分類名の設定
                OpeFstActSptListTaioubunruiListBO taioubunruiListBO =
                    (OpeFstActSptListTaioubunruiListBO) newiList.get(i);
                name = taioubunruiListBO.getTaioubunruiNm();
            }
            // アラームノード
            if (newTreeNode.equals(noticeTreeNode)) {
                // アラーム名の設定
                OpeFstActSptListNoticeInfoListBO kanniThrhldListBO =
                    (OpeFstActSptListNoticeInfoListBO) newiList.get(i);
                name = kanniThrhldListBO.getAlmNm();
            }
            // 簡易しきい値ノード
            if (newTreeNode.equals(kaniTreeNode)) {
                // 簡易しきい値名の設定
                OpeFstActSptListKanniThrhldListBO kanniThrhldListBO =
                    (OpeFstActSptListKanniThrhldListBO) newiList.get(i);
                name = kanniThrhldListBO.getKanniShikiiNm();
            }
            // ツリーに追加
            DefaultTreeModel treeM = (DefaultTreeModel) getTree().getModel();
            DefaultMutableTreeNode temp = new DefaultMutableTreeNode(name);
            treeM.insertNodeInto(temp, newTreeNode, newTreeNode.getChildCount());
        }
        // ツリーを展開していた場合
        if (!collapsed) {
           // ツリーを展開する
           getTree().expandPath(new TreePath(newTreeNode.getPath()));
        }
    }
    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAnswer ボタン押下結果
     */
    public void receiveDialogAnswer(int newAnswer) {
        //対応分類一覧_メニューの編集「削除」、コンテキストメニューの削除を選択された場合
        if (dialogStat == OpeFstActSptListConstants.DIALOG_TREE_SAKUJO) {
            //YESボタン押すの場合
            if (newAnswer == DialogConstants.YES_OPTION) {
                // TreeView選択での削除の処理（削除要求送信）
                treeSakujo();
            }
        }
        //スプレッドシートで対応分類一覧_メニューの編集「削除」、コンテキストメニューの削除を選択された場合
        if (dialogStat == OpeFstActSptListConstants.DIALOG_SHEET_SAKUJO) {
            //YESボタン押すの場合
            if (newAnswer == DialogConstants.YES_OPTION) {
                // テーブルの行選択での削除の処理（削除要求電文送信）
                tableSakujo();
            }
        }
        // 変更前に戻るの場合
        if (dialogStat == OpeFstActSptListConstants.DIALOG_LIST_RETURN) {
            // 戻る用ノードを選択状態にする
            getTree().setSelectionPath(new TreePath(clBO.getBackupTreeSelect().getPath()));
        }
        // 検索削除済みエラーの場合
        if (dialogStat == OpeFstActSptListConstants.DIALOG_LIST_SRCH_RES_EXISTERR) {
            // 対応分類ツリー・一覧表示
            taiouNaiyou();
            // アラームツリー・一覧表示
            alarmNaiyou();
            // 簡易しきい値ツリー・一覧表意j
            kaniNaiyou();
            // フォーカスtopノード移動
            clBO.setBackupTreeSelect(treeRoot);
            getTree().setSelectionPath(new TreePath(treeRoot.getPath()));
        }
        // 画面閉じる
        if (dialogStat == OpeFstActSptListConstants.DIALOG_GAME_CLOSE) {
            selectOPCERR = true;
            if (dialog != null) {
                dialog.dispose();
            }
            closeActionPerformed();
        }
    }
    /**
     * <p>[概 要] TreeView選択での削除の処理（削除要求電文送信）を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void treeSakujo() {
        // 削除要求電文設定
        OpeFstActSptListDelReqBO reqBO = new OpeFstActSptListDelReqBO();
        // 対応分類名選択の場合
        if (belongTaiou()) {
            int index = taiouTreeNode.getIndex(clBO.getTreeSelect());
            OpeFstActSptListTaioubunruiListBO listBO =
                (OpeFstActSptListTaioubunruiListBO) clBO.getTaiouList().get(index);
            // １：対応分類
            reqBO.setReqSbt(OpeFstActSptListDelReqBO.REQSBT_TAIOUBUNRUI);
            // 選択された対応分類一覧リストの対応分類CD
            reqBO.setDelDataTaioubunrui(listBO);
        }
        // アラーム名選択の場合
        if (belongAlarm()) {
            int index = noticeTreeNode.getIndex(clBO.getTreeSelect());
            OpeFstActSptListNoticeInfoListBO listBO = (OpeFstActSptListNoticeInfoListBO) clBO.getNoticList().get(index);
            // ２：アラーム
            reqBO.setReqSbt(OpeFstActSptListDelReqBO.REQSBT_SYSALM);
            // 選択されたアラーム一覧リストのアラームID
            reqBO.setDelDataSysalm(listBO);
        }
        // 簡易しきい値名選択の場合
        if (belongKani()) {
            int index = kaniTreeNode.getIndex(clBO.getTreeSelect());
            OpeFstActSptListKanniThrhldListBO listBO =
                (OpeFstActSptListKanniThrhldListBO) clBO.getKaniList().get(index);
            // ３：簡易しきい値
            reqBO.setReqSbt(OpeFstActSptListDelReqBO.REQSBT_KANNITHRHLD);
            // 選択されたアラーム一覧リストの簡易しきい値管理ID
            reqBO.setDelDataKanniThrhld(listBO);
        }
        reqBO.setSelectOpcSbtCd(clBO.getOpcSbtCd());
        reqBO.setMessageId("BM0103");
        // 電文送信
        sendMessage(reqBO);
    }
    /**
     * <p>[概 要] テーブルの行選択での削除の処理（削除要求電文送信）を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void tableSakujo() {
        // 削除要求電文設定
        OpeFstActSptListDelReqBO reqBO = new OpeFstActSptListDelReqBO();
        // 対応分類選択の場合
        if (isTaiou()) {
            int index = getNaiyouTable(OpeFstActSptListConstants.STEP_TAIOUBUNRUI).getSelectedRow();
            OpeFstActSptListTaioubunruiListBO listBO =
                (OpeFstActSptListTaioubunruiListBO) clBO.getTaiouList().get(index);
            // １：対応分類
            reqBO.setReqSbt(OpeFstActSptListDelReqBO.REQSBT_TAIOUBUNRUI);
            // 選択された対応分類一覧リストの対応分類CD
            reqBO.setDelDataTaioubunrui(listBO);
        }
        // アラーム選択の場合
        if (isAlarm()) {
            int index = getNaiyouTable(OpeFstActSptListConstants.STEP_NOTICEINFO).getSelectedRow();
            OpeFstActSptListNoticeInfoListBO listBO = (OpeFstActSptListNoticeInfoListBO) clBO.getNoticList().get(index);
            // ２：アラーム
            reqBO.setReqSbt(OpeFstActSptListDelReqBO.REQSBT_SYSALM);
            // 選択されたアラーム一覧リストのアラームID
            reqBO.setDelDataSysalm(listBO);
        }
        // 簡易しきい値選択の場合
        if (isKani()) {
            int index = getNaiyouTable(OpeFstActSptListConstants.STEP_KANNITHRHLD).getSelectedRow();
            OpeFstActSptListKanniThrhldListBO listBO =
                (OpeFstActSptListKanniThrhldListBO) clBO.getKaniList().get(index);
            // ３：簡易しきい値
            reqBO.setReqSbt(OpeFstActSptListDelReqBO.REQSBT_KANNITHRHLD);
            // 選択されたアラーム一覧リストの簡易しきい値管理ID
            reqBO.setDelDataKanniThrhld(listBO);
        }
        // 対応分類名選択の場合
        if (belongTaiou()) {
            int []index = getNaiyouTable(OpeFstActSptListConstants.STEP_TAIOUBUNRUICOND).getSelectedRows();
            ArrayList joukenList = new ArrayList();
            for (int i = 0; i < index.length; i++) {
                OpeFstActSptListTaioubunruiJokenListBO jokenListBO
                        = (OpeFstActSptListTaioubunruiJokenListBO)
                        clBO.getTaiouCondList().get(index[i]);
                joukenList.add(jokenListBO);
            }
            // ４：対応分類条件
            reqBO.setReqSbt(OpeFstActSptListDelReqBO.REQSBT_TAIOUBUNRUI_JOKEN);
            // 選択されている対応分類条件一覧リスト（複数行選択あり）
            reqBO.setDelListTaioubunruiJoken(joukenList);
            // treeから親の対応分類一覧データ取得
            int treeIndex = taiouTreeNode.getIndex(clBO.getTreeSelect());
            OpeFstActSptListTaioubunruiListBO taioubunruiListBO =
                (OpeFstActSptListTaioubunruiListBO) clBO.getTaiouList().get(treeIndex);
            reqBO.setDelDataTaioubunrui(taioubunruiListBO);
        }
        // アラーム名選択の場合
        if (belongAlarm()) {
            int []index = getNaiyouTable(OpeFstActSptListConstants.STEP_NOTICEINFOCOND).getSelectedRows();
            ArrayList joukenList = new ArrayList();
            for (int i = 0; i < index.length; i++) {
                OpeFstActSptListNoticeInfoJokenListBO jokenListBO
                        = (OpeFstActSptListNoticeInfoJokenListBO)
                        clBO.getNoticCondList().get(index[i]);
                joukenList.add(jokenListBO);
            }
            // ５：アラーム条件
            reqBO.setReqSbt(OpeFstActSptListDelReqBO.REQSBT_SYSALM_JOKEN);
            // 選択されている対応分類条件一覧リスト（複数行選択あり）
            reqBO.setDelListSysalmJoken(joukenList);
            // treeから親の対応分類一覧データ取得
            int treeIndex = noticeTreeNode.getIndex(clBO.getTreeSelect());
            OpeFstActSptListNoticeInfoListBO noticeInfoListBO =
                (OpeFstActSptListNoticeInfoListBO) clBO.getNoticList().get(treeIndex);
            reqBO.setDelDataSysalm(noticeInfoListBO);
        }
        // 簡易しきい値名選択の場合
        if (belongKani()) {
            int index = getNaiyouTable(OpeFstActSptListConstants.STEP_KANNITHRHLDCOND).getSelectedRow();
            OpeFstActSptListKanniThrhldJokenListBO listBO =
                (OpeFstActSptListKanniThrhldJokenListBO) clBO.getKaniCondList().get(index);
            // ６：簡易しきい値条件詳細
            reqBO.setReqSbt(OpeFstActSptListDelReqBO.REQSBT_KANNITHRHLD_JOKEN);
            // 選択されたアラーム一覧リスト
            reqBO.setDelDataKanniThrhldJoken(listBO);
        }
        reqBO.setSelectOpcSbtCd(clBO.getOpcSbtCd());
        reqBO.setMessageId("BM0103");
        // 電文送信
        sendMessage(reqBO);
    }
    /**
     * <p>[概 要] マウスイベントの設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newE マウスイベント
     */
    public void mouseClicked(MouseEvent newE) {
        //マウスクリックの対象はtreeの場合
        if (newE.getSource().equals(getTree())) {
            int rowNum = getTree().getRowForLocation(newE.getX(), newE.getY());
            // 選択されているノードありの場合
            if (rowNum != -1) {
                TreePath selectPath = getTree().getPathForLocation(newE.getX(), newE.getY());
                DefaultMutableTreeNode selectNode =
                    (DefaultMutableTreeNode)selectPath.getLastPathComponent();
                //右クリックされた場合
                if (newE.getModifiers() == MouseEvent.BUTTON3_MASK) {
                    // 選択されたノードが選択ノードと同じ場合（変更なしの場合）
                    if (selectNode.equals(clBO.getTreeSelect())) {
                        // トップノードでない場合
                        if (!selectNode.equals(treeRoot)) {
                            // ポップアップメニュー表示（DBアクセスなしで即表示）
                            getPopMenu().show(getTree(), newE.getX(), newE.getY());
                        }
                    // 選択されたノードが選択ノードと違う場合（変更ありの場合）
                    } else {
                        // ツリーを選択状態にする
                        getTree().setSelectionPath(selectPath);
                        // トップノードでない場合
                        if (!selectNode.equals(treeRoot)) {
                            // ポップアップメニュー表示（DBアクセス後に表示）
                            getPopMenu().setPopupLoction(getTree(), newE.getX(),
                                    newE.getY());
                        }
                    }
                }
            }
        }
        //マウスクリックの対象はテーブルの場合
        if (newE.getSource().equals(getNaiyouTable(stepIndex))) {
            changeMenuStat(new EventObject(getNaiyouTable(stepIndex).getSelectionModel()));
            // 選択フラグをテーブルに設定
            clBO.setSelectFlg(OpeFstActSptListConstants.SELECT_TABLE);
            // 右クリックされた場合
            if (newE.getModifiers() == MouseEvent.BUTTON3_MASK) {
                // 一覧表示中、かつ、選択されている行ありの場合
                if (stepIndex != 0 && getNaiyouTable(stepIndex).getSelectedRows().length > 0) {
                    // ポップアップメニュー表示
                    getPopMenu().show(getNaiyouTable(stepIndex), newE.getX(), newE.getY());
                }
            }
        }
    }
    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 番号
     * @return JTable テーブル
     */
    private OpeFstActSptListBaseTable getNaiyouTable(int i) {
        if (naiyouTable[i] == null) {
            // 対応分類一覧表示
            if (i == OpeFstActSptListConstants.STEP_TAIOUBUNRUI) {
                naiyouTable[i] = new TaiouListTable();
            // 対応分類条件一覧表示
            } else if (i == OpeFstActSptListConstants.STEP_TAIOUBUNRUICOND) {
                String[] columnNames = {"対応分類条件名", "対応分類条件"};
                naiyouTable[i] = new CondListTable(columnNames);
            // アラーム一覧表示
            } else if (i == OpeFstActSptListConstants.STEP_NOTICEINFO) {
                naiyouTable[i] = new NoticeInfoListTable();
            // アラーム条件一覧表示
            } else if (i == OpeFstActSptListConstants.STEP_NOTICEINFOCOND) {
                String[] columnNames = {"アラーム条件名", "アラーム条件"};
                naiyouTable[i] = new CondListTable(columnNames);
            // 簡易しきい値一覧表示
            } else if (i == OpeFstActSptListConstants.STEP_KANNITHRHLD) {
                naiyouTable[i] = new KanniThrhldListTable();
            // 簡易しきい値条件詳細一覧
            } else if (i == OpeFstActSptListConstants.STEP_KANNITHRHLDCOND) {
                naiyouTable[i] = new KanniThrhldCondListTable();
            }
            if (i != OpeFstActSptListConstants.STEP_ROOT) {
                naiyouTable[i].addMouseListener(this);
                naiyouTable[i].getSelectionModel().addListSelectionListener(this);
                // CW-32 0477 SI追加開始
                naiyouTable[i].addFocusListener(new FocusListener() {

                    public void focusGained(FocusEvent newE) {
                        // 選択されている行がある場合
                        if (getNaiyouTable(stepIndex).getSelectedColumns().length > 0) {
                            // メニュー設定
                            changeMenuStat(new EventObject(getNaiyouTable(stepIndex).getSelectionModel()));
                            // 選択フラグをテーブルに設定
                            clBO.setSelectFlg(OpeFstActSptListConstants.SELECT_TABLE);
                        }
                    }

                    public void focusLost(FocusEvent newE) {
                    }
                });
                // CW-32 0477 SI追加終了
            }
        }
        return naiyouTable[i];
    }
    /**
     * <p>[概 要] テーブルのパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 番号
     * @return テーブルパネル
     */
    private BaseScrollPane getRight(int i) {
        if (rightPanel[i] == null) {
            rightPanel[i] = new BaseScrollPane();
            // 初期表示（灰色）の場合
            if (i == OpeFstActSptListConstants.STEP_ROOT) {
                 rightPanel[i].getViewport().setBackground(ScreenColorConstants.BACK_TABLE_AREA);
            } else {
                rightPanel[i].setViewportView(getNaiyouTable(i));
                rightPanel[i].setBackground(BaseColorConstants.BACK_WIDGETS);
                rightPanel[i].getViewport().setBackground(ScreenColorConstants.BACK_TABLE_AREA);
                rightPanel[i]
                        .setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
                rightPanel[i].setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
                int lenth = 0;
                TableColumnModel tcm = getNaiyouTable(i).getColumnModel();
                lenth =  tcm.getTotalColumnWidth() + 21;
                rightPanel[i].setMaximumSize(new Dimension(lenth, 2000));
            }
        }
        return rightPanel[i];
    }
    /**
     * <p>[概 要] ツリーのマウスクリック処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void clickTree() {
        // トップノード選択している場合
        if (treeRoot.equals(clBO.getTreeSelect())) {
            clBO.setBackupTreeSelect(clBO.getTreeSelect());
            showNaiyou();
        }
        // 対応分類選択
        if (isTaiou()) {
            // 対応分類一覧検索
            initTaioubunrui();
        }
        // 対応分類名選択
        if (belongTaiou()) {
            // 選択されているノード取得
            int index = taiouTreeNode.getIndex(clBO.getTreeSelect());
            OpeFstActSptListTaioubunruiListBO taiouBo = (OpeFstActSptListTaioubunruiListBO) clBO.getTaiouList()
                    .get(index);
            // 選択されている対応分類CD取得
            long srchId = taiouBo.getTaioubunruiCd();
            // 対応分類条件一覧検索
            initTaioubunruiJo(srchId);
        }
        // アラーム選択
        if (isAlarm()) {
            // アラーム一覧検索
            initSysalm();
        }
        // アラーム名選択
        if (belongAlarm()) {
            // 選択されているノード取得
            int index = noticeTreeNode.getIndex(clBO.getTreeSelect());
            OpeFstActSptListNoticeInfoListBO taiouBo = (OpeFstActSptListNoticeInfoListBO) clBO.getNoticList()
                    .get(index);
            // 選択されているアラームID取得
            long srchId = taiouBo.getAlmID();
            // アラーム条件一覧検索
            initSysalmJo(srchId);
        }
        // 簡易しきい値選択
        if (isKani()) {
            // 簡易しきい値一覧検索
            initKanniThrhld();
        }
        // 簡易しきい値名選択
        if (belongKani()) {
            // 選択されているノード取得
            int index = kaniTreeNode.getIndex(clBO.getTreeSelect());
            OpeFstActSptListKanniThrhldListBO taiouBo = (OpeFstActSptListKanniThrhldListBO) clBO.getKaniList()
                    .get(index);
            // 選択されている簡易しきい値管理ID取得
            long srchId = taiouBo.getKanniShikiiId();
            // 簡易しきい値条件詳細一覧取得
            initKanniThrhldJo(srchId);
        }
    }
    /**
     * <p>[概 要] ツリー・テーブルの内容変更します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showNaiyou() {
        getRight(stepIndex).setVisible(false);
        // トップノード選択の場合
        if (isRoot()) {
            // 初期表示を設定
            stepIndex = OpeFstActSptListConstants.STEP_ROOT;
        }
        // 対応分類選択の場合
        if (isTaiou()) {
            // 対応分類一覧表示を設定
            stepIndex = OpeFstActSptListConstants.STEP_TAIOUBUNRUI;
            // 対応分類一覧をツリー・一覧表示
            taiouNaiyou();
        }
        // 対応分類名選択の場合
        if (belongTaiou()) {
            // 対応分類条件一覧表示を設定
            stepIndex = OpeFstActSptListConstants.STEP_TAIOUBUNRUICOND;
            getNaiyouTable(stepIndex).initList(clBO.getTaiouCondList());
            // CW32-0491 SI追加開始
            // 選択されたノード取得する
            int index = taiouTreeNode.getIndex(clBO.getTreeSelect());
            OpeFstActSptListTaioubunruiListBO listBO
                = (OpeFstActSptListTaioubunruiListBO) clBO.getTaiouList().get(index);
            // ツリーに、親名称更新する
            clBO.getTreeSelect().setUserObject(listBO.getTaioubunruiNm());
            getTree().updateUI();
            // CW32-0491 SI追加終了
        }
        // アラーム選択の場合
        if (isAlarm()) {
            // アラーム一覧表示を設定
            stepIndex = OpeFstActSptListConstants.STEP_NOTICEINFO;
            // アラーム一覧をツリー・一覧表示
            alarmNaiyou();
        }
        // アラーム名選択の場合
        if (belongAlarm()) {
            // アラーム条件一覧表示を設定
            stepIndex = OpeFstActSptListConstants.STEP_NOTICEINFOCOND;
            getNaiyouTable(stepIndex).initList(clBO.getNoticCondList());
            // CW32-0491 SI追加開始
            // 選択されたの順番取得する
            int index = noticeTreeNode.getIndex(clBO.getTreeSelect());
            OpeFstActSptListNoticeInfoListBO listBO
                = (OpeFstActSptListNoticeInfoListBO) clBO.getNoticList().get(index);
            // ツリーに、検索結果の親名称を設定
            clBO.getTreeSelect().setUserObject(listBO.getAlmNm());
            getTree().updateUI();
            // CW32-0491 SI追加終了
        }
        // 簡易しきい値選択の場合
        if (isKani()) {
            // 簡易しきい値一覧表示を設定
            stepIndex = OpeFstActSptListConstants.STEP_KANNITHRHLD;
            // 簡易しきい値一覧をツリー・一覧表示
            kaniNaiyou();
        }
        // 簡易しきい値名選択の場合
        if (belongKani()) {
            // 簡易しきい値条件詳細一覧表示を設定
            stepIndex = OpeFstActSptListConstants.STEP_KANNITHRHLDCOND;
            getNaiyouTable(stepIndex).initList(clBO.getKaniCondList());
            // CW32-0491 SI追加開始
            // 選択されたの順番取得する
            int index = kaniTreeNode.getIndex(clBO.getTreeSelect());
            OpeFstActSptListKanniThrhldListBO listBO
                = (OpeFstActSptListKanniThrhldListBO) clBO.getKaniList().get(index);
            // ツリーに、検索結果の親名称を設定
            clBO.getTreeSelect().setUserObject(listBO.getKanniShikiiNm());
            getTree().updateUI();
            // CW32-0491 SI追加終了
        }
        getRight(stepIndex).setVisible(true);
        // 初期表示表示以外の場合
        if (stepIndex != OpeFstActSptListConstants.STEP_ROOT) {
            // テーブルクリア
            getNaiyouTable(stepIndex).getSelectionModel().clearSelection();
        }
        // テーブル表示
        getTablePane().updateUI();
    }
    /**
     * <p>[概 要] メニュー内容を変更します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newE イベント
     */
    private void changeMenuStat(EventObject newE) {
        getToolBar().changeMenuStat(newE);
        getPopMenu().changeMenuStat(newE);
        getMenu().changeMenuStat(newE);
    }
    /**
     * <p>[概 要] popupDailogの状態を設定する/p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDialogStat　popupDailogの状態
     */
    public void setDialogStat(int newDialogStat) {
        dialogStat = newDialogStat;
    }
    /**
     * <p>[概 要] マウスイベントの設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newE マウスイベント
     */
    public void mouseEntered(MouseEvent newE) {
    }
    /**
     * <p>[概 要] マウスイベントの設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newE マウスイベント
     */
    public void mouseExited(MouseEvent newE) {
    }
    /**
     * <p>[概 要] マウスイベントの設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newE マウスイベント
     */
    public void mousePressed(MouseEvent newE) {
    }
    /**
     * <p>[概 要] マウスイベントの設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newE マウスイベント
     */
    public void mouseReleased(MouseEvent newE) {
    }
    /**
     * <p>[概 要] popupメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return popupメニュー
     */
    private OpeFstActSptListPopMenu getPopMenu() {
        if (popMenu == null) {
            popMenu = new OpeFstActSptListPopMenu(this);
       }
        return popMenu;
    }
    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel メインパネル
     */
    private Container getMainPane() {
        if (mainPane == null) {
            mainPane = new BasePanel();
            GridBagLayout layout = new GridBagLayout();
            layout.rowWeights = new double[] {0.0, 0.1 };
            layout.rowHeights = new int[] {60, 7 };
            layout.columnWeights = new double[] {0.0, 0.1 };
            layout.columnWidths = new int[] {250, 7 };
            mainPane.setLayout(layout);
            mainPane.add(getToolBar(), new GridBagConstraints(0, 0, 2, 1, 0.0,
                    0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH,
                    new Insets(0, 0, 0, 0), 0, 0));
            mainPane.add(getTreepane(), new GridBagConstraints(0, 1, 1, 1, 0.0,
                    0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH,
                    new Insets(0, 0, 0, 0), 0, 0));
            mainPane.add(getTablePane(), new GridBagConstraints(1, 1, 1, 1,
                    0.0, 0.0, GridBagConstraints.CENTER,
                    GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 0, 0));
        }
        return mainPane;
    }
    /**
     * <p>[概 要] テーブルのscollパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  テーブルのscollパネル
     */
    private BasePanel getTablePane() {
        if (tablePane == null) {
            tablePane = new BasePanel();
            tablePane.setLayout(new BoxLayout(tablePane, BoxLayout.X_AXIS));
            tablePane.add(getRight(OpeFstActSptListConstants.STEP_ROOT));
            tablePane.add(getRight(OpeFstActSptListConstants.STEP_TAIOUBUNRUI));
            tablePane.add(getRight(OpeFstActSptListConstants.STEP_TAIOUBUNRUICOND));
            tablePane.add(getRight(OpeFstActSptListConstants.STEP_NOTICEINFO));
            tablePane.add(getRight(OpeFstActSptListConstants.STEP_NOTICEINFOCOND));
            tablePane.add(getRight(OpeFstActSptListConstants.STEP_KANNITHRHLD));
            tablePane.add(getRight(OpeFstActSptListConstants.STEP_KANNITHRHLDCOND));
            getRight(OpeFstActSptListConstants.STEP_TAIOUBUNRUI).setVisible(false);
            getRight(OpeFstActSptListConstants.STEP_TAIOUBUNRUICOND).setVisible(false);
            getRight(OpeFstActSptListConstants.STEP_NOTICEINFO).setVisible(false);
            getRight(OpeFstActSptListConstants.STEP_NOTICEINFOCOND).setVisible(false);
            getRight(OpeFstActSptListConstants.STEP_KANNITHRHLD).setVisible(false);
            getRight(OpeFstActSptListConstants.STEP_KANNITHRHLDCOND).setVisible(false);
        }
        return tablePane;
    }

    /**
     * <p>[概 要] treeのScrollパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseScrollPanel treeのScrolパネル
     */
    private JScrollPane getTreepane() {
        if (treePane == null) {
            treePane = new BaseScrollPane();
            treePane.setViewportView(getTree());
            treePane.setBounds(0, 51, 250, 550);
            treePane.setAutoscrolls(false);
            treePane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        }
        return treePane;
    }
    /**
     * <p>[概 要] treeのパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return treeのパネル
     */
    BaseTree getTree() {
        if (tree == null) {
            if (clBO.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
                treeRoot = new DefaultMutableTreeNode("東日本エリア");
            } else {
                treeRoot = new DefaultMutableTreeNode("西日本エリア");
            }
            //対応分類 node
            taiouTreeNode = new DefaultMutableTreeNode("対応分類");
            //アラーム node
            noticeTreeNode = new DefaultMutableTreeNode("アラーム");
            //簡易しきい値 node
            kaniTreeNode = new DefaultMutableTreeNode("簡易しきい値");
            treeRoot.add(taiouTreeNode);
            treeRoot.add(noticeTreeNode);
            treeRoot.add(kaniTreeNode);
            tree = new BaseTree(treeRoot);
            AreaTreeCellRenderer renderer = new AreaTreeCellRenderer();
            tree.setCellRenderer(renderer);
            tree.setRootVisible(true);
            tree.addMouseListener(this);
            tree.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
            tree.setBorder(new EmptyBorder(1, 2, 0, 0));
            tree.addTreeSelectionListener(new TreeSelectionListener() {
                public void valueChanged(TreeSelectionEvent newE) {
                    DefaultTreeSelectionModel treeSM = (DefaultTreeSelectionModel) tree
                        .getSelectionModel();
                    // 選択されたノードがある場合
                    if (treeSM.getSelectionPath() != null) {
                        // 選択されたノード取得
                        DefaultMutableTreeNode clicknode = (DefaultMutableTreeNode) treeSM.getSelectionPath()
                            .getPath()[treeSM.getSelectionPath().getPath().length - 1];
                        clBO.setTreeSelect(clicknode);
                        changeMenuStat(newE);
                        // 選択されたノードと戻る用ノードが同じ、または、
                        // 選択されたノードと戻り用ノードの親と同じノードが同じ、かつ、選択されたノードが展開されていない場合
                        // （「＋」clickし親のノード移動した場合）
                        if (clicknode.equals(clBO.getBackupTreeSelect())
                                 || clicknode.equals(clBO.getBackupTreeSelect().getParent())
                                 && tree.isCollapsed(new TreePath(clicknode.getPath()))) {
                             // 選択されたノードを戻る用ノードに設定
                             clBO.setBackupTreeSelect(clicknode);
                             // DBアクセスせずに、ツリー・一覧表示
                             showNaiyou();
                        } else {
                            // ツリーのクリック処理（検索）
                            clickTree();
                        }
                    }
                 }
            });
            tree.addFocusListener(new FocusListener() {
                public void focusGained(FocusEvent newE) {
                    // メニュー設定
                    changeMenuStat(newE);
                    // 選択フラグをツリーに設定
                    clBO.setSelectFlg(OpeFstActSptListConstants.SELECT_TREE);
                }
                public void focusLost(FocusEvent newE) {
                }
            });
        }
        return tree;
    }
    /**
     * <p>[概 要] ツールバーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ツールバー
     */
    private OpeFstActSptListToolBar getToolBar() {
        if (toolBar == null) {
            toolBar = new OpeFstActSptListToolBar(this);
        }
        return toolBar;
    }

    /**
     * <p>[概 要] メニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メニュー
     */
    private OpeFstActSptListMenu getMenu() {
        if (menuBar == null) {
            menuBar = new OpeFstActSptListMenu(this);
        }
        return menuBar;
    }
    /**
     * <p>[概 要] ツリーレンダラインナーインナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    private final class AreaTreeCellRenderer extends JLabel implements TreeCellRenderer {
        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 透過を許可します。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public AreaTreeCellRenderer() {
            setOpaque(true);
        }

        /**
         * <p>[概 要] レンダリングされたツリーコンポーネントを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param    jtree         レンダリングするツリー
         * @param    value        ノードの持つ値
         * @param    selected     選択されているかどうかのブール値
         * @param    expanded     展開されているかどうかのブール値
         * @param    leaf         葉かどうかのブール値
         * @param    rowNum       行番号
         * @param    hasFocus     フォーカスを持っているかどうかのブール値
         * @return   ツリーセルレンダラ
         */
        public Component getTreeCellRendererComponent(JTree jtree,
                                                       Object value,
                                                       boolean selected,
                                                       boolean expanded,
                                                       boolean leaf,
                                                       int rowNum,
                                                       boolean hasFocus) {
            if (((DefaultMutableTreeNode)value).getParent() != null) {
                setText(value.toString());
                setForeground(BaseColorConstants.FORE_WIDGETS);
                // アイコンはなし
                setIcon(null);
            }
            if (((DefaultMutableTreeNode)value).getParent() == null) {
                // 各ノードの名称を設定する
                setText(value.toString());
                setIcon(new ImageIcon(
                        ClientCommonPathConstants.IMAGE_PATH
                        + ClientUtil.FILE_SEPARATOR + "OpeFstActSptTreeRoot.gif"));
            }
            // 選択されている場合の設定
            if (selected) {
                // 背景色を青に設定
                setBackground(ScreenColorConstants.BACK_DEFAULT_SELECTED);
                // 文字色を白に設定
                setForeground(ScreenColorConstants.FORE_DEFAULT_SELECTED);

            // 選択されていない場合
            } else {
                // 背景色を小麦色に設定
                setBackground(BaseColorConstants.BACK_TABLE_CELL);
                // 文字色を黒に設定
                setForeground(BaseColorConstants.FORE_WIDGETS);
            }
            return this;
        }
    }
    /**
     * <p>[概 要] メニューからの画面再表示の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  b 表示flag true:再表示　flase:閉じる
     */
    public void setVisible(boolean b) {
        // 再表示の場合
        if (b) {
            // 他OPCエラーの場合
            if (selectOPCERR) {
                // 接続先OPC設定
                getSelectOPC();
            }
            // 接続先OPCが東日本の場合
            if (clBO.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
                // 「表示」メニュー設定
                getMenu().getMenuItemEastOPC().setSelected(true);
                getMenu().getMenuItemWestOPC().setEnabled(
                        clientInfo.getWestOpcSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION);
                getMenu().getMenuItemEastOPC().setEnabled(true);
            // 西日本の場合
            } else if (clBO.getOpcSbtCd() == OpsSbtCdConstants.WEST) {
                // 「表示」メニュー設定
                getMenu().getMenuItemWestOPC().setSelected(true);
                getMenu().getMenuItemEastOPC().setEnabled(
                        clientInfo.getEastOpcSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION);
                getMenu().getMenuItemWestOPC().setEnabled(true);
            }
            // 初期表示要求送信
            initTreeView();
        }
        super.setVisible(b);
    }
    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] サブクラスでは、画面生成時に登録した CS 間メッセージのリスナーを
     *            削除して下さい。その後に画面終了を実装して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // メニューボタンを活性化
        MenuIndicatorCL.getInstance().menuReturn(FUNCTION_ID);
        // 画面持ち回りデータ初期化
        clBO.setNoticCondList(null);
        clBO.setNoticList(null);
        clBO.setBackupTreeSelect(null);
        clBO.setTreeSelect(null);
        clBO.setKaniCondList(null);
        clBO.setKaniList(null);
        clBO.setSelectFlg(0);
        clBO.setTaiouCondList(null);
        clBO.setTaiouList(null);
        clBO.setTreeSelect(null);
        clBO.setBackupTreeSelect(null);
        // ツリー初期化
        getTree().getSelectionModel().clearSelection();
        removeAllChildnode(taiouTreeNode);
        removeAllChildnode(noticeTreeNode);
        removeAllChildnode(kaniTreeNode);
        getTree().expandPath(new TreePath(treeRoot.getPath()));
        getTree().requestFocus();
        // テーブル初期化
        for (int i = 1; i <= 6; i++) {
            getNaiyouTable(i).clearSelection();
            getNaiyouTable(i).initList(new ArrayList());
        }
        showNaiyou();
        // オペレータ初動サポート一覧画面のスレッド実行中
        if (thread != null && thread.isAlive()) {
            // 砂時計解除
            this.unLockFrame();
            // スレッド処理結果返さない設定する
            thread.disable();
            this.endRun();
        }
        // 画面size保存
        ClientUtil.setKeepRectangle(this.getFunctionId(), this.getBounds());
        this.setVisible(false);
    }
    /**
     * <p>[概 要]  アラームnodeを返しする/p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return alarmTreeNode を戻します。
     */
    public DefaultMutableTreeNode getNoticeTreeNode() {
        return noticeTreeNode;
    }
    /**
     * <p>[概 要]  対応分類nodeを返しする/p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return taiouTreeNode を戻します。
     */
    public DefaultMutableTreeNode getTaiouTreeNode() {
        return taiouTreeNode;
    }
    /**
     * <p>[概 要] マウスイベントの設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newE マウスイベント
     */
    public void valueChanged(ListSelectionEvent newE) {
        clBO.setSelectFlg(OpeFstActSptListConstants.SELECT_TABLE);
        changeMenuStat(newE);
    }
    /**
     * <p>[概 要] 初期状態を返します/p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期状態
     */
    public boolean isInit() {
        return (srchFlg == OpeFstActSptListConstants.SRCH_INIT);
    }
    /**
     * <p>[概 要] ダイアログを生成して返します。</p>
     * <p>[詳 細] メッセージを取得する際に MessageHandlerUtil クラスを使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAbstractFrame エラー画面
     * @param btnKind     ボタン種別
     * @param resMessage   電文BO
     * @return 生成されたダイアログ
     */
    public final BaseDialog createDialog(AbstractFrame newAbstractFrame , int btnKind,
                                           AbstractCsMessage resMessage) {
        int messageKind = 0;
        String dialogMessageId = resMessage.getDialogMessageId();
        if (dialogMessageId == null) {
            messageKind = DialogConstants.MESSAGE_KIND_WARNING;
        } else {
            if (dialogMessageId.equals("CZ00101")) {
                messageKind = DialogConstants.MESSAGE_KIND_ERROR;
                return BaseDialog.createDialog(newAbstractFrame,
                        newAbstractFrame.getTitle(),
                        null,
                        btnKind,
                        messageKind,
                        dialogMessageId,
                        resMessage.getDialogMessage());
            } else if (dialogMessageId.equals("CZ00102")) {
                messageKind = DialogConstants.MESSAGE_KIND_ERROR;
            } else {
                messageKind = DialogConstants.MESSAGE_KIND_WARNING;
            }
        }
        return BaseDialog.createDialog(newAbstractFrame,
                                        newAbstractFrame.getTitle(),
                                        null,
                                        btnKind,
                                        messageKind,
                                        dialogMessageId);
    }
}

/*
 * $Log: OpeFstActSptListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
