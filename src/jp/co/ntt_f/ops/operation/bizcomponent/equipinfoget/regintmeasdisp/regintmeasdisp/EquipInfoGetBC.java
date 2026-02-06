package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.SQLException;
//CWK2-0075SP 削除開始
//import java.util.HashMap;
//import java.util.Iterator;
//CWK2-0075SP 削除終了
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
//CWK2-0075SP 追加開始
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipDetailInfoBO;
//CWK2-0075SP 追加終了
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipStatInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IEquipInfoGetBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IEquipInfoGetRsltBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 設備情報取得処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/25 伊藤正顕 CWK2-0075SP対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/04/25 伊藤正顕 CWK2-0075SP 故障改修
 */
public class EquipInfoGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EquipInfoGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備情報取得処理ビジネスコンポネント";

    /**
     * 設備情報取得処理実行パラメータのバインドキーです。
     * <code>EquipInfoGetBC</code> を実行する際は
     * <code>BusinessComponentContext</code> に
     * このバインドキーで必ず設定する必要があります。
     */
    static final String REQUEST_BO_KEY = "EquipInfoGetBO";

    /**
     * 設備情報取得処理結果のバインドキーです。
     * <code>EquipInfoGetBC</code> を実行する際は <code>BusinessComponentContext</code>
     * にこのバインドキーで必ず設定する必要があります。
     */
    static final String RESPONSE_BO_KEY = "EquipInfoGetRsltBO";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public EquipInfoGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 設備情報取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        try {

            // 設備情報取得実行パラメータを取得
            IEquipInfoGetBO requestBO = (IEquipInfoGetBO)context.get(REQUEST_BO_KEY);

            // 設備情報取得処理結果を取得
            IEquipInfoGetRsltBO responseBO = (IEquipInfoGetRsltBO)context.get(RESPONSE_BO_KEY);

            // DBコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            //CWK2-0075SP 修正開始
//            // 設備詳細情報取得
//            EquipDetailInfoGetDAO detailGetDAO = new EquipDetailInfoGetDAO(
//                requestBO.getUserId());
//            List detailInfoList = (List) detailGetDAO.select(conn, requestBO);
//
//            // 設備状態情報取得
//            EquipStatInfoGetDAO statGetDAO = new EquipStatInfoGetDAO(requestBO
//                .getUserId());
//            List statInfoList = (List) statGetDAO.select(conn, requestBO);
//
//            // 設備情報
//            EquipStatInfoBO[] equipStatInfo = editEquipStatInfoArray(
//                detailInfoList, statInfoList);
//            // 設備情報設定
//            responseBO.setEquipStatInfoBO(equipStatInfo);

            if (responseBO.isEquipChangeFlg()) {
                // 設備詳細情報取得
                EquipDetailInfoGetDAO detailGetDAO = new EquipDetailInfoGetDAO(
                    requestBO.getUserId());
                List detailInfoList = (List) detailGetDAO.select(conn, requestBO);
                // 設備詳細情報設定
                responseBO.setEquipDetailInfoBO(
                        (EquipDetailInfoBO[])detailInfoList.toArray(new EquipDetailInfoBO[0]));
            }

            // 設備状態情報取得
            EquipStatInfoGetDAO statGetDAO = new EquipStatInfoGetDAO(requestBO
                .getUserId());
            List statInfoList = (List) statGetDAO.select(conn, requestBO);
            // 設備状態情報設定
            responseBO.setEquipStatInfoBO(
                    (EquipStatInfoBO[])statInfoList.toArray(new EquipStatInfoBO[0]));
            //CWK2-0075SP 修正終了
            // 処理結果
            ((AbstractCsMessage) responseBO)
                .setProcessResult(ProcessResultConstants.NORMAL);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }


    /**
     * <p>[概 要] 設備詳細情報のリスト、設備状態情報のリストを集計編集した設備状態情報の配列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP 対応により削除。</p>
     * @param detailInfoList 設備詳細情報のリスト
     * @param statInfoList 設備状態情報のリスト
     * @return 設備状態情報の配列
     */
//    private EquipStatInfoBO[] editEquipStatInfoArray(List detailInfoList,
//        List statInfoList) {
//
//        int detailInfoListSize = detailInfoList.size();
//        int statInfoListSize = statInfoList.size();
//        // 設備状態情報の集計するマップ
//        HashMap equipInfoHashMap = new HashMap(detailInfoListSize + statInfoListSize);
//
//        for (int i = 0; i < detailInfoListSize; i++) {
//
//            // 設備詳細情報
//            EquipDetailInfoGetRsltBO detailInfo = (EquipDetailInfoGetRsltBO) detailInfoList
//                .get(i);
//            EquipStatInfoBO equipStatInfo = new EquipStatInfoBO();
//            // 監視装置ID
//            String sotiId = detailInfo.getSotiId();
//            equipStatInfo.setSotiId(sotiId);
//            // 設備状態(警報マスク中) はこの for ブロックでは設定しない
//            equipStatInfo.setEquipStatAlarmMask(EquipStatInfoBO.FLG_OFF);
//            // 設備状態(試験中)はこの for ブロックでは設定しない
//            equipStatInfo.setEquipStatTest(EquipStatInfoBO.FLG_OFF);
//            // 設備状態(新設中)
//            equipStatInfo.setEquipStatNew(detailInfo.getSinsetuFlg());
//            // 親監視装置ID
//            equipStatInfo.setOyaSotiId(detailInfo.getOyaSotiId());
//            // 子監視装置ID
//            equipStatInfo.setKoSotiId(detailInfo.getKoSotiId());
//            // 装置区分CD
//            equipStatInfo.setSotikbnCd(detailInfo.getSotikbnCd());
//            // 処理番号(最小)
//            equipStatInfo.setShoriNoMin(detailInfo.getShoriNoMin());
//            // 処理番号(最大)
//            equipStatInfo.setShoriNoMax(detailInfo.getShoriNoMax());
//            // 試験項目名称
//            equipStatInfo.setSknkomokuNm(detailInfo.getSknkomokuNm());
//
//            // 装置 ID をキーにマップに設備状態情報を設定
//            equipInfoHashMap.put(sotiId, equipStatInfo);
//        }
//        for (Iterator i = statInfoList.iterator(); i.hasNext();) {
//            EquipStatInfoGetRsltBO statInfo = (EquipStatInfoGetRsltBO) i.next();
//            EquipStatInfoBO equipStatInfo = (EquipStatInfoBO) equipInfoHashMap
//                .get(statInfo.getSotiId());
//            if (equipStatInfo == null) {
//                // 対象装置の設備情報がない場合
//
//                equipStatInfo = new EquipStatInfoBO();
//                // 監視装置ID
//                equipStatInfo.setSotiId(statInfo.getSotiId());
//                // 装置 ID をキーにマップに設備状態情報を設定
//                equipInfoHashMap.put(statInfo.getSotiId(), equipStatInfo);
//            }
//            // 設備状態(警報マスク中)
//            equipStatInfo.setEquipStatAlarmMask(statInfo.getAlarmMaskNum() == 0
//                ? EquipStatInfoBO.FLG_OFF : EquipStatInfoBO.FLG_ON);
//            // 設備状態(試験中)
//            equipStatInfo.setEquipStatTest(statInfo.getEquipTestNum() == 0
//                ? EquipStatInfoBO.FLG_OFF : EquipStatInfoBO.FLG_ON);
//        }
//        return (EquipStatInfoBO[]) equipInfoHashMap.values().toArray(
//            new EquipStatInfoBO[equipInfoHashMap.size()]);
//    }



    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }
}

/*
 * $Log: EquipInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */