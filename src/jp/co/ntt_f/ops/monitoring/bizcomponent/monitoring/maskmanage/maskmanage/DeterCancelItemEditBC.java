package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokukaiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 抑止解除項目編集処理を行うビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class DeterCancelItemEditBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DeterCancelItemEditBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "抑止解除項目編集処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(DeterCancelItemEditBC.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DeterCancelItemEditBC(BusinessComponentContext context) {
        super(context);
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
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        MHH.debug(FUNCTION_NAME + " 開始");


        // コンテキストから警報情報のリストを取り出します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        // 配信対象区分を更新する必要がある警報のリストです。
        ArrayList hAKeihoIdList = new ArrayList();


        // リスト中の各警報情報について、処理をしていきます。
        for (int i = 0; i < alarmList.size(); i++) {

            // リストから警報情報を取り出します。
            AbstractEditAlarmInfoGroup edit = alarmList.get(i);
            // 警報情報から判定後発生/復旧フラグを取り出します。
            int hehuFlg = edit.getHanteiHeHuFlg();


            // "発生"もしくは"復旧"の場合: 抑止解除種別CDと確認決定日時を編集します。
            if (hehuFlg == HeHuFlgConstants.GENERATING
                    || hehuFlg == HeHuFlgConstants.RESTORATION) {

                // 抑止解除種別CDはつねに"未設定"
                edit.setYokukaiSbtCd(YokukaiSbtCdConstants.NON_SETUP);

                // すべてのフラグがマスクではない場合、確認決定日時を編集します。
                if (edit.getEnSikenFlg() == EnsikenFlgConstants.FLG_NON_TEST            // 遠隔試験中フラグ = "試験中でない"
                        && edit.getHoudenFlg() == HoudenFlgConstants.GENERAL            // 放電マスク中フラグ = "マスクなし"
                        && edit.getTidenMskcFlg() == TidenMskcFlgConstants.FLG_GENERAL  // 停電マスク中フラグ = "マスクなし"
                        && edit.getKeihoMskcFlg() == KeihoMskcFlgConstants.NOMAL        // 警報マスク中フラグ = "通常"
                        && edit.getTushincFlg() == TushinCFlgConstants.NORMAL) {        // 通信異常マスク中フラグ = "通常"

                    edit.setYokukaiMdt(new Timestamp(System.currentTimeMillis()));      // 確認決定日時 = システム日時

                // 何かしらがマスク中の場合:
                } else {

                    edit.setYokukaiMdt(null);   // 確認決定日時 = null
                }
            }


            // 復旧警報で何かしらがマスク中の場合: 配信対象区分も編集します。
            if (hehuFlg == HeHuFlgConstants.RESTORATION) {
                if (edit.getEnSikenFlg() == EnsikenFlgConstants.FLG_TEST
                        || edit.getHoudenFlg() == HoudenFlgConstants.MASK
                        || edit.getTidenMskcFlg() == TidenMskcFlgConstants.FLG_MASK
                        || edit.getKeihoMskcFlg() == KeihoMskcFlgConstants.MASK) {

                    edit.setMikakuFlg(MikakuFlgConstants.CONFIRMED);   // "確認済"

                    // 警報履歴Eを更新するため、発生中警報IDを保存しておきます。
                    hAKeihoIdList.add(new Long(edit.getHAKeihoId()));
                }
            }

        } // 警報ループ おわり


        // 復旧警報の配信対象区分を編集した場合: 警報履歴Eの対応する発生警報のレコードも更新します。
        if (!hAKeihoIdList.isEmpty()) {

            if (MHH.isDebug()) {
                MHH.debug("配信対象区分更新警報ID: " + hAKeihoIdList.toString());
            }

            // 発生中警報IDのリストをパラメータにセットして、更新処理を実行します。
            SrchKeyListBO param = new SrchKeyListBO();
            param.setKeyList(hAKeihoIdList);

            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractUpdateDAO dao = new GenMikakuFlgConfirmDAO();
            try {
                int updCnt = dao.update(conn, param);
                MHH.debug("警報履歴E: " + updCnt + "件更新しました。");

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }
        }


        MHH.debug(FUNCTION_NAME + " 終了");
    }

}

/*
 * $Log: DeterCancelItemEditBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
