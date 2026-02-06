package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 下位方向の装置共有情報を取得するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class LowerComEquipInfoGetBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LowerComEquipInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "下位方向装置共有情報取得処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(LowerComEquipInfoGetBC.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public LowerComEquipInfoGetBC(BusinessComponentContext context) {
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


        // コンテキストから監視装置IDリストを取り出します。
        HashMap sotiMap = (HashMap)context.get(MaskManageMsgKeyConstants.SOTI_ID_LIST);

        // MURE通信異常/基盤異常の監視装置IDリストです。
        ArrayList mureSubstrtList = (ArrayList)sotiMap.get(ComBilInfoGetBC.MURE_SUBSTRT);
        // RE通信異常/業務規制の監視装置IDリストです。
        ArrayList reCommList = (ArrayList)sotiMap.get(ComBilInfoGetBC.RE_COMM);
        // ユニット通信異常の監視装置IDリストです。
        ArrayList unitCommList = (ArrayList)sotiMap.get(ComBilInfoGetBC.UNIT_COMM);

        // コンテキストから下位方向装置共有情報ワークのリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        LowerComEquipInfoWorkAreaBO lowSotiWork = workArea.getLowerSotiInfo();
        ArrayList workSotiList = lowSotiWork.getLowerEquipInfoList();

        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        // 検索処理に渡すパラメータリストを格納します。
        SrchKeyListBO param = new SrchKeyListBO();
        // 検索結果を格納します。
        ArrayList resultList = null;

        try {
            // 各リストに監視装置が存在する場合のみ、SQLを実行します。
            if (!mureSubstrtList.isEmpty()) {
                // MURE通信異常/基盤異常の監視装置が存在する場合の検索処理を実行します。
                param.setKeyList(mureSubstrtList);
                AbstractSelectDAO comMURESelDAO = new LowerComMUREInfoGetDAO();
                resultList = (ArrayList)comMURESelDAO.select(conn, param);
                // 検索結果をワークエリアに反映します。
                workSotiList.addAll(resultList);
            }

            if (!reCommList.isEmpty()) {
                // RE通信異常/業務規制の監視装置が存在する場合の検索処理を実行します。
                param.setKeyList(reCommList);
                AbstractSelectDAO comRESelDAO = new LowerComREInfoGetDAO();
                resultList = (ArrayList)comRESelDAO.select(conn, param);
                // 検索結果をワークエリアに反映します。
                workSotiList.addAll(resultList);
            }

            if (!unitCommList.isEmpty()) {
                // ユニット通信異常の監視装置が存在する場合の検索処理を実行します。
                param.setKeyList(unitCommList);
                AbstractSelectDAO comUnitSelDAO = new LowerComUnitInfoGetDAO();
                resultList = (ArrayList)comUnitSelDAO.select(conn, param);
                // 検索結果をワークエリアに反映します。
                workSotiList.addAll(resultList);
            }

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (MHH.isDebug()) {
            MHH.debug(workSotiList.toString());
        }
    }

}

/*
 * $Log: LowerComEquipInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
