package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.commonalarmnewest;

import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.initloadrequest.BillIdGetBO;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskStatNewstProcDivConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] マスク状態最新化処理(警報マスク中断・削除)ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/28 CWK2-0114PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 */
public class MaskStatNewstCancelStopBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MaskStatNewstCancelStopBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MaskStatNewstCancelStopBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "マスク状態最新化処理(警報マスク中断・削除)";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MaskStatNewstCancelStopBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MaskStatNewstCancelStopBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("●●●" + FUNCTION_NAME + " 開始●●●");
        }

        DBConnection conn = null;

        try {
            conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 通信経路共有追加ビル情報を取得する。
            BillIdGetBO reqBo = (BillIdGetBO)context.get(BillIdGetBO.PARAM_KEY);

            if (reqBo == null) {
                // 1.1 データが存在しない場合は当処理を終了する。
                if (MHH.isDebug()) {
                    MHH.debug("●ビルID格納電文に該当データ無し");
                }
                return;
            }

            if (MHH.isDebug()) {
                MHH.debug("●ビルID取得格納電文：" + reqBo.toString());
            }

            // ビルIDの件数分処理を繰り返す
            Iterator it1 = reqBo.getAddBillId().values().iterator();
            while (it1.hasNext()) {
                MaskStatNewstBO bo = new MaskStatNewstBO();
                bo.setBillId(it1.next().toString());
                bo.setProcCd(MaskStatNewstProcDivConstants.MASK_CANCEL_STOP);

                if (MHH.isDebug()) {
                    MHH.debug("●処理対象ビルID = " + bo.getBillId());
                }

                if (MHH.isDebug()) {
                    MHH.debug("●通信異常警報(停電解除・警報中断)発生チェック");
                }

                // 通信異常警報(停電解除・警報中断)が発生しているかチェックする。
                // 発生していなければ該当ビルは以降の処理をしない。
                AlarmMaskStopAlarmGenCheckDAO checkDao = new AlarmMaskStopAlarmGenCheckDAO();
                if (checkDao.select(conn, bo).size() == 0) {
                    if (MHH.isDebug()) {
                        MHH.debug("●通信異常警報(停電解除・警報中断)発生なし(ビルID = " + bo.getBillId());
                    }
                    continue;
                }

                if (MHH.isDebug()) {
                    MHH.debug("●ビル状態管理En更新");
                }

                // 停電マスク中のビル状態管理Enの更新
                BilStatManageMaskCancelDAO dao = new BilStatManageMaskCancelDAO();
                int updCnt = dao.update(conn, bo);

                if (MHH.isDebug()) {
                    MHH.debug("ビル状態管理En: " + updCnt + "件更新しました。");
                }

                if (MHH.isDebug()) {
                    MHH.debug("●警報マスク履歴En登録");
                }

                // 警報マスク履歴を追加する。
                AlarmMaskHistoryEntryProcDAO insDao = new AlarmMaskHistoryEntryProcDAO();
                updCnt = insDao.insert(conn, bo);

                if (MHH.isDebug()) {
                    MHH.debug("警報マスク履歴En: " + updCnt + "件登録しました。");
                }

                if (updCnt > 0) {
                    // 警報マスク履歴Enに追加された場合警報マスク中の監視装置を更新する。
                    if (MHH.isDebug()) {
                        MHH.debug("●監視装置状態管理En更新");
                    }

                    AlarmMaskDuringMonitorEquipDAO updSotiDao = new AlarmMaskDuringMonitorEquipDAO();
                    updCnt = updSotiDao.update(conn, bo);

                    if (MHH.isDebug()) {
                        MHH.debug("監視装置状態管理En: " + updCnt + "件更新しました。");
                    }
                }

                if (MHH.isDebug()) {
                    MHH.debug("●警報履歴En更新");
                }

                // 発生中警報・警報マスク中フラグが「マスク中」の抑止解除種別CD,確認決定日時を更新する。
                MaskDuringAlarmHistoryUpdDAO updMaskAlarmHis = new MaskDuringAlarmHistoryUpdDAO();

                updCnt = updMaskAlarmHis.update(conn, bo);

                if (MHH.isDebug()) {
                    MHH.debug("マスク中警報履歴En: " + updCnt + "件更新しました。");
                }

                // 発生中警報・警報マスク中フラグが「マスクなし」の抑止解除種別CD,確認決定日時を更新する。
                NoMaskDuringAlarmHistoryUpdDAO updNoMaskAlarmHis = new NoMaskDuringAlarmHistoryUpdDAO();

                updCnt = updNoMaskAlarmHis.update(conn, bo);

                if (MHH.isDebug()) {
                    MHH.debug("マスクなし警報履歴En: " + updCnt + "件更新しました。");
                }

                if (MHH.isDebug()) {
                    MHH.debug("●停電マスク中発生中警報En更新");
                }

                TidenMaskDuringUdgenAlarmUpdDAO updTiden = new TidenMaskDuringUdgenAlarmUpdDAO();
                updCnt = updTiden.update(conn, bo);

                if (MHH.isDebug()) {
                    MHH.debug("停電マスク中発生中警報En: " + updCnt + "件更新しました。");
                }

                if (MHH.isDebug()) {
                    MHH.debug("●警報マスク中発生中警報En更新");
                }

                KeihoMaskDuringUdgenAlarmUpdDAO updKeiho = new KeihoMaskDuringUdgenAlarmUpdDAO();
                updCnt = updKeiho.update(conn, bo);

                if (MHH.isDebug()) {
                    MHH.debug("警報マスク中発生中警報En: " + updCnt + "件更新しました。");
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("●●●" + FUNCTION_NAME + " 終了●●●");
            }
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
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
}

/*
 * $Log: MaskStatNewstCancelStopBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
