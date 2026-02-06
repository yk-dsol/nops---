package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.dayreptinfoextr;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.DayReptInfoExtrMsgBO;
import jp.co.ntt_f.ops.message.eis.node.group.DayReptInfoExtrMsgGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DayReptInfoExtrMsgGroupList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 日報情報採取受信処理クラスです。</p>
 * <p>[詳 細] 日報情報採取受信処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/21 CWK2-0098 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 * @author 2006/04/21 梅崎 聡 CWK2-0098 SI4 故障対応
 */
final class DayReptInfoExtrCtrlBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptInfoExtrCtrlBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(DayReptInfoExtrCtrlBC.class);

    /**
     * 日報情報採取制御処理の実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "日報情報採取受信処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DayReptInfoExtrCtrlBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DayReptInfoExtrCtrlBC(BusinessComponentContext context) {

        super(context);
    }

    /**
     * <p>[概 要] 日報情報採取受信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務処理に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 日報情報採取電文を取得
        DayReptInfoExtrMsgBO recvBO = (DayReptInfoExtrMsgBO)
                                                   context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        try {
            // CWK2-0098SI4 追加開始
            // DBコネクション取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 汎用コードマスタ取得
            List mdbInfoLst = multipurpCodeGet(conn);

            if (mdbInfoLst.size() == 0) {
                // データが存在しない場合
                if (MHH.isDebug()) {
                    MHH.debug("汎用コードマスタデータなし");
                }
                DayReptInfoExtrLog.writeDBErrorLog(FUNCTION_NAME,
                        recvBO.getUserId(),
                        "E_MULTIPURP_CODE",
                        "A_MULTCODE_ID = "
                        + MultipurpCodeManager.MDB_INFO
                        + ", A_YUKO_FROM_DT <= SYSDATE"
                        + ", A_YUKO_END_DT > SYSDATE");
                throw new EscapeBusinessComponentException();
            }

            // 格納MDB情報取得
            String mdbInfo = mdbInfoGet(conn, mdbInfoLst, recvBO);

            if (MHH.isDebug()) {
                MHH.debug("格納MDB情報 = " + mdbInfo);
            }
            // CWK2-0098SI4 追加終了

            if (MHH.isDebug()) {
                MHH.debug("日報情報採取電文をMDBへ送信");
            }
            // JMS Queue にメッセージを送信
            // CWK2-0098SI4 修正開始
//          sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
//                  DayReptInfoExtrMsgBO.QUEUE, recvBO);
            sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY, mdbInfo, recvBO);
            // CWK2-0098SI4 修正終了
        // CWK2-0098SI4 追加開始
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        // CWK2-0098SI4 追加終了
        } catch (NamingException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (JMSException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 格納MDB情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0098SI4対応により追加。</p>
     * @param conn DBコネクション
     * @param mdbInfoLst 格納MDB情報リスト
     * @param bo 日報情報採取電文
     * @return 格納MDB情報
     */
    private String mdbInfoGet(DBConnection conn, List mdbInfoLst, DayReptInfoExtrMsgBO bo) {

        // 返却する格納MDB情報
        String mdbInfo = null;
        // バイト変換
        byte[] byteObj = new byte[1];
        // 最下位桁
        int position = 0;

        DayReptInfoExtrMsgGroupList grouplist = bo.getGroupList();
        DayReptInfoExtrMsgGroup group = (DayReptInfoExtrMsgGroup)grouplist.get(0);

        // OID
        String strOid = group.getOid().getValue();

        if (strOid == null || "".equals(strOid)) {
            // OIDが設定されていない場合
            // センタ接続装置ID
            String strCenterDivId = bo.getCenterDivId().getValue();
            if (strCenterDivId == null || "".equals(strCenterDivId)) {
                // センタ接続装置IDが設定されていない場合
                byteObj[0] = 0;
                position = 0;
            } else {
                // センタ接続装置IDが設定されている場合
                byteObj = strCenterDivId.getBytes();
                position = byteObj.length - 1;
            }

        } else {
            // OIDが設定されている場合
            // 監視装置ID
            byteObj = group.getSotiId().getValue().getBytes();
            position = byteObj.length - 1;
        }

        Iterator mdbInfoIt = mdbInfoLst.iterator();

        if (mdbInfoIt != null) {
            while (mdbInfoIt.hasNext()) {

                String[] strMdbInfoLst = (String[])mdbInfoIt.next();

                // コード属性1
                int codeProp1 = Integer.parseInt(strMdbInfoLst[2]);
                // コード属性2
                int codeProp2 = Integer.parseInt(strMdbInfoLst[3]);
                // 余り
                int remainder = byteObj[position] % codeProp1;

                if (remainder == codeProp2) {
                    // 格納MDB情報設定
                    mdbInfo = strMdbInfoLst[4];
                    break;
                }
            }
        }

        return mdbInfo;
    }

    /**
     * <p>[概 要] 汎用コードマスタから格納MDB情報リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0098SI4対応により追加。</p>
     * @param conn DBコネクション
     * @return 格納MDB情報
     * @throws SQLException DBアクセスエラー
     */
    private List multipurpCodeGet(DBConnection conn) throws SQLException {

        // 返却する格納MDB情報のリスト
        List mdbInfoLst = new ArrayList();

        // 汎用コードマスタ管理クラスを使用してコード値,コード名称,コード属性1,コード属性2,コード属性3を取得
        Iterator multiIt =
            MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.MDB_INFO, null);

        if (multiIt != null) {
            while (multiIt.hasNext()) {
                HashMap data = (HashMap) multiIt.next();
                String[] multiCode = new String[5];
                multiCode[0] = (String) data.get(MultipurpCodeManager.CODE_PROP);
                multiCode[1] = (String) data.get(MultipurpCodeManager.CODE_PROP_NM);
                multiCode[2] = (String) data.get(MultipurpCodeManager.CODE_PROP1);
                multiCode[3] = (String) data.get(MultipurpCodeManager.CODE_PROP2);
                multiCode[4] = (String) data.get(MultipurpCodeManager.CODE_PROP3);
                mdbInfoLst.add(multiCode);
            }
        }

        return mdbInfoLst;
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
 * $Log: DayReptInfoExtrCtrlBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */