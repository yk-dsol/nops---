package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeihoMskPosFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskSetupFlgConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報マスク開始時の処理を行うビジネスコンポーネントです。</p>
 * <p>[詳 細] マスク管理機能内において使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class AlarmMaskStartBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskStartBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク開始処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AlarmMaskStartBC.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmMaskStartBC(BusinessComponentContext context) {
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


        // コンテキストからタイムアウト判定情報を取り出します。
        TimeoutJudgeInfoBO judgeInfo
            = (TimeoutJudgeInfoBO)context.get(MaskManageMsgKeyConstants.TIMEOUT_KEY);
        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // DB検索結果を格納します。
        ArrayList ret = null;

        try {
            // 対象ビル(およびその親ビル)が警報マスク中断中かどうかを調べます。
            AbstractSelectDAO numGetDAO = new AlarmMaskStartSuspendNumGetDAO();
            ret = (ArrayList)numGetDAO.select(conn, judgeInfo);
            // 返値は中断警報発生件数です。
            int suspendCnt = ((Integer)ret.get(0)).intValue();


            // 中断中でない(=発生中の中断警報がない)場合:
            if (suspendCnt == 0) {

                // 警報マスク開始となる監視装置の情報を取得します。
                AbstractSelectDAO chgGetDAO = new AlarmMaskStartChgInfoGetDAO();
                ret = (ArrayList)chgGetDAO.select(conn, judgeInfo);

                // 対象の監視装置が存在する場合:
                if (ret.size() > 0) {

                    // 警報マスクの開始を警報マスク履歴Eに登録します。
                    AbstractInsertDAO entryDAO = new AlarmMaskStartEntryDAO();
                    int insCnt = entryDAO.insert(conn, judgeInfo);
                    MHH.debug("警報マスク履歴E: " + insCnt + "件登録しました。");


                    // 監視装置状態管理Eの"マスクなし"装置を"マスク中"に更新します。
                    AlarmMaskStartReflectBO param = new AlarmMaskStartReflectBO();
                    param.setBillId(judgeInfo.getBillId());                     // ビルID
                    param.setTimeoutSysDt(judgeInfo.getTimeoutSysDt());         // システム日時
                    param.setKeihoMskPosFlg(KeihoMskPosFlgConstants.FLG_MSK);   // 警報マスク状態フラグ = "マスク中"

                    AbstractUpdateDAO reflectDAO = new AlarmMaskStartReflectDAO();
                    int updCnt = reflectDAO.update(conn, param);
                    MHH.debug("監視装置状態管理E(マスク中): " + updCnt + "件更新しました。");


                    // 対象監視装置について、フラグ状態変更通知情報編集(警報マスク設定)処理を実行します。
                    for (int i = 0; i < ret.size(); i++) {
                        FlagStatChgEquipInfoBO row = (FlagStatChgEquipInfoBO)ret.get(i);
                        editAlarmMaskFlagChgWork(row, context);
                    }

                } else {
                    MHH.debug("警報マスク開始対象の監視装置はありません。");
                }

            // 対象ビルが中断中の場合:
            } else {

                // 監視装置状態管理Eの"マスクなし"装置を"中断"に更新します。
                AlarmMaskStartReflectBO param = new AlarmMaskStartReflectBO();
                param.setBillId(judgeInfo.getBillId());                        // ビルID
                param.setTimeoutSysDt(judgeInfo.getTimeoutSysDt());            // システム日時
                param.setKeihoMskPosFlg(KeihoMskPosFlgConstants.FLG_SUSPEND);  // 警報マスク状態フラグ = "中断"

                AbstractUpdateDAO reflectDAO = new AlarmMaskStartReflectDAO();
                int updCnt = reflectDAO.update(conn, param);
                MHH.debug("監視装置状態管理E(中断): " + updCnt + "件更新しました。");
            }


            // 警報マスク管理Eから、処理対象となっていたレコードを削除します。
            //  * 実際に開始処理をされてなくても *
            AbstractDeleteDAO deleteDAO = new AlarmMaskStartDeleteDAO();
            int delCnt = deleteDAO.delete(conn, judgeInfo);
            MHH.debug("警報マスク管理E: " + delCnt + "件削除しました。");

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }


        if (MHH.isDebug()) {
            MaskManageWorkAreaBO workArea
                = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
            MHH.debug(workArea.getFlgPosChgNoticeInfo().toString());
        }

        MHH.debug(FUNCTION_NAME + " 終了");
    }

    /**
     * <p>[概 要] "警報マスク設定"時のフラグ状態変更通知情報編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equip 監視装置情報(1レコード)
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void editAlarmMaskFlagChgWork(
            FlagStatChgEquipInfoBO equip,
            BusinessComponentContext context) {

        // ワークエリアからフラグ状態変更通知情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList flgChgList
            = workArea.getFlgPosChgNoticeInfo().getFlgPosChgNoticeInfoList();

        // 検索結果からキーとする値を取り出します。
        String sotiId = equip.getSotiId();     // 監視装置ID

        // これがフラグ状態変更通知情報に存在するかをチェックします。
        int existCnt = 0;    // 存在件数確認用
        for (int workIndex = 0; workIndex < flgChgList.size(); workIndex++) {

            FlagStatChgInfoGroupBO flgChg
                = (FlagStatChgInfoGroupBO)flgChgList.get(workIndex);
            if (sotiId.equals(flgChg.getSotiId())) {
                // 存在する場合: 警報マスク設定フラグを"開始"に更新します。
                flgChg.setKeihoMskSetupFlg(KeihoMskSetupFlgConstants.START);
                existCnt++;
            }
        }
        // 存在しない場合: 取得値をもとに新しく作成します。
        if (existCnt == 0) {
            FlagStatChgInfoGroupBO newFlgChg = new FlagStatChgInfoGroupBO();
            newFlgChg.setSotiId(sotiId);                      // 監視装置ID
            newFlgChg.setSisnkaiCd(equip.getSisnkaiCd());     // 設備資産管理会社CD
            newFlgChg.setKeihoMskSetupFlg(KeihoMskSetupFlgConstants.START);  // 警報マスク設定フラグ = "開始"
            newFlgChg.setMsgKind(MessageKindConstants.ALARM_MASK);           // 電文種別 = "警報マスク設定"
            newFlgChg.setSinsetuFlg(equip.getSinsetuFlg());   // 新設中試験モードフラグ
            newFlgChg.setSitenCd(equip.getSitenCd());         // ブロック支店CD
            newFlgChg.setEigyoCd(equip.getEigyoCd());         // 県域支店CD
            newFlgChg.setScCd(equip.getScCd());               // サービスセンタCD
            newFlgChg.setBilId(equip.getBillId());            // ビルID
            // ワークエリアのリストに追加します。
            flgChgList.add(newFlgChg);
        }
    }

}

/*
 * $Log: AlarmMaskStartBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
