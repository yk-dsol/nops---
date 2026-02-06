package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashSet;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokukaiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 複合フラグ判定結果反映処理を表現するビジネスコンポーネントです。</p>
 * <p>[詳 細] マスク管理機能内で使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class MultiFlagJudgeResultRefrectBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MultiFlagJudgeResultRefrectBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "複合フラグ判定結果反映処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MultiFlagJudgeResultRefrectBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public MultiFlagJudgeResultRefrectBC(BusinessComponentContext context) {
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
     * <p>[概 要] 複合フラグ判定結果反映処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        MHH.debug(FUNCTION_NAME + " 開始");


        // コンテキストからDB接続を取得します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // ワークエリアから複合フラグ判定結果のリストを取得します。
        MaskManageWorkAreaBO workArea =
            (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList multiFlgJudgeInfoList =
            workArea.getMultiFlgJudgeInfo().getMultiFlgJudgeInfoList();
        // システム確認ワークから警報IDセットを取り出します。
        HashSet confirmAlarmSet = workArea.getConfirmAlarm().getKeihoIdSet();


        // システム日時を取得します。
        Timestamp systemDt = new Timestamp(System.currentTimeMillis());


        // データ更新用のDAOを生成します。
        AbstractUpdateDAO udgenDAO = new MultiFlagUdgenAlarmReflectDAO();
        AbstractUpdateDAO histDAO = new MultiFlagHistoryReflectDAO();
        // 更新件数です。
        int udgenUpdCnt = 0;
        int histUpdCnt = 0;

        try {

            for (int i = 0; i < multiFlgJudgeInfoList.size(); i++) {

                MultiFlagJudgeInfoGroupBO multiFlg =
                    (MultiFlagJudgeInfoGroupBO)multiFlgJudgeInfoList.get(i);

                // 抑止解除種別CDにより、確認決定日時を設定します。
                int yokukaiSbtCd = multiFlg.getYokukaiSbtCd();

                if (yokukaiSbtCd != YokukaiSbtCdConstants.NON_SETUP) {
                    // "未設定"ではない: 確認決定日時 = システム日時
                    //   (タイムアウト日時がセットされていた場合でも上書きします)
                    multiFlg.setYokukaiMdt(systemDt);

                } else {
                    // "未設定"で、かつ日時がセットされていた場合(=待ちタイムアウト日時)
                    if (multiFlg.getYokukaiMdt() != null) {
                        // 何かマスク中のフラグがあった場合:
                        if (multiFlg.getEnsikenFlg() != EnsikenFlgConstants.FLG_NON_TEST            // 遠隔試験中フラグ
                                || multiFlg.getHoudenFlg() != HoudenFlgConstants.GENERAL            // 放電マスク中フラグ
                                || multiFlg.getTidenMskcFlg() != TidenMskcFlgConstants.FLG_GENERAL  // 停電マスク中フラグ
                                || multiFlg.getKeihoMskcFlg() != KeihoMskcFlgConstants.NOMAL) {     // 警報マスク中フラグ

                            // この日時は使えません。
                            multiFlg.setYokukaiMdt(null);
                        }
                    }
                }


                // 発生中警報Eを更新します。
                udgenUpdCnt += udgenDAO.update(conn, multiFlg);

                // 警報履歴Eを更新します。
                //   ・抑止解除種別CDが"未設定"ではない(=マスクがぜんぶ外れた)場合
                //   ・放電マスク中フラグが"判断前"から変化した場合
                //   ・停電マスク中フラグが"判断前"から変化した場合
                if (yokukaiSbtCd != YokukaiSbtCdConstants.NON_SETUP
                        || multiFlg.getBeforeHoudenFlg() == HoudenFlgConstants.BEFORE_JUDGE
                        || multiFlg.getBeforeTidenMskcFlg() == TidenMskcFlgConstants.BEFORE_JUDGE) {

                    // 警報IDがシステム確認ワークに存在する場合:
                    // 配信対象区分を"確認済"にセットします。
                    Long keihoId = new Long(multiFlg.getKeihoId());

                    if (confirmAlarmSet.contains(keihoId)) {
                        multiFlg.setMikakuFlg(MikakuFlgConstants.CONFIRMED);
                    }

                    histUpdCnt += histDAO.update(conn, multiFlg);
                }

            } // 複合フラグワークのループ おわり

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        MHH.debug("発生中警報E: " + udgenUpdCnt + "件更新しました。");
        MHH.debug("警報履歴E: " + histUpdCnt + "件更新しました。");

        MHH.debug(FUNCTION_NAME + " 終了");
    }

}

/*
 * $Log: MultiFlagJudgeResultRefrectBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
