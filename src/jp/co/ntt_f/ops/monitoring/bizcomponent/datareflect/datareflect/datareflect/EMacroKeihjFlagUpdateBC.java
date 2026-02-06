package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] Reのマクロ警報対象フラグ更新のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EMacroKeihjFlagUpdateBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EMacroKeihjFlagUpdateBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EMacroKeihjFlagUpdateBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "REマクロ警報対象フラグ更新処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EMacroKeihjFlagUpdateBC(BusinessComponentContext context) {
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
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        DataSakuseiBO paramBo = null;
        paramBo = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

        DBConnection conn = null;
        try {
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // マクロ警報対象フラグ更新0します
            EMacroKeihjFlagUpdate0DAO emacroKeihjFlag0UpdateDao =
                    new EMacroKeihjFlagUpdate0DAO(getBusinessComponentContext(), paramBo.getUserId());

            // 検索（LOCK）
            ArrayList list0 = emacroKeihjFlag0UpdateDao.select(conn, paramBo);

            if (!list0.isEmpty()) {
                // 更新
                emacroKeihjFlag0UpdateDao.update(conn, paramBo);
            }

            // マクロ警報対象フラグ更新1します
            EMacroKeihjFlagUpdate1DAO emacroKeihjFlag1UpdateDao =
                    new EMacroKeihjFlagUpdate1DAO(getBusinessComponentContext(), paramBo.getUserId());

            // 検索（LOCK）
            ArrayList list1 = emacroKeihjFlag1UpdateDao.select(conn, paramBo);

            if (!list1.isEmpty()) {
                // 更新
                emacroKeihjFlag1UpdateDao.update(conn, paramBo);
            }

            // マクロ警報対象フラグ更新2します
            EMacroKeihjFlagUpdate2DAO emacroKeihjFlag2UpdateDao =
                    new EMacroKeihjFlagUpdate2DAO(getBusinessComponentContext(), paramBo.getUserId());

            // 検索（LOCK）
            ArrayList list2 = emacroKeihjFlag2UpdateDao.select(conn, paramBo);

            if (!list2.isEmpty()) {
                // 更新
                emacroKeihjFlag2UpdateDao.update(conn, paramBo);
            }

            // マクロ警報対象フラグ更新3します
            EMacroKeihjFlagUpdate3DAO emacroKeihjFlag3UpdateDao =
                    new EMacroKeihjFlagUpdate3DAO(getBusinessComponentContext(), paramBo.getUserId());

            // 検索（LOCK）
            ArrayList list3 = emacroKeihjFlag3UpdateDao.select(conn, paramBo);

            if (!list3.isEmpty()) {
                // 更新
                emacroKeihjFlag3UpdateDao.update(conn, paramBo);
            }

            // マクロ警報対象フラグ更新4します
            EMacroKeihjFlagUpdate4DAO emacroKeihjFlag4UpdateDao =
                    new EMacroKeihjFlagUpdate4DAO(getBusinessComponentContext(), paramBo.getUserId());

            // 検索（LOCK）
            ArrayList list4 = emacroKeihjFlag4UpdateDao.select(conn, paramBo);

            if (!list4.isEmpty()) {
                // 更新
                emacroKeihjFlag4UpdateDao.update(conn, paramBo);
            }

            // マクロ警報対象フラグ更新5します
            EMacroKeihjFlagUpdate5DAO emacroKeihjFlag5UpdateDao =
                    new EMacroKeihjFlagUpdate5DAO(getBusinessComponentContext(), paramBo.getUserId());

            // 検索（LOCK）
            ArrayList list5 = emacroKeihjFlag5UpdateDao.select(conn, paramBo);

            if (!list5.isEmpty()) {
                // 更新
                emacroKeihjFlag5UpdateDao.update(conn, paramBo);
            }

            // マクロ警報対象フラグ更新6します
            EMacroKeihjFlagUpdate6DAO emacroKeihjFlag6UpdateDao =
                    new EMacroKeihjFlagUpdate6DAO(getBusinessComponentContext(), paramBo.getUserId());

            // 検索（LOCK）
            ArrayList list6 = emacroKeihjFlag6UpdateDao.select(conn, paramBo);

            if (!list6.isEmpty()) {
                // 更新
                emacroKeihjFlag6UpdateDao.update(conn, paramBo);
            }

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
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
 * $Log: EMacroKeihjFlagUpdateBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
