package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.noticeinfo.noticeinfo;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.NoticeInfoCancelReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.common.operatorfirstactionsupport.AbstractOperatorFirstActionBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム通知解除のビジネスコンポーネントです。</p>
 * <p>[詳 細] 簡易しきい値削除要求電文のアラーム対象警報管理IDに対応するアラーム通知を解除します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/21 米谷 幸城 初版
 */
final class NoticeInfoCancelBC extends AbstractOperatorFirstActionBC {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoCancelBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム通知解除処理";

    /**
     * SimpleSQLExecuterで実行するDELETE SQLのヒント句です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment("NoticeInfoCancelBC");

    /**
     * SimpleSQLExecuterで実行するDELETE SQLのヒント句に設定するアクセスパスです。
     */
    private static final String ACCESSPATH_ALM_TAISYO_MGT = "INDEX(E_ALM_TAISYO_MGT E_ALM_TAISYO_MGT_P)";

    /**
     * アラーム対象警報管理Enテーブル名です。
     */
    private static final String ALM_TAISYO_MGT_TABLE_NAME = "E_ALM_TAISYO_MGT";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(NoticeInfoCancelBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public NoticeInfoCancelBC(BusinessComponentContext context) {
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

        if (MHH.isDebug()) {
            MHH.debug("▼" + FUNCTION_NAME + " 開始▼");
        }

        // 引継ぎパラメータを取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        Integer opcSbtCd = (Integer)context.get(IBusinessComponent.OPC_SBT_CD_KEY);
        NoticeInfoCancelReqBO reqMsg = (NoticeInfoCancelReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("　<コンテキストからの引継ぎパラメータ>");
            MHH.debug("　東西OPC識別：" + opcSbtCd);
            MHH.debug("  アラーム通知解除要求電文=" + reqMsg);
        }

        // 削除済みアラーム対象警報管理ＩＤマップ領域を生成します。
        HashMap delAlarmManageIdMap = new HashMap();

        // アラーム対象警報管理ID格納リストの格納データのうち、重複IDの値を削除します。
        ArrayList alarmManageIdList = reqMsg.getAlarmManageIdList();
        for (int i = 0; i < alarmManageIdList.size(); i++) {
            Long alarmManageId = (Long)alarmManageIdList.get(i);
            delAlarmManageIdMap.put(alarmManageId.toString(), alarmManageId);
        }

        if (MHH.isDebug()) {
            MHH.debug("　<アラーム対象警報管理ＩＤマップ情報>");
            MHH.debug("　アラーム対象警報管理ＩＤ設定数：" + delAlarmManageIdMap.size());
        }

        // アラーム対象警報管理Enの対象レコードを削除します。
        Iterator values = delAlarmManageIdMap.values().iterator();

        try {

            HintClause hint = new HintClause();
            int deleteRecCount = 0;

            // アラーム対象警報管理ＩＤの設定件数分、アラーム対象警報管理Enから対象レコードを削除します。
            while (deleteRecCount < delAlarmManageIdMap.size()) {

                // アラーム対象警報管理ＩＤのIN句設定用配列を作成します。
                long[] almTaisyoIdArys = null;
                if ((delAlarmManageIdMap.size() - deleteRecCount) > 1000) {
                    almTaisyoIdArys = new long[1000];
                } else {
                    almTaisyoIdArys = new long[delAlarmManageIdMap.size() - deleteRecCount];
                }

                // IN句設定用配列にアラーム対象警報管理ＩＤを設定します。
                for (int i = 0; i < almTaisyoIdArys.length; i++, deleteRecCount++) {
                    almTaisyoIdArys[i] = ((Long)values.next()).longValue();
                }

                // ヒント句を設定します。
                hint.clear();
                hint.setAccessPath(ACCESSPATH_ALM_TAISYO_MGT);
                hint.setComment(HINT_DEL);

                // WHERE条件の設定
                WhereClause where = new WhereClause();
                where.clear();
                // アラーム対象警報管理・アラーム対象警報管理ＩＤ　＝　バインド変数（アラーム対象警報管理ＩＤ）
                where.longColumn("A_ALM_TAISYO_ID").in(almTaisyoIdArys);

                // DELETE文の発行(削除件数は無視する:0件削除でも正常扱い)
                SimpleSQLExecuter.delete(
                        conn, ALM_TAISYO_MGT_TABLE_NAME, where, hint);
            }
        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }
    }
}

/*
 * $Log: NoticeInfoCancelBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
