package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.MoktkiKbnCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 電力共有・エンジン共有ビル情報を取得するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/01/24 v2_2-08 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2007/01/24 小分校光浩 v2_2-08変更
 */
final class ComElecComEngBilInfoGetBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComElecComEngBilInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電力共有・エンジン共有ビル情報取得処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(ComElecComEngBilInfoGetBC.class);

    /**
     * 共有ビル情報の検索結果が親ビル情報であることを表します。
     */
    private static final int OYA = 0;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ComElecComEngBilInfoGetBC(BusinessComponentContext context) {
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


        // 検索結果のリストを格納します。
        ArrayList resultList = null;

        // 共有ビル情報をDBから検索します。
        try {
            resultList = selectBilInfo(context);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // 親ビルも子ビルもない場合は、何もしません。
        if (resultList.isEmpty()) {
            MHH.debug("共有ビルはありません。");
            return;
        }


        // コンテキストからワークエリアを取得します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        // ワーク電力共有ビル情報のリストです。
        ArrayList comElecList = workArea.getComElecBilInfo().getComElecBilInfoList();
        // ワークエンジン共有ビル情報のリストです。
        ArrayList comEngList = workArea.getComEngBilInfo().getComEngBilInfoList();

        // 自ビルIDのbreak判定に使用します。
        // v2_2-08 変更開始
//        String elecThisBilId = null;
//        String elecPreThisBilId = null;
        // v2_2-08 変更終了
        String engThisBilId = null;
        String engPreThisBilId = null;

        // ワークグループ格納用です。
        ComElecBilInfoGroupBO comElec = new ComElecBilInfoGroupBO();
        ComEngBilInfoGroupBO comEng = new ComEngBilInfoGroupBO();

        // 検索結果をワークエリアにいれていきます。
        for (int i = 0; i < resultList.size(); i++) {

            ComElecComEngBilInfoBO row
                = (ComElecComEngBilInfoBO)resultList.get(i);

            // v2_2-08 変更開始
            if (MHH.isDebug()) {
                MHH.debug("v2_2-08 電力共有ビルの検索処理をスキップします("+i+")");   
            }
//            // 電力共有ビルの場合
//            if (row.getMoktkiKbn() == MoktkiKbnCdConstants.POWER_FAIL) {
//
//                // 自ビルIDを取得します。
//                elecThisBilId = row.getThisBilId();
//                // ビルIDがbreakした場合は、ワークグループをリストに追加して、新しいものを作成します。
//                if (elecPreThisBilId != null && !elecPreThisBilId.equals(elecThisBilId)) {
//                    comElecList.add(comElec);
//                    comElec = new ComElecBilInfoGroupBO();
//                }
//                comElec.setBilId(elecThisBilId);   // 自ビルID
//
//                if (row.getOyakoFlg() == OYA) {
//                    // 取得データが親ビル情報の場合: ワークグループに親ビル情報を追加します。
//                    comElec.setParentBilId(row.getParentBilId());  // 親ビルID
//                } else {
//                    // 子ビル情報の場合: ワークグループに子ビル情報を追加します。
//                    ComElecChildBilInfoGroupBO elecChild = new ComElecChildBilInfoGroupBO();
//                    elecChild.setChildBilId(row.getChildBilId());  // 子ビルID
//                    comElec.getChildBilInfoList().add(elecChild);
//                }
//
//                elecPreThisBilId = elecThisBilId;
//
//            // エンジン共有ビルの場合
//            } else {
          // v2_2-08にて、ここでは意図時に目的区分３：新Ｂ系を、エンジン共有と同系に扱う
          //if (row.getMoktkiKbn() != MoktkiKbnCdConstants.ENGINE) {
            
          if (row.getMoktkiKbn() != MoktkiKbnCdConstants.POWER_FAIL) {
              // v2_2-08 変更終了

                // 自ビルIDを取得します。
                engThisBilId = row.getThisBilId();
                // ビルIDがbreakした場合は、ワークグループをリストに追加して、新しいものを作成します。
                if (engPreThisBilId != null && !engPreThisBilId.equals(engThisBilId)) {
                    comEngList.add(comEng);
                    comEng = new ComEngBilInfoGroupBO();
                }
                comEng.setBilId(engThisBilId);   // 自ビルID

                if (row.getOyakoFlg() == OYA) {
                    // 取得データが親ビル情報の場合: ワークグループに親ビルIDを追加します。
                    comEng.getParentBilIdList().add(row.getParentBilId());  // 親ビルID
                } else {
                    // 子ビル情報の場合: ワークグループに子ビル情報を追加します。
                    ComEngChildBilInfoGroupBO engChild = new ComEngChildBilInfoGroupBO();
                    engChild.setChildBilId(row.getChildBilId());  // 子ビルID
                    comEng.getChildBilInfoList().add(engChild);
                }

                engPreThisBilId = engThisBilId;
            }

        } // 検索結果ループおわり

        // データがセットされている場合、最後のワークグループをリストに追加します。(自ビルは必ずある)
        if (comElec.getBilId() != null) {
            comElecList.add(comElec);
        }
        if (comEng.getBilId() != null) {
            comEngList.add(comEng);
        }


        if (MHH.isDebug()) {
            MHH.debug(comElecList.toString());
            MHH.debug(comEngList.toString());
        }
    }

    /**
     * <p>[概 要] 共有ビル情報をDBから検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @return 検索結果のリスト
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    private ArrayList selectBilInfo(BusinessComponentContext context) throws SQLException {

        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // コンテキストからビルIDリストを取り出します。
        ArrayList bilIdList
            = (ArrayList)context.get(MaskManageMsgKeyConstants.BIL_ID_LIST);

        // ビルIDリストをパラメータにセットして、検索処理を実行します。
        ArrayList ret = new ArrayList();
        // リストが空の場合は検索しません。(万が一のエラー回避)
        if (!bilIdList.isEmpty()) {
            SrchKeyListBO param = new SrchKeyListBO();
            param.setKeyList(bilIdList);
            AbstractSelectDAO bilInfoSelDAO = new ComElecComEngBilInfoGetDAO();
            ret = (ArrayList)bilInfoSelDAO.select(conn, param);
        }

        return ret;
    }

}

/*
 * $Log: ComElecComEngBilInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
