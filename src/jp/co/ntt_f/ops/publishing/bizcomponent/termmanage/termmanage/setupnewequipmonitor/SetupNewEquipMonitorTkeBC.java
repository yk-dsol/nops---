package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupnewequipmonitor;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
//CWK2-0157MA 削除行
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//v2_2-20削除行
//import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 新設中設備監視設定画面コンボ情報取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0157MA 対応。</p>
 * <p>[履 歴] 2007/01/15 v2_2-20 変更 </p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 * @author 2006/09/21 重井 真 CWK2-0157MA 故障対応
 * @author 2007/01/15 小西仁志 v2_2-20変更
 */
public final class SetupNewEquipMonitorTkeBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupNewEquipMonitorTkeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_NEW_EQUIP_MONITOR_TKE_BC";

    /**
     * 1件も取得できなかった場合,
     */
    //v2_2-20削除行
    //private static final String NOTHING_DATA = "CB08003";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupNewEquipMonitorTkeBC.class);

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL =
        DBUtil.createSelHintComment("SetupNewEquipMonitorTkeBC");

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupNewEquipMonitorTkeBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            if (MHH.isDebug()) {
                MHH.debug("Start:" + FUNCTION_NAME);
            }

            //コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            //リクエストメッセージを取得
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            //BOを作成
            SetupNewEquipMonitorBO resMessage = new SetupNewEquipMonitorBO();
            resMessage = (SetupNewEquipMonitorBO)req;

            // エリアコードが初期値の場合(初期情報取得の場合)
            if (resMessage.getSelectedBlockCd() == NullValueConstants.INT_NULL) {

                // エリアコンボ情報取得
                List areaComboList = getBlockComboList(conn, resMessage);

                if (areaComboList.size() == 0) {

                    if (MHH.isDebug()) {
                        MHH.debug("エリアコンボ情報取得件数０件");
                    }

                    //v2_2-20追加行
                    resMessage.setBlockComboList(areaComboList);

                    //v2_2x削除開始
                    //SetupNewEquipMonitorBO res = new SetupNewEquipMonitorBO();
                    //res = resMessage;
                    //res.setDialogMessageId(NOTHING_DATA);
                    //res.setDialogMessage(MessageHandlerUtil.getMessage(NOTHING_DATA));
                    //res.setProcessResult(ProcessResultConstants.ERROR);
                    //context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);
                    //v2_2-20削除終了
                    //CWK2-0157MA 削除行
                    //writeFatalLog(resMessage);
                    //v2_2-20削除行
                    //throw new EscapeBusinessComponentException();
                } else {
                    // 県域コンボ情報取得するために１件目を選択されたエリアコードとしてセット
                    SetupNewEquipMonitorBO firstBo = (SetupNewEquipMonitorBO)areaComboList.get(0);
                    resMessage.setSelectedBlockCd(firstBo.getBlockCdCombo());
                    // 取得した設定状況CDをセット(以後この機能間で持ちまわる)
                    resMessage.setBlockComboList(areaComboList);
                }

            }
            //v2_2-20追加開始
            //エリアコンボ情報取得
            List areaComboList = getBlockComboList(conn, resMessage);
            if (areaComboList.size() == 0) {
                //エリアがない場合は県域も空に設定する
                List comboDetail = new ArrayList();
                resMessage.setPreComboList(comboDetail);
            } else {
            //v2_2-20追加終了

                // 選択されたエリアコードをキーにして
                // 県域コンボ情報取得
                List preComboList = getPreComboList(conn, resMessage);

                resMessage.setPreComboList(preComboList);
            //v2_2-20追加行
            }

            //返信用電文のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

            if (MHH.isDebug()) {
                MHH.debug("新設中設備監視設定画面コンボ情報取得処理応答電文" + resMessage.toString());
                MHH.debug("End  :" + FUNCTION_NAME);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] エリアコンボ表示情報を取得します。</p>
     * <p>[詳 細] 初期表示時のみこの処理が実行されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return コンボ情報取得結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private List getBlockComboList(DBConnection conn, SetupNewEquipMonitorBO bo) throws SQLException {

        // 遷移元判定フラグを取得
        int calledProcessId = bo.getCalledProcessId();
        // 取得結果格納領域
        List workDetail = new ArrayList();

        // 監視状況表示画面から遷移した場合
        if (calledProcessId == SetupNewEquipMonitorBO.STTN_MONITOR_TERM) {

            if (MHH.isDebug()) {
                MHH.debug("From:監視状況表示画面 エリアコンボ情報取得");
            }

            // エリアコンボ情報取得
            SelectSetupNewEquipMonitorAreaComboSttnDAO infoDao
                = new SelectSetupNewEquipMonitorAreaComboSttnDAO(bo.getPersonalUserId());

            workDetail = (List)infoDao.select(conn, bo);

        // 監視区域表示（災対・情報表示・お客様監視）画面から遷移した場合
        } else if (calledProcessId == SetupNewEquipMonitorBO.AREA_MESR_INFO_CUST_TERM) {

            if (MHH.isDebug()) {
                MHH.debug("From:監視区域表示 エリアコンボ情報取得");
            }
            // 激甚運用中の場合
            if (PublishingUtil.isSvreOpretion()) {

                if (MHH.isDebug()) {
                    MHH.debug("激甚運用中の場合");
                }
                // エリアコンボ情報取得
                SelectSetupNewEquipMonitorAreaComboSvreDAO infoDao
                    = new SelectSetupNewEquipMonitorAreaComboSvreDAO(bo.getPersonalUserId());

                workDetail = (List)infoDao.select(conn, bo);

            // 通常運用中の場合
            } else {

                // 対象設定用個別区域より、所属ＯＰＣ情報を取得
                SelectSetupNewEquipMonitorMesrOpsCheckDAO opsDao
                    = new SelectSetupNewEquipMonitorMesrOpsCheckDAO(bo.getPersonalUserId());
                int opcRange = ((Integer)(((ArrayList)opsDao.select(conn, bo)).get(0))).intValue();

                if (MHH.isDebug()) {
                    MHH.debug("通常運用中の場合: opcRange = " + opcRange + ": 自ＯＰＣ = " + bo.getOpcSbtCd());
                }
                if (opcRange != 0) {

                    if (opcRange != bo.getOpcSbtCd()) {
                        // DBLINKフラグの更新
                        dblinkFlg = new Boolean(true);
                    }

                    // エリアコンボ情報取得
                    SelectSetupNewEquipMonitorAreaComboDAO infoDao
                        = new SelectSetupNewEquipMonitorAreaComboDAO(bo.getPersonalUserId(), opcRange);

                    workDetail = (List)infoDao.select(conn, bo);
                }

            }

        }

        return workDetail;
    }

    /**
     * <p>[概 要] 県域コンボ表示情報を取得します。</p>
     * <p>[詳 細] 初期表示時のみこの処理が実行されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return コンボ情報取得結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private List getPreComboList(DBConnection conn, SetupNewEquipMonitorBO bo) throws SQLException {

        // 遷移元判定フラグを取得
        int calledProcessId = bo.getCalledProcessId();
        // 取得結果格納領域
        List workDetail = new ArrayList();

        // 監視状況表示画面から遷移した場合
        if (calledProcessId == SetupNewEquipMonitorBO.STTN_MONITOR_TERM) {

            if (MHH.isDebug()) {
                MHH.debug("From:監視状況表示画面 県域コンボ情報取得");
            }

            // 県域コンボ情報取得
            SelectSetupNewEquipMonitorPreregiComboSttnDAO infoDao
                = new SelectSetupNewEquipMonitorPreregiComboSttnDAO(bo.getPersonalUserId());

            workDetail = (List)infoDao.select(conn, bo);

        // 監視区域表示（災対・情報表示・お客様監視）画面から遷移した場合
        } else if (calledProcessId == SetupNewEquipMonitorBO.AREA_MESR_INFO_CUST_TERM) {

            if (MHH.isDebug()) {
                MHH.debug("From:監視区域表示 県域コンボ情報取得");
            }
            // 激甚運用中の場合
            if (PublishingUtil.isSvreOpretion()) {

                if (MHH.isDebug()) {
                    MHH.debug("激甚運用中の場合");
                }

                // 県域コンボ情報取得
                SelectSetupNewEquipMonitorPreregiComboSvreDAO infoDao
                    = new SelectSetupNewEquipMonitorPreregiComboSvreDAO(bo.getPersonalUserId());

                workDetail = (List)infoDao.select(conn, bo);

            // 通常運用中の場合
            } else {

                SelectSetupNewEquipMonitorOpcDAO opcDao
                    = new SelectSetupNewEquipMonitorOpcDAO(bo.getPersonalUserId());

                int opcRange = ((Integer)(((ArrayList)opcDao.select(conn, bo)).get(0))).intValue();

                if (opcRange != 0) {

                    if (opcRange != bo.getOpcSbtCd()) {
                        // DBLINKフラグの更新
                        dblinkFlg = new Boolean(true);
                    }

                    if (MHH.isDebug()) {
                        MHH.debug("通常運用中の場合: opcRange = " + opcRange + ": 自ＯＰＣ = " + bo.getOpcSbtCd());
                    }
                    // 県域コンボ情報取得
                    SelectSetupNewEquipMonitorPreregiComboDAO infoDao
                        = new SelectSetupNewEquipMonitorPreregiComboDAO(bo.getPersonalUserId(), opcRange);

                    workDetail = (List)infoDao.select(conn, bo);
                }
            }



        }

        return workDetail;
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0157MA 対応により削除。</p>
     * @param bo 共有オブジェクト格納オブジェクト
     */
//    private void writeFatalLog(SetupNewEquipMonitorBO bo) {
//        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(bo.getPersonalUserId());
//        logHelper.setMessageId(bo.getDialogMessageId());
//        logHelper.writeLog();
//    }

}

/*
 * $Log: SetupNewEquipMonitorTkeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
